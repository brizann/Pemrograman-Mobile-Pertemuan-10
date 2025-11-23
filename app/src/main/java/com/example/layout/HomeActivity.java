package com.example.layout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

public class HomeActivity extends AppCompatActivity {

    TextView txtWelcome;
    ImageButton btnBack;
    LinearLayout layoutArticles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        txtWelcome = findViewById(R.id.txtWelcome);
        btnBack = findViewById(R.id.btnBack);
        layoutArticles = findViewById(R.id.layoutArticles);

        // Ambil nama dari Intent
        String nama = getIntent().getStringExtra("nama");
        txtWelcome.setText("Selamat Datang, " + nama + "!");

        // Tombol back ke MainActivity
        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, MainActivity.class);
            startActivity(intent);
            overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
            finish();
        });

        // Daftar artikel
        String[][] articles = {
                {"Tips Produktif di Pagi Hari", "Mulailah hari dengan sarapan sehat dan olahraga ringan. Hal ini akan meningkatkan energi dan fokus sepanjang hari."},
                {"Manajemen Waktu Efektif", "Gunakan teknik Pomodoro atau buat to-do list harian untuk meningkatkan produktivitas dan mengurangi stres."},
                {"Pentingnya Tidur Cukup", "Tidur cukup membantu tubuh dan otak pulih, meningkatkan daya ingat, serta menjaga mood tetap stabil."},
                {"Olahraga Ringan di Rumah", "Beberapa latihan ringan di rumah seperti push-up, sit-up, dan stretching bisa menjaga kebugaran tanpa harus ke gym."},
                {"Pentingnya Minum Air Putih", "Tubuh memerlukan cukup air untuk menjaga keseimbangan cairan, metabolisme, dan kesehatan kulit."},
                {"Tips Fokus Saat Bekerja", "Matikan notifikasi yang tidak perlu, buat jadwal kerja, dan gunakan teknik blok waktu untuk fokus maksimal."},
                {"Membaca Buku Setiap Hari", "Membaca buku 20-30 menit sehari bisa menambah wawasan, meningkatkan fokus, dan mengurangi stres."},
                {"Meditasi Untuk Kesehatan Mental", "Meditasi 10 menit setiap hari dapat menenangkan pikiran, mengurangi stres, dan meningkatkan fokus."},
                {"Diet Seimbang", "Konsumsi makanan bergizi seimbang seperti sayur, buah, protein, dan karbohidrat kompleks untuk tubuh sehat."},
                {"Berjalan Kaki Setiap Hari", "Berjalan kaki 30 menit sehari bisa menjaga kebugaran, meningkatkan sirkulasi darah, dan kesehatan jantung."}
        };

        // Tambahkan CardView artikel secara dinamis
        for (String[] article : articles) {
            CardView card = new CardView(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0,0,0,16);
            card.setLayoutParams(params);
            card.setRadius(16f);
            card.setCardElevation(6f);
            card.setClickable(true);
            card.setFocusable(true);

            LinearLayout cardContent = new LinearLayout(this);
            cardContent.setOrientation(LinearLayout.VERTICAL);
            cardContent.setPadding(20,20,20,20);

            TextView txtTitle = new TextView(this);
            txtTitle.setText(article[0]);
            txtTitle.setTextSize(18);
            txtTitle.setTextColor(getResources().getColor(R.color.purple_700,null));
            txtTitle.setTypeface(null, android.graphics.Typeface.BOLD);

            TextView txtSnippet = new TextView(this);
            txtSnippet.setText(article[1]);
            txtSnippet.setTextSize(14);
            txtSnippet.setTextColor(getResources().getColor(R.color.black,null));
            txtSnippet.setPadding(0,8,0,0);

            cardContent.addView(txtTitle);
            cardContent.addView(txtSnippet);
            card.addView(cardContent);

            // Klik CardView buka detail artikel
            card.setOnClickListener(v -> {
                Intent intent = new Intent(HomeActivity.this, ArtikelActivity.class);
                intent.putExtra(ArtikelActivity.EXTRA_TITLE, article[0]);
                intent.putExtra(ArtikelActivity.EXTRA_CONTENT, article[1]);
                startActivity(intent);
            });

            layoutArticles.addView(card);
        }
    }
}
