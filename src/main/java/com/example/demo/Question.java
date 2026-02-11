package com.example.demo;

public class Question {

    private String question;
    private String[] options;
    private int correctAnswer;
    private String wish;

    public Question(String question, String[] options, int correctAnswer, String wish) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
        this.wish = wish;
    }

    public String getQuestion() { return question; }
    public String[] getOptions() { return options; }
    public int getCorrectAnswer() { return correctAnswer; }
    public String getWish() { return wish; }
}
