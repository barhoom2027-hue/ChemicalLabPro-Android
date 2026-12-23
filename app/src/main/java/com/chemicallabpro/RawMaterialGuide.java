package com.chemicallabpro;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.graphics.drawable.GradientDrawable;

public final class RawMaterialGuide {
    private RawMaterialGuide() {}
    private static final int NAVY=Color.rgb(17,43,68),TEAL=Color.rgb(0,126,132);
    private static TextView t(Activity a,String s,int z,int c,boolean b){
        TextView v=new TextView(a);v.setText(s);v.setTextSize(z);v.setTextColor(c);v.setGravity(Gravity.RIGHT);
        v.setTextDirection(View.TEXT_DIRECTION_RTL);v.setPadding(5,6,5,6);if(b)v.setTypeface(null,Typeface.BOLD);return v;
    }
    public static void open(Activity a){
        LinearLayout p=new LinearLayout(a);p.setOrientation(LinearLayout.VERTICAL);p.setPadding(16,16,16,20);p.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);p.setBackgroundColor(Color.rgb(244,247,250));
        p.addView(t(a,"دليل فحص المواد الخام",23,NAVY,true));
        p.addView(t(a,"خطوات فحص أولية لتوحيد الاستلام. لا تضع حدود قبول رقمية إلا من مواصفة المورد أو مواصفة المصنع المعتمدة.",13,Color.DKGRAY,false));
        String[][] items={
          {"SLES N70 / تكسابون","المظهر واللون والرائحة؛ قياس pH لمحلول بتركيز محدد وثابت؛ المادة الفعالة بطريقة تحليل معتمدة؛ المادة غير العضوية/كلوريد الصوديوم عند الحاجة؛ اللزوجة مع توثيق الحرارة وطريقة القياس.","وثّق تركيز المحلول ودرجة الحرارة وطريقة التحليل. لا تقارن نتائج pH أو اللزوجة إذا اختلفت ظروف التحضير."},
          {"LAS / حمض السلفونيك","المظهر واللون؛ المادة الفعالة بالمعايرة ثنائية الطور أو طريقة معيارية مناسبة؛ الزيت الحر/المادة غير المتفاعلة عند توفر الطريقة؛ الكثافة؛ اللون.","مادة أكّالة قبل التعادل. نفّذ أخذ العينة والتحليل بوقاية مناسبة وتهوية، ولا تجرِ التعادل على نطاق غير مجهز."},
          {"NaOH / KOH","المظهر؛ تقدير القلوية الكلية بالمعايرة الحمضية القياسية؛ الكربونات عند الحاجة بطريقة معتمدة؛ تحقق من النقاوة وشهادة التحليل.","شديدا التآكل ويمتصان الرطوبة وCO2. احفظ العينة محكمة الإغلاق وقلل تعرضها للهواء."},
          {"سيليكات الصوديوم","الكثافة عند درجة حرارة محددة؛ نسبة المواد الصلبة/المواد غير المتطايرة؛ النسبة الوزنية SiO2 وNa2O إن توفرت طريقة؛ المظهر واللزوجة وpH.","لا تستنتج التركيز من الكثافة إلا باستخدام جدول موثق لنفس نوع السيليكات ودرجة الحرارة."},
          {"كربونات الصوديوم","المظهر وحجم الحبيبات؛ الرطوبة/الفقد بالتجفيف؛ القلوية أو النقاوة بالمعايرة؛ المواد غير الذائبة عند الحاجة.","تجنب استنشاق الغبار، واستخدم ميزاناً نظيفاً ووعاء عينة محكم الإغلاق."},
          {"STPP","المظهر والحبيبات؛ الرطوبة؛ الفوسفات/النقاوة بطريقة معتمدة؛ الذوبانية والمواد غير الذائبة؛ pH لمحلول محدد.","تحقق من الشكل المائي/الدرجة التجارية والقيود التنظيمية والبيئية."},
          {"EDTA","تحديد الشكل الكيميائي (حمض/ملح صوديوم)؛ النقاوة بالمعايرة أو طريقة المورد؛ الرطوبة؛ الذوبانية وpH لمحلول محدد.","لا تستخدم الكتلة المولية أو عوامل الحساب قبل تحديد الشكل الكيميائي ودرجة الإماهة."},
          {"IPA / إيثانول","الهوية؛ الكثافة أو الكثافة النسبية عند درجة حرارة محددة؛ نسبة الماء/النقاوة بطريقة معتمدة؛ المظهر.","مواد قابلة للاشتعال. أبعد مصادر الاشتعال واستخدم تهوية وخزانة تخزين مناسبة."},
          {"حمض الستريك","الهوية؛ النقاوة بالمعايرة؛ الرطوبة/شكل الإماهة؛ المظهر والذوبانية.","حدّد هل المادة لا مائية أم أحادية الماء قبل الحسابات."},
          {"بنزوات الصوديوم","الهوية والنقاوة؛ الرطوبة؛ الذوبانية؛ pH لمحلول بتركيز محدد.","تحقق من ملاءمة نظام الحفظ للـpH النهائي والاشتراطات التنظيمية؛ لا تعتمد على المادة وحدها لإثبات الحفظ."}
        };
        for(String[] x:items){
            LinearLayout c=new LinearLayout(a);c.setOrientation(LinearLayout.VERTICAL);c.setPadding(13,12,13,12);
            GradientDrawable d=new GradientDrawable();d.setColor(Color.WHITE);d.setCornerRadius(17);d.setStroke(1,Color.rgb(225,232,238));c.setBackground(d);
            c.addView(t(a,x[0],17,NAVY,true));c.addView(t(a,"الفحوصات المقترحة: "+x[1],13,Color.rgb(35,49,62),false));
            c.addView(t(a,"ملاحظة فنية: "+x[2],12,TEAL,true));
            LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=10;p.addView(c,lp);
        }
        Button standards=new Button(a);standards.setText("فتح طرق الفحص القياسية وخطواتها");standards.setAllCaps(false);
        standards.setOnClickListener(v->StandardMethodsGuide.open(a));p.addView(standards);
        p.addView(t(a,"قاعدة اعتماد النتيجة",17,NAVY,true));
        p.addView(t(a,"سجّل رقم التشغيلة، المورد، تاريخ الاستلام، رقم الطريقة، تركيز المحاليل القياسية، البلانك، درجة الحرارة، نتيجة مكررة عند الحاجة، واسم المحلل. قارن النتائج بمواصفة الشراء وحدود القبول الداخلية فقط.",13,Color.DKGRAY,false));
        Button back=new Button(a);back.setText("العودة إلى التطبيق");back.setAllCaps(false);back.setOnClickListener(v->a.recreate());p.addView(back);
        ScrollView s=new ScrollView(a);s.setFillViewport(true);s.addView(p);a.setContentView(s);
    }
}
