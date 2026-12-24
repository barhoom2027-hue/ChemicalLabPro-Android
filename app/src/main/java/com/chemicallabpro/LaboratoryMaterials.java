package com.chemicallabpro;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.util.*;

public final class LaboratoryMaterials {
 private LaboratoryMaterials(){}
 private static final int NAVY=Color.rgb(17,43,68),TEAL=Color.rgb(0,126,132),INK=Color.rgb(35,49,62),RED=Color.rgb(155,45,38),BG=Color.rgb(244,247,250);
 private static class Item {String code,name; Item(String c,String n){code=c;name=n;}}
 private static final String DATA=
 "001|Wijs iodine solution\n002|Nitrophenol\n003|Hydroxyquinoline\n004|Amberlite\n005|Ascorbic acid\n006|Acetaldehyde\n007|Acetic acid\n008|Acetone\n009|Alkyl benzene di-M.A.C\n010|Ammonium acetate\n011|Ammonium oxalate\n012|Ammonia solution\n013|Ammonium cerium nitrate\n014|Ammonium chloride\n015|Ammonium iron(II) sulphate\n016|Ammonium iron(III) sulphate\n017|Ammonium molybdate\n018|Ammonium sulphate\n019|Ammonium thiocyanate\n020|Antimony potassium tartrate\n021|Atropine sulphate\n022|Barium chloride\n023|Bromo cresol green\n024|Bromine AR\n025|Butan-1-ol\n026|Calcium carbonate\n027|Calcium chloride\n028|Calcium nitrate\n029|Carbon tetrachloride\n030|Cetyl trimethyl ammonium chloride\n031|Barium carbonate\n032|Ammonium heptamolybdate tetrahydrate\n033|Citric acid\n034|Cobalt(II) chloride\n035|Cobalt(II) nitrate\n036|Disodium hydrogen phosphate\n037|Aluminium powder\n038|Diammonium hydrogen phosphate\n039|Dichloromethane\n040|Dichloroacetic acid\n041|Dysol (name to verify)\n042|Diethyl ether\n043|Disodium hydrogen phosphate\n044|Ammonium benzoate\n045|Diethylamine hydrate (name to verify)\n046|Dimidium bromide\n047|Dithizone\n048|Ethane diol\n049|Ethanol 96%\n050|Ethanolamine\n051|Ferroin\n052|Ethyl acetate\n053|Absolute ethanol\n054|Ethanol 96%\n055|Ficodex (trade name; verify SDS)\n056|Dioctyl sulfosuccinate sodium salt\n057|Ethylenediaminetetraacetic acid (EDTA)\n058|Dipotassium hydrogen phosphate\n059|Succinic acid\n060|Hyamine 1622\n061|Hyamine 1622\n062|Hydrazine sulfate\n063|Hydrochloric acid\n064|Hydrofluoric acid\n065|Hydrogen peroxide solution\n066|Hydroxylamine hydrochloride\n067|Hydroiodic acid\n068|Iodine resublimed\n069|Iron chloride\n070|Copper(II) sulfate\n071|Lead(II) nitrate\n072|Magnesium sulphate\n073|Mannitol\n074|Mercury(II) sulphate\n075|Mercury metal\n076|Methanol\n077|Methanol\n078|Methyl orange\n079|Methyl red\n080|Phosphoric acid\n081|Murexide\n082|Nitrobenzene\n083|Nitric acid\n084|o-Cresol\n085|Diethanolamine\n086|Orthoboric acid\n087|Orthophosphoric acid\n088|Oxalic acid\n089|Periodic acid\n090|Patent blue\n091|Methylene blue\n092|Methylene blue\n093|Maleic acid\n094|Petroleum spirit ether\n095|Petroleum ether 60-80\n096|Petroleum ether 40\n097|pH buffer tablet 4.0\n098|pH buffer tablet 7.0\n099|pH buffer tablet 9.2\n100|Potassium sulfate\n101|Potassium hydroxide\n102|Potassium hydroxide\n103|Potassium nitrate\n104|Potassium nitrate\n105|Potassium nitrate\n106|Aluminium potassium sulfate\n107|Potassium chloride\n108|Potassium cyanide\n109|Potassium chromate\n110|Potassium dichromate\n111|Potassium dihydrogen orthophosphate\n112|EDTA dipotassium salt\n113|Potassium iodide\n114|Potassium disulfite\n115|Potassium permanganate\n116|Potassium thiocyanate\n117|Potassium disulfite\n118|Propan-2-ol\n119|Propylene glycol\n120|Potassium hydrogen phthalate\n121|Sodium sulphate\n122|Sodium hydroxide\n123|Sodium hydroxide\n124|Sodium hydroxide\n125|Sodium dihydrogen orthophosphate\n126|Sodium acetate\n127|Sodium bicarbonate\n128|Sodium bromide\n129|Sodium carbonate\n130|Sodium chloride\n131|Sodium dodecyl sulfate\n132|Sodium fluoride\n133|Sodium hydrogen sulfate\n134|EDTA disodium salt\n135|Sodium metabisulfite\n136|Sodium molybdate\n137|Sodium nitrate\n138|Sodium nitrite\n139|Sodium oxalate\n140|Sodium perborate\n141|Sodium pyrophosphate\n142|Sodium tetraborate\n143|Sodium sulfite\n144|Sodium thiosulfate\n145|Solochrome black\n146|Sorbic acid\n147|Tannic acid\n148|Tartaric acid\n149|Thioglycolic acid\n150|Tin chloride\n151|Titanium(IV) dioxide\n152|Toluene\n153|Toluene\n154|Trisodium orthophosphate\n155|Trisodium citrate\n156|Xylene\n157|Xylene cyanol FF\n158|Zinc oxide\n159|Zinc sulfate\n160|Zinc powder\n161|Triethanolamine\n162|Sulfuric acid\n163|Sulfuric acid\n164|Sudan black\n165|Sulfanilamide\n166|Pyrogallol\n167|Pyridine dried\n168|Quinoline\n169|Hydrochloric acid\n170|Salicylic acid\n171|Silica gel\n172|Silver nitrate\n173|Picric acid\n174|Phthalic anhydride\n175|Phosphorus pentoxide\n176|Phenolphthalein\n177|Phenol\n178|Glycerol\n179|Glycerine\n180|Glycerol\n181|Chloroform\n182|Chloroform\n183|Amino-2-naphthol sulfonic acid\n184|Dichloroethane\n185|Trinitrobenzene sulfonic acid\n186|Acetic anhydride\n187|Benzalkonium chloride\n188|Benzene\n189|Benzoic acid\n190|Disodium EDTA (name to verify)\n191|Ammonium sulfamate\n192|Diethylamine\n193|Eriochrome blue black\n194|Xylenol orange\n195|Zinc acetate\n196|Eriochrome cyanine\n197|Aluminium solution 10000 ppm\n198|Titanium solution 10000 ppm";
 private static List<Item> all(){List<Item> a=new ArrayList<>();for(String line:DATA.split("\n")){String[] x=line.split("\\|",2);if(x.length==2)a.add(new Item("OCH/"+x[0],x[1]));}return a;}
 private static TextView text(Activity a,String s,int size,int color,boolean bold){TextView t=new TextView(a);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setGravity(Gravity.RIGHT);t.setTextDirection(View.TEXT_DIRECTION_RTL);t.setPadding(5,5,5,5);if(bold)t.setTypeface(null,Typeface.BOLD);return t;}
 private static String hazard(String n){
  String s=n.toLowerCase(Locale.ROOT);
  if(s.contains("cyanide"))return "خطر حرج: شديد السمية وقد يطلق غاز سيانيد الهيدروجين عند ملامسة الأحماض. لا يُستخدم إلا في منشأة مجهزة بإجراء خاص ومراقبة مشددة.";
  if(s.contains("hydrofluoric"))return "خطر حرج: يسبب حروقاً عميقة وقد يؤدي تسمم الفلوريد إلى اضطراب خطير بالقلب. يتطلب بروتوكول HF ومستلزمات طوارئ وتدريباً متخصصاً.";
  if(s.contains("mercury"))return "سام جداً؛ قد يسبب أضراراً عصبية وكلوية. أبخرة الزئبق خطرة، ويُمنع التنظيف بالمكنسة أو المكنسة الكهربائية عند الانسكاب.";
  if(s.contains("lead"))return "سام تراكمي؛ قد يؤثر في الجهاز العصبي والدم والكلى والإنجاب. يمنع الغبار والملامسة والتلوث المتبادل.";
  if(s.contains("chromate")||s.contains("dichromate"))return "مركبات كروم سداسي غالباً: مؤكسدة وسامة ومسرطنة/مسببة للتحسس حسب المادة. تعامل معها كمواد عالية الخطورة.";
  if(s.contains("hydrazine"))return "سام وقد يكون مسرطناً/مسبباً لتأثيرات جهازية؛ قد يمتص عبر الجلد. يتطلب شفطاً وتقييماً متخصصاً.";
  if(s.contains("bromine"))return "أبخرة شديدة السمية وآكلة للجهاز التنفسي والجلد والعين؛ لا تفتح العبوة خارج خزانة شفط.";
  if(s.contains("carbon tetrachloride"))return "سام وقد يسبب أضراراً خطيرة للكبد والكلى؛ أبخرته ضارة. مادة مقيدة/محظورة في استخدامات كثيرة.";
  if(s.contains("chloroform"))return "سام بالاستنشاق والملامسة وقد يؤثر في الكبد والكلى والجهاز العصبي؛ يُشتبه بمخاطر مزمنة. خزانة شفط إلزامية.";
  if(s.contains("benzene"))return "مسرطن معروف وقد يسبب أضراراً لنخاع العظم والدم؛ يمتص عبر الجلد وأبخرته خطرة. تجنب استخدامه واستبدله حيث أمكن.";
  if(s.contains("nitrobenzene"))return "سام بالاستنشاق والملامسة والابتلاع وقد يسبب ميتهيموغلوبينية؛ يلزم شفط ووقاية جلدية صارمة.";
  if(s.contains("methanol"))return "سام وقابل للاشتعال؛ قد يسبب العمى أو الوفاة عند الابتلاع أو التعرض الكبير. لا تعتمد على غياب الرائحة أو الأعراض المبكرة.";
  if(s.contains("picric"))return "قد يصبح متفجراً عند الجفاف أو تكوّن أملاح معدنية حساسة. لا تحرك أو تفتح عبوة قديمة/متبلورة؛ اعزلها واتصل بمختص مواد خطرة.";
  if(s.contains("phosphorus pentoxide"))return "يتفاعل بعنف مع الماء مطلقاً حرارة، ومسبب حروقاً؛ مادة مجففة قوية. يمنع ملامسة الرطوبة.";
  if(s.contains("nitric acid"))return "حمض أكّال ومؤكسد قوي؛ قد يطلق أبخرة أكاسيد نيتروجين. افصله عن المذيبات والمواد العضوية والمواد المختزلة.";
  if(s.contains("sulfuric acid"))return "حمض شديد التآكل؛ تخفيفه طارد للحرارة بشدة وقد يسبب تناثراً. أضف الحمض إلى الماء ببطء فقط.";
  if(s.contains("hydrochloric acid"))return "حمض أكّال وأبخرته مهيجة/آكلة؛ قد يطلق غازاً خطراً مع مواد غير متوافقة مثل السيانيدات والكبريتيدات.";
  if(s.contains("hydroxide"))return "قلوي أكّال يسبب حروقاً شديدة وأذى العين؛ الذوبان في الماء طارد للحرارة. أضف المادة إلى الماء ببطء مع التبريد.";
  if(s.contains("peroxide")||s.contains("perborate")||s.contains("nitrate")||s.contains("permanganate")||s.contains("periodic acid"))return "مؤكسد أو قد يعزز الاحتراق؛ أبعده عن المذيبات والمواد العضوية والمواد المختزلة والحرارة وفق SDS.";
  if(s.contains("fluoride"))return "قد يكون ساماً؛ أملاح الفلوريد قد تسبب اضطرابات جهازية، ويزداد الخطر مع الأحماض. تجنب الغبار والملامسة.";
  if(s.contains("phenol")||s.contains("cresol"))return "سام وآكل وقد يمتص عبر الجلد بسرعة؛ يسبب حروقاً كيميائية وأعراضاً جهازية. يلزم شفط وملابس مقاومة مناسبة.";
  if(s.contains("pyridine")||s.contains("quinoline"))return "مادة عضوية ضارة/مهيجة وقد تكون قابلة للاشتعال أو ذات آثار مزمنة؛ شفط موضعي وتجنب الملامسة والاستنشاق.";
  if(s.contains("ether")||s.contains("acetone")||s.contains("toluene")||s.contains("xylene")||s.contains("ethanol")||s.contains("propan")||s.contains("butan")||s.contains("acetate")||s.contains("petroleum")||s.contains("dichloromethane")||s.contains("dichloroethane"))return "مذيب متطاير؛ كثير من هذه المواد قابل للاشتعال أو ضار بالاستنشاق وقد يسبب دوخة. يلزم شفط وابعاد مصادر الاشتعال؛ تحقق من تصنيف المذيب المحدد.";
  if(s.contains("acid")||s.contains("anhydride"))return "قد يكون مهيجاً أو أكّالاً؛ تجنب الغبار/الرذاذ والملامسة. درجة الخطر تعتمد على التركيز والشكل الكيميائي؛ راجع SDS.";
  if(s.contains("ammonia")||s.contains("amine"))return "محلول/مركب أميني قد يكون مهيجاً أو أكّالاً ومتطايراً؛ أبعده عن الأحماض والمؤكسدات غير المتوافقة واستخدم شفطاً.";
  if(s.contains("barium")||s.contains("cobalt")||s.contains("silver")||s.contains("antimony")||s.contains("thio")||s.contains("oxalate"))return "قد يكون ضاراً أو ساماً حسب الملح؛ تجنب الغبار والابتلاع والملامسة، واجمع المخلفات كيميائياً ولا تصرفها للمجاري.";
  if(s.contains("aluminium powder")||s.contains("zinc powder"))return "مسحوق معدني قابل للاشتعال/تكوين غبار؛ قد يتفاعل مع الأحماض مطلقاً الهيدروجين. أبعده عن الشرر والرطوبة والمواد غير المتوافقة.";
  return "الخطر المتوقع غالباً تهيج من الغبار أو الملامسة، لكن لا يمكن تثبيت التصنيف من الاسم وحده. تحقق من SDS الخاصة بالمورد والدرجة والتركيز قبل الاستعمال.";
 }
 private static String handling(String n){
  String s=n.toLowerCase(Locale.ROOT);
  if(s.contains("cyanide")||s.contains("hydrofluoric")||s.contains("mercury")||s.contains("picric")||s.contains("benzene")||s.contains("chromate")||s.contains("dichromate")||s.contains("hydrazine")||s.contains("bromine")||s.contains("carbon tetrachloride"))return "لا تستخدمها في مختبر غير مجهز. اعزلها في تخزين مخصص ومقفل، واطلب مسؤول السلامة لتحديد الحاجة للاستبدال أو التخلص المتخصص. لا تنفذ تجارب أو نقل دون SOP وتدريب ووسائل طوارئ.";
  if(s.contains("acid")||s.contains("hydroxide")||s.contains("anhydride"))return "نظارات كيميائية وواقي وجه عند النقل، قفازات ومريلة متوافقة حسب SDS. استخدم شفطاً عند الأبخرة. افصل الأحماض عن القواعد. عند التخفيف أضف الحمض إلى الماء ببطء؛ لا تضف الماء إلى الحمض.";
  if(s.contains("solvent")||s.contains("ether")||s.contains("acetone")||s.contains("toluene")||s.contains("xylene")||s.contains("ethanol")||s.contains("methanol")||s.contains("petroleum")||s.contains("benzene"))return "استخدم خزانة سوائل قابلة للاشتعال عند انطباق التصنيف، وشفطاً موضعياً، وأبعد اللهب والشرر. أغلق العبوة فوراً واستخدم قفازات مختارة من جدول التوافق.";
  if(s.contains("powder")||s.contains("sulfate")||s.contains("chloride")||s.contains("nitrate")||s.contains("phosphate")||s.contains("carbonate"))return "قلل الغبار ولا تسكب من ارتفاع. استخدم نظارات وقفازات وتهوية/شفط غبار مناسب. خزّن جافاً ومغلقاً وافصل المؤكسدات عن المواد العضوية والمختزلة.";
  return "استخدم نظارات وقفازات ومعطف مختبر، وتجنب الغبار والرذاذ والملامسة. أغلق العبوة بعد أخذ العينة، ووسمها بالاسم والتركيز والتاريخ. حدد نوع القفاز والتهوية من SDS.";
 }
 public static void open(Activity a){
  LinearLayout root=new LinearLayout(a);root.setOrientation(1);root.setPadding(15,14,15,20);root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);root.setBackgroundColor(BG);
  TextView title=text(a,"مواد موجودة في المختبر",22,NAVY,true);root.addView(title);
  root.addView(text(a,"فهرس المواد المستخرج من صفحات الجرد المصورة (OCH/001–198). اختر المادة لعرض المخاطر والتعامل والتخزين والطوارئ. البيانات الأولية لا تستبدل SDS الأصلية.",13,RED,true));
  EditText search=new EditText(a);search.setSingleLine(true);search.setHint("ابحث باسم المادة أو رقم OCH");search.setTextSize(15);search.setGravity(Gravity.RIGHT);root.addView(search);
  TextView count=text(a,"",13,TEAL,true);root.addView(count);
  LinearLayout list=new LinearLayout(a);list.setOrientation(1);root.addView(list);
  ScrollView sc=new ScrollView(a);sc.setFillViewport(true);sc.addView(root);a.setContentView(sc);
  List<Item> items=all();
  Runnable render=()->{list.removeAllViews();String q=search.getText().toString().trim().toLowerCase(Locale.ROOT);int shown=0;
   for(Item it:items){if(!q.isEmpty()&&!it.name.toLowerCase(Locale.ROOT).contains(q)&&!it.code.toLowerCase(Locale.ROOT).contains(q))continue;shown++;
    LinearLayout c=new LinearLayout(a);c.setOrientation(1);c.setPadding(12,11,12,11);GradientDrawable gd=new GradientDrawable();gd.setColor(Color.WHITE);gd.setCornerRadius(16);gd.setStroke(1,Color.rgb(220,229,236));c.setBackground(gd);
    c.addView(text(a,it.code+"  |  "+it.name,16,NAVY,true));
    c.addView(text(a,hazard(it.name),13,RED,true));
    c.addView(text(a,"طريقة التعامل: "+handling(it.name),13,INK,false));
    c.addView(text(a,"التخزين: افصلها حسب التوافق الكيميائي، واحتفظ بالعبوة الأصلية والملصق. لا تخزن وفق الترتيب الأبجدي فقط.",12,TEAL,false));
    c.addView(text(a,"الطوارئ: العين/الجلد اغسل فوراً بماء جارٍ لمدة 15–20 دقيقة على الأقل واطلب المساعدة الطبية حسب SDS. الاستنشاق: انتقل لهواء نقي دون تعريض المنقذ للخطر. الانسكاب عالي الخطورة يُترك لفريق مختص.",12,INK,false));
    LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=9;list.addView(c,lp);
   }
   count.setText("المواد المعروضة: "+shown+" من "+items.size());
  };
  render.run();search.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int st,int c,int af){}public void onTextChanged(CharSequence s,int st,int before,int count){render.run();}public void afterTextChanged(Editable e){}});
  Button back=new Button(a);back.setText("العودة إلى التطبيق");back.setAllCaps(false);back.setOnClickListener(v->a.recreate());root.addView(back);
 }
}