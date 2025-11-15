package com.example.sms4g1.activites;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.sms4g1.R;

public class SendEmailActivity extends AppCompatActivity {
    private static final String TAG = "ESEMES";
    EditText form_email;
    EditText form_title;
    EditText form_content;

    String email;
    String email_title;
    String email_content;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_send_email);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setSupportActionBar(findViewById(R.id.toolbar));
        form_email =findViewById(R.id.form_email);
        form_title = findViewById(R.id.form_title);
        form_content =  findViewById(R.id.form_content);

        Button formButton = findViewById(R.id.send_email);
        formButton.setOnClickListener(view -> sendEmail());
    }

    private void sendEmail() {
        email = form_email.getText().toString();
        Log.i("pomidor", "sendEmail: " + email);
        email_title = form_title.getText().toString();
        email_content = form_content.getText().toString();
        Intent mailIntent = new Intent(Intent.ACTION_SENDTO);
        mailIntent.setData(Uri.parse("mailto:"));
        mailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
        mailIntent.putExtra(Intent.EXTRA_SUBJECT, email_title);
        mailIntent.putExtra(Intent.EXTRA_TEXT, email_content);
        startActivity(mailIntent);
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
