package com.chemicallabpro;
import android.app.Activity;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class TestFormulaCalculator {
 private TestFormulaCalculator(){}
 private static EditText field(Activity a,LinearLayout p,String hint){EditText e=new EditText(a);e.setSingleLine(true);e.setHint(hint);e.setGravity(Gravity.RIGHT);e.setInputType(8194);p.addView(e);return e;}
 private static double n(EditText e){return Double.parseDouble(e.getText().toString().trim());}
 private static TextView label(Activity a,String s,int z,int color){TextView t=new TextView(a);t.setText(s);t.setTextSize(z);t.setTextColor(color);t.setGravity(Gravity.RIGHT);t.setTextDirection(View.TEXT_DIRECTION_RTL);t.setPadding(4,7,4,7);return t;}
 private static String f(double x){return String.format(Locale.US,"%.4f",x);}
 public static void open(Activity a){
  LinearLayout p=new LinearLayout(a);p.setOrientation(1);p.setPadding(16,16,16,22);p.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);p.setBackgroundColor(Color.rgb(244,247,250));
  p.addView(label(a,"حاسبة معادلات الفحوص المخبرية",22,Color.rgb(17,43,68)));
  p.addView(label(a,"تأكد من الوحدات، ومن أن عامل التكافؤ والكتلة المكافئة يطابقان الطريقة المعتمدة للمادة.",13,Color.rgb(157,67,37)));
  LinearLayout c=new LinearLayout(a);c.setOrientation(1);c.setPadding(12,10,12,10);c.setBackgroundColor(Color.WHITE);p.addView(c);
  c.addView(label(a,"1) الحموضة/القلوية بالمعايرة (% كمكافئ)",17,Color.rgb(0,126,132)));
  EditText v=field(a,c,"حجم المعاير mL"),blank=field(a,c,"حجم البلانك mL (0 إذا لا يوجد)"),normal=field(a,c,"العيارية N (eq/L)"),eq=field(a,c,"الوزن المكافئ g/eq"),mass=field(a,c,"كتلة العينة g");
  TextView out=label(a,"النتيجة: —",16,Color.rgb(0,126,132));c.addView(new Button(a){{setText("احسب النسبة المئوية");setOnClickListener(w->{try{double vc=n(v)-n(blank),nn=n(normal),ee=n(eq),m=n(mass);if(vc<0||nn<=0||ee<=0||m<=0)throw new Exception();out.setText("النتيجة = "+f(vc*nn*ee*100/(1000*m))+" % كمكافئ محدد");}catch(Exception ex){out.setText("راجع القيم والوحدات.");}});}});c.addView(out);
  c.addView(label(a,"القانون: % = (Vcorr × N × Eq.wt × 100) ÷ (1000 × m)",12,Color.DKGRAY));
  LinearLayout d=new LinearLayout(a);d.setOrientation(1);d.setPadding(12,10,12,10);d.setBackgroundColor(Color.WHITE);p.addView(d);
  d.addView(label(a,"2) الرطوبة / الفقد بالتجفيف",17,Color.rgb(0,126,132)));
  EditText m0=field(a,d,"كتلة العينة قبل التجفيف g"),m1=field(a,d,"كتلة العينة بعد التجفيف g");TextView o2=label(a,"النتيجة: —",16,Color.rgb(0,126,132));Button b2=new Button(a);b2.setText("احسب الرطوبة");b2.setOnClickListener(w->{try{double x=n(m0),y=n(m1);if(x<=0||y<0||y>x)throw new Exception();o2.setText("الفقد = "+f((x-y)*100/x)+" %");}catch(Exception ex){o2.setText("راجع الكتل؛ بعد التجفيف لا يتجاوز قبل التجفيف.");}});d.addView(b2);d.addView(o2);d.addView(label(a,"القانون: (mقبل − mبعد) ÷ mقبل × 100. صالح فقط إذا كان الفقد يمثل الماء/المتطايرات المستهدفة ولا تتحلل مكونات العينة.",12,Color.DKGRAY));
  LinearLayout e=new LinearLayout(a);e.setOrientation(1);e.setPadding(12,10,12,10);e.setBackgroundColor(Color.WHITE);p.addView(e);
  e.addView(label(a,"3) الكثافة",17,Color.rgb(0,126,132)));EditText dm=field(a,e,"كتلة العينة g"),dv=field(a,e,"حجم العينة mL");TextView od=label(a,"النتيجة: —",16,Color.rgb(0,126,132));Button bd=new Button(a);bd.setText("احسب الكثافة");bd.setOnClickListener(w->{try{double x=n(dm),y=n(dv);if(x<0||y<=0)throw new Exception();od.setText("الكثافة = "+f(x/y)+" g/mL");}catch(Exception ex){od.setText("راجع الكتلة والحجم.");}});e.addView(bd);e.addView(od);e.addView(label(a,"القانون: الكثافة = الكتلة ÷ الحجم. سجل درجة الحرارة وطريقة القياس.",12,Color.DKGRAY));
  Button back=new Button(a);back.setText("العودة");back.setOnClickListener(w->a.recreate());p.addView(back);ScrollView sc=new ScrollView(a);sc.setFillViewport(true);sc.addView(p);a.setContentView(sc);
 }
}