package com.chemicallabpro;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private final int navy = Color.rgb(18, 43, 68);
    private final int teal = Color.rgb(0, 126, 132);
    @Override public void onCreate(Bundle state) {
        super.onCreate(state); getWindow().setStatusBarColor(navy); showHome();
    }
    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(null, Typeface.BOLD); t.setGravity(Gravity.RIGHT); t.setPadding(8,8,8,8); return t;
    }
    private LinearLayout base(String title) {
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL); root.setPadding(18,18,18,18); root.setBackgroundColor(Color.rgb(246,248,250));
        root.addView(text(title,23,navy,true)); return root;
    }
    private void showHome() {
        LinearLayout root = base("Chemical Lab Pro");
        root.addView(text("نظام المختبر الكيميائي لمصانع المنظفات",15,Color.DKGRAY,false));
        root.addView(text("الإصدار 0.1.0 • تخزين محلي",12,teal,true));
        ScrollView scroll = new ScrollView(this); LinearLayout list = new LinearLayout(this); list.setOrientation(LinearLayout.VERTICAL); scroll.addView(list);
        String[][] modules = {{"المواد الكيميائية","دليل المواد الخام وخصائصها واستخداماتها"},{"الفحوصات المخبرية","pH والكثافة واللزوجة والمادة الفعالة"},{"الحاسبات الكيميائية","التخفيف والتركيز والنقاوة والمعايرة"},{"التجارب والتركيبات","تسجيل التجارب والأوزان والنتائج"},{"السلامة الكيميائية","معدات الوقاية والتخزين والاستجابة للانسكاب"},{"ضبط الجودة","فحص الدفعات والقبول والرفض والتقارير"}};
        for (String[] m : modules) { Button b = new Button(this); b.setText(m[0]+"\n"+m[1]); b.setAllCaps(false); b.setTextColor(navy); b.setOnClickListener(v -> showModule(m[0],m[1])); list.addView(b); }
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1)); setContentView(root);
    }
    private void showModule(String title,String description) {
        LinearLayout root=base(title); root.addView(text(description,16,Color.DKGRAY,false));
        if (title.contains("الحاسبات")) {
            EditText c1=field("التركيز الأصلي C1"), v2=field("الحجم النهائي V2 (mL)"), c2=field("التركيز المطلوب C2");
            root.addView(c1); root.addView(v2); root.addView(c2); Button calc=new Button(this); calc.setText("احسب حجم المحلول الأصلي"); TextView result=text("",16,teal,true);
            calc.setOnClickListener(v->{try { double a=Double.parseDouble(c1.getText().toString()), b=Double.parseDouble(v2.getText().toString()), c=Double.parseDouble(c2.getText().toString()); if(a<=0||b<=0||c<0||c>a) throw new IllegalArgumentException(); result.setText("V1 = "+(c*b/a)+" mL"); } catch(Exception e){result.setText("أدخل قيماً صحيحة، مع C1 أكبر من أو تساوي C2.");}});
            root.addView(calc); root.addView(result); root.addView(text("القانون: C1 × V1 = C2 × V2",14,navy,true));
        } else root.addView(text("سيتم استكمال قاعدة البيانات والنماذج التفصيلية لهذا القسم في الإصدارات التالية.",15,Color.DKGRAY,false));
        Button back=new Button(this); back.setText("العودة إلى الرئيسية"); back.setOnClickListener(v->showHome()); root.addView(back); setContentView(root);
    }
    private EditText field(String hint) { EditText e=new EditText(this); e.setSingleLine(true); e.setHint(hint); e.setInputType(android.text.InputType.TYPE_CLASS_NUMBER|android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL); return e; }
}
