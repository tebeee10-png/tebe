
package com.tebe.videobusinessai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout layout;
    EditText business, product;
    TextView output;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(28, 35, 28, 35);
        layout.setBackgroundColor(Color.rgb(15, 23, 42));
        scroll.addView(layout);

        title("VIDEO BUSINESS AI");
        text("Asisten Video Marketing Bisnis Anda");

        business = new EditText(this);
        business.setHint("Jenis bisnis kamu");
        layout.addView(business);

        product = new EditText(this);
        product.setHint("Nama produk atau jasa");
        layout.addView(product);

        addButton("BUAT IDE VIDEO", 1);
        addButton("BUAT SKRIP VIDEO", 2);
        addButton("STRATEGI KONTEN", 3);

        output = new TextView(this);
        output.setTextColor(Color.WHITE);
        output.setTextSize(16);
        output.setPadding(12, 30, 12, 30);
        layout.addView(output);

        setContentView(scroll);
    }

    void title(String s) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(26);
        t.setTextColor(Color.WHITE);
        t.setGravity(Gravity.CENTER);
        t.setPadding(0, 20, 0, 20);
        layout.addView(t);
    }

    void text(String s) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextColor(Color.LTGRAY);
        t.setTextSize(15);
        t.setGravity(Gravity.CENTER);
        layout.addView(t);
    }

    void addButton(String name, int type) {
        Button b = new Button(this);
        b.setText(name);
        layout.addView(b);
        b.setOnClickListener(v -> generate(type));
    }

    void generate(int type) {
        String usaha = business.getText().toString();
        String produk = product.getText().toString();

        if (usaha.isEmpty() || produk.isEmpty()) {
            output.setText("Isi jenis bisnis dan produk dahulu.");
            return;
        }

        String result;

        if (type == 1) {
            result = "IDE VIDEO:\n"
                + "1. Kenalkan " + produk + ".\n"
                + "2. Tampilkan manfaat produk.\n"
                + "3. Buat video demonstrasi.\n"
                + "4. Tampilkan testimoni pelanggan.";
        } else if (type == 2) {
            result = "SKRIP VIDEO:\n\n"
                + "HOOK: Sedang mencari solusi terbaik?\n\n"
                + "ISI: Kenalkan " + produk
                + " dari bisnis " + usaha
                + ". Tunjukkan manfaatnya.\n\n"
                + "CTA: Hubungi kami sekarang!";
        } else {
            result = "STRATEGI KONTEN:\n"
                + "1. Posting secara konsisten.\n"
                + "2. Gunakan TikTok dan Instagram.\n"
                + "3. Tampilkan keunggulan produk.\n"
                + "4. Ajak penonton membeli.\n"
                + "5. Evaluasi hasil setiap minggu.";
        }

        output.setText(result);
    }
}
