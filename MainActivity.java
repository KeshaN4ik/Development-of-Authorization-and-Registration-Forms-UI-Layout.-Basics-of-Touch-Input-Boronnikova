package com.example.pr1;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
public class MainActivity extends AppCompatActivity {
    int start_x = 0; // координата X при нажатии
    int end_x = 0;   // координата X при отпуске
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setupLoginButton();
    }
    // Метод для привязки кнопки Войти
    private void setupLoginButton() {
        Button buttonLogin = findViewById(R.id.button2);
        if (buttonLogin != null) {
            buttonLogin.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Меняем экран
                    setContentView(R.layout.regin);
                    applyAnimation(R.anim.anim_left);
                    setupRegButton();
                }
            });
        }
    }
    // Метод для привязки кнопки Продолжить
    private void setupRegButton() {
        Button buttonReg = findViewById(R.id.button);
        if (buttonReg != null) {
            buttonReg.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Возвращаемся на главный экран
                    setContentView(R.layout.activity_main);
                    applyAnimation(R.anim.anim_right);
                    // Заново привязываем кнопку Войти
                    setupLoginButton();
                }
            });
        }
    }
    // Метод для принудительного запуска анимации
    private void applyAnimation(int animResId) {
        View rootView = findViewById(android.R.id.content);
        Animation animation = AnimationUtils.loadAnimation(this, animResId);
        if (rootView != null && animation != null) {
            rootView.startAnimation(animation);
        }
    }
    @Override
    // Функция определения свайпа
    public boolean onTouchEvent(MotionEvent event) {
        switch (event.getAction()) {
            case MotionEvent.ACTION_UP:
                start_x = (int) event.getX();
                break;
            case MotionEvent.ACTION_DOWN:
                end_x = (int) event.getX();
                break;
        }
        if (start_x != 0 && end_x != 0) {
            if (start_x > end_x) { // свайп влево
                setContentView(R.layout.activity_main);
                applyAnimation(R.anim.anim_right);
                setupLoginButton();
            } else if (start_x < end_x) { // свайп вправо
                setContentView(R.layout.regin);
                applyAnimation(R.anim.anim_left);
                setupRegButton();
            }
            start_x = 0; // обнуляем координаты
            end_x = 0;   // обнуляем координаты
        }
        return false;
    }
}
