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
 private static final String CHEM=
 "Ascorbic acid|C6H8O6|176.12\nAcetaldehyde|C2H4O|44.05\nAcetic acid|C2H4O2|60.05\nAcetone|C3H6O|58.08\nAmmonium acetate|C2H7NO2|77.08\nAmmonium oxalate|C2H8N2O4|124.10\nAmmonium chloride|NH4Cl|53.49\nAmmonium iron(II) sulphate|(NH4)2Fe(SO4)2·6H2O|392.14\nAmmonium iron(III) sulphate|NH4Fe(SO4)2·12H2O|482.19\nAmmonium sulphate|(NH4)2SO4|132.14\nAmmonium thiocyanate|NH4SCN|76.12\nBarium chloride|BaCl2·2H2O|244.26\nBarium carbonate|BaCO3|197.34\nBromine|Br2|159.81\nButan-1-ol|C4H10O|74.12\nCalcium carbonate|CaCO3|100.09\nCalcium chloride|CaCl2|110.98\nCalcium nitrate|Ca(NO3)2·4H2O|236.15\nCarbon tetrachloride|CCl4|153.82\nCitric acid|C6H8O7|192.12\nCobalt(II) chloride|CoCl2·6H2O|237.93\nCobalt(II) nitrate|Co(NO3)2·6H2O|291.03\nDisodium hydrogen phosphate|Na2HPO4|141.96\nAluminium powder|Al|26.98\nDiammonium hydrogen phosphate|(NH4)2HPO4|132.06\nDichloromethane|CH2Cl2|84.93\nDichloroacetic acid|C2H2Cl2O2|128.94\nDiethyl ether|C4H10O|74.12\nAmmonium benzoate|C7H9NO2|139.15\nDithizone|C13H12N4S|256.33\nEthane diol|C2H6O2|62.07\nEthanol 96%|C2H5OH + H2O|46.07 for ethanol only\nEthanolamine|C2H7NO|61.08\nEthyl acetate|C4H8O2|88.11\nAbsolute ethanol|C2H5OH|46.07\nDioctyl sulfosuccinate sodium salt|C20H37NaO7S|444.56\nEthylenediaminetetraacetic acid (EDTA)|C10H16N2O8|292.24\nDipotassium hydrogen phosphate|K2HPO4|174.18\nSuccinic acid|C4H6O4|118.09\nHydrazine sulfate|N2H6SO4|130.12\nHydrochloric acid|HCl(aq)|36.46 for pure HCl only\nHydrofluoric acid|HF(aq)|20.01 for pure HF only\nHydrogen peroxide solution|H2O2(aq)|34.01 for pure H2O2 only\nHydroxylamine hydrochloride|NH2OH·HCl|69.49\nHydroiodic acid|HI(aq)|127.91 for pure HI only\nIodine resublimed|I2|253.81\nCopper(II) sulfate|CuSO4·5H2O|249.68\nLead(II) nitrate|Pb(NO3)2|331.21\nMagnesium sulphate|MgSO4·7H2O|246.47\nMannitol|C6H14O6|182.17\nMercury(II) sulphate|HgSO4|296.65\nMercury metal|Hg|200.59\nMethanol|CH4O|32.04\nMethyl orange|C14H14N3NaO3S|327.33\nMethyl red|C15H15N3O2|269.30\nPhosphoric acid|H3PO4|98.00 for pure acid only\nNitrobenzene|C6H5NO2|123.11\nNitric acid|HNO3|63.01 for pure acid only\no-Cresol|C7H8O|108.14\nDiethanolamine|C4H11NO2|105.14\nOrthoboric acid|H3BO3|61.83\nOxalic acid|C2H2O4·2H2O|126.07 dihydrate; 90.03 anhydrous\nPeriodic acid|HIO4|191.91 for metaperiodic acid\nPotassium sulfate|K2SO4|174.26\nPotassium hydroxide|KOH|56.11\nPotassium nitrate|KNO3|101.10\nAluminium potassium sulfate|KAl(SO4)2·12H2O|474.39\nPotassium chloride|KCl|74.55\nPotassium cyanide|KCN|65.12\nPotassium chromate|K2CrO4|194.19\nPotassium dichromate|K2Cr2O7|294.18\nPotassium dihydrogen orthophosphate|KH2PO4|136.09\nPotassium iodide|KI|166.00\nPotassium permanganate|KMnO4|158.03\nPotassium thiocyanate|KSCN|97.18\nPropan-2-ol|C3H8O|60.10\nPropylene glycol|C3H8O2|76.10\nPotassium hydrogen phthalate|C8H5KO4|204.22\nSodium sulphate|Na2SO4|142.04\nSodium hydroxide|NaOH|40.00\nSodium dihydrogen orthophosphate|NaH2PO4|119.98\nSodium acetate|CH3COONa|82.03 anhydrous; 136.08 trihydrate\nSodium bicarbonate|NaHCO3|84.01\nSodium bromide|NaBr|102.89\nSodium carbonate|Na2CO3|105.99\nSodium chloride|NaCl|58.44\nSodium dodecyl sulfate|C12H25NaO4S|288.38\nSodium fluoride|NaF|41.99\nSodium hydrogen sulfate|NaHSO4|120.06\nEDTA disodium salt|C10H14N2Na2O8·2H2O|372.24 dihydrate\nSodium metabisulfite|Na2S2O5|190.10\nSodium molybdate|Na2MoO4·2H2O|241.95 dihydrate\nSodium nitrate|NaNO3|84.99\nSodium nitrite|NaNO2|69.00\nSodium oxalate|Na2C2O4|134.00\nSodium pyrophosphate|Na4P2O7|265.90\nSodium tetraborate|Na2B4O7·10H2O|381.37 decahydrate\nSodium sulfite|Na2SO3|126.04\nSodium thiosulfate|Na2S2O3·5H2O|248.18 pentahydrate\nSorbic acid|C6H8O2|112.13\nTartaric acid|C4H6O6|150.09\nThioglycolic acid|C2H4O2S|92.12\nTitanium(IV) dioxide|TiO2|79.87\nToluene|C7H8|92.14\nTrisodium orthophosphate|Na3PO4|163.94\nTrisodium citrate|Na3C6H5O7·2H2O|294.10 dihydrate\nXylene|C8H10|106.17\nZinc oxide|ZnO|81.38\nZinc sulfate|ZnSO4·7H2O|287.54 heptahydrate\nZinc powder|Zn|65.38\nTriethanolamine|C6H15NO3|149.19\nSulfuric acid|H2SO4|98.08 for pure acid only\nSulfanilamide|C6H8N2O2S|172.20\nPyrogallol|C6H6O3|126.11\nPyridine dried|C5H5N|79.10\nQuinoline|C9H7N|129.16\nSalicylic acid|C7H6O3|138.12\nSilver nitrate|AgNO3|169.87\nPhthalic anhydride|C8H4O3|148.12\nPhosphorus pentoxide|P4O10|283.89\nPhenolphthalein|C20H14O4|318.33\nPhenol|C6H6O|94.11\nGlycerol|C3H8O3|92.09\nChloroform|CHCl3|119.38\nBenzene|C6H6|78.11\nBenzoic acid|C7H6O2|122.12\nDiethylamine|C4H11N|73.14\nXylenol orange|C31H32N2O13S|672.66 approx. acid form\nZinc acetate|Zn(CH3COO)2·2H2O|219.50 dihydrate";
 private static String chemValue(String name,int col){
  for(String row:CHEM.split("\n")){String[] p=row.split("\\|",3);if(p.length==3&&p[0].equalsIgnoreCase(name.trim()))return p[col];}
  return "غير محدد بأمان من الاسم وحده؛ يلزم رقم CAS ودرجة المادة/شكل الإماهة أو SDS.";
 }
 private static String casNumber(String name){
  String n=name.trim().toLowerCase(Locale.ROOT);
  if(n.equals("sodium hydroxide")) return "1310-73-2 (PubChem؛ طابقه مع SDS المورد)";
  if(n.equals("sodium carbonate")) return "497-19-8 (PubChem؛ طابقه مع SDS المورد)";
  if(n.equals("potassium hydroxide")) return "1310-58-3 (PubChem؛ طابقه مع SDS المورد)";
  if(n.equals("acetone")) return "67-64-1 (PubChem؛ طابقه مع SDS المورد)";
  if(n.equals("acetic acid")) return "64-19-7 (PubChem؛ طابقه مع SDS المورد)";
  if(n.equals("methanol")) return "67-56-1 (PubChem؛ طابقه مع SDS المورد)";
  if(n.equals("hydrochloric acid")) return "7647-01-0 (PubChem؛ محلول HCl؛ طابق التركيز)";
  if(n.equals("sulfuric acid")) return "7664-93-9 (PubChem؛ طابق التركيز)";
  if(n.equals("nitric acid")) return "7697-37-2 (PubChem؛ طابق التركيز/نوع الحمض)";
  if(n.equals("sodium chloride")) return "7647-14-5 (PubChem؛ طابقه مع SDS المورد)";
  if(n.equals("sodium bicarbonate")) return "144-55-8 (PubChem؛ طابقه مع SDS المورد)";
  if(n.equals("glycerol")||n.equals("glycerine")) return "56-81-5 (PubChem؛ طابقه مع SDS المورد)";
  if(n.equals("ethanol 96%")||n.equals("absolute ethanol")) return "64-17-5 للمكوّن الإيثانول فقط؛ ليس للمحلول ككل";
  return "غير مثبت بعد؛ يلزم مطابقته مع SDS أو شهادة المورد.";
 }
 private static String verification(String name){
  String formula=chemValue(name,1), mass=chemValue(name,2);
  if(formula.startsWith("غير محدد")) return "الحالة: غير متحقق — الاسم غير كافٍ لتعيين هوية/صيغة/كتلة مولية.";
  if(name.equalsIgnoreCase("Ethanol 96%")) return "الحالة: جزئي — بيانات الإيثانول النقي فقط؛ المحلول خليط وتختلف خواصه حسب التركيز.";
  if(name.equalsIgnoreCase("Hydrochloric acid")||name.equalsIgnoreCase("Hydrofluoric acid")||name.equalsIgnoreCase("Hydrogen peroxide solution")||name.equalsIgnoreCase("Hydroiodic acid")||name.equalsIgnoreCase("Phosphoric acid")||name.equalsIgnoreCase("Nitric acid")||name.equalsIgnoreCase("Sulfuric acid")) return "الحالة: صيغة/كتلة للمادة النقية فقط؛ لا تمثل المحلول التجاري. يلزم التركيز وSDS.";
  return "الحالة: صيغة وكتلة مولية مرجعيتان للاسم/الشكل المذكور؛ لم تُثبت مطابقة عبوة المخزون دون CAS وSDS.";
 }
 private static String formula(String name){return chemValue(name,1);}
 private static String molarMass(String name){return chemValue(name,2);}
 public static void open(Activity a){
  LinearLayout root=new LinearLayout(a);root.setOrientation(1);root.setPadding(15,14,15,20);root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);root.setBackgroundColor(BG);
  TextView title=text(a,"مواد موجودة في المختبر",22,NAVY,true);root.addView(title);
  root.addView(text(a,"فهرس المواد OCH/001–198. التحذيرات إرشادية عامة مبنية على اسم المادة فقط، ولا تشترط إدخال رقم CAS. تختلف شدة الخطر حسب التركيز والشكل الكيميائي وطريقة التعرض؛ راجع ملصق العبوة وSDS عند توفرهما.",13,RED,true));
  root.addView(text(a,"دليل عام لتأثير التركيز: تركيز عالٍ = احتمال ضرر أكبر وحاجة إلى احتياطات مشددة؛ تركيز متوسط = احتياطات كاملة وتجنب الملامسة والاستنشاق؛ تركيز منخفض/مخفف = قد يقل الخطر لكنه لا يختفي. لا توجد حدود رقمية موحدة تنطبق على جميع المواد، والمساحيق والمواد الصلبة تُقيّم حسب نقاوتها وغبارها وشكلها.",13,INK,true));
  EditText search=new EditText(a);search.setSingleLine(true);search.setHint("ابحث باسم المادة أو رقم OCH");search.setTextSize(15);search.setGravity(Gravity.RIGHT);root.addView(search);
  TextView count=text(a,"",13,TEAL,true);root.addView(count);
  LinearLayout list=new LinearLayout(a);list.setOrientation(1);root.addView(list);
  ScrollView sc=new ScrollView(a);sc.setFillViewport(true);sc.addView(root);a.setContentView(sc);
  List<Item> items=all();
  Runnable render=()->{list.removeAllViews();String q=search.getText().toString().trim().toLowerCase(Locale.ROOT);int shown=0;
   for(Item it:items){if(!q.isEmpty()&&!it.name.toLowerCase(Locale.ROOT).contains(q)&&!it.code.toLowerCase(Locale.ROOT).contains(q))continue;shown++;
    LinearLayout c=new LinearLayout(a);c.setOrientation(1);c.setPadding(12,11,12,11);GradientDrawable gd=new GradientDrawable();gd.setColor(Color.WHITE);gd.setCornerRadius(16);gd.setStroke(1,Color.rgb(220,229,236));c.setBackground(gd);
    c.addView(text(a,it.code+"  |  "+it.name,16,NAVY,true));
    c.addView(text(a,"الصيغة الكيميائية (مرجعية): "+formula(it.name),13,TEAL,true));
    c.addView(text(a,"الكتلة المولية المرجعية: "+molarMass(it.name)+" g/mol",13,TEAL,true));
    c.addView(text(a,verification(it.name),12,RED,true));
    c.addView(text(a,"تحذير عام حسب اسم المادة (تقديري وغير معتمد): "+hazard(it.name),13,RED,true));
    c.addView(text(a,"تنبيه التركيز: إذا كانت المادة عالية التركيز أو مركزة فاعتبر مستوى التحذير أعلى وشدد الوقاية؛ عند التركيز المتوسط حافظ على الوقاية الكاملة؛ وعند التركيز المنخفض/المخفف لا تفترض انعدام الخطر. لا يمكن تحديد مستوى دقيق دون معرفة التركيز والشكل الكيميائي.",12,RED,true));
    c.addView(text(a,"احتياطات أولية فقط: "+handling(it.name),13,INK,false));
    c.addView(text(a,"ملاحظة: هذا التحذير مبني على الاسم الشائع فقط؛ قد تختلف المخاطر بين المحاليل والمواد الصلبة والدرجات التجارية. لا يُعد بديلاً عن SDS أو تقييم مسؤول السلامة.",12,RED,true));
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