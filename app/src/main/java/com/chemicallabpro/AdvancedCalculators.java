package com.chemicallabpro;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.util.Locale;

/** Offline calculation tools. Results are theoretical and require laboratory verification. */
public final class AdvancedCalculators {
    private AdvancedCalculators() {}
    private static final int NAVY=Color.rgb(17,43,68), TEAL=Color.rgb(0,126,132), BG=Color.rgb(244,247,250);
    private static LinearLayout root(Activity a) {
        LinearLayout l=new LinearLayout(a); l.setOrientation(LinearLayout.VERTICAL); l.setPadding(16,16,16,20);
        l.setLayoutDirection(View.LAYOUT_DIRECTION_RTL); l.setBackgroundColor(BG); return l;
    }
    private static TextView text(Activity a,String s,int size,int color,boolean bold) {
        TextView t=new TextView(a);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setGravity(Gravity.RIGHT);
        t.setTextDirection(View.TEXT_DIRECTION_RTL);t.setPadding(4,7,4,7);if(bold)t.setTypeface(null,Typeface.BOLD);return t;
    }
    private static EditText input(Activity a,String hint) {
        EditText e=new EditText(a);e.setSingleLine(true);e.setTextSize(14);e.setHint(hint);e.setGravity(Gravity.RIGHT);
        e.setInputType(InputType.TYPE_CLASS_NUMBER|InputType.TYPE_NUMBER_FLAG_DECIMAL|InputType.TYPE_NUMBER_FLAG_SIGNED);
        GradientDrawable d=new GradientDrawable();d.setColor(Color.WHITE);d.setCornerRadius(14);d.setStroke(1,Color.rgb(205,216,226));e.setBackground(d);return e;
    }
    private static double value(EditText e){return Double.parseDouble(e.getText().toString().trim());}
    private static String f(double x){return String.format(Locale.US,"%.5f",x);}
    private static void section(Activity a,LinearLayout p,String title,String formula,String[] hints,String button,String resultHint,Calc calc) {
        LinearLayout box=new LinearLayout(a);box.setOrientation(LinearLayout.VERTICAL);box.setPadding(13,12,13,12);
        GradientDrawable d=new GradientDrawable();d.setColor(Color.WHITE);d.setCornerRadius(18);d.setStroke(1,Color.rgb(225,232,238));box.setBackground(d);
        box.addView(text(a,title,17,NAVY,true));box.addView(text(a,formula,12,Color.DKGRAY,false));
        EditText[] fields=new EditText[hints.length];for(int i=0;i<hints.length;i++){fields[i]=input(a,hints[i]);box.addView(fields[i]);}
        TextView result=text(a,resultHint,14,TEAL,true);Button b=new Button(a);b.setText(button);b.setAllCaps(false);
        b.setOnClickListener(v->{try{String s=calc.run(fields);result.setText(s);}catch(Exception ex){result.setText("راجع المدخلات والوحدات؛ يجب إدخال أرقام صحيحة ضمن مجال منطقي.");}});
        box.addView(b);box.addView(result);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=12;p.addView(box,lp);
    }
    private interface Calc { String run(EditText[] e) throws Exception; }
    public static void open(Activity a) {
        LinearLayout p=root(a);p.addView(text(a,"الحاسبات المخبرية المتقدمة",23,NAVY,true));
        p.addView(text(a,"تعمل دون إنترنت. أدخل الوحدات المحددة كما هي. النتائج حسابية أولية وليست بديلاً عن المعايرة والتحقق التجريبي.",13,Color.DKGRAY,false));
        section(a,p,"1) تحضير محلول من مادة صلبة","الكتلة (g) = المولارية (mol/L) × الكتلة المولية (g/mol) × الحجم (L)",
            new String[]{"المولارية المطلوبة (mol/L)","الكتلة المولية (g/mol)","الحجم النهائي (L)","نقاوة المادة (%)"},"احسب كتلة المادة","الكتلة المطلوبة = —",
            e->{double m=value(e[0]),mw=value(e[1]),v=value(e[2]),pur=value(e[3]);if(m<=0||mw<=0||v<=0||pur<=0||pur>100)throw new Exception();return "زن "+f(m*mw*v/(pur/100))+" g من المادة الخام، ثم أكمل للحجم النهائي." ;});
        section(a,p,"2) حساب المولارية من كتلة مذابة","M = (الكتلة / الكتلة المولية) ÷ الحجم باللتر",
            new String[]{"كتلة المذاب (g)","الكتلة المولية (g/mol)","حجم المحلول (L)"},"احسب المولارية","M = —",
            e->{double mass=value(e[0]),mw=value(e[1]),vol=value(e[2]);if(mass<0||mw<=0||vol<=0)throw new Exception();return "التركيز المولاري = "+f(mass/mw/vol)+" mol/L";});
        section(a,p,"3) تركيز المعايرة","للتفاعل بنسبة مولية 1:1 فقط: C₁V₁ = C₂V₂",
            new String[]{"تركيز المحلول القياسي C1 (mol/L)","حجم المستهلك V1 (mL)","حجم العينة V2 (mL)"},"احسب تركيز العينة","C2 = —",
            e->{double c=value(e[0]),v1=value(e[1]),v2=value(e[2]);if(c<=0||v1<0||v2<=0)throw new Exception();return "تركيز العينة = "+f(c*v1/v2)+" mol/L. إذا لم تكن النسبة 1:1، أدخل عامل التكافؤ في الحساب خارج هذه الصيغة.";});
        section(a,p,"4) الكثافة","الكثافة = الكتلة ÷ الحجم",
            new String[]{"كتلة العينة (g)","حجم العينة (mL)"},"احسب الكثافة","الكثافة = —",
            e->{double m=value(e[0]),v=value(e[1]);if(m<0||v<=0)throw new Exception();return "الكثافة = "+f(m/v)+" g/mL";});
        section(a,p,"5) تكبير دفعة تركيبة","وزن المكوّن الجديد = وزن المكوّن الأصلي × حجم الدفعة الجديدة ÷ حجم الدفعة الأصلية",
            new String[]{"وزن المكوّن في الوصفة الأصلية (g)","حجم/وزن الدفعة الأصلية","حجم/وزن الدفعة الجديدة"},"احسب وزن المكوّن","الوزن الجديد = —",
            e->{double m=value(e[0]),old=value(e[1]),ne=value(e[2]);if(m<0||old<=0||ne<=0)throw new Exception();return "وزن المكوّن للدفعة الجديدة = "+f(m*ne/old)+" g";});
        p.addView(text(a,"تنبيه: لا تستخدم ناتج الحاسبة وحده لتحديد جرعة التعادل أو حدود قبول المنتج. راجع التكافؤ الكيميائي، النقاوة الفعلية، الحرارة، SDS وطريقة الاختبار المعتمدة.",12,Color.rgb(160,65,35),true));
        Button back=new Button(a);back.setText("العودة إلى التطبيق");back.setAllCaps(false);back.setOnClickListener(v->a.recreate());p.addView(back);
        ScrollView s=new ScrollView(a);s.setFillViewport(true);s.addView(p);a.setContentView(s);
    }
}
