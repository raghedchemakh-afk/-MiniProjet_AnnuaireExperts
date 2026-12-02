

package com.example.annuaireexperts;

import java.io.Serializable;

public class Expert implements Serializable {

    // 1. تعريف خصائص الخبير
    private String nom;
    private String specialite;
    private double tarifHoraire;
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private boolean estDisponible;
    private int iconeResId;

    // 2. Constructeur لإنشاء خبير جديد
    public Expert(String nom, String specialite, double tarifHoraire,
                  String telephone, String email,
                  double latitude, double longitude,
                  boolean estDisponible, int iconeResId) {

        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // 3. Getter لاسترجاع اسم الخبير
    public String getNom() {
        return nom;
    }

    // 4. Getter لاسترجاع التخصص
    public String getSpecialite() {
        return specialite;
    }

    // 5. Getter لاسترجاع السعر بالساعة
    public double getTarifHoraire() {
        return tarifHoraire;
    }

    // 6. Getter لاسترجاع رقم الهاتف
    public String getTelephone() {
        return telephone;
    }

    // 7. Getter لاسترجاع البريد الإلكتروني
    public String getEmail() {
        return email;
    }

    // 8. Getter لاسترجاع خط العرض
    public double getLatitude() {
        return latitude;
    }

    // 9. Getter لاسترجاع خط الطول
    public double getLongitude() {
        return longitude;
    }

    // 10. Getter للتحقق من توفر الخبير
    public boolean isEstDisponible() {
        return estDisponible;
    }

    // 11. Getter لاسترجاع أيقونة التخصص
    public int getIconeResId() {
        return iconeResId;
    }
}