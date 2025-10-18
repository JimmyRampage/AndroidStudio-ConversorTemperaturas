package com.ifp.conversortemperatura;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText inputCelsius, inputKelvin, inputFahrenheit;
    private boolean updating = false;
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
        inputCelsius = findViewById(R.id.input_celcius);
        inputKelvin = findViewById(R.id.input_kelvin);
        inputFahrenheit = findViewById(R.id.input_fahrenheit);
        TextWatcher tw = new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                conversionLogic(s.toString());
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
        };
        inputCelsius.addTextChangedListener(tw);
        inputKelvin.addTextChangedListener(tw);
        inputFahrenheit.addTextChangedListener(tw);
    }
    // Manage conversions
    private void conversions(String type, double value) {
        switch (type) {
            case "celsius":
                inputKelvin.setText(String.format("%.2f",celsiusToKelvin(value)));
                inputFahrenheit.setText(String.format("%.2f",celsiusToFahrenheit(value)));
                break;
            case "kelvin":
                inputCelsius.setText(String.format("%.2f",kelvinToCelsius(value)));
                inputFahrenheit.setText(String.format("%.2f",kelvinToFahrenheit(value)));
                break;
            case "fahrenheit":
                inputCelsius.setText(String.format("%.2f",fahrenheitToCelsius(value)));
                inputKelvin.setText(String.format("%.2f",fahrenheitToKelvin(value)));
                break;
            default:
                break;
        }
    }
    private void conversionLogic(String conversion){
        if (updating) return;
        updating = true;
        if (conversion.isEmpty()) {
            inputCelsius.setText("");
            inputKelvin.setText("");
            inputFahrenheit.setText("");
            updating = false;
            return;
        }
        double value = Double.parseDouble(conversion);
        if (inputCelsius.hasFocus()) {
           conversions("celsius", value);
        } else if (inputKelvin.hasFocus()) {
            conversions("kelvin", value);
        } else if (inputFahrenheit.hasFocus()) {
            conversions("fahrenheit", value);
        }
        updating = false;
    }
    // Temperature conversion functions
    private double celsiusToKelvin(double celsius) { return celsius + 273.15; }
    private double celsiusToFahrenheit(double celsius) { return (celsius * 9 / 5) + 32; }
    private double kelvinToCelsius(double kelvin) { return kelvin - 273.15; }
    private double kelvinToFahrenheit(double kelvin) { return (kelvin - 273.15) * 9 / 5 + 32; }
    private double fahrenheitToCelsius(double fahrenheit) { return (fahrenheit - 32) * 5 / 9; }
    private double fahrenheitToKelvin(double fahrenheit) { return (fahrenheit - 32) * 5 / 9 + 273.15; }

    // Listeners for inputs

    // buttons functions
    public void addCelsius(View view) {
        String inputValue = inputCelsius.getText().toString();
        double value = Double.parseDouble(inputValue.isEmpty() ? "0" : inputValue);
        value ++;
        conversions("celsius", value);
    }
    public void subCelsios(View view) {
        String inputValue = inputCelsius.getText().toString();
        double value = Double.parseDouble(inputValue.isEmpty() ? "0" : inputValue);
        value --;
        conversions("celsius", value);
    }
    public void addKelvin(View view) {
        String inputValue = inputKelvin.getText().toString();
        double value = Double.parseDouble(inputValue.isEmpty() ? "0" : inputValue);
        value++;
        conversions("kelvin", value);
    }
    public void subKelvin(View view) {
        String inputValue = inputKelvin.getText().toString();
        double value = Double.parseDouble(inputValue.isEmpty() ? "0" : inputValue);
        value--;
        conversions("kelvin", value);
    }
    public void addFahrenheit(View view) {
        String inputValue = inputFahrenheit.getText().toString();
        double value = Double.parseDouble(inputValue.isEmpty() ? "0" : inputValue);
        value++;
        conversions("fahrenheit", value);
    }
    public void subFahrenheit(View view) {
        String inputValue = inputFahrenheit.getText().toString();
        double value = Double.parseDouble(inputValue.isEmpty() ? "0" : inputValue);
        value--;
        conversions("fahrenheit", value);
    }
}