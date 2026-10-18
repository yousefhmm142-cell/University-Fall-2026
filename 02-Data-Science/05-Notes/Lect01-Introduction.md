# المحاضرة 1 — Data Science: Introduction

> **المصدر:** سلايدات `data_science_14-10-2026.pptx` (د. خالد المغاري) + السيلابس.
> كل التعريفات أدناه منقولة من السلايدات بنفس المصطلحات الإنجليزية لأنها هي التي ستأتي في الامتحان.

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
</details>

---

## مواضيع من الوحدة الأولى لم تُغطَّ بعد في السلايدات
حسب السيلابس، الوحدة الأولى تشمل أيضاً: **Stages in a Data Science Project**، و**Applications of Data Science in various fields**، و**Data Security Issues**. هذه المواضيع ستأتي على الأرجح في المحاضرة القادمة.
