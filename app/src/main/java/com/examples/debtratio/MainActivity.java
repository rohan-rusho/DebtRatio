package com.examples.debtratio;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextEMI, editTextSalary;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textDebtRatioResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00%");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextEMI = findViewById(R.id.editTextEMI);
        editTextSalary = findViewById(R.id.editTextSalary);
        btnCalc = findViewById(R.id.btnCalculateDebtRatio);
        btnCopy = findViewById(R.id.btnCopyDebtRatio);
        btnShare = findViewById(R.id.btnShareDebtRatio);
        btnReset = findViewById(R.id.btnResetDebtRatio);
        resultCard = findViewById(R.id.resultCardDebtRatio);
        textDebtRatioResult = findViewById(R.id.textDebtRatioResult);

        resultCard.setVisibility(View.VISIBLE);
        textDebtRatioResult.setText("Debt ratio will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateDebtRatio();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateDebtRatio() {
        String emiStr = editTextEMI.getText().toString().trim();
        String incomeStr = editTextSalary.getText().toString().trim();

        if (emiStr.isEmpty() || incomeStr.isEmpty()) {
            Toast.makeText(this, "Enter both EMI and salary.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double emi = Double.parseDouble(emiStr);
            double salary = Double.parseDouble(incomeStr);

            if (emi < 0 || salary <= 0) {
                Toast.makeText(this, "Values must be positive.", Toast.LENGTH_SHORT).show();
                return;
            }

            double ratio = emi / salary;
            resultText = "Debt Ratio: " + format.format(ratio);
            textDebtRatioResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("DebtRatio Result", resultText);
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
        editTextEMI.setText("");
        editTextSalary.setText("");
        resultText = "";
        textDebtRatioResult.setText("Debt ratio will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}
