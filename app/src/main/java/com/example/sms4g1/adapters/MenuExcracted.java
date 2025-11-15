package com.example.sms4g1.adapters;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;

import com.example.sms4g1.R;
import com.example.sms4g1.activites.CallActivity;
import com.example.sms4g1.activites.SMSReceiverActivity;
import com.example.sms4g1.activites.SendEmailActivity;
import com.example.sms4g1.activites.SendMMSActivity;
import com.example.sms4g1.activites.SendSMSActivity;

public class MenuExcracted {
    public static boolean handleMenuSelection(Activity activity, MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.send_sms) {
            activity.startActivity(new Intent(activity, SendSMSActivity.class));
            return true;
        } else if (id == R.id.send_Email) {
            activity.startActivity(new Intent(activity, SendEmailActivity.class));
            return true;
        } else if (id == R.id.recive_sms) {
            activity.startActivity(new Intent(activity, SMSReceiverActivity.class));
            return true;
        } else if (id == R.id.send_MMS) {
            activity.startActivity(new Intent(activity, SendMMSActivity.class));
            return true;
        } else if (id == R.id.call) {
            activity.startActivity(new Intent(activity, CallActivity.class));
            return true;
        }

        return false;
    }
}
