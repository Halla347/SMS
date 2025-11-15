package com.example.sms4g1.Receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.SmsMessage;
import android.util.Log;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

public class SMSReceiver extends BroadcastReceiver {
    public static final String ACTION_SMS_RECEIVED = "android.provider.Telephony.SMS_RECEIVED";
    public static final String ACTION_CUSTOM_SMS = "ACTION_CUSTOM_SMS";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equalsIgnoreCase(ACTION_SMS_RECEIVED)) {
            Bundle bundle = intent.getExtras();
            if (bundle != null) {
                Object[] pdus = (Object[]) bundle.get("pdus");
                String format = bundle.getString("format");

                if (pdus != null) {
                    SmsMessage[] messages = new SmsMessage[pdus.length];
                    for (int i = 0; i < messages.length; i++) {
                        messages[i] = SmsMessage.createFromPdu((byte[]) pdus[i], format);
                        String number = messages[i].getOriginatingAddress();
                        String message = messages[i].getMessageBody();

                        Log.i("SmsReceiver", "From: " + number + ", message: " + message);

                        Intent broadcastIntent = new Intent(ACTION_CUSTOM_SMS);
                        broadcastIntent.putExtra("phoneNumber", number);
                        broadcastIntent.putExtra("sms_data", message);
                        LocalBroadcastManager.getInstance(context).sendBroadcast(broadcastIntent);
                    }
                }
            }
        }
    }
}
