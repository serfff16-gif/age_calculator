package com.example.calculator_age;
import android.graphics.Color;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;
import android.view.View;

import java.security.PrivateKey;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {
    private EditText yearEditText;
    private Button calculateButton;
    private TextView resultTextView;
    private EditText nameEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // TODO: 1. Найти все элементы по их ID
        yearEditText = findViewById(R.id.yearEditText);
        calculateButton = findViewById(R.id.calculateButton);
        resultTextView = findViewById(R.id.resultTextView);
        nameEditText = findViewById(R.id.nameEditText);

        // TODO: 2. Установить обработчик клика на кнопку
        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick (View v) {
                calculateAge();
            }
        });
    }


    private void calculateAge() {
        // TODO: 3. Получить текст из EditText
        String input = yearEditText.getText().toString().trim();
        String name = nameEditText.getText().toString().trim(); //Получаем имя для вывода
        // TODO: 4. Проверить, не пустой ли ввод
        if (name.isEmpty()) {
            nameEditText.setError("Введите имя!");
            return;
        }
        if (input.isEmpty()) {
            yearEditText.setError("Введите год!");
            return;
        }
        // TODO: 5. Преобразовать введенный текст в число
        try {
            int year = Integer.parseInt(input);
            // TODO: 6. Получить текущий год
            int currentYear = Calendar.getInstance().get(Calendar.YEAR);
            // TODO: 7. Рассчитать возраст
            int age = currentYear - year;

            // Проверка возраста и изменение цвета текста
            if (age < 18) {
                // До 18 лет - синий цвет
                resultTextView.setTextColor(Color.BLUE);
            }
            else if (age <= 60) {
                // От 18 до 60 (включительно) - зеленый цвет
                resultTextView.setTextColor(Color.GREEN);
            }
            else {
                // Старше 60 - красный цвет
                resultTextView.setTextColor(Color.RED);
            }

            // TODO: 8. Отобразить результат в TextView
            if(age < 0) { //Корректность года
                resultTextView.setText("Год рождения не может быть в будущем");
            } else{
                resultTextView.setText("Привет, " + name + "! Ваш возраст: " + age + " лет");
            }
        }
        catch (NumberFormatException e) {
            resultTextView.setText("Пожалуйста, введите год корректно!");
        }
    }

}
