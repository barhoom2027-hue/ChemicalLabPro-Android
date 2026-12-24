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

public class MainActivity extends Activity {
    private final int navy=Color.rgb(17,43,68), teal=Color.rgb(0,126,132), ink=Color.rgb(35,49,62);
    private final int bg=Color.rgb(244,247,250), muted=Color.rgb(103,119,135);
    private LabDb db;
    private LinearLayout page;
    private String currentPageTitle = "";
    private ScaleGestureDetector fontScaleDetector;
    private float fontScale = 1.0f;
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
        if (!pageHistory.isEmpty()) {
            View previous = pageHistory.pop();
            restoringPage = true;
            super.setContentView(previous);
            restoringPage = false;
            applyFontScale(getWindow().getDecorView());
            return;
        }
        new AlertDialog.Builder(this)
                .setTitle("تأكيد الخروج")
                .setMessage("هل تريد الخروج من تطبيق Chemical Lab Pro؟")
                .setNegativeButton("إلغاء", (dialog, which) -> dialog.dismiss())
                .setPositiveButton("خروج", (dialog, which) -> finish())
                .setCancelable(true)
                .show();
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(navy);
        getWindow().setNavigationBarColor(Color.rgb(235,239,243));
        db=new LabDb();
        setupFontZoom();
        showHome();
    }

    private GradientDrawable shape(int color,int radius,int stroke) {
        GradientDrawable d=new GradientDrawable(); d.setColor(color); d.setCornerRadius(radius);
        if(stroke!=0)d.setStroke(1,stroke); return d;
    }
    private TextView label(String s,int size,int color,boolean bold) {
        TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        t.setGravity(Gravity.RIGHT); t.setTextDirection(View.TEXT_DIRECTION_RTL); t.setPadding(4,5,4,5);
        if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD); return t;
    }
    private LinearLayout column() {
        LinearLayout l=new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL);
        l.setLayoutDirection(View.LAYOUT_DIRECTION_RTL); return l;
    }
    private LinearLayout card() {
        LinearLayout c=column(); c.setPadding(16,15,16,15); c.setBackground(shape(Color.WHITE,22,Color.rgb(225,232,238))); c.setElevation(3f);
        return c;
    }
    private void startPage(String title,String subtitle) {
        currentPageTitle = title;
        page=column(); page.setPadding(17,15,17,20); page.setBackgroundColor(bg);
        LinearLayout toolbar=card();
        toolbar.setOrientation(LinearLayout.HORIZONTAL);
        toolbar.setGravity(Gravity.CENTER_VERTICAL);
        TextView brand=label("CHEMICAL LAB PRO",12,teal,true);
        brand.setGravity(Gravity.CENTER_VERTICAL|Gravity.LEFT);
        toolbar.addView(brand,new LinearLayout.LayoutParams(0,-2,1));
        if (!"المختبر الكيميائي".equals(title)) {
            Button back=action("‹ رجوع",()->showHome());
            toolbar.addView(back,new LinearLayout.LayoutParams(-2,-2));
        }
        Button home=action("⌂ الرئيسية",()->showHome());
        toolbar.addView(home,new LinearLayout.LayoutParams(-2,-2));
        page.addView(toolbar);
        addGap(page,8);
        LinearLayout heading=column(); heading.setPadding(18,18,18,18); heading.setBackground(shape(navy,22,0)); heading.setElevation(2f);
        heading.addView(label("LAB WORKSPACE  /  CHEMICAL QUALITY",10,Color.rgb(102,218,211),true));
        heading.addView(label(title,24,Color.WHITE,true));
        if(subtitle!=null)heading.addView(label(subtitle,13,Color.rgb(221,232,241),false));
        page.addView(heading);
        if(subtitle!=null)page.addView(label(subtitle,14,muted,false));
        ScrollView sc=new ScrollView(this); sc.setFillViewport(true); sc.addView(page);
        setContentView(sc);
        applyFontScale(getWindow().getDecorView());
    }
    private void addGap(LinearLayout l,int h){ View v=new View(this); l.addView(v,new LinearLayout.LayoutParams(1,h)); }
    private void addCard(LinearLayout parent,View child){ LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.bottomMargin=11;parent.addView(child,p); }
    private Button action(String title,Runnable r) {
        Button b=new Button(this); b.setText(title); b.setAllCaps(false); b.setTextColor(Color.WHITE);
        b.setTextSize(14); b.setTypeface(Typeface.DEFAULT,Typeface.BOLD); b.setMinHeight(48); b.setBackground(shape(teal,15,0)); b.setPadding(16,7,16,7); b.setElevation(2f);
        b.setOnClickListener(v->r.run()); return b;
    }
    private EditText field(String hint,boolean decimal) {
        EditText e=new EditText(this); e.setSingleLine(true); e.setTextSize(15); e.setTextColor(ink); e.setHint(hint);
        e.setGravity(Gravity.RIGHT); e.setPadding(12,8,12,8); e.setBackground(shape(Color.WHITE,13,Color.rgb(207,217,226)));
        if(decimal)e.setInputType( android.text.InputType.TYPE_CLASS_NUMBER|android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL|android.text.InputType.TYPE_NUMBER_FLAG_SIGNED);
        return e;
    }
    private void backButton(){ addGap(page,8); page.addView(action("العودة إلى الرئيسية",()->showHome())); }
    private void showHome() {
        startPage("المختبر الكيميائي","منصة عملية لمختبرات مصانع المنظفات ومساحيق الغسيل");
        LinearLayout hero=card(); hero.setBackground(shape(navy,26,0)); hero.setPadding(20,22,20,22); hero.setElevation(4f);
        hero.addView(label("CHEMICAL LAB PRO",12,Color.rgb(103,220,211),true));
        hero.addView(label("إدارة المختبر بدقة واحتراف",24,Color.WHITE,true));
        hero.addView(label("منصة موحدة للمواد الخام والتحليل وضبط الجودة وتطوير التركيبات.",14,Color.rgb(220,232,241),false));
        addCard(page,hero);
        LinearLayout stats=card();
        stats.addView(label("سجل المختبر المحلي",16,navy,true));
        stats.addView(label("عدد السجلات المحفوظة: "+db.count(),14,teal,true));
        addCard(page,stats);
        String[][] modules={
            {"المواد الكيميائية","دليل المواد الخام وخصائصها واستخداماتها","chem"},
            {"مواد موجودة في المختبر","فهرس المواد الفعلية وأرقام الجرد والمخاطر وطرق التعامل","inventory"},
            {"الفحوصات المخبرية","pH والكثافة واللزوجة والمادة الفعالة","tests"},
            {"الحاسبات الكيميائية","التخفيف والتركيز والنقاوة والمعايرة","calc"},
            {"التجارب والتركيبات","تسجيل التجارب والأوزان والنتائج","experiments"},
            {"السلامة الكيميائية ومخاطر الكواشف","مخاطر المواد الخام وكواشف التحليل وطرق الوقاية والطوارئ","risk"},
            {"دليل فحوصات المنتجات","خطوات فحص كل فئة منظفات والحسابات والمراجع","producttests"},
            {"مكتبة التركيبات المقترحة","نماذج تطوير للمنظفات السائلة والمساحيق ومنتجات العناية","formulas"},
            {"ضبط الجودة","فحص الدفعات والقبول والرفض والتقارير","qc"},
            {"سجل المختبر","عرض السجلات المحفوظة على الجهاز","records"}
        };
        int index=1;
        for(String[] m:modules){
            LinearLayout c=card();
            c.setPadding(16,15,16,15);
            FrameLayout tile=new FrameLayout(this);
            tile.setBackground(shape(Color.rgb(235,245,247),20,Color.rgb(218,231,236)));
            LinearLayout top=new LinearLayout(this);
            top.setOrientation(LinearLayout.HORIZONTAL);
            top.setGravity(Gravity.CENTER_VERTICAL);
            TextView number=label(String.format(Locale.US,"%02d",index++),14,teal,true);
            number.setGravity(Gravity.CENTER);
            number.setBackground(shape(Color.WHITE,14,0));
            top.addView(number,new LinearLayout.LayoutParams(44,44));
            LinearLayout details=column();
            details.setPadding(12,0,0,0);
            details.addView(label(m[0],18,navy,true));
            details.addView(label(m[1],13,muted,false));
            top.addView(details,new LinearLayout.LayoutParams(0,-2,1));
            tile.addView(top);
            ImageView artwork=new ImageView(this);
            artwork.setImageResource(moduleImage(m[2]));
            artwork.setScaleType(ImageView.ScaleType.FIT_CENTER);
            artwork.setAlpha(0.92f);
            FrameLayout.LayoutParams wp=new FrameLayout.LayoutParams(92,92,Gravity.LEFT|Gravity.CENTER_VERTICAL);
            wp.leftMargin=4;
            tile.addView(artwork,wp);
            c.addView(tile,new LinearLayout.LayoutParams(-1,-2));
            addGap(c,10);
            c.addView(action("فتح القسم",()->open(m[2])));
            addCard(page,c);
        }
        LinearLayout footer=card();
        footer.setBackground(shape(navy,18,0));
        footer.addView(label("CHEMICAL LAB PRO  •  الإصدار 0.3.0",12,Color.WHITE,true));
        footer.addView(label("بياناتك محفوظة محلياً على هذا الجهاز.",12,Color.rgb(218,231,240),false));
        addCard(page,footer);
    }
    private int moduleImage(String key) {
        if(key.equals("inventory")) return R.drawable.module_records;\n        if(key.equals("chem")) return R.drawable.module_chemistry;
        if(key.equals("tests")) return R.drawable.module_testing;
        if(key.equals("calc")) return R.drawable.module_calculator;
        if(key.equals("experiments")) return R.drawable.module_experiment;
        if(key.equals("risk")) return R.drawable.module_safety;
        if(key.equals("producttests")) return R.drawable.module_product;
        if(key.equals("formulas")) return R.drawable.module_formula;
        if(key.equals("qc")) return R.drawable.module_quality;
        return R.drawable.module_records;
    }

    private String moduleSymbol(String key) {
        if(key.equals("chem")) return "⚗";
        if(key.equals("tests")) return "⌕";
        if(key.equals("calc")) return "∑";
        if(key.equals("experiments")) return "⚖";
        if(key.equals("risk")) return "⚠";
        if(key.equals("producttests")) return "✓";
        if(key.equals("formulas")) return "✧";
        if(key.equals("qc")) return "◈";
        return "▤";
    }

    private void open(String key){
        if(key.equals("inventory"))LaboratoryMaterials.open(this);\n        else if(key.equals("chem"))chemicals(); else if(key.equals("tests"))tests(); else if(key.equals("calc"))calculators();
        else if(key.equals("experiments"))experiments(); else if(key.equals("safety"))safety();
        else if(key.equals("risk"))SafetyRiskGuide.open(this);
        else if(key.equals("formulas"))FormulationLibrary.open(this);
        else if(key.equals("producttests"))ProductTestGuide.open(this);
        else if(key.equals("qc"))quality();
        else records();
    }
    private void chemicals(){
        startPage("دليل المواد الكيميائية","بيانات إرشادية أولية؛ راجع SDS وشهادة التحليل للمورد قبل الاستخدام.");
        String[][] data={
          {"SLES N70 (تكسابون)","خافض توتر سطحي أنيوني؛ منظفات سائلة وشامبو.","تقريباً 3–15% حسب المنتج والفعالية المطلوبة.","تجنب ملامسة العين؛ قفازات ونظارات؛ أضف ببطء لتقليل الرغوة."},
          {"LAS / حمض السلفونيك","خافض توتر سطحي أنيوني؛ أساس مساحيق وسوائل التنظيف بعد التعادل.","تقريباً 5–20% مادة فعالة حسب التركيبة.","مادة أكّالة قبل التعادل؛ واقي وجه وقفازات مقاومة؛ أضف القلوي تدريجياً مع تبريد."},
          {"هيدروكسيد الصوديوم NaOH","تعادل الأحماض وضبط pH وصناعة الصابون.","حسب قيمة التعادل وهدف pH؛ لا تعتمد نسبة ثابتة.","أكّال بشدة؛ أضف المادة إلى الماء وليس العكس؛ تبريد ووقاية كاملة."},
          {"كربونات الصوديوم","قلوية وباني ومساعد تنظيف في المساحيق.","تقريباً 5–25% حسب نوع المسحوق.","تجنب استنشاق الغبار؛ تهوية ونظارات."},
          {"ثلاثي فوسفات الصوديوم STPP","مساعد بناء وربط عسر الماء حيث يسمح التنظيم.","تقريباً 5–20% حسب المنتج والقيود المحلية.","تجنب الغبار؛ راجع القيود البيئية والتنظيمية."},
          {"EDTA","عامل مخلب لأيونات الكالسيوم والمغنيسيوم والمعادن.","تقريباً 0.05–0.5% عادةً حسب التطبيق.","تجنب الغبار والملامسة؛ لا تصرف المركزات عشوائياً."},
          {"حمض الستريك","ضبط pH وإزالة الترسبات والتكلسات.","تقريباً 0.1–5% حسب التطبيق.","قد يسبب تهيجاً؛ نظارات وقفازات."},
          {"بيوتيل جلايكول","مذيب مساعد في مزيلات الدهون والمنظفات.","تقريباً 0.5–5% حسب المنتج والتهوية.","قابل للاشتعال/ضار عند التعرض؛ تهوية ومنع مصادر الاشتعال."},
          {"كحول أيزوبروبيلي IPA","مذيب سريع التطاير في منظفات الزجاج والأسطح.","تقريباً 1–15% حسب الاستخدام.","قابل للاشتعال؛ تهوية ومنع اللهب والشرر."},
          {"بنزوات الصوديوم","مادة حافظة ضمن مجال pH مناسب.","تقريباً 0.1–0.5% وفق النظام الحافظ.","تجنب الغبار؛ تحقق من الفعالية والحدود التنظيمية."}
        };
        for(String[] x:data){LinearLayout c=card();c.addView(label(x[0],17,navy,true));c.addView(label("الاستخدام: "+x[1],13,ink,false));c.addView(label("مجال استخدام استرشادي: "+x[2],13,teal,true));c.addView(label("السلامة: "+x[3],13,muted,false));addCard(page,c);}
        page.addView(action("فتح دليل فحص المواد الخام",()->RawMaterialGuide.open(this)));
        backButton();
    }
    private void tests(){
        startPage("الفحوصات المخبرية","أدخل نتيجة الفحص ووحدة القياس واحفظها في سجل الجهاز.");
        EditText sample=field("اسم المادة أو رقم العينة",false), test=field("اسم الفحص: pH / كثافة / لزوجة / فعالية",false);
        EditText value=field("النتيجة الرقمية",true), unit=field("الوحدة أو ظروف القياس",false);
        EditText date=field("تاريخ الفحص YYYY-MM-DD",false), time=field("وقت الفحص HH:MM",false);
        String[] now=new SimpleDateFormat("yyyy-MM-dd|HH:mm",Locale.US).format(new Date()).split("\\|");
        date.setText(now[0]); time.setText(now[1]);
        addFormField("العينة",sample);addFormField("الفحص",test);addFormField("النتيجة",value);addFormField("الوحدة / الظروف",unit);
        addFormField("تاريخ الفحص",date);addFormField("وقت الفحص",time);
        page.addView(action("حفظ نتيجة الفحص",()->{if(sample.length()==0||test.length()==0||value.length()==0){toast("أكمل الحقول الأساسية.");return;}db.add("فحص مخبري",sample.getText().toString(),"الفحص: "+test.getText()+" | النتيجة: "+value.getText()+" "+unit.getText()+" | التاريخ والوقت: "+date.getText()+" "+time.getText());toast("تم حفظ نتيجة الفحص.");}));
        page.addView(action("دليل فحوصات المنتجات",()->ProductTestGuide.open(this)));
        LinearLayout c=card();c.addView(label("أساسيات توحيد القياس",16,navy,true));
        c.addView(label("pH: سجّل درجة الحرارة ومعايرة الجهاز والمحلول المستخدم.\nالكثافة: سجّل درجة الحرارة وطريقة القياس.\nاللزوجة: سجّل نوع الجهاز والـ spindle والسرعة والحرارة.\nالمادة الفعالة: اذكر طريقة التحليل والتركيز القياسي والبلانك.",13,ink,false));addCard(page,c);
        backButton();
    }
    private void calculators(){
        startPage("الحاسبات الكيميائية","حاسبات مباشرة؛ تحقق من الوحدات وصحة المدخلات قبل اعتماد النتيجة.");
        LinearLayout c=card();c.addView(label("1) تخفيف المحاليل",18,navy,true));
        EditText c1=field("C1 التركيز الأصلي",true), c2=field("C2 التركيز المطلوب",true), v2=field("V2 الحجم النهائي",true);
        c.addView(c1);c.addView(c2);c.addView(v2);TextView out=label("V1 = —",16,teal,true);
        c.addView(action("احسب V1",()->{try{double a=num(c1),b=num(c2),v=num(v2);if(a<=0||b<0||b>a||v<=0)throw new Exception();out.setText("حجم المحلول الأصلي V1 = "+fmt(b*v/a)+" (بنفس وحدة V2)");}catch(Exception e){out.setText("تحقق من القيم: C1 أكبر من أو تساوي C2 وجميع القيم صحيحة.");}}));c.addView(out);c.addView(label("القانون: C1 × V1 = C2 × V2",13,muted,false));addCard(page,c);
        LinearLayout p=card();p.addView(label("2) تصحيح الوزن حسب النقاوة",18,navy,true));
        EditText target=field("الوزن النقي المطلوب (g)",true), purity=field("النقاوة (%)",true);p.addView(target);p.addView(purity);TextView po=label("الوزن المطلوب = —",16,teal,true);
        p.addView(action("احسب الوزن الخام",()->{try{double a=num(target),b=num(purity);if(a<0||b<=0||b>100)throw new Exception();po.setText("الوزن الخام = "+fmt(a/(b/100))+" g");}catch(Exception e){po.setText("أدخل وزناً موجباً ونقاوة بين أكبر من 0 و100%.");}}));p.addView(po);p.addView(label("القانون: وزن الخام = الوزن النقي ÷ (النقاوة / 100)",13,muted,false));addCard(page,p);
        LinearLayout n=card();n.addView(label("3) نسبة المادة الفعالة",18,navy,true));
        EditText mass=field("كتلة المادة الفعالة (g)",true), total=field("كتلة العينة (g)",true);n.addView(mass);n.addView(total);TextView no=label("النسبة = —",16,teal,true);
        n.addView(action("احسب النسبة",()->{try{double a=num(mass),b=num(total);if(a<0||b<=0||a>b)throw new Exception();no.setText("المادة الفعالة = "+fmt(100*a/b)+" %");}catch(Exception e){no.setText("تحقق من أن كتلة الفعالة لا تتجاوز كتلة العينة.");}}));n.addView(no);addCard(page,n);
        page.addView(action("معادلات فحوصات المواد والمنظفات",()->TestFormulaCalculator.open(this)));
        page.addView(action("حاسبات إضافية: المولارية والمعايرة والدفعات",()->AdvancedCalculators.open(this)));
        backButton();
    }
    private double num(EditText e){return Double.parseDouble(e.getText().toString().trim());}
    private String fmt(double d){return String.format(Locale.US,"%.4f",d);}
    private void addFormField(String title,EditText e){page.addView(label(title,13,navy,true));page.addView(e);addGap(page,5);}
    private void saveForm(String kind,EditText a,EditText b,EditText c,EditText d){
        if(a.getText().toString().trim().isEmpty()||b.getText().toString().trim().isEmpty()||c.getText().toString().trim().isEmpty()){toast("أكمل الحقول الأساسية أولاً.");return;}
        db.add(kind,a.getText().toString(),b.getText()+" | "+c.getText()+" "+d.getText());toast("تم الحفظ محلياً.");}
    private void experiments(){
        startPage("التجارب والتركيبات","دفتر لتوثيق التجارب والوزن والخطوات والنتائج.");
        EditText name=field("اسم التجربة أو التركيبة",false), materials=field("المواد والأوزان",false), method=field("خطوات العمل",false), result=field("النتائج والملاحظات",false);
        EditText date=field("تاريخ التجربة YYYY-MM-DD",false), time=field("وقت التجربة HH:MM",false);
        String[] now=new SimpleDateFormat("yyyy-MM-dd|HH:mm",Locale.US).format(new Date()).split("\\|");
        date.setText(now[0]); time.setText(now[1]);
        addFormField("اسم التجربة",name);addFormField("المواد والأوزان",materials);addFormField("طريقة العمل",method);addFormField("النتائج",result);
        addFormField("تاريخ التجربة",date);addFormField("وقت التجربة",time);
        page.addView(action("حفظ التجربة",()->{if(name.length()==0){toast("أدخل اسم التجربة.");return;}db.add("تجربة",name.getText().toString(),"التاريخ والوقت: "+date.getText()+" "+time.getText()+" | المواد: "+materials.getText()+" | الطريقة: "+method.getText()+" | النتائج: "+result.getText());toast("حُفظت التجربة في الجهاز.");}));
        backButton();
    }
    private void safety(){
        startPage("السلامة الكيميائية","إرشادات عامة لا تستبدل صحيفة بيانات السلامة SDS أو تدريب العاملين.");
        String[][] rows={
          {"قبل العمل","اقرأ SDS وملصق العبوة؛ تحقق من التهوية؛ جهّز دش الطوارئ وغسالة العين ومادة احتواء الانسكاب."},
          {"معدات الوقاية","نظارات واقية كيميائياً؛ قفازات متوافقة مع المادة؛ معطف مختبر؛ واقي وجه عند نقل المواد الأكّالة؛ حذاء مغلق."},
          {"التخزين","افصل الأحماض عن القلويات؛ المؤكسدات عن المواد العضوية والقابلة للاشتعال؛ خزّن السوائل القابلة للاشتعال في خزانة مناسبة؛ استخدم احتواءً ثانوياً."},
          {"التخفيف والتحضير","أضف الحمض إلى الماء ببطء وليس العكس. أضف القلوي إلى الماء تدريجياً مع التحريك والتبريد. لا تخلط مواداً مجهولة أو منظفات مختلفة."},
          {"الانسكاب","اعزل المنطقة وأبلغ المسؤول. لا تنظف انسكاباً مجهولاً أو كبيراً دون فريق مدرّب ومعدات مناسبة. امنع وصول المادة إلى المصارف."},
          {"التعرض للعين أو الجلد","ابدأ الغسل الفوري بماء جارٍ لمدة لا تقل عن 15 دقيقة واتبع SDS واطلب تقييماً طبياً عاجلاً. لا تحاول معادلة المادة على الجلد."},
          {"التخلص","اجمع المخلفات في عبوات موسومة ومتوافقة؛ لا تصرف الأحماض أو القلويات أو المذيبات إلى الصرف دون إجراء معتمد."}
        };
        for(String[] r:rows){LinearLayout c=card();c.addView(label(r[0],17,navy,true));c.addView(label(r[1],14,ink,false));addCard(page,c);}
        page.addView(action("مخاطر كل مادة وكواشف الفحوصات",()->SafetyRiskGuide.open(this)));
        backButton();
    }
    private void quality(){
        startPage("ضبط الجودة","سجل فحص دفعة إنتاج وقرارها؛ أدخل مواصفة المصنع المعتمدة ولا تستخدم حدوداً عامة.");
        EditText product=field("اسم المنتج",false), batch=field("رقم الدفعة",false), spec=field("المواصفة / حدود القبول",false), results=field("نتائج الفحوصات",false), decision=field("القرار: قبول / رفض / حجز",false), notes=field("ملاحظات وإجراء تصحيحي",false);
        addFormField("المنتج",product);addFormField("رقم الدفعة",batch);addFormField("المواصفة",spec);addFormField("النتائج",results);addFormField("القرار",decision);addFormField("ملاحظات",notes);
        page.addView(action("حفظ تقرير الدفعة",()->{if(product.length()==0||batch.length()==0||decision.length()==0){toast("أدخل المنتج ورقم الدفعة والقرار.");return;}db.add("ضبط جودة",product.getText().toString()+" / "+batch.getText(),"المواصفة: "+spec.getText()+" | النتائج: "+results.getText()+" | القرار: "+decision.getText()+" | ملاحظات: "+notes.getText());toast("تم حفظ تقرير الدفعة.");}));
        backButton();
    }
    private void records(){
        startPage("سجل المختبر","السجلات محفوظة محلياً على هذا الجهاز.");
        Cursor cur=db.all();
        if(cur.getCount()==0)page.addView(label("لا توجد سجلات محفوظة حتى الآن.",15,muted,false));
        while(cur.moveToNext()){
            LinearLayout c=card();c.addView(label(cur.getString(1),17,navy,true));c.addView(label(cur.getString(2),13,ink,false));c.addView(label(cur.getString(3),11,muted,false));addCard(page,c);
        }cur.close(); backButton();
    }
    private void toast(String s){Toast.makeText(this,s,Toast.LENGTH_LONG).show();}

    @Override public void onBackPressed() {
        boolean isHome = "المختبر الكيميائي".equals(currentPageTitle);
        AlertDialog.Builder dialog = new AlertDialog.Builder(this)
                .setTitle("Chemical Lab Pro")
                .setMessage(isHome ? "هل تريد الخروج من التطبيق؟" : "هل تريد العودة إلى الصفحة الرئيسية؟")
                .setNegativeButton("إلغاء", (d,w)->d.dismiss());
        if (isHome) dialog.setPositiveButton("خروج", (d,w)->finish());
        else dialog.setPositiveButton("العودة للرئيسية", (d,w)->showHome());
        dialog.show();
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