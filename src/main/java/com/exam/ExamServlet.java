package com.exam;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ExamServlet")
public class ExamServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        System.out.println("Initializing exam session in ExamServlet");

        // Fetch all available questions from the database
        int totalQuestions = QuestionBank.getTotalQuestionCount();
        List<Question> questions = QuestionBank.getRandomQuestions(totalQuestions);
        if (questions.isEmpty()) {
            request.setAttribute("error", "No questions available in the database. Please add questions via Admin panel.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        session.setAttribute("questions", questions);
        session.setAttribute("currentQuestion", 0);
        session.setAttribute("score", 0);
        System.out.println("Session attributes set: questions.size=" + questions.size() + ", currentQuestion=0, score=0");
        request.getRequestDispatcher("exam.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Object questionsObj = session.getAttribute("questions");
        System.out.println("Processing post request, questionsObj=" + questionsObj);
        if (!(questionsObj instanceof List)) {
            request.setAttribute("error", "Session data corrupted. Please restart the exam.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        @SuppressWarnings("unchecked")
        List<Question> questions = (List<Question>) questionsObj;
        int currentQuestion = (Integer) session.getAttribute("currentQuestion");
        int score = (Integer) session.getAttribute("score");

        String answer = request.getParameter("answer");
        if (answer != null && Integer.parseInt(answer) == questions.get(currentQuestion).getCorrectOption()) {
            score++;
            session.setAttribute("score", score);
        }

        currentQuestion++;
        if (currentQuestion < questions.size()) {
            session.setAttribute("currentQuestion", currentQuestion);
            request.getRequestDispatcher("exam.jsp").forward(request, response);
        } else {
            response.sendRedirect("ResultServlet");
        }
    }
}