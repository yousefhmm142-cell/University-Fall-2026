# Chapter 1 – Introduction + Projects and Stakeholders

> المصدر: سلايدات Adolfo Villafiorita (©2014):
> - **C01.00 – Introduction to the Course** (17 شريحة). يُشار إليها هنا بـ **[Intro س N]**.
> - **C01.01 – Software Development Projects and Stakeholders** (28 شريحة). يُشار إليها هنا بـ **[P&S س N]**.
>
> 🔬 / 💡 = إضافة علمية من خارج السلايدات، للفهم فقط. ✍️ = تحليل مني لتمرين في السلايدات لم تذكر السلايدات حله.
> لم يصلني فيديو أو شرح شفهي للدكتور، فكل ما هنا مأخوذ من نص السلايدات.

---

# الجزء الأول: مقدمة المقرر (C01.00)

## 1. لماذا ندرس إدارة المشاريع البرمجية؟ (Motivations) ⭐ [Intro س 2–4]

**بشكل مبسط:** إتقان البرمجة والاختبار وكتابة المتطلبات لا يكفي لبناء برمجيات جيدة. تحتاج أيضاً إلى **عملية (process) منظمة ومُدارة** ترتب كل هذه الأنشطة.

**نص السلايد [Intro س 2]:**
> Many courses in computer science and electronic engineering focus on the **technical aspects** and on the **notations** to develop good software (e.g., how to do testing; how to write requirements; how to model systems; UML; Java).
> However, in order to build good software, **a well defined and managed process**, which organizes the activities in an efficient and controlled way.

> ⚠️ الجملة الثانية في السلايد ناقصة نحوياً، ومعناها المقصود: *"...a well defined and managed process **is needed**"*، أي أن العملية المُدارة **ضرورية**.

**الأمثلة الثلاثة [Intro س 3]:**

| المثال | الفكرة |
|---|---|
| Writing good requirements is no good if you don't have a **controlled process**, for instance, to **accept changes and trace revisions** | المتطلبات الجيدة بلا تحكم في التغييرات لا فائدة منها |
| The techniques to do testing are useless if you don't have **any time left to do testing** (because you **underestimated the development time** and are late with a release) | سوء تقدير الوقت يقتل الاختبار |
| The development of a software system requires to execute, monitor, and control various activities which have **little or nothing to do with writing code**: **training users, packaging a product, managing publicity and communication, writing user documentation** | المشروع البرمجي أوسع من كتابة الكود |

**الخلاصة [Intro س 4]:** لكي تسلّم منتجاً **on time** و**within budget** وبـ **quality properties agreed upon**، تحتاج إلى:
1. *A **process** to define a **schedule**, a **budget**, and agree on the (quality) characteristics of a product.*
2. *A list of **techniques** to define, agree, plan, execute, and monitor: **goals, quality, time, and costs**.*

> 💡 للربط: هذه الأبعاد الثلاثة (الوقت، والميزانية، والجودة/النطاق) هي ما يُعرف بـ **مثلث إدارة المشاريع (Triple Constraint)**.

---

## 2. أهداف المقرر: أسئلة ستعرف إجابتها [Intro س 5]

> Managing a (software development) project requires **specific competences, skills, and techniques**.

1. How do I **estimate** how long it will take to complete a task?
2. How much am I going to **charge** for a project?
3. How do I keep the **team motivated**...?
4. How do I deal with project **risks**?
5. How do I assess whether the project is **on time, on budget, on schedule**?
6. How do I **control the quality** of the final output?

---

## 3. ما الذي يميز إدارة المشاريع **البرمجية**؟ ⭐⭐ [Intro س 6–7]

**قاعدة [Intro س 6]:**
> The Project Management techniques are **intrinsically multidisciplinary** … what you will learn in this course is **applicable to virtually any other (engineering) domain**.
> There are however certain characteristics that make the management of software projects **particularly interesting**.

**الأسباب الستة [Intro س 7]: لماذا إدارة المشاريع البرمجية مثيرة وصعبة (interesting and challenging)؟**

| # | نص السلايد | الشرح |
|---|---|---|
| 1 | The product is **intangible** | لا يمكن لمس البرمجية أو رؤية نسبة إنجازها كما ترى جسراً يُبنى |
| 2 | The product is **uniquely flexible** (different sizes; different constraints) | البرمجية تتشكل بأي حجم وبأي قيود |
| 3 | Many software projects are **'one-off'** | كثير منها يُبنى مرة واحدة، فلا توجد خبرة سابقة مطابقة تقيس عليها |
| 4 | The **development process** is uniquely flexible | لا توجد طريقة واحدة ثابتة للتطوير |
| 5 | **Size and complexity are increasing exponentially** | الحجم والتعقيد ينموان أُسّياً |
| 6 | **Human lives** might depend on software running as expected (e.g. control system of an airplane) – **safety critical systems** | الخطأ قد يكلف أرواحاً |

---

## 4. التعقيد (Complexity) [Intro س 8–9]

- **[Intro س 8]:** رسم بياني من NASA (Lowry, 2003) يبيّن نمو حجم البرمجيات بين 1960 و1995 في ثلاث فئات: **Mission Control: Ground Station** و**Manned Systems** و**Unmanned Systems**. المحور الرأسي **لوغاريتمي** (1، 10، 100، 1000، 10000)، والخطوط مستقيمة عليه، وهذا معناه **نمو أُسّي**، وهو دليل على السبب رقم 5 أعلاه.
  > ⚠️ المحور الرأسي غير مُعنون في السلايد. 🔬 في المصدر الأصلي يمثل حجم البرمجيات المحمولة على النظام، ولست متأكداً من الوحدة بالضبط، فلا تعتمد على رقم معين في الامتحان.
- **[Intro س 9]:**
  > The entire **Saturn V** stack (all three stages of the booster plus the command module and the lunar module) had **less computing capacity combined than today's typical cell phone**. (Source: *Apollo*, Murray & Cox)

---

## 5. تاريخ موجز لإدارة المشاريع ⭐⭐ [Intro س 10–17]

### 5.1 Frederick Winslow Taylor — Scientific Management [Intro س 11]
- **أول نظرية** للعمل والإدارة: *the **first theory of work and management***، في **بداية القرن العشرين (Beginning of 1900)**.
- **نظرة سلبية للعمال:** *they perform at the slowest rate which goes unpunished*، أي أنهم يعملون بأبطأ معدل لا يُعاقبون عليه.
- خصائصها:
  1. **Scientific definition of work**
  2. **Scientific selection of personnel**
  3. **Sharing of responsibilities** between workers and management
  4. **Incentives and rest periods** (to make workers more efficient)

> 🔬 كتاب Taylor الشهير *The Principles of Scientific Management* صدر عام 1911.

### 5.2 Henry Gantt — Gantt Chart [Intro س 12–13]
- *Gantt's "Gantt chart" notation is **still used today** to schedule projects.*
- عُرّف **أثناء الحرب العالمية الأولى (First World War)**.
- أول استخدام: **جدولة العمل ومتابعته في بناء السفن (ship building)**، مع **التمييز بين العمل والتقدم (distinction between work and progress)**.

### 5.3 الخمسينيات والستينيات [Intro س 14–16]

| السنة | الحدث | التفاصيل من السلايد |
|---|---|---|
| الحرب العالمية الثانية | **Manhattan Project** | **process flow diagrams** |
| **1957** | **CPM** (Critical Path Method) | *Mathematically based algorithm for scheduling a set of project activities*، استُخدم لتخطيط **صيانة المصانع (maintenance activities in plants)**. فريق **DuPont + Remington Rand UNIVAC**. ***No fundamental changes to date*** |
| **1958** | **PERT** (Program Evaluation and Review Technique) | برنامج صواريخ **Polaris** التابع للبحرية الأمريكية **U.S. Navy**. شركة **Booz Allen & Hamilton** (شركة استشارات إدارية) عملت فريق ORSA لصالح **Lockheed** |

**دافع CPM وPERT [Intro س 15]:** خطة ضخمة (طُبعت على ورق 83×121 سم) وفيها مئات الأنشطة، والسؤال: *What activities could delay the project delivery?* الجواب في الرسمة هو **المسار الحرج (Critical Path)**، أي سلسلة الأنشطة التي يؤدي تأخير أي منها إلى تأخير المشروع كله.

**الستينيات: عقود حكومية كبرى** (Vietnam، nuclear power plants، NASA Apollo) أدت إلى **standardization and automation** [Intro س 16]:
- **PERT/COST** و**WBS** صارا **إلزاميين (compulsory)** في المشاريع التي تموّلها الحكومة.
- تعريف **Earned Value Analysis (EVA)**.
- **Configuration management**.
- منظمات مهنية مثل **PMI** و**IPMA** تروّج للمهنة وتقنياتها.
- **(1961) IBM** تستخدم إدارة المشاريع **تجارياً**.

**1970: دخول تطوير البرمجيات في المعادلة** [Intro س 16]:
- **EVA** تُطوَّر لمتابعة **الجدول والتكلفة (schedule and cost)**.
- **Waterfall model** لتطوير البرمجيات.
- كتاب ***The Mythical Man-Month*** يكشف كثيراً من مزالق تطوير البرمجيات (*pitfalls*).

> 🔬 كتاب *The Mythical Man-Month* لـ Fred Brooks صدر عام **1975**، وأشهر ما فيه **قانون Brooks**: *"Adding manpower to a late software project makes it later"*، أي أن إضافة مبرمجين لمشروع متأخر تزيده تأخيراً.

### 5.4 ثورة الحاسوب [Intro س 17]

| الفترة | الأحداث |
|---|---|
| **1980's** | انتشار العتاد والبرمجيات جعل أدوات إدارة المشاريع متاحة **للشركات الصغيرة** · قدرة العتاد تنمو أُسّياً (**Moore's Law**) والبرمجيات كذلك · ظهور نماذج التقدير **FP** (Function Points) و**COCOMO** للتنبؤ بتعقيد البرمجيات |
| **1990's** | **Total quality** · منظمات أنحف وأسرع وأكثر استجابة (*Leaner, quicker, more responsive*) |
| **Today** | تطبيقات الويب ونماذج توزيع جديدة · التطوير بالمكونات والأُطر (*components and frameworks*) · **Agility**، والتفاعل السريع، والتغذية الراجعة المستمرة |

---

# الجزء الثاني: المشاريع وأصحاب المصلحة (C01.01)

**أهداف الوحدة [P&S س 2]:**
1. فهم ما هو المشروع، وما **دورة حياته (life cycle)**، وكيف يختلف عن أنواع العمل الأخرى.
2. فهم **اللاعبين (the players)** والعلاقات بينهم.
3. فهم **تأثير المنظمات** على المشروع وتنفيذه.

---

## 6. تعريف المشروع ⭐⭐⭐ [P&S س 4]

> **A project is a temporary endeavor undertaken to create a unique product, service, or result.**
> (definition from the **PMBOK**)

**بشكل مبسط:** المشروع **جهد مؤقت** (له بداية ونهاية) هدفه إنتاج **شيء فريد** (منتج أو خدمة أو نتيجة).

---

## 7. خصائص المشروع الأربع ⭐⭐⭐ [P&S س 5]

| الخاصية | نص السلايد | الشرح |
|---|---|---|
| **1. Temporary** | *Definitive begin and end* (either because **the goals are met** or **the project is closed – goals cannot or will not be met**). *Projects' results are **not necessarily temporary*** | للمشروع بداية ونهاية محددتان. ينتهي **بطريقتين**: تحقيق الأهداف، أو إغلاقه لأن الأهداف لا يمكن أو لن تتحقق. **المشروع مؤقت لكن نتيجته ليست بالضرورة مؤقتة** (برنامج يُطوَّر في 6 أشهر ويُستخدم 10 سنوات) |
| **2. Unique products, service, or result** | **A product** which is quantifiable (e.g. a component) · **A capability to perform a service**, such as a business function · **A result**, such as **knowledge** (collected in documents, presentations) | ثلاثة أشكال للمخرج: منتج، أو قدرة على تقديم خدمة، أو نتيجة كالمعرفة |
| **3. Progressive elaboration** | *Development by **steps** and in **increments** (necessary to keep a project **under scope**)* | التطوير على خطوات وزيادات، لإبقاء المشروع ضمن نطاقه |
| **4. Resource constrained** | *(like everything else in life)* | الموارد محدودة دائماً |

> ⚠️ **فخ امتحاني:** "المشروع مؤقت، **إذن** نتيجته مؤقتة" عبارة **خاطئة**. نص السلايد: *Projects' results are **not necessarily** temporary*.

---

## 8. Progressive Elaboration: مراحل المشروع ⭐⭐ [P&S س 6]

**المراحل (رسمة السلايد):**

```
● → Initiate → Plan → ┬→ Execute ─┬→ Close → ◉
                       └→ Monitor ─┘
```

- **Execute** و**Monitor** تجريان **بالتوازي** (معاً في الوقت نفسه).
- تحت المراحل منحنى **Cumulative Work** (العمل التراكمي) مقابل **Time**، وشكله **S**:
  - في **Initiate** و**Plan**: المنحنى **بطيء الصعود** (جهد قليل).
  - في **Execute/Monitor**: المنحنى **شديد الصعود** (أغلب العمل هنا).
  - في **Close**: المنحنى **يستوي** (جهد قليل).

> 💡 للربط: هذا المنحنى يُسمّى في إدارة المشاريع **S-curve**.

---

## 9. سياق إدارة المشاريع: Subproject / Program / Portfolio ⭐⭐ [P&S س 7]

| المفهوم | نص السلايد | الكلمة المفتاحية |
|---|---|---|
| **Subprojects** | Projects may be **divided** in subprojects (although the sub-projects may be referred to as "projects" and managed as such) | **تقسيم** مشروع |
| **Program** (Program Management) | Set of **related** projects managed in a **coordinated** way in order to achieve **some sort of benefit** | مشاريع **مترابطة** |
| **Portfolio** (Portfolio Management) | Collection of **unrelated** projects or programs and other work grouped together to facilitate management and meet **strategic objectives** | مشاريع **غير مترابطة** + **أهداف استراتيجية** |

> ⚠️ **فخ امتحاني:** الفرق الحاسم بين Program وPortfolio هو **related** مقابل **unrelated**.

---

## 10. المشروع مقابل العمل التشغيلي (Projects vs Operational Work) ⭐⭐⭐ [P&S س 8]

> Work can be categorized either as **project** or **operational**.

| | **Project** | **Operational Work** |
|---|---|---|
| **المشترك** | Performed by **people** · **Limited resources** · **Planned, executed, and controlled** | (نفس الثلاثة) |
| **الفرق** | **obtain goals and terminate** | **sustain the business** |

**بشكل مبسط:** المشروع يحقق هدفه **ثم ينتهي**. العمل التشغيلي **مستمر** لإبقاء المؤسسة تعمل.

### تمرين السلايد: Examples (and counterexamples) [P&S س 9] ✍️

> السلايد يعرض الأمثلة **بدون حلول**. التصنيف أدناه تحليلي بتطبيق قاعدة س 8 (obtain goals and terminate مقابل sustain the business).

| المثال | التصنيف | السبب |
|---|---|---|
| Cooking dinner | **يعتمد على السياق** | العشاء اليومي الروتيني عمل متكرر، فهو أقرب إلى **operational**. أما عشاء لمناسبة خاصة فله بداية ونهاية ونتيجة فريدة، فهو **project** |
| Building a car | **Operational** (على خط الإنتاج) | إنتاج متكرر لنموذج نفسه |
| Designing a car | **Project** | نتيجة فريدة (تصميم جديد)، وينتهي بانتهاء التصميم |
| Writing a paper | **Project** | مؤقت، ونتيجته فريدة (knowledge) |
| Developing a software system | **Project** | مؤقت، ونتيجته منتج فريد |
| Maintaining a software system | **Operational** | مستمر لدعم الأعمال (sustain the business) |
| Managing personnel | **Operational** | نشاط مستمر لا ينتهي |

> ⚠️ الزوجان المهمان في التمرين: **Building vs Designing a car** و**Developing vs Maintaining a software system**. في كل زوج، الأول عكس الثاني تماماً.

---

## 11. أنواع المشاريع "البرمجية" الخمسة ⭐⭐ [P&S س 11–15]

> In your life as a project manager you might be involved in different types of "software" development projects:

| # | النوع | الهدف (نص السلايد) | التفاصيل |
|---|---|---|---|
| 1 | **Application Development** | *developing an application (desktop, web, mobile, embedded)* | *The most fun :-)* · له ثلاثة أنواع (الجدول التالي) |
| 2 | **Process and Systems Re-Engineering** | *change the way in which the **operational work** of an organization is carried out to achieve some **strategic goal** (e.g., improve quality, become more efficient)* | عادةً **مشاريع كبيرة** تحتاج تحليلاً دقيقاً للوضع القائم **("as is")** من حيث الإجراءات والأنظمة والبنية التحتية · غالباً تدعم إدخال نظام **ERP** وتحتاج أنشطة **system and data integration** |
| 3 | **System Integration Services** | *automating the **information flow** among the systems of an organization* | نوعان: Horizontal وVertical (الجدول بعد التالي) |
| 4 | **Consulting Services** | *Typically asked to gain a **know-how outside a company's core competence*** | خبرة من خارج تخصص الشركة الأساسي |
| 5 | **Installation and Training Services** | *Services related to the **installation** or **training** on specific software systems* | **Remark:** وهي أيضاً **نموذج ربح (revenue model) في البرمجيات مفتوحة المصدر (open source)** |

> ⚠️ في السلايد خطآن إملائيان: "know-how **outsize**" صوابها **outside**، و"**Often the support** the introduction" صوابها **They often support** the introduction.

### أنواع Application Development الثلاثة ⭐⭐ [P&S س 12]

| النوع | التعريف | مثال |
|---|---|---|
| **One-offs** | systems **specifically created for a client** | نظام مخصص لعميل واحد |
| **Off-the-shelf** | to fill the need of a **large set of users** | برنامج جاهز يُباع للجميع |
| **Customized off-the-shelf** | **standardized systems** which require a **significant amount of customization** to be used in an organization | **ERP** (Enterprise Resource Planning) — مثال السلايد |

### أنواع System Integration ⭐⭐ [P&S س 14]

| النوع | التعريف |
|---|---|
| **Horizontal** | integration of systems performing **similar operations** |
| **Vertical** | integration of systems automating **different steps of a procedure** |

> ⚠️ **فخ امتحاني:** Horizontal = **عمليات متشابهة**. Vertical = **خطوات مختلفة من إجراء واحد**. احفظ الربط كما هو.
> 💡 مثال للفهم: ربط أنظمة الرواتب في عدة فروع ببعضها ربط **أفقي**. أما ربط نظام الطلبات بنظام المخزون ثم بنظام الفواتير (خطوات متتالية لعملية البيع) فهو ربط **رأسي**.

---

## 12. أصحاب المصلحة (Stakeholders) ⭐⭐⭐ [P&S س 17–21]

### 12.1 التعريف [P&S س 17]

> **A project stakeholder is any individual or an organization that is actively involved in a project, or whose interest might be affected (positively or negatively) as a result of project execution or completion.** (PMBOK)

**بشكل مبسط:** أي شخص أو جهة **يشارك** في المشروع، أو **قد تتأثر مصلحته** (إيجاباً أو سلباً) بتنفيذ المشروع أو إكماله.
فهناك **شرطان، ويكفي أحدهما**: (1) actively involved، أو (2) interest might be affected.

### 12.2 خصائص أصحاب المصلحة [P&S س 18]

1. They may have **different influence** and **varying level of responsibility** during the project.
2. They may play **different roles**.
3. They may have **positive or negative influence** on the project.
4. They may be **difficult to identify**.
5. Their **lack of intervention** may negatively influence the project (**need for identification and involvement**).

> **Remark ⭐:** *the **project manager and the project team are project stakeholders**, although the term is often used to refer to the "other" stakeholders.*
> ⚠️ **فخ امتحاني:** "مدير المشروع ليس من أصحاب المصلحة" عبارة **خاطئة**.

### 12.3 أنواع أصحاب المصلحة (7) [P&S س 19]

1. The **project manager**
2. The **project team**
3. The **project sponsor**
4. The **performing organizations**
5. The **partners**
6. The **client**
7. **The "rest"**: anyone who might be affected by the project outputs

### 12.4 أصحاب المصلحة الرئيسيون (Key Stakeholders) ⭐⭐⭐ [P&S س 20]

| الفئة | صاحب المصلحة | التعريف (نص السلايد) |
|---|---|---|
| **Internal** | **Project team members** | the group **performing the work** |
| **Internal** | **Project management team** | the members of the team **directly involved in project management** |
| **In between** | **Customer/User** | person or organization that will **use the results** of a project. There may be **multiple layers of users** |
| **In between** | **Sponsor** | person or group **providing the financial resources** |
| **In between** | **Performing Organization** | the organization **mostly involved** in the project |
| **External** | **Influencers** | people or groups **not directly related** to the project who **could influence** the course of a project |

> ⚠️ **فخ امتحاني:** الـ **Sponsor** هو من **يموّل** (financial resources)، وليس بالضرورة من يستخدم النتيجة. من يستخدمها هو **Customer/User**.
> ⚠️ Customer وSponsor وPerforming Organization تصنيفها **In between**، وليس Internal ولا External.

### 12.5 تمرين تحديد أصحاب المصلحة [P&S س 21] ✍️

> السلايد يطرح التمرين **بدون حل**. ما يلي تحليل بتطبيق تعريف س 17 وتصنيف س 20.

| المشروع | أصحاب مصلحة محتملون |
|---|---|
| **جسر يربط جزيرة باليابسة** | الحكومة/البلدية (Sponsor) · شركة الإنشاء (Performing Org.) · سكان الجزيرة (Users، ويتأثرون إيجاباً) · **أصحاب العبّارات/القوارب** (يتأثرون **سلباً** لأن الجسر ينافسهم) · جمعيات البيئة (Influencers) |
| **مكب نفايات (landfill)** | البلدية (Sponsor) · المقاول · **سكان المنطقة المجاورة** (تأثر **سلبي**، وقد يعارضون المشروع) · جهات البيئة والصحة (Influencers) |
| **جدول بيانات مفتوح المصدر** | المطورون المتطوعون (Team) · المستخدمون · مجتمع المصدر المفتوح · الشركات المنافسة ذات البرامج المدفوعة (تأثر سلبي) · مزودو الدعم والتدريب (انظر revenue model في س 15) |
| **تطبيق ويب لمتابعة الوزن** | المستخدمون · الممول/الشركة · أخصائيو التغذية والأطباء · الجهات المنظِّمة لخصوصية البيانات الصحية (Influencers) |
| **نقل OpenOffice إلى Android** | مجتمع OpenOffice · مستخدمو Android · Google/منصة Android · المنافسون (مثل تطبيقات Office الأخرى) |

> 💡 الفكرة التي يريدها التمرين: أصحاب المصلحة **ليسوا فقط من يعمل في المشروع أو يستخدمه**، بل يشملون من **يتأثر سلباً** ومن **يصعب تحديده** (س 18).

---

## 13. مدير المشروع (The Project Manager — you) ⭐⭐ [P&S س 22]

> **Project Manager:** Person **responsible of managing the project and stakeholders' expectations**.

**المهارات (9):**
1. **Communication and negotiation** skills
2. A little **predisposition to risk**
3. **Goal orientation**
4. **Leadership**
5. A bit of **thinking outside the schemes**
6. **Solid know-how**
7. **Professional correctness**
8. A lot of **common sense**
9. A bit of **style**

> ⚠️ لاحظ أن التعريف يذكر مسؤوليتين: إدارة **المشروع**، وإدارة **توقعات أصحاب المصلحة**.

---

## 14. تنظيم تطوير المشاريع البرمجية ⭐⭐ [P&S س 24–28]

### 14.1 تعريف إدارة المشاريع البرمجية ⭐⭐⭐ [P&S س 24]

> **Software project management is the integration of management techniques to software development.**
> The need for such integration has its root in the **sixties**, in the days of the **"software crisis"**, when practitioners recognized the **increasing complexity of delivering software products meeting the specifications**.

### 14.2 ما الذي يصنع منتجاً برمجياً؟ [P&S س 25]

**أمثلة السلايد:** تطبيق لقائمة أفلام شاهدتها · نظام محاسبة **double-entry** لمنزل أو شركة صغيرة · خدمة ويب لحجز ملاعب squash في نادٍ · نظام لتخطيط موارد شركة كبيرة · **نظام فرامل آلي لقطار** (*automated **braking** system*؛ مكتوبة في السلايد "breaking" خطأً).

**الأسئلة الأربعة التي تُطرح على كل منتج:**
1. What **components and artifacts** is it made of?
2. What could be the **effects in case of failure**?
3. What kind of **competences** are required for its development?
4. What is the associated **business model**?

> 💡 الفكرة: المنتجات البرمجية تتفاوت جداً. فشل تطبيق قائمة الأفلام لا يضر أحداً، أما فشل نظام فرامل القطار فقد يقتل أرواحاً (safety critical، انظر القسم 3).

### 14.3 إطار تطوير البرمجيات: الأهداف الستة ⭐⭐⭐ [P&S س 26]

> A general software project management framework is meant to:

1. **Form a shared vision** about the goals to be achieved, the characteristics of the project outputs, and the characteristics of the development process.
2. **Structure the work as a progressive refinement**, from specification to goals.
3. **Reduce the impact of uncertainties and unknowns**.
4. **Highlight any deviation from the plan** (goals, costs, quality).
5. **Ensure the coherency and quality of the project artifacts over time** and in spite of unknowns and (request for) changes.
6. **Motivate your team**.

> ⚠️ عبارة "from specification to goals" منقولة حرفياً من السلايد. احفظها كما هي.

### 14.4 الاهتمامات الثمانية (Some Concerns) ⭐⭐⭐ [P&S س 27]

1. **Feasibility Assessment**
2. **Goals (Scope) Management**
3. **Time Management**
4. **Cost Management**
5. **Change Control and Configuration Management**
6. **Quality Management**
7. **Risk Management**
8. **Human Resource Management**

> 💡 هذه القائمة تقريباً هي **خريطة المقرر كله**، فكل بند منها سيكون له على الأغلب محاضرة لاحقة.

### 14.5 مخطط دورة حياة المشروع البرمجي ⭐⭐⭐ [P&S س 28]

| المرحلة | الأنشطة (بالترتيب) |
|---|---|
| **Initiate** | **Assess Feasibility** |
| **Plan** | **Formalize Goals** → **Define Schedule** → **Define Costs** → **[Obtain Approval]** (نقطة قرار) |
| **Execute & Monitor** | **Kick Off Activities** → **Develop** → **Collect Outputs** (ثم تعود إلى Kick Off في دورات متكررة) · وبالتوازي معها: **Monitor Goals, Cost and Schedule** |
| **Close** | **Release** → **Close** |

**الأنشطة المستمرة (تمتد عبر المراحل كلها كأشرطة أفقية في الرسمة):**
- **Change Control & Configuration Management**
- **Quality Management**
- **Risk Management**
- **Human Resource Management**

**نقاط مهمة من الرسمة:**
- **Assess Feasibility** يغذي **Formalize Goals**، ويغذي أيضاً الأنشطة المستمرة.
- لا يبدأ التنفيذ (Kick Off) إلا بعد **الحصول على الموافقة (Obtain Approval)** بعد تحديد التكاليف.
- التنفيذ **تكراري**: Kick Off ← Develop ← Collect Outputs ← Kick Off ...
- **Release** يخرج من **Develop**، ثم يأتي **Close**.

> 💡 لاحظ التطابق: المراحل الأربع هنا هي نفسها مراحل Progressive Elaboration في س 6، والأنشطة الثمانية هي "Concerns" س 27 موزعة على المخطط.

---

## 🎯 خلاصة للامتحان

1. **لماذا نحتاج إدارة المشاريع؟** الأمثلة الثلاثة (المتطلبات، والاختبار، والأنشطة غير البرمجية)، والهدف: **on time, within budget, agreed quality**.
2. **الأسباب الستة** لصعوبة إدارة المشاريع البرمجية: **intangible**، flexible product، **one-off**، flexible process، **exponential complexity**، **safety critical**.
3. **التاريخ:** Taylor (Scientific Management، أول نظرية، نظرة سلبية للعمال) · Gantt (الحرب العالمية الأولى، بناء السفن) · **CPM 1957** (DuPont + UNIVAC، صيانة المصانع) · **PERT 1958** (Polaris، U.S. Navy) · الستينيات: PERT/COST وWBS إلزاميان، EVA، IBM 1961 · السبعينيات: Waterfall، Mythical Man-Month · الثمانينيات: FP وCOCOMO.
4. **تعريف المشروع (PMBOK)** حرفياً، و**الخصائص الأربع**، وأن **النتيجة ليست بالضرورة مؤقتة**.
5. مراحل **Initiate → Plan → Execute ∥ Monitor → Close** ومنحنى العمل التراكمي (S).
6. **Subproject / Program (related) / Portfolio (unrelated, strategic)**.
7. **Project (obtain goals and terminate) vs Operational (sustain the business)**، والقواسم الثلاثة المشتركة.
8. **أنواع المشاريع الخمسة**، و**أنواع Application Development الثلاثة** (One-off، Off-the-shelf، Customized off-the-shelf = ERP)، و**Horizontal (similar operations) vs Vertical (different steps)**.
9. **تعريف Stakeholder (PMBOK)**، وخصائصه الخمس، وأن **مدير المشروع والفريق من أصحاب المصلحة**.
10. **Key Stakeholders:** Internal / In between / External، و**Sponsor = financial resources**.
11. تعريف **Project Manager** ومهاراته.
12. تعريف **Software Project Management** وجذوره في **أزمة البرمجيات في الستينيات**.
13. **أهداف الإطار الستة** و**الاهتمامات الثمانية** ومخطط دورة الحياة (س 28).
