package org.telegram.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.widget.EditText;
import java.security.MessageDigest;
import java.util.Arrays;

public class IsaKey {
    private static final String[] KEYS = {
        "fb581c80fa100585bf7455e9b7fd74426beac712a021231e2a23727dd2b5e918",
        "8909ba66ad10f1eed397baf44d459095eb1a927944ced3bbcec5c43b136af73f",
        "64834cfe8fe8ef64fcd4b0498c8f7aef374ddaae961525ef245dfff7b1d7b728",
        "72ead776948df84f29fcbaec1255f0992ad61c8db2e624da6c8bbeb82e633a51",
        "fde0991ebee9a8739f9e48ec49929440abe1a0e02390d31abd2260ab45ec07a0",
        "5cea02c975cb9c26dc936c107b96ff25ab63c7c70dfdaf9b306ae1677dd66154",
        "6d7f92eccfbc107f40d9ae97de19eb73dcf4c28396c3920fd58ed06bcc15d923",
        "4fa97b9be8d1a10d0efb8b5693b0939041d85af8ae9a1eb1d254bf5073e6b878",
        "34ed412ba65636a2a950dea42628b370c565e8204f8cf189ebae69003a966fd2",
        "ffcbd84558dd28e23eb0bbe2c7c4bcade4534b030072c0d2dad3529285d20afc"
    };

    public static void check(Activity a) {
        SharedPreferences p = a.getSharedPreferences("isakey", 0);
        if (p.getBoolean("ok", false)) return;
        EditText input = new EditText(a);
        input.setHint("ISA-XXXX-XXXX-XXXX");
        AlertDialog d = new AlertDialog.Builder(a)
                .setTitle("Ключ IsaGram")
                .setView(input)
                .setCancelable(false)
                .setPositiveButton("Войти", null)
                .show();
        d.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            if (Arrays.asList(KEYS).contains(sha(input.getText().toString().trim().toUpperCase()))) {
                p.edit().putBoolean("ok", true).apply();
                d.dismiss();
            } else {
                input.setError("Неверный ключ");
            }
        });
    }

    private static String sha(String s) {
        try {
            StringBuilder r = new StringBuilder();
            for (byte b : MessageDigest.getInstance("SHA-256").digest(s.getBytes("UTF-8"))) {
                r.append(String.format("%02x", b & 0xff));
            }
            return r.toString();
        } catch (Exception e) {
            return "";
        }
    }
}
