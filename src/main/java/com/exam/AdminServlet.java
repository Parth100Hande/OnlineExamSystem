package com.exam;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

@WebServlet("/AdminServlet")
public class AdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("admin.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("remove".equals(action)) {
            try {
                int serialNumber = Integer.parseInt(request.getParameter("serialNumber")) - 1; // Convert to 0-based index
                List<Question> questions = QuestionBank.getAllQuestions();
                if (serialNumber >= 0 && serialNumber < questions.size()) {
                    Question q = questions.get(serialNumber);
                    System.out.println("Attempting to remove question with id: " + q.getId() + ", text: " + q.getQuestionText());
                    String sql = "DELETE FROM questions WHERE id = ?";
                    try (Connection conn = DBConnection.getConnection()) {
                        conn.setAutoCommit(true); // Ensure immediate commit
                        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                            stmt.setInt(1, q.getId());
                            int rowsAffected = stmt.executeUpdate();
                            if (rowsAffected > 0) {
                                System.out.println("Question removed: " + q.getQuestionText());
                            } else {
                                System.out.println("No rows affected. Possible mismatch with id: " + q.getId());
                            }
                        }
                    }
                } else {
                    System.out.println("Invalid serial number: " + serialNumber);
                }
            } catch (NumberFormatException | SQLException e) {
                e.printStackTrace();
                System.out.println("Error removing question: " + e.getMessage());
            }
        } else {
            // Handle add question
            String questionText = request.getParameter("question");
            String[] options = {
                request.getParameter("option1"),
                request.getParameter("option2"),
                request.getParameter("option3"),
                request.getParameter("option4")
            };
            int correctOption = Integer.parseInt(request.getParameter("correctOption"));
            Question question = new Question(questionText, options, correctOption);
            QuestionBank.addQuestion(question);
        }
        response.sendRedirect("AdminServlet"); // Refresh the page with updated data
    }
}