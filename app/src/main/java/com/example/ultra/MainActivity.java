package com.example.ultra;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    EditText etName, etStudentID, etEmail;
    Spinner spCourse;
    RadioGroup rgYear;
    Button btnSubmit;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.act3);

        etName = findViewById(R.id.editTextText);
        etStudentID = findViewById(R.id.editStudID);
        etEmail = findViewById(R.id.editEmail);
        spCourse = findViewById(R.id.spinner);
        rgYear = findViewById(R.id.rgYear);
        btnSubmit = findViewById(R.id.btnSubmit);

        String[] courses = {
                "Select Course",
                "BS Information Technology",
                "BS Computer Science",
                "BS Multimedia Arts",
                "BS Computer Engineering"
        };
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                courses
        );
        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );
        spCourse.setAdapter(adapter);

        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String studentID = etStudentID.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String course = spCourse.getSelectedItem().toString();
            int selectedYear = rgYear.getCheckedRadioButtonId();

            if (name.isEmpty() || studentID.isEmpty()
                    || email.isEmpty()) {
                Toast.makeText(this,
                        "Please complete all fields!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (spCourse.getSelectedItemPosition() == 0) {
                Toast.makeText(this,
                        "Please select a course!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (selectedYear == -1) {
                Toast.makeText(this,
                        "Please select your year level!",
                        Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton selectedRadio = findViewById(selectedYear);
            String yearLevel = selectedRadio.getText().toString();
            // Registration successful
            Toast.makeText(this,
                    "Registration Successful!",
                    Toast.LENGTH_LONG).show();
        });
    }
}