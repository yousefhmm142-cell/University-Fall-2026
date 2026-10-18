# المحاضرة 1 — Data Science: Introduction

> **المصادر:** سلايدات `data_science_14-10-2026.pptx` + **تسجيل المحاضرة (15-10-2026، 50 دقيقة)** + السيلابس.
> التعريفات منقولة من السلايدات بنفس المصطلحات الإنجليزية. ما قاله الدكتور شفهياً مُعلَّم بـ 🎙️ مع توقيته في الفيديو.

---

## ⭐ أهم ما قاله الدكتور (وليس في السلايدات)

| # | النقطة | التوقيت |
|---|---|---|
| 1 | **توزيع العلامات حسب كلام الدكتور: 30% نشاط · 20% نصفي · 50% نهائي**. هذا **يختلف عن السيلابس** (20 كويزات + 20 ميد + 60 فاينل). المعتمد غالباً كلام الدكتور، والأفضل التأكد منه. | 03:32 |
| 2 | **لقاء Zoom كل أسبوعين تقريباً**، عبارة عن **نقاش وعليه علامات**، أي أنه جزء من الـ 30% نشاط. | 03:41 |
| 3 | المادة **نظري وعملي**، والعملي كله بـ **Python**، و**آخر شابتر** أيضاً بـ Python. سأل إذا كنتم تعرفون تنزيل الـ libraries والتعامل مع Python. | 02:05–03:31 |
| 4 | المطلوب اختيار **مندوب يعمل مجموعة واتساب** ويتواصل معه. | 02:16 |
| 5 | عن **الأدوار**: "نعرف **الفروق بينها**، وهي **تسع أشياء** مكوّنة لعلم البيانات". **هذا أهم جزء للامتحان.** | 29:41 |
| 6 | عن **التواريخ والتطور**: "**هذا الكلام ليس ضروري تحفظه، لكن كمعلومات لازم تكون عارفه**". | 23:22 |
| 7 | **Text Mining**: كررها وقال "**مهم جداً**" في دورة حياة البيانات. | 13:16–13:26 |
| 8 | **Data Modeling** "مهمة جداً"، والـ Classification والـ Data Modeling لهما علاقة بالـ ML والـ Deep Learning. | 11:52–12:14 |

---

## 1) ما هو علم البيانات؟

### الفكرة ببساطة
عندك كمية ضخمة من البيانات الخام. علم البيانات هو الطريق الذي يحوّلها إلى **قرار**:
بيانات خام ← تنظيف وتجهيز ← تحليل ← اكتشاف أنماط مخفية ← قرار أو تنبؤ.

### التعريف الأكاديمي (Slide 2)
> Data science is the domain of study that deals with **vast volumes of data** using **modern tools and techniques** to find **unseen patterns**, derive **meaningful information**, and make **business decisions**. Data science uses complex **machine learning algorithms** to build **predictive models**.

**الكلمات المفتاحية التي يجب حفظها:**
| الكلمة | معناها في التعريف |
|---|---|
| vast volumes of data | حجم البيانات الكبير |
| unseen patterns | الهدف: أنماط **غير ظاهرة** |
| business decisions | الناتج النهائي: **قرار** |
| predictive models | الأداة: نماذج تنبؤية مبنية بـ ML |

**نقاط أخرى من نفس السلايد:**
- البيانات تأتي من **مصادر مختلفة** وبـ **صيغ مختلفة** (different sources, various formats).
- Data science is about: **extraction, preparation, analysis, visualization, and maintenance** of information.
- هو مجال **cross-disciplinary** (متعدد التخصصات)، يستخدم **scientific methods and processes** لاستخراج **insights**.

### 🎙️ شرح الدكتور
- **"unseen patterns" = سلوك غير مرئي في البيانات**، ومثاله **Cluster Analysis** (تخصص الدكتور). *(04:46)*
- **مصادر البيانات:** أي شخص لديه حساب على **Kaggle** يستطيع الوصول لبيانات بكل الفورمات. *(05:39)*
- **cross-disciplinary:** علوم الحاسوب + الرياضيات + الإحصاء + البيولوجي، ويُضاف إليها الجغرافيا والأرصاد الجوية. **"أي داتا تأخذها من sensors تعتبر علم بيانات."** *(06:54–07:22)*
- **🐟 تشبيه البحيرة:** "إذا بدك سمك غير جيد تأخذه من السطح، وإذا بدك سمك جيد لازم تغوص في الأعماق". علم البيانات هو الغوص لاكتشاف المعلومات المخفية في الأعماق. *(07:37)*

---

## 2) دورة حياة علم البيانات — The Data Science Lifecycle (Slide 3)

**5 مراحل بالترتيب** (طريقة للحفظ: **C-M-P-A-C**، **C**apture ← **M**aintain ← **P**rocess ← **A**nalyze ← **C**ommunicate)

| # | المرحلة | المهام (كما في السلايد) | الفكرة الجوهرية |
|---|---|---|---|
| 1 | **Capture** | Data Acquisition, Data Entry, Signal Reception, Data Extraction | جمع البيانات الخام **structured و unstructured** |
| 2 | **Maintain** | Data Warehousing, Data Cleansing, Data Staging, Data Processing, Data Architecture | تحويل البيانات الخام إلى **شكل قابل للاستخدام** |
| 3 | **Process** | Data Mining, Clustering/Classification, Data Modeling, Data Summarization | فحص **patterns, ranges, biases** لتحديد مدى فائدتها في **predictive analysis** |
| 4 | **Analyze** | Exploratory/Confirmatory, Predictive Analysis, Regression, Text Mining, Qualitative Analysis | "**the real meat of the lifecycle**"، أي تنفيذ التحليلات الفعلية |
| 5 | **Communicate** | Data Reporting, Data Visualization, Business Intelligence, Decision Making | عرض النتائج بصيغة مقروءة: **charts, graphs, reports** |

### 🎙️ شرح الدكتور للمراحل
- **Capture / Signal Reception:** "أي شيء له علاقة بالـ sensors يعتبر من منظومة علم البيانات". *(08:36)*
- **Maintain:** علم البيانات يتعامل مع **processing و pre-processing**، أي المعالجة **قبل** إدخال البيانات، خصوصاً عندما تحتاج **format معيناً**. *(09:22–09:49)*
- **📌 مثال Raw Data → Information (مهم):** نتائج **التوجيهي** في ملف Excel هي **raw data (بيانات خام)**، والجامعة لا تستفيد منها كما هي. تعالجها (process) فتعرف كم طالباً حصل على أكثر من 98، ومن 95 إلى 98، ومن 90 إلى 95، وهكذا، فتتحول إلى **information** تحدد بها **مفتاح القبول**. وشكل العرض (جدول أو visualization) لا يهم، المهم الأعداد. *(10:02–11:17)*
- **Process:** يشمل Data Mining، ومن ضمنها **Classification**، و**Data Modeling "مهمة جداً"**، وكلاهما مرتبط بالـ ML والـ Deep Learning. و**Data Summarization** هي تلخيص البيانات وعرضها في جدول أو أشكال. *(11:35–12:24)*
- **Analyze:** "Exploratory" هو **التفسيري**، و"Confirmatory" هو **التوكيدي**. و**Text Mining "مهم جداً"**. *(13:05–13:26)*
- **Communicate / Business Intelligence:** أسهل برنامج هو **Power BI** من Microsoft (يشبه Excel). نعمل به **Dashboard** و **KPI (Key Performance Indicator)**، ويعطي التقارير **on time**: أي تغيير في البيانات يظهر فوراً في النتائج. ويُستخدم مع **التنفيذيين** في المؤسسة (عيادات، مستشفيات، سوبرماركت...). *(14:05–15:57)*

### ⚠️ فخاخ امتحانية في الـ Lifecycle
1. **Data Cleansing** تنتمي إلى **Maintain** وليس Process. هذا أكثر خطأ شائع.
2. **Data Processing** (كمهمة) تنتمي أيضاً إلى **Maintain**، لا تخلط بينها وبين اسم المرحلة **Process**.
3. **Data Mining** و **Clustering/Classification** تنتميان إلى **Process**.
4. **Regression** و **Predictive Analysis** و **Text Mining** تنتمي إلى **Analyze**.
5. **Data Visualization** و **Decision Making** و **Business Intelligence** تنتمي إلى **Communicate**.
6. **Data Extraction** تنتمي إلى **Capture**.
7. المرحلة التي وُصفت بأنها "**the real meat**" هي **Analyze**.
8. المرحلة التي يُفحص فيها **biases** هي **Process**.

---

## 3) تطور علم البيانات — Evolution (Slides 4–6)

**الفكرة الأساسية:** علم البيانات وُلد من دمج **applied statistics** مع **computer science**.

| السنة | الحدث | ما يجب تذكره |
|---|---|---|
| **1962** | John W. Tukey ومقاله **"The Future of Data Analysis"** | أول من عبّر عن "حلم" علم البيانات، قبل الحواسيب الشخصية بعقدين تقريباً |
| **1977** | تأسيس **IASC** (International Association for Statistical Computing) | مهمتها: ربط **الإحصاء التقليدي + تكنولوجيا الحاسوب + خبرة domain experts** لتحويل البيانات إلى معلومات ومعرفة. (ذُكر Naur كأحد "pre" data scientists) |
| **1980s–1990s** | أول ورشة **KDD** (Knowledge Discovery in Databases) + تأسيس **IFCS** (International Federation of Classification Societies) | |
| **1994** | **Business Week** نشرت عن **"Database Marketing"** | الشركات تجمع البيانات لفهم العملاء والمنافسين والإعلانات |
| **1990s–early 2000s** | أصبح مجالاً **معترفاً به ومتخصصاً**، ظهرت مجلات أكاديمية | **Jeff Wu** و **William S. Cleveland** |
| **2000s** | انتشار الإنترنت والاتصال وجمع البيانات | |
| **2005** | دخول **Big Data**، مع Google و Facebook | **Hadoop** أولاً، ثم **Spark** و **Cassandra** |
| **2014** | نمو كبير في **الطلب على data scientists** عالمياً | |
| **2015** | دخول **ML, Deep Learning, AI** رسمياً إلى علم البيانات | |
| **2018** | **New regulations** | من أكبر جوانب التطور |
| **2020s** | اختراقات إضافية في AI/ML وطلب متزايد على المختصين في Big Data | |

### 🎙️ شرح الدكتور
- **🔑 "هذا الكلام ليس ضروري تحفظه، لكن كمعلومات لازم تكون عارفه" (23:22).** إذن لا تُضِع وقتك في حفظ كل سطر من التطور التاريخي، لكن اعرف المحطات الكبرى في الجدول أعلاه. سؤال MCQ واحد عن Tukey أو Big Data وارد.
- **Tukey:** عالم رياضيات وإحصاء، أول من فكّر في الحاجة لعلم البيانات، ومقاله جاء قبل ظهوره بحوالي 20 سنة. *(18:35–19:46)*
- **1977:** دمجوا المنهجيات والنماذج الإحصائية مع تقنيات الحاسوب لتحويل **raw data into information and knowledge**. "بدأ استخدام الكمبيوتر في تحويل الداتا إلى معلومات سنة 1977". *(20:27–20:52)*
- **1994 Database Marketing:** بدأ التعامل مع **العملاء والمنافسة والدعاية** وتأثيرها على الأرباح. *(22:16)*
- **2005 Big Data / Hadoop:** شرح الدكتور من تجربته أن **الداتا الأكبر من حجم RAM جهازك** لا يمكن تنزيلها عندك، فتضعها على **Hadoop** وتتعامل معها عن بُعد (عبر R-Hadoop)، وتحللها على **Spark / Apache**، دون أن يتحمل جهازك أي حجم من الذاكرة. وشدد: "**لازم تكون قوي جداً في الـ SQL** (Structured Query Language)". *(24:52–26:20)*
- **مثال الـ Microarray (تخصص الدكتور في الجينات):** الشريحة الواحدة فيها حوالي **6 مليون قيمة**، فهي **Big Data**. اللون الأخضر للخلايا السليمة والأحمر للسرطانية، لكن فيه **noise**: الصبغات تتلف بالرطوبة، والخطأ البشري وارد من الطبيب الذي سحب العينة والفني والجهاز. لذلك يجب **processing** و **Cluster Analysis**، لأن الخطأ خطير: أن تقول لسليم إنه مريض بالسرطان، أو العكس. *(26:42–27:53)*
- **2015 وما بعدها:** استخدم الدكتور ML و DL **للتأكد من التصنيف الصحيح للمرضى** بحيث لا تكون هناك أخطاء. *(28:27–29:04)*

### ⚠️ فخاخ في التواريخ
- 1962 = **Tukey**، 1977 = **IASC**، 1994 = **Database Marketing**، 2005 = **Big Data / Hadoop**، 2015 = **ML/DL/AI**، 2018 = **Regulations**.
- **Hadoop** جاء أولاً، ثم Spark و Cassandra ("later on").
- **KDD** = Knowledge Discovery in **Databases**، و **IFCS** = Federation of **Classification** Societies.

---

## 4) الأدوار في علم البيانات — Roles (Slides 7–15)

السلايد 7 يعدد **9 أدوار**، لكن السلايدات تشرح بالتفصيل **8 منها فقط**. الدور التاسع **Data and Analytics Manager** ذُكر بالاسم فقط.

| الدور | الكلمة المفتاحية (للتمييز السريع) | المهام الأساسية | الأدوات/المهارات حسب السلايد |
|---|---|---|---|
| **Data Analyst** | visualisation, munging, queries؛ أهم مهارة: **optimization** | استخراج البيانات من مصادر primary/secondary بأدوات آلية · تطوير وصيانة قواعد البيانات · تحليل وتقارير مع توصيات | SQL, R, SAS, Python |
| **Data Engineer** | يبني ويختبر **scalable Big Data ecosystems** ليشغّل عليها الـ data scientists خوارزمياتهم | تصميم وصيانة أنظمة إدارة البيانات · جمع البيانات · primary/secondary research | Hive, NoSQL, R, Ruby, Java, C++, Matlab |
| **Database Administrator** | التشغيل السليم لقواعد بيانات المؤسسة + **grant/revoke** الصلاحيات للموظفين | software لتخزين البيانات · تصميم DB · **security measures** · تقارير وتوثيق | backup & recovery, data security, data modeling & design |
| **Machine Learning Engineer** | **A/B testing**, **data pipelines**، وتطبيق classification و clustering | تصميم وبحث واختبار أنظمة ML · تطوير منتجات حسب طلب العميل | SQL, REST APIs, Java, Python, JS + **statistics & mathematics** |
| **Data Scientist** | يفهم **تحديات البيزنس** ويقدم حلولاً · **predictive analysis** على البيانات **unstructured** لتقديم **actionable insights** | تحديد مصادر البيانات · تنظيف ودمج البيانات · **أتمتة** جمع البيانات | R, MatLab, SQL, Python |
| **Data Architect** | يصنع **blueprints** لإدارة البيانات (integrated, centralized, protected) ويوفر الأدوات للـ data engineers | وضع **data strategy** · التنسيق مع الفرق · تخطيط **end-to-end architecture** | data warehousing, data modelling, **ETL**, Hive, Pig, Spark |
| **Statistician** | فهم **statistical theories** · يبتكر **methodologies جديدة** للمهندسين | جمع وتحليل وتفسير البيانات · التنبؤ بالاتجاهات · **تصميم عمليات جمع البيانات** | SQL, data mining, ML technologies |
| **Business Analyst** | يفصل **high-value data** عن **low-value data** | فهم بيزنس المؤسسة · تحليل المشاكل والفرص والحلول · تحسين العمليات | business finances, BI, data modelling, visualization tools |
| Data and Analytics Manager | (ذُكر بالاسم فقط) | | |

> 📝 **تصحيح في السلايد 13:** مكتوب "extraction transformation and **loan** (ETL)"، والصحيح **Extract, Transform, Load**. الخطأ مطبعي.

### 🎙️ شرح الدكتور للأدوار (🔑 قال: "نعرف **الفروق** بينها")
- **Data Analyst:** يعمل **استعلامات (queries)** على الـ DB. من مهامه تجهيز البيانات القادمة من مصادر مختلفة وبفورمات مختلفة، وعمل **pre-processing** لها، لأنه قد يكون فيها **تكرار**، خاصة في الـ **Cloud** حيث توجد بيانات مكررة. يعرض النتائج بـ visualization أو table أو مزيج منهما. *(30:26–32:43)*
  - عن الأدوات: **SAS** برنامج أمريكي غالٍ (حوالي 700$ سنوياً للفرد، ولا يقل عن 7000$ للجامعة). اليوم **R** يقوم بكل مهام SAS، و**R Markdown** يعمل تقارير بمستوى تقارير SAS. و**Python** سريع وصحيح، لكن فيه مشكلة في الألوان مقارنة بـ R (الذي يتعامل مع 256 درجة للون). *(32:53–34:26)*
- **Data Engineer:** "ملايين الداتا بتجيك في الساعة الواحدة"، وهو الشخص الذي يتعامل مع قواعد البيانات التي تستقبل هذه البيانات ويحسّن **كفاءتها**. *(35:29–35:39)*
- **DBA:** مسؤول أن الـ DB **تعمل بشكل جيد** وتعطي الخدمات للعاملين والمتعاملين معها، والحفاظ على **السرية**، والتقارير والتوثيق والـ manuals، وأيضاً **backup & recovery**. *(37:39–39:04)*
- **ML Engineer:** A/B testing و data pipelines و classification و clustering. *(39:44–40:30)*
- **Data Scientist:** يقدم **حلولاً** باستخدام تحليل البيانات ومعالجتها لأي مجال، ويتعامل مع **كل أنواع البيانات (unstructured)** ويستخرج منها أشياء نتنبأ بها بالمستقبل. *(41:29–42:33)*
- **Data Architect:** يصمم قواعد بيانات **قادرة على استقبال كل بيانات المؤسسة والتطورات المستقبلية**، ولذلك يتعامل مع **كل التنفيذيين** في المؤسسة. *(44:33–45:24)*
- **Statistician:** يقدم **النظرية والمنهجية** للمبرمجين والمهندسين، ويحلل **الاتجاهات (trends)** و**العلاقات بين المتغيرات**، ويصمم **جمع البيانات**. *(46:39–47:27)*
- **Business Analyst:** يتعامل مع البيانات المرتبطة **بالمال والأعمال**، ويفهم شغل المنظمة ومشاكلها وفرصها وحلولها، ويهتم **بتحسين** العمليات الموجودة. يحتاج: اقتصاد، مال وأعمال، BI، IT، data modeling، data visualization، ومثاله **Power BI**. *(48:24–49:56)*
  > ⚠️ قال الدكتور هنا: "**ما في داتا ما إلها أهمية، كل الداتا إلها أهمية**" *(48:37)*، بينما السلايد يقول إن الـ Business Analyst "separates the high-value data from the low-value data". **في الامتحان التزم بعبارة السلايد**، فهي تعريف الدور.

### ⚠️ كيف تميّز بين الأدوار المتشابهة؟ (أسئلة الامتحان الكلاسيكية)
- **Data Engineer أم Data Architect؟** المعماري يرسم **الخطة (blueprint/strategy)**، والمهندس **يبني** الأنظمة ويختبرها. والمعماري هو من يضمن أن المهندسين لديهم أفضل الأدوات.
- **Data Analyst أم Data Scientist؟** المحلل يعمل على **visualisation, munging, queries, reports**، والعالِم يتعامل مع **تحديات البيزنس** و**predictive analysis** على البيانات **unstructured**.
- **DBA أم Data Engineer؟** الـ DBA مسؤول عن **تشغيل** قواعد البيانات الموجودة **وصلاحيات الموظفين (grant/revoke)** والأمان والنسخ الاحتياطي.
- **Statistician أم Business Analyst؟** الإحصائي **يبتكر منهجيات** ويصمم جمع البيانات، ومحلل الأعمال **يفصل البيانات عالية القيمة عن منخفضة القيمة** ويحسّن العمليات.
- **من يقوم بـ A/B testing؟** ML Engineer.
- **من أهم مهاراته optimization؟** Data Analyst.

---

## 5) أسئلة مراجعة ذاتية

**MCQ**
1. Data Cleansing belongs to which lifecycle stage?
   (a) Capture (b) Maintain (c) Process (d) Analyze
2. Which stage is described as "the real meat of the lifecycle"?
   (a) Process (b) Analyze (c) Communicate (d) Maintain
3. In 1962, who wrote "The Future of Data Analysis"?
   (a) William S. Cleveland (b) Jeff Wu (c) John W. Tukey (d) Naur
4. Which technology first rose to handle Big Data in 2005?
   (a) Spark (b) Cassandra (c) Hadoop (d) Hive
5. Which role is responsible for granting or revoking database services to employees?
   (a) Data Engineer (b) Data Architect (c) Database Administrator (d) Data Analyst
6. Which role separates high-value data from low-value data?
   (a) Business Analyst (b) Statistician (c) Data Scientist (d) Data Analyst
7. Clustering/Classification is a task in which stage?
   (a) Capture (b) Process (c) Analyze (d) Communicate

**True / False**
8. Data Visualization is part of the Analyze stage.
9. The IASC was established in 1977.
10. ML, Deep Learning and AI officially entered data science in 2014.

**أسئلة مقالية قصيرة**
11. Define data science and list its five lifecycle stages.
12. Compare between Data Engineer and Data Architect.

**🎙️ من شرح الدكتور**
13. Building a KPI dashboard in Power BI for executives belongs to which lifecycle stage?
14. Give an example of converting raw data into information.

<details>
<summary>الإجابات (حاول أولاً)</summary>

1. **(b) Maintain**. Cleansing مذكورة صراحة تحت Maintain.
2. **(b) Analyze**.
3. **(c) Tukey**. Cleveland و Jeff Wu من فترة 1990s–2000s، و Naur ذُكر مع 1977.
4. **(c) Hadoop**. Spark و Cassandra جاءا "later on"، و Hive أداة وليست جزءاً من هذا الحدث.
5. **(c) DBA**.
6. **(a) Business Analyst**.
7. **(b) Process**.
8. **False**: Visualization في **Communicate**.
9. **True**.
10. **False**: سنة 2014 كانت للطلب على data scientists، والـ ML/DL/AI في **2015**.
11. التعريف من القسم 1، والمراحل: Capture, Maintain, Process, Analyze, Communicate.
12. Architect: blueprints و data strategy و end-to-end architecture، ويوفر أدوات للمهندسين. Engineer: يبني ويختبر scalable Big Data ecosystems، ويصمم ويصون data management systems.
13. **Communicate**، لأن Business Intelligence و Decision Making و Visualization كلها في هذه المرحلة.
14. مثال الدكتور: نتائج التوجيهي في Excel هي raw data. بعد المعالجة (تجميع الطلاب حسب فئات المعدل) تصبح information تحدد بها الجامعة مفتاح القبول.
</details>

---

## مواضيع من الوحدة الأولى لم تُغطَّ بعد في السلايدات
حسب السيلابس، الوحدة الأولى تشمل أيضاً: **Stages in a Data Science Project**، و**Applications of Data Science in various fields**، و**Data Security Issues**. هذه المواضيع ستأتي على الأرجح في المحاضرة القادمة.
