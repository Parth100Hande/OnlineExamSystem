<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.exam.Question, java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Exam - Online Exam System</title>
    <link rel="stylesheet" href="css/style.css">
    <script>
        let timeLeft = 120; // Changed to 120 seconds
        function startTimer() {
            let timer = setInterval(function() {
                timeLeft--;
                document.getElementById("timer").style.width = (timeLeft / 120 * 100) + "%";
                document.getElementById("time").innerText = timeLeft;
                if (timeLeft <= 0) {
                    clearInterval(timer);
                    document.forms[0].submit();
                }
            }, 1000);
        }
        window.onload = startTimer;
    </script>
</head>
<body>
    <div class="container">
        <h1>Online Exam</h1>
        <div class="exam-box">
            <%
                Object questionsObj = session.getAttribute("questions");
                if (!(questionsObj instanceof List)) {
                    out.println("<p class='error'>Error: Session data corrupted. Please restart the exam.</p>");
                    out.println("<a href='login.jsp'>Back to Login</a>");
                    return;
                }
                @SuppressWarnings("unchecked")
                List<Question> questions = (List<Question>) questionsObj;
                Integer currentQuestion = (Integer) session.getAttribute("currentQuestion");
                if (questions == null || currentQuestion == null || questions.isEmpty()) {
                    out.println("<p class='error'>No questions available. Please restart the exam.</p>");
                    out.println("<a href='login.jsp'>Back to Login</a>");
                    return;
                }
                Question q = questions.get(currentQuestion);
            %>
            <h2>Question <%= currentQuestion + 1 %> of <%= questions.size() %></h2>
            <p><%= q.getQuestionText() %></p>
            <form action="ExamServlet" method="post">
                <div class="options">
                    <% for (int i = 0; i < q.getOptions().length; i++) { %>
                        <div class="option">
                            <label>
                                <input type="radio" name="answer" value="<%= i %>" required>
                                <%= q.getOptions()[i] %>
                            </label>
                        </div>
                    <% } %>
                </div>
                <button type="submit">Next</button>
            </form>
            <div class="timer-bar">
                <div id="timer"></div>
            </div>
            <p>Time Left: <span id="time">120</span> seconds</p>
        </div>
    </div>
</body>
</html>