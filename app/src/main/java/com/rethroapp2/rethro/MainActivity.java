package com.rethroapp2.rethro;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextOuterRadius, editTextInnerRadius;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextOuterRadius = findViewById(R.id.editTextOuterRadius);
        editTextInnerRadius = findViewById(R.id.editTextInnerRadius);
        btnCalculate = findViewById(R.id.btnCalculateRingArea);
        btnCopy = findViewById(R.id.btnCopyRingArea);
        btnShare = findViewById(R.id.btnShareRingArea);
        btnReset = findViewById(R.id.btnResetRingArea);
        resultCard = findViewById(R.id.resultCardRingAreaCalc);
        textResult = findViewById(R.id.textRingAreaResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculateRingArea());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateRingArea() {
        String outerStr = editTextOuterRadius.getText().toString().trim();
        String innerStr = editTextInnerRadius.getText().toString().trim();

        if (outerStr.isEmpty() || innerStr.isEmpty()) {
            Toast.makeText(this, "Enter both radii.", Toast.LENGTH_SHORT).show();
            return;
        }

        double rOuter, rInner;
        try {
            rOuter = Double.parseDouble(outerStr.replaceAll("[^0-9.\\-]", ""));
            rInner = Double.parseDouble(innerStr.replaceAll("[^0-9.\\-]", ""));
        } catch (Exception e) {
            Toast.makeText(this, "Enter valid radii.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (rOuter <= 0 || rInner < 0) {
            Toast.makeText(this, "Radii must be positive.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (rInner >= rOuter) {
            Toast.makeText(this, "Inner radius must be less than outer radius.", Toast.LENGTH_SHORT).show();
            return;
        }

        double area = Math.PI * (rOuter * rOuter - rInner * rInner);
        DecimalFormat df = new DecimalFormat("#.######");
        resultText = "Ring area = " + df.format(area);
        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("RingAreaCalc Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextOuterRadius.setText("");
        editTextInnerRadius.setText("");
        resultText = "";
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}