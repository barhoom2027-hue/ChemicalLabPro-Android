package com.chemicallabpro;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import java.util.ArrayDeque;
import android.os.Bundle;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ScaleGestureDetector;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.ArrayDeque;
import java.util.Deque;

public class MainActivity extends Activity {
    private final int navy=Color.rgb(17,43,68), teal=Color.rgb(0,126,132), ink=Color.rgb(35,49,62);
    private final int bg=Color.rgb(244,247,250), muted=Color.rgb(103,119,135);
    private LabDb db;
    private LinearLayout page;
    private String currentPageTitle = "";
    private ScaleGestureDetector fontScaleDetector;
    private float fontScale = 1.0f;
    private final Deque<PageSnapshot> pageHistory = new ArrayDeque<>();
    private boolean restoringPage = false;

    private static final class PageSnapshot {
        final View view; final String title;
        PageSnapshot(View view, String title) { this.view=view; this.title=title; }
    }

    @Override public void setContentView(View view) {
        if (!restoringPage && getWindow()!=null) {
            android.view.ViewGroup decor=(android.view.ViewGroup)getWindow().getDecorView();
            if (decor.getChildCount()>0) {
                View previous=decor.getChildAt(0);
                if (previous!=view) pageHistory.push(new PageSnapshot(previous,currentPageTitle));
            }
        }
        super.setContentView(view);
    }

    private boolean navigateBack() {
        if (!pageHistory.isEmpty()) {
            PageSnapshot previous=pageHistory.pop();
            restoringPage=true;
            try { currentPageTitle=previous.title; super.setContentView(previous.view); }
            finally { restoringPage=false; }
            applyFontScale(getWindow().getDecorView());
            return true;
        }
        return false;
    }
    private final ArrayDeque<View> pageHistory = new ArrayDeque<>();
    private boolean restoringPage = false;

    @Override public boolean dispatchTouchEvent(android.view.MotionEvent event) {
        if (fontScaleDetector != null) fontScaleDetector.onTouchEvent(event);
        return super.dispatchTouchEvent(event);
    }

    private void setupFontZoom() {
        fontScale = getSharedPreferences("lab_ui", MODE_PRIVATE).getFloat("font_scale", 1.0f);
        fontScaleDetector = new ScaleGestureDetector(this, new ScaleGestureDetector.SimpleOnScaleGestureListener() {
            @Override public boolean onScale(ScaleGestureDetector detector) {
                float next = Math.max(0.80f, Math.min(1.80f, fontScale * detector.getScaleFactor()));
                if (Math.abs(next - fontScale) > 0.015f) {
                    fontScale = next;
                    getSharedPreferences("lab_ui", MODE_PRIVATE).edit().putFloat("font_scale", fontScale).apply();
                    applyFontScale(getWindow().getDecorView());
                }
                return true;
            }
        });
    }

    private void applyFontScale(View view) {
        if (view instanceof TextView) {
            TextView t = (TextView)view;
            Object saved = t.getTag();
            if (!(saved instanceof Number)) {
                saved = Float.valueOf(t.getTextSize() / getResources().getDisplayMetrics().scaledDensity);
                t.setTag(saved);
            }
            float base = ((Number)saved).floatValue();
            t.setTextSize(android.util.TypedValue.COMPLEX_UNIT_SP, base * fontScale);
        }
        if (view instanceof android.view.ViewGroup) {
            android.view.ViewGroup group = (android.view.ViewGroup)view;
            for (int i = 0; i < group.getChildCount(); i++) applyFontScale(group.getChildAt(i));
        }
    }

    @Override public void setContentView(View view) {
        if (!restoringPage) {
            View old = findViewById(android.R.id.content).getChildCount() > 0
                    ? ((android.view.ViewGroup)findViewById(android.R.id.content)).getChildAt(0) : null;
            if (old != null && old != view) pageHistory.push(old);
        }
        super.setContentView(view);
    }

    @Override public void onBackPressed() {
        if (navigateBack()) return;
        new AlertDialog.Builder(this)
                .setTitle("Chemical Lab Pro")
                .setMessage("هل تريد بالتأكيد الخروج من التطبيق؟")
                .setNegativeButton("إلغاء", (d,w)->d.dismiss())
                .setPositiveButton("خروج", (d,w)->finish())
                .show();
    }

    @Override protected void onDestroy(){if(db!=null)db.close();super.onDestroy();}

    private class LabDb extends SQLiteOpenHelper {
        LabDb(){super(MainActivity.this,"chemical_lab_pro.db",null,1);}
        public void onCreate(SQLiteDatabase d){d.execSQL("CREATE TABLE records(id INTEGER PRIMARY KEY AUTOINCREMENT, kind TEXT, title TEXT, details TEXT, created TEXT)");}
        public void onUpgrade(SQLiteDatabase d,int oldV,int newV){}
        void add(String kind,String title,String details){ContentValues v=new ContentValues();v.put("kind",kind);v.put("title",title);v.put("details",details);v.put("created",new SimpleDateFormat("yyyy-MM-dd HH:mm",Locale.US).format(new Date()));getWritableDatabase().insert("records",null,v);}
        Cursor all(){return getReadableDatabase().rawQuery("SELECT id,title,details,created FROM records ORDER BY id DESC",null);}
        int count(){Cursor c=getReadableDatabase().rawQuery("SELECT COUNT(*) FROM records",null);int n=0;if(c.moveToFirst())n=c.getInt(0);c.close();return n;}
    }
}