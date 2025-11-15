package com.example.sms4g1.activites;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.sms4g1.MainActivity;
import com.example.sms4g1.R;

public class SendSMSActivity extends AppCompatActivity {
    private static final String TAG = "ESEMES";
    EditText form_phone;
    EditText form_content;
    String phone_number;
    String message_content;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_send_smsactivity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setSupportActionBar(findViewById(R.id.toolbar));
        form_phone =findViewById(R.id.form_phone);
        form_content =  findViewById(R.id.form_content);
        Button formButton = findViewById(R.id.send_sms);
        formButton.setOnClickListener(view -> sendSmsWithIntent());
    }

    private void sendSmsWithIntent(){
        phone_number = form_phone.getText().toString();
        message_content = form_content.getText().toString();
        Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:" + phone_number));
        if (!phone_number.isEmpty() && !message_content.isEmpty()){

            intent.putExtra("sms_body",message_content);

        }else {
            Toast.makeText(getApplicationContext(), "empty phone number", Toast.LENGTH_LONG).show();
        }
        try {
            startActivity(intent);
            Log.i(TAG, "sendSmsWithIntent: finished");
        } catch (android.content.ActivityNotFoundException ex){
            Toast.makeText(SendSMSActivity.this, "sms failed", Toast.LENGTH_LONG).show();

        }
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.my_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.send_sms){
            Intent intent = new Intent(getApplicationContext(), SendSMSActivity.class);
            startActivity(intent);
        }if (item.getItemId() == R.id.send_Email){
            Intent intent = new Intent(getApplicationContext(), SendEmailActivity.class);
            startActivity(intent);
        }if (item.getItemId() == R.id.recive_sms) {
            Intent intent = new Intent(getApplicationContext(), SMSReceiverActivity.class);
            startActivity(intent);
        }if (item.getItemId() == R.id.send_MMS) {
            Intent intent = new Intent(getApplicationContext(), SendMMSActivity.class);
            startActivity(intent);
        }

        return super.onOptionsItemSelected(item);
    }
}