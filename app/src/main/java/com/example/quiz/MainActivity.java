package com.example.quiz;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    List<Question> questionList = new ArrayList<>(List.of(
            new Question(R.mipmap.zdjecie1, "jakie zwierze jest na zdjeciu?","Piwko1","Piwko2","Piwko3",'A'),
            new Question(R.mipmap.zdjecie2, "jakie piwko jest na zwierzęciu?","curopatwa","piwko2","albatroz",'C'),
            new Question(R.mipmap.zdjecie3, "amarena amarena...", "cztery złote i cie nie ma", "piwko","ruda tańczy jakszalona",'A')));

    int questionNumber = 0;
    int points;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button button = findViewById(R.id.button);
        RadioGroup group = findViewById(R.id.radio_group);
        RadioButton radioA = findViewById(R.id.radio1);
        RadioButton radioB = findViewById(R.id.radio2);
        RadioButton radioC = findViewById(R.id.radio3);
        TextView title = findViewById(R.id.questionTitle);
        button.setOnClickListener(v ->{
        Question currentQuestion = questionList.get(questionNumber);
            if(currentQuestion.correctAnswer == 'A' && radioA.isChecked()){
                points++;
            } else if (currentQuestion.correctAnswer == 'B' && radioB.isChecked()){
                points++;
            } else if (currentQuestion.correctAnswer == 'C' && radioC.isChecked()){
                points++;
            }
            group.clearCheck();
            if(questionNumber < 2){
                questionNumber++;
                Question question = questionList.get(questionNumber);
                TextView number = findViewById(R.id.questionTitle);
                number.setText(String.format("Pytanie %d",questionNumber+1));
                ImageView imageView = findViewById(R.id.imageMain);
                imageView.setImageResource(question.image);
                TextView questionText = findViewById(R.id.questionText);
                questionText.setText(question.question);
                radioA.setText(question.answerA);
                radioB.setText(question.answerB);
                radioC.setText(question.answerC);

            }
            else{
                AlertDialog alertDialog = new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Koniec!")
                        .setMessage(String.format("Brawo zdobyłeś %d punktów", points))
                        .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                points = 0;
                                questionNumber = 0;
                                Question question = questionList.get(questionNumber);
                                TextView number = findViewById(R.id.questionTitle);
                                number.setText(String.format("Pytanie %d",questionNumber+1));
                                ImageView imageView = findViewById(R.id.imageMain);
                                imageView.setImageResource(question.image);
                                TextView questionText = findViewById(R.id.questionText);
                                questionText.setText(question.question);
                                RadioButton radioA = findViewById(R.id.radio1);
                                radioA.setText(question.answerA);
                                RadioButton radioB = findViewById(R.id.radio2);
                                radioB.setText(question.answerB);
                                RadioButton radioC = findViewById(R.id.radio3);
                                radioC.setText(question.answerC);
                            }
                        })
                        .create();
                alertDialog.show();
            }
        });

    }
}