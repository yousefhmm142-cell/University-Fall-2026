# المحاضرة 2 — Stages in a Data Science Project + Applications

> **المصادر:** تسجيل **Part 2** (22-10-2026، 49 دقيقة) + السلايدات كما ظهرت على الشاشة في التسجيل.
> 🎙️ = كلام الدكتور مع توقيته في فيديو Part 2.
>
> ⏳ **ناقص:** تسجيل **Part 1** وملف السلايدات `Data science-Bachelor-21-10-2026.pptx` لم يصلا بعد. Part 1 يغطي غالباً **Defining a problem** و**Data processing** وبداية **Modelling**. سيُضاف هنا عند وصولهما.

---

## ⭐ أهم ما قاله الدكتور في Part 2

| # | النقطة | التوقيت |
|---|---|---|
| 1 | **"كل شيء جيد له علاقة بالصياغة الجيدة لمشكلة البحث"**. جودة النموذج والتقييم ودقة النتائج كلها مرتبطة بـ **Problem Formulation**. كررها أكثر من مرة. | 00:45، 03:44–03:54 |
| 2 | **Reliability** = إذا أعدت نفس النموذج على نفس البيانات يعطي **نفس النتيجة** كل مرة. وإذا تغيّرت النتيجة فالنموذج **non-reliable**، وقد يكون جاء **بالصدفة**. | 04:27–05:00، 13:20 |
| 3 | **"لا يوجد شيء اسمه حذف بيانات"**. الـ Missing Value تُعالج بـ **Data Imputation** (تقدير القيمة المفقودة) أو بـ **reducing variables**. | 05:24–07:28 |
| 4 | كعالِم بيانات **ليس دورك أن تقول للكمبيوتر "اطلعه" وخلاص**. المطلوب أن تقدم **عدة نماذج** وتقيّمها **بعدة معايير**، ثم **تشرح وتبرر** لماذا تفضّل نموذجاً على آخر. | 02:05–02:55 |
| 5 | أسهل معيار تقييم هو **R²**: **كلما كان أكبر كان النموذج أفضل**. وهناك أيضاً **MSE** ومعايير أخرى، وسنأخذها كلها في محاضرات **Linear Regression**. | 01:06–01:57 |
| 6 | **طريقة دلفي (Delphi Method)**: عرض النموذج على **خبراء** المجال وإجراء تعديلات ليصبح واقعياً قبل/أثناء الـ Deployment. | 09:16–11:55 |
| 7 | **Logistic Regression** على اللوح (الشرح في القسم 4). قال: "**هذا أفضل نموذج حعطيكم إياه، والعملي حنشرحه**". | 30:35–33:10 |
| 8 | **"انتبه: Machine Learning علم من علم البيانات"**، أي أن ML **فرع من** Data Science. | 36:12 |
| 9 | **علم البيانات نشأ في الأمور الطبية**، وأول استخداماته كانت طبية. كررها 3 مرات. | 05:33، 15:21، 42:54 |

---

## 1) مراحل مشروع علم البيانات — Stages in a Data Science Project

### الفكرة ببساطة
المشروع يمشي كالآتي: **حدد المشكلة ← جهّز البيانات ← ابنِ النموذج ← قيّمه ← انشره**.
ولا يمشي في خط مستقيم، فيمكنك **الرجوع لأي خطوة سابقة**.

### المخطط (Diagram) كما في السلايد
```
   ┌──► Defining a problem ◄──────────┐
   │           ▼                      │
   ├──► Data processing ◄──────┐      │
   │           ▼               │      │
   ├──►     Modelling  ◄──┐    │      │
   │           ▼          │    │      │
   │       Evaluation ────┴────┴──────┘   ← من Evaluation يمكن الرجوع لأي مرحلة
   │           ▼
   └─── Deploying to production
```

### 🎙️ شرح الدكتور للمخطط *(13:35–15:02)*
1. أول خطوة: **التعامل مع المشكلة (Defining a problem)**.
2. ثم **معالجة البيانات (Data processing)**.
3. أخرج منها **نماذج**، وأضعها **تحت الاختبار**.
4. إذا فشل النموذج، **أرجع وأعيد صياغة المشكلة**، "لأنه قد تكون المشكلة في صياغة الـ problem".
5. في **Evaluation** "**ممكن أرجع لأي خطوة من الخطوات السابقة**".
6. في **Deployment** قد أجري "**جراحات طفيفة**" على النموذج، كما في **Support Vector Machine** حيث نعدّل لنحصل على **أقل الأخطاء**.

### ⚠️ لا تخلط بين مفهومين!
| | **Data Science Lifecycle** (محاضرة 1) | **Stages in a DS Project** (محاضرة 2) |
|---|---|---|
| المراحل | Capture → Maintain → Process → Analyze → Communicate | Defining a problem → Data processing → Modelling → Evaluation → Deploying to production |
| العدد | 5 | 5 |

السؤال قد يعطيك مراحل من القائمتين ويطلب تمييزها، فاحفظ كل قائمة منفصلة.

---

### 1.1 Defining a problem ⏳ و 1.2 Data processing ⏳
> هذان الجزءان في **Part 1** الذي لم يصلني بعد.

🎙️ ما ذكره الدكتور منهما في بداية Part 2 كتذكير:
- **صياغة مشكلة البحث (research problem)**: كلما حسّنتها، وصلت لنتائج أفضل في المشروع. *(00:45)*
- في Data processing تتأكد أن الـ dataset **ليس فيها outliers أو missing values**، "زي ما حكيت في الجزء اللي قبل هذا". *(05:14)*

---

### 1.3 Modelling

**من السلايد:**
- **"often the most fun and exciting part"** من المشروع.
- شكل النموذج يعتمد **أولاً** على **ما هي المشكلة وكيف عرّفت النجاح في الخطوة الأولى**، و**ثانياً** على **كيف عالجت البيانات**.
- ⚠️ للأسف، هذه غالباً المرحلة التي **تأخذ أقل وقت (the least amount of time)** في المشروع، خصوصاً مع وجود frameworks و libraries جاهزة مثل **sklearn, statsmodels, tensorflow**.
- طريقة النمذجة **تُختار مسبقاً في مرحلة Defining a problem**، وقد تكون: **simple graphical exploration, regression, classification, clustering**.

**🎙️ الدكتور:**
- النموذج يُعبَّر عنه **رياضياً**: **Y = β₀ + β₁X₁ + β₂X₂ + …** حتى عدد المتغيرات. *(00:17–00:30)*
- كلما دخلت **المتغيرات المناسبة** في النموذج، كان النموذج أفضل. *(00:36)*

> 🎯 **فخ:** "the most fun" لا يعني "the longest". Modelling هي **الأمتع** لكنها **الأقل وقتاً**.

---

### 1.4 Evaluation

**من السلايد:**
- بعد بناء النماذج يجب أن تعرف **كيف تقيّمها**. وهذا يعود إلى **مرحلة صياغة المشكلة (problem formulation)** التي **عرّفت فيها مقياس النجاح (measure of success)**.
- "**one of the most important stages**".
- حسب معالجتك للبيانات، قد يكون لديك **holdout dataset** أو **testing data set** لتقييم النموذج.
- الهدف: معرفة أداء النموذج من ناحيتين: **accuracy and reliability**.

**🎙️ الدكتور:**
- **R² (مربع معامل الارتباط)**: الأكبر هو الأفضل. وهناك **MSE** ومعايير أخرى، وسنأخذها في Linear Regression. *(01:06–01:57)*
- تبني **عدة نماذج لنفس البيانات بطرق مختلفة**، وتقيّم كلاً منها. قد يكون نموذج أفضل في معيار وأسوأ في معيار آخر، و**عليك أن تبرر اختيارك علمياً**. *(01:23–02:55)*
- **Accuracy** = الدقة. **Reliability** = نفس النتيجة عند تكرار التحليل على نفس البيانات. *(04:27–05:00)*
- **📌 مثال المريض والـ Missing Value (مهم):** *(05:24–07:54)*
  - مريض أجرى تحاليل كثيرة كلفت عشرات أو مئات الدولارات، وتحليل واحد نتيجته تحتاج **شهراً**.
  - هل نلغي كل تحاليله وننتظر؟ **لا**، فـ "لا يوجد شيء اسمه حذف بيانات".
  - الحل الأول: **Data Imputation**، أي **تقدير القيمة المفقودة** وإكمال التقييم، ثم نتحقق عندما تظهر النتيجة الحقيقية.
  - الحل الثاني: **reduce the variables**، أي الاستغناء عن المتغير الناقص والعمل بالباقي.
  - **لماذا؟** في السرطانات والأمراض سريعة الوفاة **الوقت عامل حاسم**. نصنّف المريض إلى **Class 1 أو 2 أو 3 أو 4**، ولكل صنف **بروتوكول علاج**.

---

### 1.5 Deployment

**من السلايد:**
بعد أن تقيّم النموذج **بشكل قوي (robustly)** وتكون **راضياً عن النتائج**، تنشره في **production**. وقد يعني ذلك أحد ثلاثة أشياء:
1. استخدام **insights** النموذج لعمل **تغييرات في البيزنس**.
2. استخدام النموذج **للتحقق مما إذا كانت التغييرات التي أُجريت ناجحة**.
3. نشر النموذج في مكان ما **ليستقبل ويقيّم live data باستمرار**.

**🎙️ الدكتور:**
- تنشر عندما تتأكد تماماً أنه "**لا يوجد أفضل منه**". *(08:17–08:33)*
- **📌 طريقة دلفي (Delphi Method):** *(08:57–12:25)*
  - نعرض النموذج على **الخبراء**. في الطب يقيّم الطبيب الحالة بناءً على **النموذج + خبرته الشخصية**، وفي البيزنس نجلس مع خبراء المجال ونجري تعديلات تجعل النموذج **واقعياً وقابلاً للتنفيذ**.
  - **مثال الدوري الإسباني:** متعاقد مع **Microsoft** لتحليل البيانات. يظهر على الشاشة سهم باحتمال وصول الكرة للهدف. من حدد هذه النسب؟ **ليس الكمبيوتر**، بل **خبراء ولاعبون دوليون سابقون**، حسب صفات اللاعب الذي يسدد واتجاه التسديدة واللاعب المستقبِل. تتغير النتيجة إذا تغيّر أي منهم.
  - **Heat Map (الخارطة الحرارية):** تقيس أداء اللاعب وأماكن نشاطه، وهي مبنية على نفس طريقة دلفي. اللاعبون يلبسون **sensors**، والجهاز الفني يعرف أن اللاعب قد يُصاب بعد عدد معين من الخطوات فيخرجه.

---

## 2) تطبيقات علم البيانات — Applications (12 تطبيقاً)

| # | المجال | من السلايد | 🎙️ مثال الدكتور |
|---|---|---|---|
| 1 | **Search Engines** | "**The most useful** application". Google, Yahoo, Safari, Firefox. هدفه جعل البحث **أسرع** | أثناء الكتابة على Google يعطيك **تكملات وخيارات** *(15:28)* |
| 2 | **Transport** | **Driverless Cars** تقلل **عدد الحوادث**. الـ training data تُغذّى للخوارزمية: **حدود السرعة** في Highway و Busy Streets و Narrow Roads، وكيفية التصرف في المواقف المختلفة | **Tesla**: تقلل الوفيات، مبرمجة لتبعد مسافة عن أي خطر، ومربوطة **بالأحوال الجوية** *(16:48–19:02)* |
| 3 | **Finance** | مشاكل **fraud** و **risk of losses**، فتحتاج **أتمتة risk of loss analysis** لاتخاذ قرارات استراتيجية، وتستخدم Analytics tools **للتنبؤ بالمستقبل**. **Stock Market**: تفحص **السلوك السابق ببيانات سابقة** للتنبؤ بالنتيجة المستقبلية | **Dashboard** لكل قسم يصل **لجوال المدير** تلقائياً، و**KPI** لكل موظف يحتفظ بالأفضل ويستبدل الأقل كفاءة *(20:24–21:23)* |
| 4 | **E-Commerce** | Amazon و Flipkart: **personalized recommendations**، واقتراحات حسب **بياناتك السابقة** و most bought, most rated, most searched | مقارنة نفس المنتج بأسعار مختلفة ومكان أقرب. توصيل Amazon **بطائرة بدون طيار** عبر **GPS** من أقرب مخزن *(24:16–25:47)* |
| 5 | **Health Care** | "data science act as a **boon**": **Detecting Tumor · Drug discoveries · Medical Image Analysis · Virtual Medical Bots · Genetics and Genomics · Predictive Modeling for Diagnosis** | "هي أصلاً عُملت لهذا المجال". مثال Microarray (أحمر = سرطان، أخضر = سليم، مع **noise**) *(27:33–30:30)* |
| 6 | **Image Recognition** | Facebook **auto-tagging**: يحلل صور **أصدقائك**، وإذا تطابق وجه مع profile شخص آخر يقترح الـ tag. يتم **بمساعدة ML و Data Science** | صور الأشعة، face detection، object detection. مثال **الكسر** وتمييز **السيارة المُصلَحة** بعد حادث *(33:20–37:27)* |
| 7 | **Targeting Recommendation** | "**the most important** application". أي شيء تبحث عنه ترى منشورات عنه **في كل مكان**. مثال: بحثت عن موبايل ثم قررت الشراء offline، فتظهر لك إعلانات الشركات التي **تدفع للإعلان** في كل مكان، فتشتري **online** | Google يكمل "دنيا…"، وإغراءات السعر والتوصيل والضمان *(37:38–39:28)* |
| 8 | **Airline Routing Planning** | **التنبؤ بتأخير الرحلات (predict flight delays)**، وقرار **رحلة مباشرة أم توقف (halt)**، مثل Delhi → U.S.A | قارن الشركات بالسعر **والتأخيرات**. الترانزيت أرخص من الرحلة المباشرة *(39:34–42:08)* |
| 9 | **Gaming** | ألعاب ضد **Computer Opponent**: بمساعدة **past data** يحسّن الكمبيوتر **أداءه** (ML). مثل Chess و EA Sports | *(42:22)* |
| 10 | **Medicine & Drug Development** | تطوير الدواء صعب ويستهلك وقتاً ومالاً. Data Science **يتنبأ بنسبة النجاح** بناءً على **biological data**، ويتوقع تفاعل الدواء مع جسم الإنسان **without lab experiments** | **Simulation** على الكمبيوتر قبل التجربة على الإنسان أو الحيوان: الامتصاص، الوزن الجزيئي، التفاعل مع حمض المعدة HCl (حرارة 70–80°م). **دقة البيانات البيولوجية = دقة نتائج المحاكاة**، "مهم جداً" *(43:34–45:57)* |
| 11 | **Delivery Logistics** | DHL و FedEx: **أفضل مسار** للشحن، و**أفضل وقت** للتوصيل، و**أفضل وسيلة نقل** | أقرب مخزن لك، أو أقرب طائرة للشركة، فلكل من FedEx و DHL شركة طيران خاصة *(46:02–47:33)* |
| 12 | **Autocomplete** | تكتب أحرفاً قليلة فيُكمل السطر. مثل **Google Mail** عند كتابة رسالة رسمية، وفي Search Engines و Social Media | ⚠️ "انتبه": التصحيح التلقائي في الجوال قد يكون **خطأ**، وإكمال الإيميل قد يختار **شخصاً آخر** بنفس الحرف الأول *(47:37–48:45)* |

### ⚠️ فخ امتحاني مضمون
| العبارة في السلايد | التطبيق |
|---|---|
| "**the most useful** application of Data Science" | **Search Engines** |
| "**the most important** application of Data Science" | **Targeting Recommendation** |

> 📝 **ملاحظة على السلايد:** Safari و Firefox **متصفحات (browsers)** وليست محركات بحث. لكن السلايد يذكرها هكذا، فلا تعترض في الامتحان.

---

## 3) 🎙️ أدوات البرمجة: متى R ومتى Python ومتى MATLAB؟
| الأداة | رأي الدكتور | التوقيت |
|---|---|---|
| **R** | **الأقوى في تحليل الألوان** (Microarray وصور الأورام)، يتعامل مع **256 لوناً** بشكل **مستقل عن كرت الشاشة** | 28:10–30:09 |
| **Python** | يعتمد على **كرت الشاشة** في الألوان | 28:15، 28:56 |
| **MATLAB** | **أفضل في Image Recognition** لأنه يعطي **مصفوفة من القيم (matrix)** وليس خطوطاً. في مثال الكسر: نأخذ **2 سم قبل الكسر و 2 سم بعده** ونقارن المصفوفتين، بينما R و Python قد "يخدعوني" لأنهما يتعاملان مع العظم كخطوط مستقيمة، وبعض العظام فيها تقوّس طبيعي | 33:35–34:56 |
| **Power BI** | الأفضل للـ **Dashboard و KPI**. **مدفوع**: 20$ شهرياً (240$ في السنة)، أو 200$ للاشتراك السنوي، أي **توفير 40$**. البيانات توضع على موقع مستأجر، فأي تحديث **يظهر تلقائياً on time** على جوال المدير. أما Excel و R و Python فتحتاج **تحديثاً يدوياً** كل مرة | 21:34–23:25 |

---

## 4) 🎙️ شرح اللوح: Logistic Regression *(30:35–33:10)*

```
 Y
 1 │  ● ● ● ● ●━━━━━━━━   ← مريض (1)
   │          ╱
0.5├─────────╱──────────   ← خط العتبة (threshold)
   │       ╱
 0 │● ● ● ●━━━━━━━━━━━━   ← سليم (0)
   └─────────────────────── X
```
- Logistic Regression هو **انحدار عادي**، لكن الفرق في **Y**: يأخذ قيمتين فقط، **Yes / No**، أي **1 = مريض** و **0 = سليم**.
- **بدل الخط المستقيم نرسم منحنى** على شكل S، وهو الـ **Logit**.
- نأخذ القيمة **0.5** ونرسم خطاً: من هم **تحته** سليمون، ومن هم **فوقه** مرضى.
- **المنطقة على المنحنى** (بين السليم والمريض) هي **منطقة التنبؤ (predicted)**: الشخص فيها **"في طريقه إلى المرض"**، مثل السكري، فنتنبأ بحالته قبل أن يمرض.
- قال الدكتور: "**هذا أفضل نموذج حعطيكوا إياه، والعملي حنشرحه**"، **فتوقّع أن يأتي في العملي.**

---

## 5) أسئلة مراجعة ذاتية

**MCQ**
1. Which application is described as "the most useful application of Data Science"?
   (a) Targeting Recommendation (b) Search Engines (c) Health Care (d) E-Commerce
2. Which application is described as "the most important application of Data Science"?
   (a) Search Engines (b) Autocomplete (c) Targeting Recommendation (d) Image Recognition
3. Which stage is "often the most fun and exciting part" but takes "the least amount of time"?
   (a) Defining a problem (b) Data processing (c) Modelling (d) Deployment
4. In the Evaluation stage, the model performance is measured in terms of:
   (a) speed and cost (b) accuracy and reliability (c) size and complexity (d) R and Python
5. The method of modelling (regression, classification, clustering…) is selected in which stage?
   (a) Defining a problem (b) Modelling (c) Evaluation (d) Deployment
6. Which is the correct order of the stages of a data science project?
   (a) Capture → Maintain → Process → Analyze → Communicate
   (b) Defining a problem → Data processing → Modelling → Evaluation → Deploying to production
   (c) Data processing → Defining a problem → Modelling → Deployment → Evaluation
   (d) Modelling → Evaluation → Data processing → Deployment → Defining a problem
7. In Logistic Regression, the dependent variable Y:
   (a) is continuous (b) takes two values (yes/no, 0/1) (c) takes any integer (d) is always 0.5

**True / False**
8. Modelling usually takes the largest amount of time in a data science project.
9. A model is reliable if repeating it on the same data gives the same result.
10. Predicting flight delays is an application of data science in the Airline sector.
11. In Drug Development, data science can forecast how a drug will react in the human body without lab experiments.

**🎙️ أسئلة من كلام الدكتور**
12. A patient's lab test result is missing and takes a month. What does the doctor say we should do instead of deleting the data?
13. What is the Delphi method? Give the doctor's example.
14. Why does the doctor prefer MATLAB over R/Python for image recognition?

<details>
<summary>الإجابات (حاول أولاً)</summary>

1. **(b) Search Engines**.
2. **(c) Targeting Recommendation**. هذا هو الفخ بين "useful" و "important".
3. **(c) Modelling**.
4. **(b) accuracy and reliability**.
5. **(a) Defining a problem**. السلايد: "You should have selected the method … in the defining a problem stage".
6. **(b)**. أما (a) فهي **Lifecycle** من المحاضرة 1، وهي فخ.
7. **(b)**.
8. **False**: تأخذ **أقل** وقت (the least amount of time) بسبب sklearn و statsmodels و tensorflow.
9. **True**، حسب تعريف الدكتور.
10. **True**.
11. **True**.
12. لا نحذف البيانات، بل نستخدم **Data Imputation** (تقدير القيمة المفقودة) أو **reduce variables**، لأن الوقت حاسم في أمراض مثل السرطان.
13. عرض النموذج على **خبراء المجال** لتعديله وجعله واقعياً. مثاله: نسب احتمال وصول الكرة للهدف في الدوري الإسباني، يحددها خبراء ولاعبون دوليون سابقون وليس الكمبيوتر. وكذلك الـ Heat Map.
14. لأن MATLAB يعطي **مصفوفة قيم** وليس خطوطاً. في مثال الكسر نقارن مصفوفة 2 سم قبل الكسر و 2 سم بعده، بينما R و Python قد يخطئان بسبب التقوّس الطبيعي في العظم.
</details>

---

## ما زال ناقصاً من الوحدة الأولى
- **Part 1**: Defining a problem، و Data processing، وأي شيء آخر شرحه الدكتور.
- **Data Security Issues** (مذكور في السيلابس، ولم يظهر في Part 2).
