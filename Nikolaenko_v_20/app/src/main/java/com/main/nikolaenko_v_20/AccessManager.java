package com.main.nikolaenko_v_20;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class AccessManager extends AppCompatActivity {

    private EditText etLoginName;
    private EditText etLoginPassword;
    private ImageView ivPasswordVisibilityToggle;
    private TextView tvRegistrationLink;
    private AppCompatButton btnSubmitAuthorization;

    private boolean isPasswordCurrentlyVisible = false;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.access_manager);

        // Инициализация компонентов через findViewById
        etLoginName = findViewById(R.id.etLoginName);
        etLoginPassword = findViewById(R.id.etLoginPassword);
        ivPasswordVisibilityToggle = findViewById(R.id.ivPasswordVisibilityToggle);
        tvRegistrationLink = findViewById(R.id.tvRegistrationLink);
        btnSubmitAuthorization = findViewById(R.id.btnSubmitAuthorization);

        // Логика работы глазика для скрытия и показа символов пароля
        ivPasswordVisibilityToggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isPasswordCurrentlyVisible) {
                    etLoginPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    ivPasswordVisibilityToggle.setImageResource(R.drawable.ic_eye_show); // ПУТЬ_К_ИКОНКЕ: Иконка закрытого/открытого глаза
                } else {
                    etLoginPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    ivPasswordVisibilityToggle.setImageResource(R.drawable.ic_eye_show); // ПУТЬ_К_ИКОНКЕ: Иконка активного глаза
                }
                isPasswordCurrentlyVisible = !isPasswordCurrentlyVisible;
                // Возвращаем курсор в конец строки после изменения формата отображения
                etLoginPassword.setSelection(etLoginPassword.getText().length());
            }
        });

        // Нажатие на текст «Зарегистрироваться»
        tvRegistrationLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Сюда можно добавить Intent для открытия экрана регистрации
            }
        });

        // Нажатие на кнопку «Авторизоваться»
        btnSubmitAuthorization.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etLoginName.getText().toString().trim();
                String password = etLoginPassword.getText().toString().trim();

                // Базовая валидация или отправка данных на сервер/БД
            }
        });
    }
}
