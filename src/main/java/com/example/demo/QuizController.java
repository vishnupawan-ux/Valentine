package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class QuizController {

    private List<Question> questions = new ArrayList<>();

    public QuizController() {
        questions.add(new Question(
                "Where did we first meet?",
                new String[]{"Cafe", "College", "Office", "Online"},
                3,
                "Even then, I knew you were special ❤️"
        ));

        questions.add(new Question(
                "What is my favorite thing about you?",
                new String[]{"Smile", "Kindness", "Attitude", "Everything"},
                3,
                "Because you are perfect to me 💕"
        ));

        questions.add(new Question(
                "Will you be my Valentine?",
                new String[]{"Yes", "Definitely Yes", "Of course", "Always"},
                3,
                "You are my today, tomorrow, and forever ❤️"
        ));
    }

    @GetMapping("/")
    public String quizPage(Model model) {
        model.addAttribute("questions", questions);
        return "quiz";
    }

    @PostMapping("/result")
    public String result(@RequestParam(required = false) Integer[] answers, Model model) {
        int score = 0;
        List<String> wishes = new ArrayList<>();

        if (answers != null && answers.length > 0) {
            for (int i = 0; i < Math.min(answers.length, questions.size()); i++) {
                if (answers[i] != null && answers[i] == questions.get(i).getCorrectAnswer()) {
                    score++;
                    wishes.add(questions.get(i).getWish());
                }
            }
        }

        model.addAttribute("score", score);
        model.addAttribute("total", questions.size());
        model.addAttribute("wishes", wishes);

        return "result";
    }
}
