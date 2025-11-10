package com.example.s70039_l2t2;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    // 1) Declare view references
    private ImageView imgLogo;
    private EditText edtName;
    private RadioGroup rgGender;
    private RadioButton rbMale, rbFemale;
    private CheckBox cbNewsletter;
    private Switch switchNotify;
    private Spinner spnCountry;
    private Button btnSubmit;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // IMPORTANT

        // 2) Initialize references using findViewById
        imgLogo = findViewById(R.id.imgLogo);
        edtName = findViewById(R.id.edtName);
        rgGender = findViewById(R.id.rgGender);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);
        cbNewsletter = findViewById(R.id.cbNewsletter);
        switchNotify = findViewById(R.id.switchNotify);
        spnCountry = findViewById(R.id.spnCountry);
        btnSubmit = findViewById(R.id.btnSubmit);
        txtResult = findViewById(R.id.txtResult);

        // Preset male radio button and image
        rbMale.setChecked(true);
        // Assuming you have ic_male in your drawable folder
        imgLogo.setImageResource(R.drawable.ic_logo); // Default


        // Initially disable submit button
        btnSubmit.setEnabled(false);

        // TextWatcher for edtName to enable/disable submit button
        edtName.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                btnSubmit.setEnabled(s.length() >= 3);
            }
        });

        // 3) Spinner adapter (from strings.xml)
        ArrayAdapter<CharSequence> adapter =
                ArrayAdapter.createFromResource(
                        this, R.array.countries,
                        android.R.layout.simple_spinner_item
                );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnCountry.setAdapter(adapter);

        // 4) Button click listener
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                handleSubmit();
            }
        });

        // 5) React to gender change (RadioGroup)
        rgGender.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                // Change image based on gender
                // Make sure you have ic_male and ic_female in res/drawable
                if (checkedId == R.id.rbMale) {
                    // imgLogo.setImageResource(R.drawable.ic_male);
                } else if (checkedId == R.id.rbFemale) {
                    // imgLogo.setImageResource(R.drawable.ic_female);
                }
            }
        });

        // Show/Hide Spinner based on Checkbox
        cbNewsletter.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                spnCountry.setVisibility(isChecked ? View.VISIBLE : View.GONE);
            }
        });

        // Change image based on spinner selection
        spnCountry.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedCountry = parent.getItemAtPosition(position).toString();
                // You would need to add country-specific images to your drawable folder
                // e.g., ic_malaysia, ic_indonesia, etc.
                switch (selectedCountry) {
                    case "Malaysia":
                        // imgLogo.setImageResource(R.drawable.ic_malaysia);
                        break;
                    case "Indonesia":
                        // imgLogo.setImageResource(R.drawable.ic_indonesia);
                        break;
                    // ... add cases for other countries
                    default:
                        imgLogo.setImageResource(R.drawable.ic_logo);
                        break;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void handleSubmit() {
        // Read EditText
        String name = edtName.getText().toString().trim();

        // Read RadioGroup & Validate
        int selectedGenderId = rgGender.getCheckedRadioButtonId();
        if (selectedGenderId == -1) {
            Toast.makeText(this, "Please select a gender", Toast.LENGTH_SHORT).show();
            return;
        }

        String gender = (selectedGenderId == R.id.rbMale) ? "Male" : "Female";

        // Read other inputs
        boolean wantsNewsletter = cbNewsletter.isChecked();
        boolean notifyEnabled = switchNotify.isChecked();
        String country = "";
        if (wantsNewsletter) {
            country = spnCountry.getSelectedItem().toString();
        }

        // Build result string
        StringBuilder resultBuilder = new StringBuilder();
        resultBuilder.append("Name: ").append(name).append("\n");
        resultBuilder.append("Gender: ").append(gender).append("\n");
        if (wantsNewsletter) {
            resultBuilder.append("Country: ").append(country).append("\n");
        }
        resultBuilder.append("Newsletter: ").append(wantsNewsletter ? "Yes" : "No").append("\n");
        resultBuilder.append("Notifications: ").append(notifyEnabled ? "On" : "Off");

        txtResult.setText(resultBuilder.toString());
        Toast.makeText(this, "Form Submitted!", Toast.LENGTH_SHORT).show();
    }
}
