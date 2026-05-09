package com.example.flashcardapp;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    TextView questionText, progress;

    Button option1, option2, option3, option4;
    Button btnNext, btnPrev, btnReset;

    ArrayList<QuizModel> quizList = new ArrayList<>();

    int index = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        questionText = findViewById(R.id.questionText);
        progress = findViewById(R.id.progress);

        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);

        btnNext = findViewById(R.id.btnNext);
        btnPrev = findViewById(R.id.btnPrev);
        btnReset = findViewById(R.id.btnReset);

        // ================= QUESTIONS =================

        quizList.add(new QuizModel(
                "Capital of Pakistan?",
                "Karachi",
                "Lahore",
                "Islamabad",
                "Peshawar",
                "Islamabad"
        ));

        quizList.add(new QuizModel(
                "2 + 2 = ?",
                "3",
                "4",
                "5",
                "6",
                "4"
        ));

        quizList.add(new QuizModel(
                "Largest planet?",
                "Mars",
                "Earth",
                "Jupiter",
                "Venus",
                "Jupiter"
        ));

        quizList.add(new QuizModel(
                "National animal of Pakistan?",
                "Lion",
                "Markhor",
                "Tiger",
                "Deer",
                "Markhor"
        ));

        quizList.add(new QuizModel(
                "5 x 5 = ?",
                "10",
                "20",
                "25",
                "30",
                "25"
        ));

        quizList.add(new QuizModel(
                "Which is a programming language?",
                "HTML",
                "CSS",
                "Java",
                "Photoshop",
                "Java"
        ));

        quizList.add(new QuizModel(
                "Sun rises from?",
                "West",
                "North",
                "South",
                "East",
                "East"
        ));

        quizList.add(new QuizModel(
                "Which is not a fruit?",
                "Apple",
                "Banana",
                "Potato",
                "Orange",
                "Potato"
        ));

        quizList.add(new QuizModel(
                "Pakistan independence year?",
                "1940",
                "1947",
                "1950",
                "1965",
                "1947"
        ));

        quizList.add(new QuizModel(
                "Water formula?",
                "H2O",
                "CO2",
                "O2",
                "NaCl",
                "H2O"
        ));

        quizList.add(new QuizModel(
                "Fastest land animal?",
                "Tiger",
                "Leopard",
                "Cheetah",
                "Lion",
                "Cheetah"
        ));

        quizList.add(new QuizModel(
                "Computer brain is?",
                "Mouse",
                "Keyboard",
                "CPU",
                "Monitor",
                "CPU"
        ));

        quizList.add(new QuizModel(
                "7 + 3 = ?",
                "9",
                "10",
                "11",
                "12",
                "10"
        ));

        quizList.add(new QuizModel(
                "HTML stands for?",
                "Hyper Text Markup Language",
                "HighText Machine Language",
                "Hyper Tool Multi Language",
                "Home Text Language",
                "Hyper Text Markup Language"
        ));

        quizList.add(new QuizModel(
                "Which one is a mobile OS?",
                "Android",
                "Windows XP",
                "Photoshop",
                "Chrome",
                "Android"
        ));

        quizList.add(new QuizModel(
                "National language of Pakistan?",
                "Punjabi",
                "Urdu",
                "Sindhi",
                "Pashto",
                "Urdu"
        ));

        quizList.add(new QuizModel(
                "3 x 6 = ?",
                "18",
                "20",
                "15",
                "12",
                "18"
        ));

        quizList.add(new QuizModel(
                "Which is a web browser?",
                "Chrome",
                "Excel",
                "PowerPoint",
                "Word",
                "Chrome"
        ));

        quizList.add(new QuizModel(
                "Which planet is known as Red Planet?",
                "Mars",
                "Earth",
                "Jupiter",
                "Saturn",
                "Mars"
        ));

        quizList.add(new QuizModel(
                "How many days in a week?",
                "5",
                "6",
                "7",
                "8",
                "7"
        ));

        quizList.add(new QuizModel(
                "Which is the biggest ocean?",
                "Atlantic",
                "Indian",
                "Pacific",
                "Arctic",
                "Pacific"
        ));

        quizList.add(new QuizModel(
                "Who invented the bulb?",
                "Newton",
                "Einstein",
                "Thomas Edison",
                "Tesla",
                "Thomas Edison"
        ));

        quizList.add(new QuizModel(
                "Which gas do humans need?",
                "Carbon Dioxide",
                "Nitrogen",
                "Oxygen",
                "Hydrogen",
                "Oxygen"
        ));

        quizList.add(new QuizModel(
                "Which device is used to call people?",
                "Keyboard",
                "Phone",
                "Printer",
                "Scanner",
                "Phone"
        ));

        quizList.add(new QuizModel(
                "10 + 15 = ?",
                "20",
                "25",
                "30",
                "35",
                "25"
        ));

        quizList.add(new QuizModel(
                "Which is a social media app?",
                "Instagram",
                "Excel",
                "Paint",
                "Word",
                "Instagram"
        ));

        quizList.add(new QuizModel(
                "National flower of Pakistan?",
                "Rose",
                "Jasmine",
                "Tulip",
                "Sunflower",
                "Jasmine"
        ));

        quizList.add(new QuizModel(
                "Which animal gives milk?",
                "Lion",
                "Cow",
                "Tiger",
                "Horse",
                "Cow"
        ));

        quizList.add(new QuizModel(
                "What color is the sky?",
                "Green",
                "Blue",
                "Red",
                "Yellow",
                "Blue"
        ));

        quizList.add(new QuizModel(
                "Which month has 28 days?",
                "February",
                "March",
                "April",
                "June",
                "February"
        ));

        quizList.add(new QuizModel(
                "Keyboard is an?",
                "Output device",
                "Input device",
                "Storage device",
                "Network device",
                "Input device"
        ));

        quizList.add(new QuizModel(
                "Which is the smallest planet?",
                "Earth",
                "Mercury",
                "Mars",
                "Venus",
                "Mercury"
        ));

        quizList.add(new QuizModel(
                "12 / 3 = ?",
                "2",
                "3",
                "4",
                "5",
                "4"
        ));

        quizList.add(new QuizModel(
                "Which animal is called king of jungle?",
                "Tiger",
                "Elephant",
                "Lion",
                "Bear",
                "Lion"
        ));

        quizList.add(new QuizModel(
                "Which app is used for videos?",
                "YouTube",
                "Calculator",
                "Clock",
                "Gallery",
                "YouTube"
        ));

        quizList.add(new QuizModel(
                "How many hours in a day?",
                "12",
                "18",
                "24",
                "30",
                "24"
        ));

        quizList.add(new QuizModel(
                "Which is a search engine?",
                "Google",
                "WhatsApp",
                "TikTok",
                "Facebook",
                "Google"
        ));

        quizList.add(new QuizModel(
                "Which animal can fly?",
                "Cat",
                "Dog",
                "Bird",
                "Cow",
                "Bird"
        ));

        quizList.add(new QuizModel(
                "15 - 5 = ?",
                "5",
                "10",
                "15",
                "20",
                "10"
        ));

        quizList.add(new QuizModel(
                "Pakistan currency is?",
                "Dollar",
                "Riyal",
                "Rupee",
                "Dinar",
                "Rupee"
        ));

        // ================= END QUESTIONS =================

        loadQuestion();

        option1.setOnClickListener(v -> checkAnswer(option1));
        option2.setOnClickListener(v -> checkAnswer(option2));
        option3.setOnClickListener(v -> checkAnswer(option3));
        option4.setOnClickListener(v -> checkAnswer(option4));

        // NEXT BUTTON
        btnNext.setOnClickListener(v -> {

            if (index < quizList.size() - 1) {
                index++;
                loadQuestion();
            }
        });

        // PREVIOUS BUTTON
        btnPrev.setOnClickListener(v -> {

            if (index > 0) {
                index--;
                loadQuestion();
            }
        });

        // RESET BUTTON
        btnReset.setOnClickListener(v -> {

            index = 0;
            loadQuestion();
        });
    }

    private void loadQuestion() {

        resetButtons();

        QuizModel current = quizList.get(index);

        questionText.setText(current.question);

        option1.setText(current.option1);
        option2.setText(current.option2);
        option3.setText(current.option3);
        option4.setText(current.option4);

        progress.setText((index + 1) + " / " + quizList.size());
    }

    private void checkAnswer(Button selectedButton) {

        QuizModel current = quizList.get(index);

        String selected = selectedButton.getText().toString();

        disableButtons();

        if (selected.equals(current.correctAnswer)) {

            selectedButton.setBackgroundTintList(
                    ColorStateList.valueOf(Color.GREEN));

        } else {

            selectedButton.setBackgroundTintList(
                    ColorStateList.valueOf(Color.RED));

            showCorrectAnswer(current.correctAnswer);
        }
    }

    private void showCorrectAnswer(String answer) {

        if (option1.getText().toString().equals(answer)) {
            option1.setBackgroundTintList(
                    ColorStateList.valueOf(Color.GREEN));
        }

        if (option2.getText().toString().equals(answer)) {
            option2.setBackgroundTintList(
                    ColorStateList.valueOf(Color.GREEN));
        }

        if (option3.getText().toString().equals(answer)) {
            option3.setBackgroundTintList(
                    ColorStateList.valueOf(Color.GREEN));
        }

        if (option4.getText().toString().equals(answer)) {
            option4.setBackgroundTintList(
                    ColorStateList.valueOf(Color.GREEN));
        }
    }

    private void disableButtons() {

        option1.setEnabled(false);
        option2.setEnabled(false);
        option3.setEnabled(false);
        option4.setEnabled(false);
    }

    private void resetButtons() {

        option1.setEnabled(true);
        option2.setEnabled(true);
        option3.setEnabled(true);
        option4.setEnabled(true);

        option1.setBackgroundTintList(
                ColorStateList.valueOf(Color.parseColor("#7C3AED")));

        option2.setBackgroundTintList(
                ColorStateList.valueOf(Color.parseColor("#7C3AED")));

        option3.setBackgroundTintList(
                ColorStateList.valueOf(Color.parseColor("#7C3AED")));

        option4.setBackgroundTintList(
                ColorStateList.valueOf(Color.parseColor("#7C3AED")));
    }
}