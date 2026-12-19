package ssd4.com;

import android.app.Activity;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.provider.Settings;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        final SharedPreferences prefs = getSharedPreferences("settings", Context.MODE_PRIVATE);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = (int) (20 * getResources().getDisplayMetrics().density);
        root.setPadding(pad, pad, pad, pad);

        TextView title = new TextView(this);
        title.setText("تحويل الإشعارات إلى تيليجرام");
        title.setTextSize(20);
        root.addView(title);

        final EditText tokenInput = new EditText(this);
        tokenInput.setHint("Bot Token");
        tokenInput.setSingleLine(true);
        tokenInput.setText(prefs.getString("token", ""));
        root.addView(tokenInput);

        final EditText chatInput = new EditText(this);
        chatInput.setHint("Chat ID");
        chatInput.setSingleLine(true);
        chatInput.setText(prefs.getString("chat_id", ""));
        root.addView(chatInput);

        Button save = new Button(this);
        save.setText("حفظ");
        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefs.edit()
                        .putString("token", tokenInput.getText().toString().trim())
                        .putString("chat_id", chatInput.getText().toString().trim())
                        .apply();
                Toast.makeText(MainActivity.this, "تم الحفظ", Toast.LENGTH_SHORT).show();
            }
        });
        root.addView(save);

        Button enable = new Button(this);
        enable.setText("تفعيل إذن قراءة الإشعارات");
        enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS));
            }
        });
        