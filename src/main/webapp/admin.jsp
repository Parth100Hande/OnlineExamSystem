<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.exam.QuestionBank, com.exam.Question, java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Panel - Online Exam System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <h1 class="admin-title">Admin Panel</h1>
        <a href="login.jsp" class="back-to-login">Back to Login</a>
        <div class="dashboard">
            <button onclick="showSection('add-questions')">Add Questions</button>
            <button onclick="showSection('list-questions')">List of Questions</button>
            <button onclick="showSection('remove-questions')">Remove Questions</button>
        </div>

        <div id="add-questions" class="section">
            <h2>Add New Question</h2>
            <form action="AdminServlet" method="post">
                <input type="text" name="question" placeholder="Question" required><br>
                <input type="text" name="option1" placeholder="Option 1" required><br>
                <input type="text" name="option2" placeholder="Option 2" required><br>
                <input type="text" name="option3" placeholder="Option 3" required><br>
                <input type="text" name="option4" placeholder="Option 4" required><br>
                <label>Correct Option: </label>
                <select name="correctOption" required>
                    <option value="0">Option 1</option>
                    <option value="1">Option 2</option>
                    <option value="2">Option 3</option>
                    <option value="3">Option 4</option>
                </select><br>
                <button type="submit">Add Question</button>
            </form>
        </div>

        <div id="list-questions" class="section" style="display:none;">
            <h2>List of Questions</h2>
            <%
                List<Question> questions = QuestionBank.getAllQuestions(); // New method to fetch all questions
                if (questions.isEmpty()) {
                    out.println("<p>No questions available in the database.</p>");
                } else {
                    for (int i = 0; i < questions.size(); i++) {
                        Question q = questions.get(i);
                        out.println("<p><strong>" + (i + 1) + ". " + q.getQuestionText() + "</strong><br>");
                        out.println("Correct Option: " + q.getOptions()[q.getCorrectOption()] + "</p>");
                    }
                }
            %>
        </div>

        <div id="remove-questions" class="section" style="display:none;">
            <h2>Remove Questions</h2>
            <form action="AdminServlet" method="post">
                <input type="hidden" name="action" value="remove">
                <label>Enter Serial Number to Remove: </label>
                <input type="number" name="serialNumber" min="1" required><br>
                <button type="submit">Remove Question</button>
            </form>
            <p>Note: Serial number corresponds to the list of question.</p>
        </div>
    </div>

    <script>
        function showSection(sectionId) {
            const sections = document.getElementsByClassName('section');
            for (let section of sections) {
                section.style.display = 'none';
            }
            document.getElementById(sectionId).style.display = 'block';
        }
        // Show Add Questions by default
        window.onload = function() { showSection('add-questions'); };
    </script>
</body>
</html>