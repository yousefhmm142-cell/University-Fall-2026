# المحاضرة 4 — Data Collection and Preprocessing (+ أنواع البيانات)

> **المصادر:** سلايدات `Data Science Bachelor-04-11-2026.pptx` (السلايدات 1–11) + **تسجيل 05-11-2026 (64 دقيقة)** + رسمتا اللوح.
> 🎙️ = كلام الدكتور مع توقيته في الفيديو. السلايدات 12–23 (Data Cleaning و Data Integration) شُرحت في [المحاضرة 5](Lect05-Data-Cleaning-and-Integration.md).
>
> هذه بداية **الوحدة الثانية (Unit II: Data Collection and Data Pre-Processing)**.

---

## ⭐ أهم ما قاله الدكتور

| # | النقطة | التوقيت |
|---|---|---|
| 1 | **أنواع البيانات على اللوح** (القسم 4): Quantitative (Continuous / Discrete) و Qualitative (Nominal / Ordinal / Interval)، مع أمثلة كثيرة. **متوقع جداً في الامتحان.** | 48:21–56:32 |
| 2 | **"الكمبيوتر أغبى جهاز صنعه الإنسان"**: إذا رمّزت الجنس 1 = Male و 2 = Female **ولم تعرّف المتغير Nominal**، سيتعامل معه رقمياً (2 ضعف 1!) و"توَدّي التحليل في داهية". | 52:15–53:45 |
| 3 | **الإحصاء نوعان: Descriptive (وصفي) و Inference (استدلالي)**، و"**كل Inference بدو Descriptive**"، لكن البحث يمكن أن يكون Descriptive وحده. | 56:42–58:43 |
| 4 | **Pre-processing يحدث دائماً تقريباً على الـ Secondary data**، ونادراً على الـ Primary. | 05:05–05:20 |
| 5 | **ممنوع حذف القيم المفقودة**، والحل **Data Imputation** بالمتوسط أو الوسيط حسب طبيعة البيانات. | 34:54–35:54 |
| 6 | **شرط التوزيع الطبيعي: المتوسط = الوسيط**. التحويل اللوغاريتمي يجعل البيانات طبيعية (نفس مثال 10، 100، 1000). | 58:47–61:25 |
| 7 | **PCA "تعتبر الأفضل" في Data Reduction**، لكن طريقة الدكتور الخاصة هي **Cluster Analysis على المتغيرات**. | 41:37–42:00، 62:12–63:38 |
| 8 | **إذا تحققت كل الـ Assumptions، فالتحليل الإحصائي التقليدي أقوى من Machine Learning**. نلجأ لـ ML فقط عند **اختراق (violation)** الافتراضات. | 39:46–40:28 |
| 9 | **إداري:** مادة "خصائص البرمجة" **أُلغيت**، فهي اختيارية قديمة ونفس محتوى علم البيانات، و**لن تُنزَّل عليها محاضرات**. | 00:11–00:53 |

---

## 1) جمع البيانات — Data Collection

### التعريف (Slide 2)
> Data collection is the process of **collecting, measuring and analysing** different types of information using a set of **standard validated techniques**. The main objective is to gather **information-rich and reliable data**, and analyse them to make **critical business decisions**. Once collected, data goes through a rigorous process of **data cleaning and data processing**.

**طريقتان رئيسيتان:** **Primary Data Collection** و **Secondary Data Collection**.

**🎙️ الدكتور:**
- **أخطاء الإدخال** شائعة: يكتب 10 بدل 1، أو 1000 بدل 100، أو السعر بالشيكل بدل الدولار. لذلك يجب أن تكون هناك **إجراءات صارمة لدقة إدخال البيانات**. *(03:07–03:52)*

---

### 1.1 Primary Data Collection (Slide 3)
- بيانات من **تجربة مباشرة (first-hand)** ومن **المصدر الرئيسي**، و**لم تُستخدم من قبل (never been used in the past)**.
- تُعتبر عموماً **أفضل نوع بيانات في البحث (the best kind of data in research)**.
- تنقسم إلى:
  - **Quantitative** methods: عوامل **يمكن عدّها (can be counted)**،
  - **Qualitative** methods: عوامل **ليست رقمية بالضرورة**.

**🎙️ الدكتور:** *(04:17–08:38)*
- Primary = **الباحث بنفسه يجمع البيانات** ويصمم **أداته الخاصة**، مثل موظفي بنك أو محاضرين في جامعة، بأي وسيلة: مقابلة، أو استبانة، أو تلفون.
- مرتبطة **مباشرة** بـ **مشكلة البحث، والأهداف (objectives)، والعنوان، والمتغيرات** الموجودة فيه، فالباحث "**يعرف بالضبط ما يجمعه**".
- **Qualitative** = البيانات التي **نعبّر عنها بالكلام**. **Quantitative** = البيانات التي **نعبّر عنها بالأرقام**، و**تحتاج أداة قياس**.

### طرق جمع الـ Primary Data (5 طرق) — Slides 4–5
| # | الطريقة | من السلايد | 🎙️ الدكتور |
|---|---|---|---|
| 1 | **Interviews** | **طريقة مباشرة**: المُقابِل يسأل والمُقابَل يجيب. **مرونة عالية**، فالأسئلة يمكن **تعديلها وتغييرها في أي وقت** حسب الموقف | فيها أسئلة **مغلقة** (موافق، موافق بشدة، نعم، لا) وأسئلة **مفتوحة** (ما رأيك؟). يجب أن يكون هناك **تواصل بصري** ليغيّر الباحث الأسئلة ويتأكد من دقة الإجابات. مثال: شركات الجوال تتصل وتسألك عن رضاك عن خدمة *(09:19–11:26)* |
| 2 | **Observations** | الباحث يراقب الموقف ويسجّل. يُستخدم لتقييم السلوك في موقف **controlled** (الكل يعرف أنه مراقَب) أو **uncontrolled** (لا أحد يعرف) | تطورت الطرق: **كاميرات**، "و**نحن في الهندسة نتعامل أكثر مع Sensors**"، مثل قراءات **الطاقة الشمسية ساعة بساعة**، ومراقبة الطبيب للمرضى *(11:31–13:07)* |
| 3 | **Surveys & Questionnaires** | منظور **واسع** من **مجموعات كبيرة**: وجهاً لوجه، أو بالبريد، أو **على الإنترنت** لمشاركين من أي مكان في العالم | "**أشهر أدوات جمع البيانات**". اليوم **Google Forms**: لا طباعة ولا توزيع، والنتائج تصل **لحظياً** من أي مكان في العالم، مع **dashboard لكل سؤال** (dynamic) على الجوال *(13:07–14:52)* |
| 4 | **Focus Groups** | مثل المقابلة لكن مع **مجموعة يجمعها شيء مشترك**. تعطي **فهماً أفضل لماذا** تفكر مجموعة معينة بطريقة معينة | تُستخدم كثيراً **في الطب**. مثال: مجموعة تريد إنقاص وزنها، نعمل لها **Intervention (تدخّل)** بدواء أو حمية أو رياضة ونتابعها أولاً بأول، ونفهم **لماذا نقص الوزن عند مجموعة ولم ينقص عند أخرى** *(15:27–17:10)* |
| 5 | **Oral Histories** | أسئلة مثل المقابلات والـ focus groups، لكنها **معرّفة بدقة أكبر** ومرتبطة **بظاهرة واحدة (single phenomenon)**: آراء وتجارب الناس في **حدث معين شاركوا فيه** | التاريخ الشفوي "**أكثر دقة من المقابلات والـ Focus groups**" لأنه يتحدث عن **شيء محدد** *(17:13–18:15)* |

---

### 1.2 Secondary Data Collection (Slide 6)
- بيانات **جمعها شخص آخر مسبقاً**. **أرخص بكثير وأسهل** في الجمع من الـ primary.

| # | الطريقة | من السلايد | 🎙️ الدكتور |
|---|---|---|---|
| 1 | **Internet** | من **أشهر** طرق جمع الـ secondary data حالياً، مع مخزون كبير من مصادر **مجانية ومدفوعة** | **Kaggle**، و **Genetics Data Bank** (معظمها مدفوع)، و**البورصات** *(18:21–20:26)* |
| 2 | **Government Archives** | **الميزة الأهم:** البيانات **authentic and verifiable** (أصلية وقابلة للتحقق). **التحدي:** ليست **متاحة دائماً** بسهولة لعدة أسباب | **في أوروبا** الوصول للبيانات مسموح للجميع بورقة من الجامعة وبشروط (ممنوع نشر الأسماء). **في الوطن العربي** صعب جداً، "**لذلك معظم أبحاثنا على بيانات من خارج الوطن العربي**". ومن مشاكلها **الفورمات المختلفة**، وعالِم البيانات يتعامل مع كل الفورمات بـ R و Python *(20:36–23:58)* |
| 3 | **Libraries** | الباحثون يتبرعون بنسخ من أبحاثهم للمكتبات، فتجد فيها معلومات **مهمة وموثوقة** | "اليوم ما حدا صار يهتم فيها"، لأن كل شيء أصبح **online** *(24:03–24:07)* |

**🎙️ الدكتور:** *(05:05–05:20، 19:16–19:23)*
- **"دائماً المعالجة والـ Pre-processing بتصير في الـ Secondary data، ونادراً ما نعملها على الـ Primary"**، لأن الـ primary صممتها بنفسي جاهزة للتحليل.
- ميزة الـ secondary أنها **أقل تكلفة**، "**بس دير بالك، ممكن ما تلاقي كل المتغيرات اللي بدك إياها**".

### ⚠️ مقارنة سريعة
| | Primary | Secondary |
|---|---|---|
| من يجمعها | **الباحث نفسه** | **شخص آخر**، مسبقاً |
| استُخدمت قبل؟ | **لا (never been used)** | نعم |
| الجودة | **"best kind of data in research"** | قد لا تحتوي كل المتغيرات |
| التكلفة | أعلى | **أرخص وأسهل** |
| Pre-processing | نادراً | **دائماً تقريباً** |
| أمثلة | Interviews, Observations, Surveys, Focus Groups, Oral Histories | Internet, Government Archives, Libraries |

---

## 2) المعالجة المسبقة — Data Preprocessing

### التعريف (Slide 7)
> Data preprocessing, **a component of data preparation**, describes any type of processing performed on **raw data** to prepare it for **another data processing procedure**.
> It transforms data into a format that is more easily and effectively processed in **data mining, machine learning** and other data science tasks. The techniques are generally used at **the earliest stages** of the ML and AI development pipeline to ensure **accurate results**.

**🎙️ أمثلة الدكتور (مهمة):**
- **📌 جامعة الأزهر بثلاثة فروع:** طالب يداوم في غزة وفي خانيونس، فقد تظهر له علامات في الفرعين، وهذا **تكرار (duplication)**. لذلك نعمل pre-processing قبل إرسال البيانات إلى **السيرفر الرئيسي** لتكون **clean**. *(25:16–26:15)*
- **📌 صيدليات مرتبطة بمخزن رئيسي:** dashboard يربط الصيدليات بقاعدة البيانات، ومدير قواعد البيانات يزوّدها بالدواء **قبل أن تصل للخط الأحمر**. *(26:25–27:19)*
- **📌 ماكدونالدز بآلاف الفروع:** نفس الساندويش وزنه **بالباوند** في أمريكا وبريطانيا، و**بالأوقية**، و**بالجرام** في مصر، والسعر **بالدولار والجنيه والريال**. لكي تحسب **متوسط العمود** أو الأرباح، يجب **تحويل (transform) العمود كله لوحدة واحدة**، وإلا يكون المتوسط **خطأ**. *(28:14–31:07)*

### أدوات وطرق الـ Preprocessing (6) — Slide 8 ⭐
| # | الطريقة | التعريف حرفياً | 🎙️ الدكتور |
|---|---|---|---|
| 1 | **Sampling** | selects a **representative subset** from a large population of data | نأخذ **sample** من المجتمع ونعمّم نتائجها عليه *(33:04–33:29)* |
| 2 | **Transformation** | manipulates raw data to produce **a single input** | تحويل البيانات من بيانات فيها مشاكل إلى بيانات خالية منها *(33:33–34:09)* |
| 3 | **Denoising** | **removes noise** from data | |
| 4 | **Imputation** | **synthesizes statistically relevant data for missing values** | **ممنوع حذف القيمة المفقودة**: قد تكون تحليلاً طبياً نتيجته بعد شهر، والمريض دفع 2300$! نعوّضها **بالمتوسط أو الوسيط** حسب طبيعة البيانات *(34:54–35:54)* |
| 5 | **Normalization** | **organizes data for more efficient access** | تحويل البيانات إلى **normal distribution** (مثل **Z**)، أو بـ transform مثل **log** *(36:03–36:28)* |
| 6 | **Feature extraction** | pulls out a **relevant feature subset** that is significant in a particular context | استخراج جزء من البيانات حسب طبيعة المهمة والـ features المطلوبة *(37:00)* |

### الخطوات الرئيسية للـ Preprocessing (6 خطوات) — Slides 9–10 ⭐⭐
| # | الخطوة | الفكرة من السلايد | 🎙️ الدكتور |
|---|---|---|---|
| 1 | **Data profiling** | **فحص وتحليل ومراجعة** البيانات لجمع **إحصاءات عن جودتها**. يبدأ بـ **survey** للبيانات الموجودة وخصائصها. يحدد الـ data scientists البيانات **المرتبطة بالمشكلة**، ويجردون **الخصائص المهمة**، ويضعون **فرضية (hypothesis)** للـ features المفيدة | تقييم جودة البيانات **بمعايير إحصائية**، ويجب أن تكون **مرتبطة بمشكلة البحث** *(37:48–39:19)* |
| 2 | **Data cleansing** | إيجاد **أسهل طريقة** لإصلاح مشاكل الجودة: **حذف البيانات السيئة**، و**تعبئة البيانات المفقودة**، والتأكد أن البيانات مناسبة لـ **feature engineering** | "بدي أحدد البيانات السيئة وأتعامل معها، وأعبّي المفقودة" *(40:48–41:21)* |
| 3 | **Data reduction** | البيانات الخام فيها **بيانات مكررة (redundant)** أو غير مرتبطة بالمهمة. تُستخدم تقنيات مثل **Principal Component Analysis (PCA)** لتحويلها لشكل **أبسط** | تقليص **عدد المتغيرات بدون فقدان معلومات**. "**PCA تعتبر الأفضل**". (وطريقته الخاصة في القسم 3) *(41:37–42:00)* |
| 4 | **Data transformation** | تنظيم البيانات لتخدم الهدف: **structuring unstructured data**، و**دمج المتغيرات البارزة**، و**تحديد النطاقات المهمة** | **Structured data** = أي بيانات تستطيع إدخالها بجملة **SQL**، وما عداها **unstructured** *(45:03–45:17)* |
| 5 | **Data enrichment** | تطبيق **feature engineering libraries** لعمل التحويلات المطلوبة، والنتيجة بيانات توازن بين **وقت التدريب** و**الحوسبة المطلوبة (compute)** | البيانات يجب أن تكون **غنية** ونستفيد منها بالمكتبات *(46:01–46:54)* |
| 6 | **Data validation** | تُقسم البيانات **مجموعتين**: الأولى لـ **تدريب (train)** نموذج ML أو DL، والثانية **testing data** لقياس **الدقة (accuracy) والمتانة (robustness)** | عادةً **80% training و 20% testing**. أبني الموديل من الـ training، وأطبقه على الـ 20%، وأقارن **actual** مع **predicted**. "**أفضل موديل هو اللي بيعطيني أقل أخطاء**" *(47:07–47:58)* |

> 🎯 **حفظ الترتيب:** **P**rofiling ← **C**leansing ← **R**eduction ← **T**ransformation ← **E**nrichment ← **V**alidation

### مخطط الـ Data Preprocessing (Slide 11)
أربعة مكونات حول **Data Preprocessing**:
**Data Cleaning ← Data Integration ← Data Transformation ← Data Reduction (or Dimension Reduction)**

![Data Preprocessing](../01-Lectures/Lect04-2026-11-04/slide11-data-preprocessing.png)

---

## 3) 🎙️ كلام الدكتور: ML أم الإحصاء التقليدي؟ وطريقته في Data Reduction

### متى Machine Learning؟ *(39:40–40:37)*
- "**لو كانت كل الـ Assumptions موجودة في البيانات، التحليل التقليدي أقوى من الـ Machine Learning**".
- "أنا برجع للـ ML في الحالات اللي الـ Assumptions **بصير فيها violation**، وما تنطبق كل شروط الافتراضات على البيانات".
- في ML نأخذ **80% training** و **20% للتنبؤ (testing)**.

### طريقة الدكتور في Data Reduction: Cluster Analysis على المتغيرات *(62:12–63:38)*
1. نعمل **Cluster Analysis للمتغيرات** (وليس للمشاهدات)، فتتجمع المتغيرات المتشابهة في clusters، والمتغيرات داخل كل cluster **متجانسة (homogeneous)**.
2. **نأخذ متغيراً واحداً من كل cluster** بدل كل متغيراته، "فايدة الواحد زي فايدة الثلاثة".
3. **مثال طبي:** cluster فيه 3 تحاليل، أحدها نتيجته بعد **شهر** والآخر بعد **يوم**، فنأخذ تحليل اليوم ونستغني عن تحليل الشهر **دون خسارة معلومات**.
4. بدل التعامل مع 3 + 5 + 8 متغيرات، أتعامل مع 3 فقط (واحد من كل cluster).

---

## 4) 🎙️ شرح اللوح: أنواع البيانات — Data Types *(48:21–56:32)* ⭐⭐⭐

```
                           Data
              ┌─────────────┴─────────────┐
        Quantitative                 Qualitative
        (بالأرقام)                    (بالكلام)
        ┌─────┴─────┐          ┌──────────┼──────────┐
   Continuous    Discrete    Nominal    Ordinal    Interval
```

![أنواع البيانات والإحصاء](../01-Lectures/Lect04-2026-11-04/whiteboard-data-types-statistics.jpg)

### Quantitative (كمّي): نعبّر عنه **بالأرقام**، ويحتاج غالباً **أداة قياس**
| النوع | التعريف | مثال الدكتور |
|---|---|---|
| **Continuous** (متصل) | **بين أي قيمتين توجد قيم لا نهائية** | **الوزن**: 70، 70.1، 70.2… حتى 71 |
| **Discrete** (منفصل) | **لا توجد قيم بين القيمتين**، ونحصل عليه **بالعدّ** أو **بتقريب الـ continuous** | **عدد الطلاب** في القاعة، و**عدد الكتب** في حقيبتك (بين 2 و 3 لا يوجد شيء). وتقريب الوزن: 70.1 تصبح 70، و 70.9 تصبح 71 |

### Qualitative (نوعي): نعبّر عنه **بالكلام**
| النوع | التعريف | مثال الدكتور |
|---|---|---|
| **Nominal** (اسمي) | كلمات **بدون ترتيب** | رجل / امرأة، ناجح / راسب، لون الشعر (أسود، أبيض، خمري) |
| **Ordinal** (ترتيبي) | فيه **أفضلية / ترتيب**: الأول أفضل من الثاني أفضل من الثالث، **لكن ممنوع المقارنة بين المجموعات** | طويل / متوسط / قصير. ⚠️ "أطول شعر عند الطلاب قد يكون قصيراً جداً مقارنة بالطالبات"، فلا نقارن بين المجموعتين |
| **Interval** (فئات) | **فئات بمدى (ranges)** | **معدلك الجامعي**: امتياز 90–100، جيد جداً 80–أقل من 90، جيد 70–أقل من 80. وطول الشعر بفئات: 0–10، 10–20، 20–30 |

### 📌 مثال الشعر (يجمع كل الأنواع!) *(55:28–56:06)*
| طريقة وصف الشعر | النوع |
|---|---|
| طوله بالمتر أو بالميكروسكوب | **Continuous** |
| طوله مقرّباً | **Discrete** |
| مصبوغ / غير مصبوغ، أسود / أبيض / خمري | **Nominal** |
| طويل / متوسط / قصير | **Ordinal** |
| فئات 0–10، 10–20، 20–30 | **Interval** |

### ⚠️ "الكمبيوتر أغبى جهاز صنعه الإنسان" *(52:15–53:56)*
- نرمّز الجنس: **1 = Male، 2 = Female**.
- إذا **لم تعرّف المتغير Nominal**، سيتعامل الكمبيوتر معه **رقمياً**: الواحد نصف الاثنين، والاثنين ضعف الواحد، وواحد زائد اثنين يساوي ثلاثة!
- **إذا عرّفته Nominal** تختفي القيمة العددية للأرقام، فتصبح **مجرد رموز** مثل A و B و C، لا تُجمع ولا تُطرح.
- **التسميات تختلف بين البرامج والمفهوم واحد:** Nominal قد يسمى **character**، و Continuous قد يسمى **float**، و Discrete قد يسمى **integer** (عدد صحيح).

> 📝 **ملاحظة أكاديمية:** في التصنيف الإحصائي المعتاد (Stevens) يُعتبر **Interval** مقياساً **كمّياً**. لكن الدكتور وضعه تحت **Qualitative** بمعنى **الفئات** (مثل تقديرات المعدل). **في الامتحان التزم بتقسيم الدكتور.**

---

## 5) 🎙️ شرح اللوح: نوعا الإحصاء — Descriptive vs Inference *(56:42–58:43)*
| | **Descriptive (وصفي)** | **Inference (استدلالي)** |
|---|---|---|
| ماذا يفعل | **يصف ويفسّر** ما أمامي، و"أنا كباحث ما إلي رأي كثير" | **يقارن ويستدل** |
| مثال الدكتور | كم طالباً في القاعة؟ ما نسبتهم؟ كم من كل منطقة؟ | **مقارنة الطلاب والطالبات من حيث العلامات** (العلامات Quantitative، والجنس Qualitative) |
| في الرسمة | مرتبط بالـ **Qualitative** | مرتبط بالـ **Quantitative** |

- **قاعدة:** "**ممكن البحث يكون Descriptive لحاله، لكن كل Inference بدو Descriptive**".

---

## 6) 🎙️ شرح اللوح: التحويل اللوغاريتمي والتوزيع الطبيعي *(58:47–61:25)*
| X | log₁₀(X) |
|---|---|
| 10 | 1 |
| 100 | 2 |
| 1000 | 3 |
| x̄ = 1110 / 3 = **370** | x̄ = **2** |
| M (Median) = **100** | M = **2** |
| x̄ ≠ M، إذن **not normal distribution** | x̄ = M، إذن **normal distribution** ✅ |

- **"من شرط الـ normal distribution أن يكون الـ Mean = Median"**.
- ⚠️ الدكتور كتب على اللوح **x̄ = 337**، وهذا **خطأ حسابي**: 1110 ÷ 3 = **370** (وهي القيمة التي كتبها في محاضرة 22-10). في الامتحان احسبها بنفسك.

![رسمة اللوح: التحويل اللوغاريتمي](../01-Lectures/Lect04-2026-11-04/whiteboard-log-normal.jpg)

---

## 7) أسئلة مراجعة ذاتية

**MCQ**
1. Data that "has never been used in the past" and is "the best kind of data in research" is:
   (a) Secondary (b) Primary (c) Archived (d) Synthetic
2. The most important advantage of government archives is that the data is:
   (a) free (b) always available (c) authentic and verifiable (d) in one format
3. Which primary method gives a better understanding of **why** a certain group thinks in a particular way?
   (a) Interviews (b) Observations (c) Focus Groups (d) Surveys
4. Which preprocessing method "synthesizes statistically relevant data for missing values"?
   (a) Sampling (b) Imputation (c) Denoising (d) Normalization
5. Which data reduction technique is mentioned in the slides?
   (a) K-means (b) Principal Component Analysis (c) Logistic Regression (d) Binning
6. In data validation, the data is split into:
   (a) one set (b) two sets: training and testing (c) three sets (d) clusters
7. Number of books in your bag is:
   (a) Continuous (b) Discrete (c) Nominal (d) Ordinal
8. Hair described as long / medium / short is:
   (a) Nominal (b) Ordinal (c) Interval (d) Continuous

**True / False**
9. Secondary data is more expensive than primary data.
10. Observation can be controlled or uncontrolled.
11. In ordinal data we can compare between different groups.
12. (Doctor) Every inferential study needs descriptive statistics.

**مقالي**
13. Explain with the McDonald's example why transformation is needed before computing the column mean.
14. Gender was coded 1 = Male, 2 = Female. What happens if the variable is not defined as nominal?
15. X = 10, 100, 1000. Is it normally distributed? Explain and fix it.
16. List the six key steps in data preprocessing in order.

<details>
<summary>الإجابات</summary>

1. **(b)**
2. **(c)**
3. **(c)**
4. **(b)**
5. **(b)**
6. **(b)**
7. **(b) Discrete**، لأنه بالعدّ ولا توجد قيم بين 2 و 3.
8. **(b) Ordinal**
9. **False**: الـ Secondary "much more inexpensive".
10. **True**
11. **False**: حسب الدكتور، ممنوع المقارنة بين المجموعات في الـ Ordinal.
12. **True**: "كل Inference بدو Descriptive".
13. نفس الساندويش وزنه بالباوند والأوقية والجرام، وسعره بالدولار والجنيه والريال. إذا حسبنا المتوسط مباشرة فهو **خطأ**، لذلك نحوّل العمود كله لوحدة واحدة أولاً.
14. سيتعامل معه الكمبيوتر **رقمياً** (2 ضعف 1، و 1+2=3)، فيفسد التحليل. أما إذا عُرّف **Nominal** فالأرقام تصبح رموزاً بلا قيمة عددية.
15. لا، لأن المتوسط **370** والوسيط **100** (والشرط Mean = Median). بعد log₁₀ تصبح القيم 1، 2، 3، والمتوسط = الوسيط = 2، فتصبح normal.
16. Data profiling ← Data cleansing ← Data reduction ← Data transformation ← Data enrichment ← Data validation.
</details>
