package com.example.assignment5;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText num1EditText, num2EditText, num3EditText;
    private TextView answerTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Linking UI components (IDs from XML) to Java variables
        num1EditText = findViewById(R.id.edit_num1);
        num2EditText = findViewById(R.id.edit_num2);
        num3EditText = findViewById(R.id.edit_num3);
        answerTextView = findViewById(R.id.text_answer);
    }

    // Helper method for input validation and retrieval
    private Integer[] getNumbers() {
        String s1 = num1EditText.getText().toString();
        String s2 = num2EditText.getText().toString();
        String s3 = num3EditText.getText().toString();

        if (s1.isEmpty() || s2.isEmpty() || s3.isEmpty()) {
            // R.string.error_missing_input is defined in strings.xml
            Toast.makeText(this, R.string.error_missing_input, Toast.LENGTH_SHORT).show();
            return null;
        }

        try {
            Integer n1 = Integer.parseInt(s1);
            Integer n2 = Integer.parseInt(s2);
            Integer n3 = Integer.parseInt(s3);
            return new Integer[]{n1, n2, n3};
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input. Please enter integers only.", Toast.LENGTH_LONG).show();
            return null;
        }
    }

    // Corresponds to android:onClick="calculatePrdAvg"
    public void calculatePrdAvg(View view) {
        Integer[] nums = getNumbers();
        if (nums == null) return;

        int num1 = nums[0];
        String result;

        if (num1 % 2 == 0) {
            // Even: Calculate the average
            double average = (nums[0] + nums[1] + nums[2]) / 3.0;
            result = String.format(Locale.US, "Average: %.2f", average);
        } else {
            // Odd: Calculate the product
            long product = (long) nums[0] * nums[1] * nums[2];
            result = "Product: " + product;
        }

        answerTextView.setText(result);
    }

    // Corresponds to android:onClick="calculateMax"
    public void calculateMax(View view) {
        Integer[] nums = getNumbers();
        if (nums == null) return;

        int max = Math.max(nums[0], Math.max(nums[1], nums[2]));

        answerTextView.setText("Max: " + max);
    }

    // Corresponds to android:onClick="calculateMin"
    public void calculateMin(View view) {
        Integer[] nums = getNumbers();
        if (nums == null) return;

        int min = Math.min(nums[0], Math.min(nums[1], nums[2]));

        answerTextView.setText("Min: " + min);
    }

    // Corresponds to android:onClick="displayOrder"
    public void displayOrder(View view) {
        Integer[] nums = getNumbers();
        if (nums == null) return;

        // Sort in descending order
        Arrays.sort(nums, Collections.reverseOrder());

        String result = "Order: " + nums[0] + ", " + nums[1] + ", " + nums[2];
        answerTextView.setText(result);
    }
}