package com.example.annuaireexperts;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends Activity {

    private ArrayList<Expert> tousLesExperts;
    private ArrayList<Expert> expertsAffiches;
    private ExpertAdapter adapter;

    private CheckBox cbDisponibles;
    private ListView listViewExperts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. ربط عناصر الواجهة
        cbDisponibles = findViewById(R.id.cbDisponibles);
        listViewExperts = findViewById(R.id.listViewExperts);

        // 2. إنشاء قائمة الخبراء
        tousLesExperts = new ArrayList<>();
        ajouterExperts();

        // 3. إنشاء القائمة المعروضة
        expertsAffiches = new ArrayList<>(tousLesExperts);

        // 4. إنشاء وربط المكيّف بالقائمة
        adapter = new ExpertAdapter(this, expertsAffiches);
        listViewExperts.setAdapter(adapter);

        // 5. تفعيل فلتر الخبراء المتوفرين
        cbDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> {

            ArrayList<Expert> resultat = new ArrayList<>();

            for (Expert expert : tousLesExperts) {
                if (!isChecked || expert.isEstDisponible()) {
                    resultat.add(expert);
                }
            }

            // تحديث القائمة المعروضة
            expertsAffiches.clear();
            expertsAffiches.addAll(resultat);

            // تحديث العرض
            adapter.notifyDataSetChanged();
        });

        // 6. فتح صفحة التفاصيل عند الضغط على خبير
        listViewExperts.setOnItemClickListener((parent, view, position, id) -> {

            Expert expert = expertsAffiches.get(position);

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);

            // إرسال معلومات الخبير إلى صفحة التفاصيل
            intent.putExtra("RC_EXPERT_NOM", expert.getNom());
            intent.putExtra("RC_EXPERT_SPECIALITE", expert.getSpecialite());
            intent.putExtra("RC_EXPERT_TARIF", expert.getTarifHoraire());
            intent.putExtra("RC_EXPERT_TELEPHONE", expert.getTelephone());
            intent.putExtra("RC_EXPERT_EMAIL", expert.getEmail());
            intent.putExtra("RC_EXPERT_LATITUDE", expert.getLatitude());
            intent.putExtra("RC_EXPERT_LONGITUDE", expert.getLongitude());
            intent.putExtra("RC_EXPERT_DISPONIBLE", expert.isEstDisponible());
            intent.putExtra("RC_EXPERT_ICONE", expert.getIconeResId());

            // إرسال ترتيب الخبير وعدد الخبراء المعروضين
            intent.putExtra("RC_EXPERT_POSITION", position + 1);
            intent.putExtra("RC_EXPERT_TOTAL", expertsAffiches.size());

            // فتح صفحة التفاصيل
            startActivity(intent);
        });
    }

    // 7. إضافة 12 خبيراً إلى القائمة
    private void ajouterExperts() {

        tousLesExperts.add(new Expert(
                "Ahmed Ben Ali", "Plombier", 45,
                "22111222", "ahmed@gmail.com",
                36.8065, 10.1815, true,
                android.R.drawable.ic_menu_manage));

        tousLesExperts.add(new Expert(
                "Sami Trabelsi", "Électricien", 60,
                "22111333", "sami@gmail.com",
                36.8000, 10.1700, false,
                android.R.drawable.ic_menu_manage));

        tousLesExperts.add(new Expert(
                "Mohamed Gharbi", "Climatisation", 55,
                "22111444", "mohamed@gmail.com",
                36.8200, 10.1900, true,
                android.R.drawable.ic_menu_manage));

        tousLesExperts.add(new Expert(
                "Youssef Mansour", "Peintre", 40,
                "22111555", "youssef@gmail.com",
                36.8300, 10.2000, true,
                android.R.drawable.ic_menu_manage));

        tousLesExperts.add(new Expert(
                "Karim Ben Salem", "Menuisier", 70,
                "22111666", "karim@gmail.com",
                36.8100, 10.1600, false,
                android.R.drawable.ic_menu_manage));

        tousLesExperts.add(new Expert(
                "Nizar Haddad", "Serrurier", 50,
                "22111777", "nizar@gmail.com",
                36.7900, 10.1800, true,
                android.R.drawable.ic_menu_manage));

        tousLesExperts.add(new Expert(
                "Walid Saidi", "Technicien informatique", 65,
                "22111888", "walid@gmail.com",
                36.8400, 10.2100, false,
                android.R.drawable.ic_menu_manage));

        tousLesExperts.add(new Expert(
                "Fares Jaziri", "Jardinier", 35,
                "22111999", "fares@gmail.com",
                36.7800, 10.1500, true,
                android.R.drawable.ic_menu_manage));

        tousLesExperts.add(new Expert(
                "Amine Khelifi", "Carreleur", 55,
                "22111000", "amine@gmail.com",
                36.8150, 10.1750, false,
                android.R.drawable.ic_menu_manage));

        tousLesExperts.add(new Expert(
                "Hatem Ayari", "Chauffagiste", 48,
                "22112233", "hatem@gmail.com",
                36.8250, 10.1850, true,
                android.R.drawable.ic_menu_manage));

        tousLesExperts.add(new Expert(
                "Bilel Nasri", "Réparateur électroménager", 75,
                "22113344", "bilel@gmail.com",
                36.7950, 10.1950, false,
                android.R.drawable.ic_menu_manage));

        tousLesExperts.add(new Expert(
                "Omar Ben Amor", "Vitrier", 42,
                "22114455", "omar@gmail.com",
                36.8050, 10.2050, true,
                android.R.drawable.ic_menu_manage));
    }
}