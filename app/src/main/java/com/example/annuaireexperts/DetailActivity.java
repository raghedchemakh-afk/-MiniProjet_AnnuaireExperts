
package com.example.annuaireexperts;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class DetailActivity extends Activity {

    private String nom, specialite, telephone, email;
    private double tarif, latitude, longitude;
    private boolean disponible;
    private int icone, position, total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 1. ربط عناصر الواجهة
        ImageView img = findViewById(R.id.imgDetailIcone);
        TextView txtNom = findViewById(R.id.txtDetailNom);
        TextView txtSpecialite = findViewById(R.id.txtDetailSpecialite);
        TextView txtPosition = findViewById(R.id.txtDetailPosition);
        TextView txtTarif = findViewById(R.id.txtDetailTarif);
        TextView txtTelephone = findViewById(R.id.txtDetailTelephone);
        TextView txtEmail = findViewById(R.id.txtDetailEmail);
        TextView txtDisponibilite = findViewById(R.id.txtDetailDisponibilite);
        TextView txtGPS = findViewById(R.id.txtDetailGPS);

        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        // 2. استرجاع البيانات المرسلة من MainActivity
        Intent intent = getIntent();

        nom = intent.getStringExtra("RC_EXPERT_NOM");
        specialite = intent.getStringExtra("RC_EXPERT_SPECIALITE");
        tarif = intent.getDoubleExtra("RC_EXPERT_TARIF", 0);
        telephone = intent.getStringExtra("RC_EXPERT_TELEPHONE");
        email = intent.getStringExtra("RC_EXPERT_EMAIL");
        latitude = intent.getDoubleExtra("RC_EXPERT_LATITUDE", 0);
        longitude = intent.getDoubleExtra("RC_EXPERT_LONGITUDE", 0);
        disponible = intent.getBooleanExtra("RC_EXPERT_DISPONIBLE", false);
        icone = intent.getIntExtra("RC_EXPERT_ICONE", 0);
        position = intent.getIntExtra("RC_EXPERT_POSITION", 0);
        total = intent.getIntExtra("RC_EXPERT_TOTAL", 0);

        // 3. عرض معلومات الخبير
        txtNom.setText(nom);
        txtSpecialite.setText(specialite);
        txtPosition.setText("Intervenant n°" + position + " sur " + total);
        txtTarif.setText("Tarif horaire : " + tarif + " DT/h");
        txtTelephone.setText("Téléphone : " + telephone);
        txtEmail.setText("Email : " + email);

        if (disponible) {
            txtDisponibilite.setText("Disponible");
            txtDisponibilite.setTextColor(0xFF2E7D32);
        } else {
            txtDisponibilite.setText("Indisponible");
            txtDisponibilite.setTextColor(0xFFD32F2F);
        }

        txtGPS.setText("Latitude : " + latitude +
                "\nLongitude : " + longitude);

        img.setImageResource(icone);

        // 4. زر الاتصال
        btnAppeler.setOnClickListener(v -> {

            Intent appel = new Intent(Intent.ACTION_DIAL);
            appel.setData(Uri.parse("tel:" + telephone));

            if (appel.resolveActivity(getPackageManager()) != null) {
                startActivity(appel);
            } else {
                Toast.makeText(this,
                        "Aucune application téléphonique disponible",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // 5. زر تحديد الموقع
        btnLocaliser.setOnClickListener(v -> {

            Uri location = Uri.parse("geo:" + latitude + "," + longitude
                    + "?q=" + latitude + "," + longitude);

            Intent carte = new Intent(Intent.ACTION_VIEW, location);

            if (carte.resolveActivity(getPackageManager()) != null) {
                startActivity(carte);
            } else {
                Toast.makeText(this,
                        "Aucune application de cartographie disponible",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // 6. زر طلب عرض سعر
        btnDevis.setOnClickListener(v -> {

            String sujet = "Demande de devis - " + specialite;

            String message = "Bonjour " + nom +
                    ",\n\nJe souhaite obtenir un devis pour votre service de "
                    + specialite + ".\n\nMerci de me communiquer vos disponibilités "
                    + "et vos tarifs.\n\nCordialement,\nLadjimi Meriem";

            Uri destinataire = Uri.parse("mailto:" + email
                    + "?subject=" + Uri.encode(sujet)
                    + "&body=" + Uri.encode(message));

            Intent devis = new Intent(Intent.ACTION_SENDTO, destinataire);

            if (devis.resolveActivity(getPackageManager()) != null) {
                startActivity(devis);
            } else {
                Toast.makeText(this,
                        "Aucune application de messagerie disponible",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
