package com.example.sms4g1.activites;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.sms4g1.R;

public class SendMMSActivity extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;

    private EditText form_phone;
    private EditText form_content;
    private ImageView image_preview;
    private Uri imageUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_send_mmsactivity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setSupportActionBar(findViewById(R.id.toolbar));

        form_phone = findViewById(R.id.form_phone);
        form_content = findViewById(R.id.form_content);
        Button send_mms_button = findViewById(R.id.send_mms);
        Button attach_image_button = findViewById(R.id.attach_image);
        image_preview = findViewById(R.id.image_preview);

        send_mms_button.setOnClickListener(v -> sendMmsWithIntent());
        attach_image_button.setOnClickListener(v -> openGallery());


    }

    private void openGallery() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            imageUri = data.getData();
            image_preview.setImageURI(imageUri);
            image_preview.setVisibility(View.VISIBLE);
        }
    }

    private void sendMmsWithIntent() {
        String phone_number = form_phone.getText().toString();
        String message_content = form_content.getText().toString();

        if (phone_number.isEmpty()) {
            Toast.makeText(this, "Please enter a phone number", Toast.LENGTH_SHORT).show();
            return;
        }

        if (imageUri == null) {
            Toast.makeText(this, "Please attach an image", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.putExtra("address", phone_number);
        intent.putExtra("sms_body", message_content);
        intent.putExtra(Intent.EXTRA_TEXT, message_content);
        intent.putExtra(Intent.EXTRA_STREAM, imageUri);
        intent.setType("image/*");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

        try {
            startActivity(Intent.createChooser(intent, "Send MMS"));
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(this, "MMS failed", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.my_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.send_sms) {
            startActivity(new Intent(this, SendSMSActivity.class));
            return true;
        } else if (itemId == R.id.send_Email) {
            startActivity(new Intent(this, SendEmailActivity.class));
            return true;
        } else if (itemId == R.id.recive_sms) {
            startActivity(new Intent(this, SMSReceiverActivity.class));
            return true;
        } else if (itemId == R.id.send_MMS) {
            startActivity(new Intent(this, SendMMSActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
