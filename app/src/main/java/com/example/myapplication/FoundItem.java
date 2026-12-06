package com.example.myapplication;


import android.graphics.Bitmap;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

// מציאה אחת. מחלקה רגילה, כמו ב-C#. בכל שלב של הפרויקט היא תקבל עוד שדות
public class FoundItem {

    private String title;
    private String location;
    private String finderPhone;
    private long createdAt;
    private Bitmap photo;   // שלב 2: תמונה מהמצלמה, או null
    private String imageUrl;  // שלב 3: תמונה מהאינטרנט (לדוגמאות), או null
    private boolean returned; // שלב 3: הוחזר לבעלים?

    public FoundItem(String title, String location, String finderPhone) {
        this.title = title;
        this.location = location;
        this.finderPhone = finderPhone;
        this.createdAt = System.currentTimeMillis();
    }

    public String getTitle() {
        return title;
    }

    public String getLocation() {
        return location;
    }

    public String getFinderPhone() {
        return finderPhone;
    }

    // שלב 3: מציאה לדוגמה עם תמונה מהאינטרנט
    public FoundItem(String title, String location, String finderPhone, String imageUrl) {
        this(title, location, finderPhone);
        this.imageUrl = imageUrl;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    public Bitmap getPhoto() {
        return photo;
    }

    public void setPhoto(Bitmap photo) {
        this.photo = photo;
    }

    public boolean hasPhone() {
        return finderPhone != null && !finderPhone.isEmpty();
    }

    // שלב 4, TODO 1: "לפני X דקות". מחושב מחדש בכל קריאה, ולכן משתנה עם הזמן
    public String getAgeText() {
        // כמה דקות עברו מאז createdAt (הזמן עכשיו פחות createdAt, חלקי 60000).
        // פחות מדקה: "עכשיו". פחות משעה: "לפני X דק'". פחות מיום: שעות. יום אחד: "אתמול". אחרת: ימים
        long minutes = (System.currentTimeMillis() - createdAt) / 60000;
        long hours = minutes / 60;
        long days = hours / 24;

        if (minutes < 1){
            return "עכשיו";
        } else if (minutes < 60) {
            return "לפני " + minutes + " דקות";
        } else if (hours < 24) {
            return "לפני " + hours + " שעות";
        } else if (days == 1) {
            return "אתמול";
        } else {
            return "לפני " + days + " ימים";
        }

    }

    // שלב 4: למציאות לדוגמה, כדי לראות זמנים שונים ברשימה
    public void setMinutesAgo(int minutes) {
        this.createdAt = System.currentTimeMillis() - minutes * 60000L;
    }

    public String getTimeText() {
        return new SimpleDateFormat("dd/MM HH:mm", Locale.getDefault()).format(new Date(createdAt));
    }

    // הטקסט שנשלח בשיתוף (Intent מרומז ACTION_SEND)
    public String toShareText() {
        String text = "נמצא: " + title + "\nאיפה: " + location + "\nמתי: " + getTimeText();
        if (hasPhone()) {
            text += "\nטלפון של המוצא: " + finderPhone;
        }
        return text;
    }
}
