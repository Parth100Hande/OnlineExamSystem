package com.exam;

public class Question {
    private int id;  // Added ID field
    private String questionText;
    private String[] options;
    private int correctOption;

    // Constructor for new questions (without ID)
    public Question(String questionText, String[] options, int correctOption) {
        this.questionText = questionText;
        this.options = options;
        this.correctOption = correctOption;
    }

    // New constructor for existing questions (with ID)
    public Question(String questionText, String[] options, int correctOption, int id) {
        this.id = id;
        this.questionText = questionText;
        this.options = options;
        this.correctOption = correctOption;
    }

    // Added getter and setter for ID
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String[] getOptions() {
        return options;
    }

    public int getCorrectOption() {
        return correctOption;
    }
}