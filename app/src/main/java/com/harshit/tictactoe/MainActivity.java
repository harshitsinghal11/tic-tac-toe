package com.harshit.tictactoe;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btn1 = findViewById(R.id.box1);
        btn2 = findViewById(R.id.box2);
        btn3 = findViewById(R.id.box3);
        btn4 = findViewById(R.id.box4);
        btn5 = findViewById(R.id.box5);
        btn6 = findViewById(R.id.box6);
        btn7 = findViewById(R.id.box7);
        btn8 = findViewById(R.id.box8);
        btn9 = findViewById(R.id.box9);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    Button btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;
    int flag = 0;
    int count = 0;
    public void Check(View view) {
        Button btn = (Button) view;
        if (!btn.getText().toString().isEmpty()) {
            return;
        }

        count++;
        if (flag == 0) {
            btn.setText("X");
            flag = 1;
        } else {
            btn.setText("O");
            flag = 0;
        }
        if (count > 4) {
            String b1 = btn1.getText().toString();
            String b2 = btn2.getText().toString();
            String b3 = btn3.getText().toString();
            String b4 = btn4.getText().toString();
            String b5 = btn5.getText().toString();
            String b6 = btn6.getText().toString();
            String b7 = btn7.getText().toString();
            String b8 = btn8.getText().toString();
            String b9 = btn9.getText().toString();

            // All winning conditions
            if (b1.equals(b2) && b2.equals(b3) && !b1.isEmpty() ||
                    b4.equals(b5) && b5.equals(b6) && !b4.isEmpty() ||
                    b7.equals(b8) && b8.equals(b9) && !b7.isEmpty() ||
                    b1.equals(b4) && b4.equals(b7) && !b1.isEmpty() ||
                    b2.equals(b5) && b5.equals(b8) && !b2.isEmpty() ||
                    b3.equals(b6) && b6.equals(b9) && !b3.isEmpty() ||
                    b1.equals(b5) && b5.equals(b9) && !b1.isEmpty() ||
                    b3.equals(b5) && b5.equals(b7) && !b3.isEmpty()
            ) {

                Toast.makeText(this, "Winner is: " + btn.getText(), Toast.LENGTH_LONG).show();
                newGame();
            } else if (count == 9) {
                Toast.makeText(this, "It's a Draw!", Toast.LENGTH_LONG).show();
                newGame();
            }
        }
    }
    private void newGame() {
        btn1.setText("");
        btn2.setText("");
        btn3.setText("");
        btn4.setText("");
        btn5.setText("");
        btn6.setText("");
        btn7.setText("");
        btn8.setText("");
        btn9.setText("");
        flag = 0;
        count = 0;

    }
}