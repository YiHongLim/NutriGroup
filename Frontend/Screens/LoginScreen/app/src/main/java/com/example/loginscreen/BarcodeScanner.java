package com.example.loginscreen;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class BarcodeScanner extends AppCompatActivity {

    private EditText barcodeInput;
    private Button scanButton;
    private Button validateButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.barcodescanner);

        barcodeInput = findViewById(R.id.barcodeInput);
        scanButton = findViewById(R.id.scanButton);
        validateButton = findViewById(R.id.validateButton);

        scanButton.setOnClickListener(v -> initiateScan());

        validateButton.setOnClickListener(v -> {
            String barcode = barcodeInput.getText().toString().trim();
            if (!barcode.isEmpty()) {
                validateBarcode(barcode);
            } else {
                Toast.makeText(this, "Please enter or scan a barcode", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void initiateScan() {
        IntentIntegrator integrator = new IntentIntegrator(this);
        integrator.setDesiredBarcodeFormats(IntentIntegrator.ALL_CODE_TYPES);
        integrator.setPrompt("Scan a barcode");
        integrator.setCameraId(0);
        integrator.setBeepEnabled(true);
        integrator.setBarcodeImageEnabled(true);
        integrator.initiateScan();
    }

    private void validateBarcode(String barcode) {
        OkHttpClient client = new OkHttpClient();
        String url = "http://coms-3090-071.class.las.iastate.edu:8080/api/barcode/scan?barcode=" + barcode;
        Request request = new Request.Builder().url(url).build();

        new Thread(() -> {
            try {
                Response response = client.newCall(request).execute();
                if (response.isSuccessful() && response.body() != null) {
                    String responseBody = response.body().string().trim();
                    runOnUiThread(() -> {
                        if ("valid".equalsIgnoreCase(responseBody)) {
                            Toast.makeText(BarcodeScanner.this, "Barcode is valid", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(BarcodeScanner.this, "Invalid barcode", Toast.LENGTH_SHORT).show();
                        }
                    });
                    Log.d("BarcodeScanner", "Response received: " + responseBody);
                } else {
                    runOnUiThread(() -> Toast.makeText(BarcodeScanner.this, "Error validating barcode", Toast.LENGTH_SHORT).show());
                    Log.e("BarcodeScanner", "Validation failed: Response code " + response.code() + " - " + response.message());
                }
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(BarcodeScanner.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
                Log.e("BarcodeScanner", "Exception during barcode validation", e);
            }
        }).start();
    }
}
