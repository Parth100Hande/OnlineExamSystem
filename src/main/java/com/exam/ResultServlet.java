package com.exam;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@WebServlet("/ResultServlet")
public class ResultServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        int score = (Integer) session.getAttribute("score");
        Object questionsObj = session.getAttribute("questions");
        if (!(questionsObj instanceof List)) {
            request.setAttribute("error", "Session data corrupted. Please restart the exam.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        @SuppressWarnings("unchecked")
        List<Question> questions = (List<Question>) questionsObj;
        int totalQuestions = questions.size();
        request.setAttribute("score", score);
        request.setAttribute("totalQuestions", totalQuestions);
        request.getRequestDispatcher("result.jsp").forward(request, response);
    }
}