package com.example.sms4g1.activites;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sms4g1.Message;
import com.example.sms4g1.R;
import com.example.sms4g1.adapters.MessageAdapter;

import java.util.ArrayList;
import java.util.List;

public class SMSReceiverActivity extends AppCompatActivity {
    public static final String ACTION_CUSTOM_SMS = "ACTION_CUSTOM_SMS";

    private RecyclerView recyclerView;
    private MessageAdapter adapter;
    private List<Message> messageList = new ArrayList<>();

    private BroadcastReceiver smsReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            if (intent != null && ACTION_CUSTOM_SMS.equals(intent.getAction())) {
                String phoneNumber = intent.getStringExtra("phoneNumber");
                String messageBody = intent.getStringExtra("sms_data");
                Message newMessage = new Message(phoneNumber, messageBody);
                messageList.add(newMessage);
                adapter.notifyItemInserted(messageList.size() - 1);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sms_receiver);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setSupportActionBar(findViewById(R.id.toolbar));
        recyclerView = findViewById(R.id.sms_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MessageAdapter(messageList);
        recyclerView.setAdapter(adapter);



        LocalBroadcastManager.getInstance(this).registerReceiver(smsReceiver, new IntentFilter(ACTION_CUSTOM_SMS));
    }

    @Override
    protected void onDestroy() {
        LocalBroadcastManager.getInstance(this).unregisterReceiver(smsReceiver);
        super.onDestroy();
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
