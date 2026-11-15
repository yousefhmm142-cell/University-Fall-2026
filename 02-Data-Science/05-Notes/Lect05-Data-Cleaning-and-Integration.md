# المحاضرة 5 — Data Cleaning + Data Integration (+ العملي الأول)

> **المصادر:** سلايدات `Data Science Bachelor-04-11-2026.pptx` (السلايدات 12–23) + **تسجيل 08-11-2026 (54 دقيقة)** + رسمة اللوح + كود `Lect#1` الذي شغّله الدكتور في نهاية المحاضرة.
> 🎙️ = كلام الدكتور مع توقيته في الفيديو.

---

## 📢 إعلانات مهمة من الدكتور *(00:08–01:11)*
- **لقاءات Zoom:** **الخميس القادم للطلاب فقط**، و**الأسبوع الذي بعده للطالبات**.
- اللقاءات **نقاش للمادة وعليها علامات** (جزء من علامات **النشاط**)، و**بعضها امتحان شفوي** عليه علامات.
- **الامتحانات:** الاحتمال الأكبر أن تكون **وجاهية عبر النت**، أي أن الطالب يمتحن online لكن **وهو موجود تحت مراقبين** في إحدى قاعات الجامعة. **لم يُتخذ القرار النهائي بعد.**
- **المحاضرة القادمة:** "**حكتبلك القوانين، والقوانين هاي مطلوبة**"، وسيشرح كيف نحسب **الانحراف المعياري (Standard Deviation) والمتوسط يدوياً**، و**25% و 50% و 75%**. *(53:04–53:34)*

---

## ⭐ أهم ما قاله الدكتور

| # | النقطة | التوقيت |
|---|---|---|
| 1 | **"ممنوع تتجاهل أي داتا، ممنوع تحذف أي داتا. أنا ما بعطيك راتب عشان تعمل delete"**. عندك **حلول خلّاقة** كثيرة، منها **Data Imputation**. | 09:50–10:16 |
| 2 | **Data cleaning ببساطة:** "**كل عمود بدّه قيمه تكون متجانسة مع المتغير تبعه**"، فلا يُعقل أن يكون تحت عمود Gender أوزان أو مبالغ مالية. وهذه من المهام التي **تُوظَّف الشركات علماء البيانات من أجلها**. | 01:36–02:07 |
| 3 | **الـ Cloud = تكرار:** إذا أخذت بيانات من الـ Cloud فهي من عدة مصادر، و"**99% حتلاقي الداتا مكررة**"، فاحذف المكرر و**اعتمد الأحدث**. | 05:24–06:35، 08:33–08:48 |
| 4 | **Outliers:** أولاً **حدّدها** ثم **حوّلها (transform)**. الحذف "**فقد كبير للبيانات**"، مسموح فقط في حالات محددة (القسم 2). | 16:42–20:15 |
| 5 | **Data Imputation اليوم تخصص لحاله**، فيه **آلاف الخوارزميات**. | 20:52 |
| 6 | **أشهر طرق تعبئة القيم المفقودة: Mean و Median**. وهناك طرق أفضل تعتمد **الاحتمالات المشروطة (the most probable value)**، يشرحها في الماجستير. | 26:32–27:11 |
| 7 | **Binning بطريقة الدكتور:** القيمة المفقودة **نحكم عليها بالقيم التي حولها**: نأخذ **قيمتين فوقها وقيمتين تحتها ونأخذ متوسطها**. | 27:15–28:40 |

---

## 1) تنظيف البيانات — Data Cleaning

### التعريف (Slide 12)
> Data cleaning is **fixing or removing incorrect, corrupted, incorrectly formatted, duplicate, or incomplete data** within a dataset. If data is incorrect, outcomes and algorithms are **unreliable, even though they may look correct**. When combining multiple data sources, there are many opportunities for data to be **duplicated or mislabeled**.
> Generally, data cleaning **reduces errors and improves data quality**. It can be **time-consuming and tedious**, but it **cannot be ignored**.

**5 أنواع بيانات سيئة في التعريف:** incorrect، corrupted، incorrectly formatted، duplicate، incomplete.

**🎙️ أمثلة الدكتور:**
- **incorrectly formatted = التاريخ:** في الشرق الأوسط **DD-MM-YYYY** (يوم ثم شهر ثم سنة)، و"في أوروبا" يبدأ **بالشهر MM-DD-YYYY**. وقد يُكتب الشهر **بالحروف** (Jan, Feb…) أو **بالأرقام** (1–12)، وقد تُكتب السنة 95 بدل 1995. بما أننا **نجري حسابات على التواريخ** يجب **توحيد الـ format** في كل الـ dataset. *(02:55–04:41)*
- العملة قد تكون مكتوبة **باليورو** وهي فعلاً **بالدولار**، فيجب تصحيحها. *(05:09–05:20)*
- **فكرة الـ Cloud:** شركات **تستأجر سيرفرات** في أماكن معينة وأوقات معينة، **أوقات عدم العمل**. مثلاً جامعة كبيرة لا تستخدم سيرفراتها في الليل فتؤجرها لشركة لفترة الليل فقط، والشركة تضع بياناتها في مكانين، فتتكرر. *(05:42–06:29)*

---

### خطوات تنظيف البيانات (5 خطوات) — Steps of Data Cleaning ⭐⭐
| # | الخطوة | من السلايد | 🎙️ الدكتور |
|---|---|---|---|
| 1 | **Remove duplicate or irrelevant observations** | **التكرار** يحدث غالباً **أثناء جمع البيانات**: عند **دمج datasets من عدة أماكن**، أو **scraping**، أو استلام بيانات من عملاء أو أقسام متعددة. **De-duplication** من أكبر المجالات في هذه العملية | **Irrelevant:** إذا كنت تدرس **مرضى السكري**، فمرضى **الضغط** في البيانات **غير مرتبطين** *(10:52–11:20)* |
| 2 | **Fix structural errors** | عند قياس أو نقل البيانات تلاحظ **تسميات غريبة، أو أخطاء إملائية (typos)، أو حروف كبيرة/صغيرة خاطئة**، فتظهر **فئات خاطئة**. مثال: **"N/A"** و **"Not Applicable"** يجب أن تكونا **نفس الفئة** | يجب **توحيد الصياغة** في نفس الـ dataset، خصوصاً مع **عدة فروع للمؤسسة** *(15:00–15:45)* |
| 3 | **Filter unwanted outliers** | قيم **one-off** لا تتناسب مع البيانات. إذا كان لديك **سبب مشروع (legitimate reason)** لحذف outlier، مثل **إدخال خاطئ (improper data entry)**، فحذفه يحسّن الأداء | انظر القسم 2 ⬇️ |
| 4 | **Handle missing data** | **لا يمكن تجاهلها** لأن كثيراً من الخوارزميات **لا تقبل missing values**. طريقتان، **لا واحدة منهما مثالية (Neither is optimal)**: **(أ) حذف المشاهدات** الناقصة، لكنك **تفقد معلومات**. **(ب) تعويض القيم** بناءً على مشاهدات أخرى، لكن قد تفقد **سلامة البيانات (integrity)** لأنك تعمل من **افتراضات** وليس من مشاهدات فعلية. **(ج)** تغيير طريقة استخدام البيانات لتتعامل مع الـ **null values** | التحاليل الطبية تتأخر: **المزارع (cultures) 3 أيام**، و**مزارع الفيروسات أسبوعان**، و**الهرمونات والأنسجة 3–4 أسابيع**. الحل: **data reduction**، أي أخذ **المتغيرات المشتركة الكاملة**، وتصنيف المريض، ثم التحقق لاحقاً *(06:42–07:53)* |
| 5 | **Validate and QA** | في النهاية تجيب على 4 أسئلة: **هل البيانات منطقية (make sense)؟ هل تتبع قواعد مجالها؟ هل تثبت أو تنفي نظريتك أو تكشف insight؟ هل تجد trends تساعدك في نظريتك القادمة؟** | الـ **trend** تعرفه من الرسم: إذا كان الميل **موجباً** فـ **معامل ارتباط Pearson موجب**، وإذا كان **سالباً** فهو سالب *(21:15–23:17)* |

---

## 2) 🎙️ متى يُسمح بحذف الـ Outlier؟ *(16:42–20:15)* ⭐
| الحالة | القرار | مثال الدكتور |
|---|---|---|
| بيانات **رأي / استطلاع** أو **غير حساسة** | **يمكن حذفها** | استبيان عن **مصروف الأسرة الفلسطينية**: الناس بين **400 و 600 دينار**، وشخص قال **3 دينار** فخرّب الداتا، فيُحذف |
| قيمة **حقيقية لكنها متطرفة** (طبية مثلاً) | **❌ لا تحذف، بل حوّلها (transform)** | **سكر 600** والطبيعي **80–120**: قد تكون **حالة حقيقية تحتاج دراسة ومعاملة خاصة**، "بدل ما أحذفها ممكن أتسبب في وفاة" |
| **خطأ في الإدخال (data entry)** | **ارجع للسجلات وصحّح** (مسموح الحذف إذا تأكدت أنه خطأ إدخال) | نتيجة **100 كُتبت 1000**، أو طالب علامته **90 كُتبت 9**، فنرجع **للتوثيق (documentation)**: سجلات المستشفى أو الجامعة، ونعدّل |

> القاعدة: "**الحذف = فقد كبير للبيانات**". حدّد الـ outliers أولاً، ثم **حوّل**.

---

## 3) طرق تنظيف البيانات — Methods of Data Cleaning (5 طرق) ⭐⭐
| # | الطريقة | من السلايد | 🎙️ الدكتور |
|---|---|---|---|
| 1 | **Ignore the tuples** | **غير عملية (not very feasible)**: تُستخدم فقط عندما يكون في الـ tuple **عدة attributes ناقصة** | |
| 2 | **Fill the missing value** | **ليست فعالة جداً** وقد **تستهلك وقتاً**. تُعبأ **يدوياً** عادةً، أو **بمتوسط الـ attribute (attribute mean)**، أو **بالقيمة الأكثر احتمالاً (most probable value)** | اليوم **ببرامج الحاسوب** وليس يدوياً. **أشهرها Mean و Median**، و"most probable value" تعتمد **الاحتمالات المشروطة وهي أفضل** *(25:52–27:11)*. ومع **أنماط الاستبيان المتكررة** (موافق، موافق، موافق…) تُعبأ القيمة المفقودة **بنفس النمط المتكرر**، أو بمتوسط أو وسيط العمود *(24:04–25:48)* |
| 3 | **Binning method** | **سهلة الفهم**. **تنعيم (smoothing)** البيانات **المرتبة** باستخدام **القيم المحيطة بها**، وتُقسم البيانات إلى **segments متساوية الحجم** | "**أحكم على القيمة المفقودة بالقيم اللي حولها**": آخذ **قيمتين فوقها وقيمتين تحتها**، وآخذ **متوسطها** وأضعه مكانها. أقسم البيانات إلى **قطاعات متساوية** وأعبّي المفقود حسب كل قطاع. "**سهلة وسريعة**" *(27:15–29:44)* |
| 4 | **Regression** | **تنعيم** البيانات بدالة الانحدار. **Linear** فيها **متغير مستقل واحد**، و**Multiple** فيها **أكثر من متغير مستقل** | نعوّض قيمة **x** المعروفة في النموذج فنحصل على **y المفقودة** (انظر اللوح ⬇️) *(30:56–35:08)* |
| 5 | **Clustering** | تعمل على **المجموعات**: نجمّع البيانات في **clusters**، ثم **نكتشف الـ outliers**، ثم نرتب القيم المتشابهة في "group" أو "cluster" | نقسم البيانات إلى **homogeneous groups**، ونعبّي المفقود في كل cluster **بقيم الـ cluster نفسه**، و"طالما الداتا homogeneous، التعامل سهل" *(31:17–31:42)* |

### 🎙️ شرح اللوح: Regression لتعبئة القيم المفقودة *(32:04–35:08)*
```
Simple Linear Regression:    y = β₀ + β₁x₁
Multiple Regression:         y = β₀ + β₁x₁ + β₂x₂ + … + βₙxₙ
```
| الرمز | المعنى |
|---|---|
| **y** | **Dependent variable** (المتغير التابع) |
| **x₁ … xₙ** | **Independent variables** (المتغيرات المستقلة) |
| **β₀** | ما يقطعه الخط من **محور الصادات (intercept)** |
| **β₁** | **ميل** الخط المستقيم (slope) |

- **مثال:** النموذج **y = 2 + 3x₁**. إذا كانت قيمة y مفقودة لشخص ونعرف x₁ = 4، فإن **y = 2 + 3(4) = 14**، ونضعها في الخانة الفارغة.
- إذا كان الخط **صاعداً** فالميل **موجب**، وإذا كان **نازلاً** فالميل **سالب**.

![رسمة اللوح: Regression](../01-Lectures/Lect05-2026-11-08/whiteboard-regression.jpg)

---

## 4) عملية تنظيف البيانات — Process of Data Cleaning (5 خطوات)
| # | الخطوة | الفكرة |
|---|---|---|
| 1 | **Monitoring the errors** | سجّل **أين تحدث معظم الأخطاء**، فيسهل تحديد المعلومات الخاطئة أو الفاسدة، خاصة عند **الدمج مع أنظمة إدارة قائمة** |
| 2 | **Standardize the mining process** | توحيد **نقطة الإدخال (point of insertion)** لتقليل فرص **التكرار** |
| 3 | **Validate data accuracy** | تحليل البيانات والاستثمار في أدوات **تنظيف السجلات في الوقت الحقيقي (real-time)**، وأدوات تستخدم **AI** لفحص الصحة |
| 4 | **Research on data** | قبلها يجب أن تكون البيانات **standardized, validated, scrubbed for duplicates**. مصادر **طرف ثالث معتمدة (Approved & authorized)** تلتقط المعلومات من قواعد بياناتنا وتنظفها لضمان **completeness, accuracy, reliability** |
| 5 | **Communicate with the team** | إبقاء الفريق **على اطلاع (in the loop)** يساعد في تطوير العلاقة مع العملاء وإرسال **بيانات موجّهة أكثر** للعملاء المحتملين |

**🎙️ الدكتور:** في Validate accuracy يمكن استخدام **Dashboard** أو **AI**. وفي Research on data **يجب أخذ الصلاحية (permission)** للتعامل مع البيانات. *(37:24–39:13)*

> ⚠️ **لا تخلط:** **Steps** of Data Cleaning (Remove duplicates ← Fix structural ← Filter outliers ← Handle missing ← Validate & QA) ≠ **Methods** (Ignore tuples, Fill, Binning, Regression, Clustering) ≠ **Process** (Monitoring ← Standardize ← Validate accuracy ← Research ← Communicate).

---

## 5) تكامل البيانات — Data Integration

### التعريف (Slide 20)
> Data Integration is a data preprocessing technique that **combines data from multiple heterogeneous data sources into a coherent data store** and provides **a unified view** of the data. These sources may include **multiple data cubes, databases, or flat files**.

**التعريف الرسمي: ثلاثية ‹G, S, M›** ⭐
| الرمز | المعنى |
|---|---|
| **G** | **Global schema** |
| **S** | **Heterogeneous Source** of schema |
| **M** | **Mapping** between the queries of source and global schema |

### نهجان للتكامل (Slides 21–22) ⭐⭐
| | **Tight Coupling** | **Loose Coupling** |
|---|---|---|
| الفكرة | **Data warehouse** يُعامل كمكوّن **لاسترجاع المعلومات** | **واجهة (interface)** تأخذ **الاستعلام (query)** من المستخدم، وتحوّله لشكل تفهمه قاعدة البيانات المصدر، و**ترسله مباشرة** للمصادر |
| أين البيانات | تُجمع من المصادر في **مكان فعلي واحد (single physical location)** | **تبقى في قواعد البيانات المصدر الأصلية فقط** |
| الأداة | **ETL: Extraction, Transformation, Loading** | **Wrapper** لكل مصدر + **Mediated Schema "Virtual Database"** |
| 🎙️ الدكتور | البيانات من عدة مصادر مختلفة **أجمعها في مصدر واحد** بـ **ETL** *(42:05–42:27)* | "أعطيك آلية تعمل **Query**: `SELECT … WHERE …`". مثال: بيانات **شركة جوال لكل فلسطين** وأنت تبحث عن **سكان غزة**، فتكتب `WHERE` المحافظة = غزة وتأخذ الجزء المطلوب فقط *(42:30–43:17)* |

![Loose Coupling](../01-Lectures/Lect04-2026-11-04/slide21-data-integration-loose-coupling.png)

### مشاكل التكامل الثلاث — Issues in Data Integration (Slide 23) ⭐⭐
| # | المشكلة | من السلايد | 🎙️ الدكتور |
|---|---|---|---|
| 1 | **Schema Integration** | دمج **metadata** من مصادر مختلفة. مطابقة الكيانات الحقيقية من مصادر متعددة تسمى **entity identification problem** | البيانات الوصفية تأتي من عدة مصادر، فيجب **تحديد المدخلات (entity identification)**، و"أعتقد كلكم أخذتم **التطبيع الأول والثاني والثالث (1NF, 2NF, 3NF)**" *(43:22–44:02)* |
| 2 | **Redundancy** | الـ attribute يكون **redundant** إذا أمكن **اشتقاقه من attribute آخر**. عدم الاتساق في الـ attributes يسبب redundancy. **بعضها يُكشف بـ correlation analysis** | عندي **30 متغيراً**، منها **5–6 uncorrelated** مع الظاهرة (معامل ارتباط ضعيف جداً)، "**ما بحذفها، بآخذ الداتا بدون هاي المتغيرات**" *(44:07–45:00)* |
| 3 | **Detection and resolution of data value conflicts** | قيم الـ attribute من مصادر مختلفة قد **تختلف لنفس الكيان الحقيقي**. وقد يُسجَّل الـ attribute في نظام **بمستوى تجريد أقل (lower level of abstraction)** من "نفس" الـ attribute في نظام آخر | كلمة "**مرتفع**" في **مصر** قد لا تعني نفس "مرتفع" في **بريطانيا**، فيجب **توحيد المعايير** *(45:05–46:10)* |

---

## 6) 🎙️ العملي: كود Lect#1 *(46:21–52:11)*
> الشرح الكامل والمخرجات الحقيقية في [العملي 1](../03-Labs/Lab01/README.md).

ما قاله الدكتور أثناء الشرح:
- "**عشان أعمل عمليات إحصائية على أي داتا، لازم تكون DataFrame**". البيانات قد تكون في column أو list، ويجب **ربطها كلها في DataFrame**. وتنبيهه: إذا لم تكن البيانات DataFrame **لا يمكن** عمل groupby. *(46:42–46:55، 51:18)*
- الكتلة من الكود توضع **بين `#%%` و `#%%`**، فعند الضغط على Run **تُنفَّذ هذه الأكواد فقط**. *(47:12–47:33)*
- المكتبات: **numpy, pandas, statistics, matplotlib** ("**matplotlib تعطيني الرسم**"). *(47:39)*
- قرأ مخرجات `describe()`: count، mean، min (9، 15، 3)، الربيع الأول، الوسيط، الربيع الثالث 75%، max (13، 20، 11)، وقال: "**كل هاي القيم لازم نكون عارفينها عشان نقدر نتعامل مع عملية حقن البيانات**". *(48:20–49:59)*
- `groupby('Gender')` قسّم الـ TV حسب الجنس، و `get_group('f')` أخرج **الإناث وحدهن**، ثم `describe()` لهن. *(50:05–52:11)*
- "**سأضع كل الأكواد لكم**". *(51:34)*

---

## 7) أسئلة مراجعة ذاتية

**MCQ**
1. "N/A" and "Not Applicable" appearing in the same sheet is an example of:
   (a) Duplicate observations (b) Structural errors (c) Outliers (d) Missing data
2. Which data cleaning method smooths **sorted** data using the values around it and divides data into equal-size segments?
   (a) Regression (b) Clustering (c) Binning (d) Ignore the tuples
3. Linear regression has ___ independent variable(s):
   (a) zero (b) one (c) more than one (d) unlimited
4. In data integration, the triple ‹G, S, M› stands for:
   (a) Global schema, Source schema, Mapping (b) Group, Set, Model (c) Global, Server, Mining (d) Graph, Schema, Metadata
5. In which approach does the data remain only in the actual source database?
   (a) Tight coupling (b) Loose coupling (c) ETL (d) Data warehouse
6. Some redundancies can be detected by:
   (a) binning (b) correlation analysis (c) ETL (d) masking
7. The "entity identification problem" belongs to:
   (a) Redundancy (b) Schema Integration (c) Data value conflicts (d) Binning

**True / False**
8. Dropping observations with missing values is the optimal solution.
9. Tight coupling uses ETL to combine data into a single physical location.
10. (Doctor) A blood sugar value of 600 should be deleted as an outlier.

**مقالي / تطبيقي**
11. List the 5 steps of data cleaning in order.
12. Missing value in the sorted list: 12, 14, **?**, 18, 20. Fill it using the doctor's binning idea.
13. Given y = 2 + 3x₁ and x₁ = 5 for a record where y is missing, impute y.
14. When does the doctor allow deleting an outlier? Give his two examples.

<details>
<summary>الإجابات</summary>

1. **(b)**
2. **(c) Binning**
3. **(b) one**
4. **(a)**
5. **(b) Loose coupling**
6. **(b)**
7. **(b)**
8. **False**: "Neither is optimal" وتفقد معلومات.
9. **True**
10. **False**: قد تكون حالة حقيقية تحتاج دراسة، فنعمل transform ولا نحذف.
11. Remove duplicate/irrelevant observations ← Fix structural errors ← Filter unwanted outliers ← Handle missing data ← Validate and QA.
12. قيمتان فوقها (12، 14) وقيمتان تحتها (18، 20): (12 + 14 + 18 + 20) / 4 = **16**.
13. y = 2 + 3(5) = **17**.
14. مسموح: (1) في بيانات الرأي أو البيانات غير الحساسة، مثل مصروف أسرة **3 دنانير** بينما الكل بين 400 و 600. (2) في **خطأ الإدخال**، لكن الأفضل الرجوع للسجلات وتصحيحه (90 كُتبت 9). ❌ أما القيمة الطبية الحقيقية (سكر 600) فلا تُحذف.
</details>
