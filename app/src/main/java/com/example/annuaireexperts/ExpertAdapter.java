package com.example.annuaireexperts;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class ExpertAdapter extends ArrayAdapter<Expert> {

    private Context context;
    private ArrayList<Expert> experts;

    // 1. إنشاء المكيّف
    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, 0, experts);
        this.context = context;
        this.experts = experts;
    }

    // 2. عرض كل خبير داخل القائمة
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_expert, parent, false);
        }

        // 3. ربط عناصر الواجهة
        ImageView imgIcone = convertView.findViewById(R.id.imgIcone);
        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvSpecialite = convertView.findViewById(R.id.tvSpecialite);
        TextView tvTarif = convertView.findViewById(R.id.tvTarif);
        TextView tvDisponibilite = convertView.findViewById(R.id.tvDisponibilite);

        // 4. استرجاع بيانات الخبير الحالي
        Expert expert = experts.get(position);

        // 5. عرض معلومات الخبير
        imgIcone.setImageResource(expert.getIconeResId());
        tvNom.setText(expert.getNom());
        tvSpecialite.setText(expert.getSpecialite());
        tvTarif.setText(expert.getTarifHoraire() + " DT/h");

        // 6. تحديد لون حالة التوفر
        if (expert.isEstDisponible()) {
            tvDisponibilite.setTextColor(Color.GREEN);
        } else {
            tvDisponibilite.setTextColor(Color.RED);
        }

        // 7. تمييز الخبراء غير المتوفرين الذين يتجاوز سعرهم 50 ديناراً
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {

            convertView.setBackgroundColor(Color.LTGRAY);
            tvTarif.setTextColor(Color.RED);

            tvTarif.setPaintFlags(
                    tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG
            );

        } else {

            convertView.setBackgroundColor(Color.TRANSPARENT);
            tvTarif.setTextColor(Color.BLACK);

            tvTarif.setPaintFlags(
                    tvTarif.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG)
            );
        }

        return convertView;
    }

    // 8. تحديث قائمة الخبراء بعد تطبيق عامل التصفية
    public void updateExperts(ArrayList<Expert> nouvelleListe) {

        // إنشاء نسخة من القائمة الجديدة
        ArrayList<Expert> copie = new ArrayList<>(nouvelleListe);

        // استبدال محتوى القائمة القديمة
        experts.clear();
        experts.addAll(copie);

        // تحديث العرض
        notifyDataSetChanged();
    }
}
