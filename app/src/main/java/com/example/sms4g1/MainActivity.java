package com.example.sms4g1;

import android.Manifest;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.sms4g1.activites.CallActivity;
import com.example.sms4g1.activites.SMSReceiverActivity;
import com.example.sms4g1.activites.SendEmailActivity;
import com.example.sms4g1.activites.SendMMSActivity;
import com.example.sms4g1.activites.SendSMSActivity;
import com.example.sms4g1.adapters.MenuExcracted;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "SMS111";
    private static final int MY_PERMISSIONS_REQUEST_SEND_SMS = 1;

    private static final int MY_PERMISSIONS_REQUEST_RECEIVER_SMS = 2;


    private static final String[] PERMISIONS = {Manifest.permission.SEND_SMS, Manifest.permission.RECEIVE_SMS};

    long messageId = 0;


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
        setSupportActionBar(findViewById(R.id.toolbar));
        findViewById(R.id.receive_sms_button).setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), SMSReceiverActivity.class);
            startActivity(intent);
        });
        findViewById(R.id.send_email_button).setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), SendEmailActivity.class);
            startActivity(intent);
        });
        findViewById(R.id.send_sms_button).setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), SendSMSActivity.class);
            startActivity(intent);
        });
        findViewById(R.id.send_mms_button).setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), SendMMSActivity.class);
            startActivity(intent);
        });
        findViewById(R.id.call_button).setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), CallActivity.class);
            startActivity(intent);
        });
        if (checkSelfPermission(Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(PERMISIONS, MY_PERMISSIONS_REQUEST_SEND_SMS);
        }
        if (checkSelfPermission(Manifest.permission.RECEIVE_SMS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(PERMISIONS, MY_PERMISSIONS_REQUEST_RECEIVER_SMS);
        }
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.my_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (MenuExcracted.handleMenuSelection(this, item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

}
