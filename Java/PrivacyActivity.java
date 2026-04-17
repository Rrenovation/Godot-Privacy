package com.godot.game;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class PrivacyActivity extends Activity implements DialogInterface.OnClickListener {

    private static final String PREFS_NAME = "PlayerPrefs";
    private static final String PRIVACY_ACCEPTED_KEY = "PrivacyAcceptedKey";
    private static final String GODOT_ACTIVITY_CLASS_NAME = "com.godot.game.GodotApp";
    private static final String PRIVACY_POLICY_URL = "https://your-privacy-policy-url";


    final String privacyContext =
            "<html><body style='margin:16px; font-size:14px; line-height:1.5;'>" +
            "欢迎使用本游戏，在使用本游戏前，请您充分阅读并理解 <a href=\"" + PRIVACY_POLICY_URL + "\">《隐私政策》</a>各条;<br><br>" +
            "1.保护用户隐私是本游戏的一项基本政策，本游戏不会泄露您的个人信息；<br><br>" +
            "2.我们会根据您使用的具体功能需要，收集必要的用户信息（如申请设备信息，存储等相关权限）；<br><br>" +
            "3.在您同意App隐私政策后，我们将进行集成SDK的初始化工作，会收集您的android_id、Mac地址、IMEI和应用安装列表，以保障App正常数据统计和安全风控；<br><br>" +
            "4.为了方便您的查阅，您可以通过&ldquo;设置&rdquo;重新查看该协议；<br><br>" +
            "5.您可以阅读完整版的隐私保护政策了解我们申请使用相关权限的情况，以及对您个人隐私的保护措施。" +
            "</body></html>";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // If privacy policy has been accepted, go straight to the Godot Activity
        if (GetPrivacyAccept()){
            EnterGodotActivity();
            return;
        }
        // Show the privacy policy dialog
        ShowPrivacyDialog();
    }

    // Display the privacy policy dialog
    private void ShowPrivacyDialog(){
        WebView webView = new WebView(this);

        // Handle link clicks inside WebView to open in an external browser
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(intent);
                return true;
            }
        });

        webView.loadData(privacyContext, "text/html", "utf-8");
        AlertDialog.Builder privacyDialog = new AlertDialog.Builder(this);
        privacyDialog.setCancelable(false);
        privacyDialog.setView(webView);
        // Recommended: privacyDialog.setTitle(R.string.dialog_title);
        privacyDialog.setTitle("提示");
        // Recommended: privacyDialog.setNegativeButton(R.string.decline, this);
        privacyDialog.setNegativeButton("拒绝",this);
        // Recommended: privacyDialog.setPositiveButton(R.string.agree, this);
        privacyDialog.setPositiveButton("同意",this);
        privacyDialog.create().show();
    }

    @Override
    public void onClick(DialogInterface dialogInterface, int i) {
        switch (i){
            case AlertDialog.BUTTON_POSITIVE:// Agree button clicked
                SetPrivacyAccept(true);
                EnterGodotActivity(); // Start Godot Activity
                break;
            case AlertDialog.BUTTON_NEGATIVE:// Decline button clicked, exit app
                finish();
        }
    }

    // Start the Godot Activity
    private void EnterGodotActivity(){
        Intent GodotAct = new Intent();
        GodotAct.setClassName(this, GODOT_ACTIVITY_CLASS_NAME);
        this.startActivity(GodotAct);
        finish();
    }

    // Save the privacy acceptance status locally
    private void SetPrivacyAccept(boolean accepted){
        SharedPreferences.Editor prefs = this.getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit();
        prefs.putBoolean(PRIVACY_ACCEPTED_KEY, accepted);
        prefs.apply();
    }

    // Check if the policy has been accepted before
    private boolean GetPrivacyAccept(){
        SharedPreferences prefs = this.getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        return prefs.getBoolean(PRIVACY_ACCEPTED_KEY, false);
    }
}