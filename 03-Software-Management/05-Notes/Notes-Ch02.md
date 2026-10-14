# Chapter 2 – (Traditional) Software Development Activities

> المصدر: سلايدات Adolfo Villafiorita (©2014):
> - **C02.00** – عنوانها في الشريحة الأولى *(Traditional) Software Development **Processes***، واسم الملف *SW-DevelActivities* (34 شريحة). يُشار إليها بـ **[C02.00 س N]**.
> - **C02.00b** – عنوانها *(Traditional) Software Development **Activities*** (13 شريحة، نسخة مختصرة). يُشار إليها بـ **[C02.00b س N]**.
> - الشرائح 2–4 متطابقة في الملفين.
>
> 🔬 / 💡 = إضافة من خارج السلايدات للفهم فقط. ✍️ = تحليل مني.
> لم يصلني فيديو للدكتور لهذه المحاضرة بعد، فكل ما هنا من نص السلايدات.

---

## 1. أهداف الوحدة [C02.00 س 2] = [C02.00b س 2]

- *A gentle and high-level introduction to software development activities.*
- *Understanding what are the **building blocks** for producing software.*
- **Remarks:**
  - *This is **no substitute for a software engineering course**.*
  - *The activities need to be **integrated in a coherent process**, to make sense.*
  - *Software development projects range from the very small to the very large ... **not all activities equally useful or relevant in any context**.*

**[C02.00 س 3]:** نفس مخطط دورة الحياة من الفصل 1 ([P&S س 28])، مع تحديد مربع **Develop** بإطار أحمر وعلامة. معناه أن هذه الوحدة تشرح ما يجري **داخل نشاط Develop**.

---

## 2. نظرة عامة: المراحل الست ⭐⭐⭐ [C02.00 س 4] = [C02.00b س 4]

> Software development is a **progressive refinement** which moves **from concept to operations** through the following phases:

1. **Requirements and User Experience Design**
2. **Design**
3. **Implementation**
4. **Verification and Validation**
5. **Deployment**
6. **Operations and Maintenance**

- *As we move along these phases, we **make and commit to specific choices**; **the cost of changes increases accordingly**.*
- *Different processes put **different emphasis** on each activity or define **the order** in which these activities can be performed.*

> ⚠️ **فخ امتحاني:** كلما تقدمنا في المراحل **تزداد** تكلفة التغيير، ولا تقل.

---

## 3. العملية البرمجية (The Software Process) ⭐⭐ [C02.00b س 5] (في الملف المختصر فقط)

> **Software Process:** a coherent sets of activities for **specifying, designing, implementing and testing** software systems.

- *The software process manages **the transition from concept to product**.*
- > **A software process model** is an **abstract representation** of a process. It presents a description of a process **from some particular perspective**.

**خصائص العملية (Some characteristics of a process):**
1. **the building blocks**
2. **the order** in which the building blocks are executed
3. **inputs/outputs** to each activity
4. **level of formality** (when and how you move to the next activity; what you really need to trace)

---

## 4. الكتل البنائية (The Building Blocks) ⭐⭐⭐ [C02.00b س 6–13]

> العمود الثالث في جداول السلايد هو **المُخرَج (output/artifact)** لكل كتلة، والسلايد لا يعطيه عنواناً.

### 4.1 الـ "what" [C02.00b س 6]

| الكتلة | الوصف (نص السلايد) | المخرج |
|---|---|---|
| **Business/Environment Modeling** | Describes **the environment (people, organization, other systems)** in which the software is going to be run | A textual description, diagrams (**BPMN, UML**) |
| **Requirements (the what)** | Describes **the external qualities** of the software (**what the user sees**) and **the constraints** (for instance: execution environment) | A textual description, GUI layouts, use cases, user stories, ... |

**مثال [C02.00b س 7]:**
- **Business Modeling** (يصف ما يجري في المؤسسة):
  1. Unit Head receives expense request
  2. Unit Head authorizes and forward to administration
  3. Administration verifies budget availability and forwards to procurement
  4. Procurement proceeds
- **Requirements** (يصف ما يفعله النظام): *1. **The system shall** allow a unit head to authorize an expense request.*
- **FURPS:** **F**unctionality · **U**sability · **R**eliability · **P**erformance · **S**upportability

> 💡 الفرق في المثال: Business Modeling يصف **عمل الناس في المؤسسة**، أما Requirements فيصف **ما يجب أن يفعله النظام** (صيغة *The system shall...*).

### 4.2 الـ "how" [C02.00b س 8–9]

| الكتلة | الوصف | المخرج |
|---|---|---|
| **Architectural Design (the how)** | Describes **how the system is structured in components** | Diagrams (class, components, ...) |
| **Implementation (the actual stuff!)** | Implementation of the requirements **according to the structure defined in the architectural design** | Code |

**المخططات المعمارية [C02.00b س 9]:**
- **Several notations:** Data flow diagrams · Hierarchical decomposition · State diagrams · Class diagrams · ...
- **Common goals:** **What components** a system is made of (**logical/physical**) · **How they interact** · **How they behave** · ...
- رسمتان: (1) Control Logic ↔ Actuator → Driver. (2) Class diagram بنمط MVC: `Show <<view>>` و`PersonLogic <<controller>>` و`Person <<model>>`.

### 4.3 الـ "v&v" ⭐⭐⭐ [C02.00b س 10–11]

| الكتلة | الوصف | المخرج |
|---|---|---|
| **Verification (does it work right?)** | It verifies that **the implementation works as expected** | A report (and the specification of the tests – **code or text**) |
| **Validation (is it the right thing?)** | It verifies whether **the system does what was intended in the requirements** | A report (and the specification of the tests – **typically: text**) |

- **Different scopes/representations:**
  - **unit** (test a piece of code): **executable code**
  - **component/system** (test a component): **textual specifications/executable scripts**
- **Different types:**
  - **white box testing**: **you know the source code**
  - **black box testing**: **you don't know the internals**

**شكل الاختبار [C02.00b س 11]:** *Textual/Executable lists of tests*، وغالباً بالصيغة:
- **with the system in a given state**
- **if some events occur** (e.g. user interaction)
- **then some output is expected**

**مثال:** *after successful login as a "simple user"*، *if the user presses the "admin" button*، *it is taken to an error page displaying ("user is not authorized")*.
- *It **can be automated** (**even with Graphical User Interfaces**).*

> 💡 هذه الصيغة تُعرف خارج السلايدات بـ **Given / When / Then**.

### 4.4 الـ "going live" [C02.00b س 12]

| الكتلة | الوصف | المخرج |
|---|---|---|
| **User Documentation** | User Manual and other information to support users about the functions and usage of the system | Manual! |
| **Distribution and Deployment** | Activities related to **going "live"** and **reaching the customer** | Software Installation package, Appstore, Website, Web Application, ... |
| **Maintenance** | What you do **after the software has been released** | *(sometimes mentioned; **modern software development approaches treat maintenance as a new project**)* |

### 4.5 الاهتمامات العابرة ((Some) "Transversal Concerns") ⭐⭐ [C02.00b س 13]

| الاهتمام | الوصف | المخرج |
|---|---|---|
| **Business Plan Definition** | How you are going to **make money** out of your system | — |
| **Configuration Management** | The activities related to **maintaining the coherency of a system when it evolves** | Items list, repository, ... |
| **Project Management** | The activities to **keep the project under control** | *This course!* |
| **Process Improvement** | **Measuring your performances** and making sure you **get better** at building software | — |

---

## 5. إدارة المتطلبات (Requirements Management) ⭐⭐⭐ [C02.00 س 5–14]

### 5.1 الهدف والمخرج [C02.00 س 6]
- **Goal:** *Forming a **shared view** about the characteristics of the system to build.*
- **Output:** *List of requirements*، ويُقدَّم بإحدى ثلاث صيغ:
  1. a **text document**
  2. a list of **user stories**
  3. a set of diagrams (e.g., **use case diagrams**) and corresponding textual descriptions

### 5.2 مقارنة الصيغ الثلاث ⭐⭐⭐ [C02.00 س 7–10]

| | **List of Requirements** [س 7] | **Use Case Diagrams** [س 8] | **User Stories** [س 10] |
|---|---|---|---|
| **Format** | **Free or structured text** describing the functions and other properties of a system | **Diagrams** describing the interaction between users and the system + **Textual description** of the interaction **as a sequence of steps** | **Structured textual descriptions** of user functions: ***As a [user] I want to do [this] because [of that]*** |
| **Advantages** | • **Simple to draft and distribute** • The format can be used to **keep track of changes (versioning)** | • **Intuitive, simpler to understand for a customer** • It **focuses on what the system does (user functions)** | • **Intuitive, compact, and simple to understand for a customer** • It **focuses on what the system does (user functions)** |
| **Disadvantages** | • **No focus on user interaction**: it can be **difficult to understand for a customer** • **Ambiguities and incoherencies**; **interactions among requirements** | • **Difficult to represent and keep track of non-functional requirements** • **Managing diagrams requires a bit more work** than working with text only | • **Difficult to represent and keep track of non-functional requirements** • It is a **partial specification** (many details need to be worked out during the implementation) – **used by Agile methodologies** |

> ⚠️ **فخاخ امتحانية:**
> - **Versioning** (تتبع التغييرات) ميزة **List of Requirements** فقط.
> - **صعوبة تمثيل المتطلبات غير الوظيفية (non-functional)** عيب مشترك بين **Use Cases** و**User Stories**، وليس عيباً لقائمة المتطلبات.
> - **Partial specification** و**Agile** تخصّان **User Stories**.
> - **Compact** ميزة **User Stories** فقط.
> - **صعب الفهم على العميل** عيب **List of Requirements**. أما Use Cases وUser Stories فميزتهما أنهما سهلان على العميل.

**[C02.00 س 9]:** مثال Use Case Diagram لنظام **تطعيم الأطفال (immunization)**:
- **Actors:** Medical Staff، وHealthcare Authority، وAdmin، وParent، وLocal Authority، وLocal Leader، وNeighbor.
- **أمثلة Use cases:** Register child data، وSchedule vaccinations، وNotify immunization date، وInvestigate no-show، وGenerate report.
- **علاقات:** `<<include>>` (مثلاً Register child data تتضمن Register parent data)، و`<<extend>>` (Get delivery receipt تمدّد Notify immunization date)، و`<<implicit>>`.

### 5.3 هندسة المتطلبات (Requirements Engineering) ⭐⭐⭐ [C02.00 س 11]
- **Goal:** *Define and **maintain** requirements **over time**.*
- **Activities (4):**
  1. **Requirements elicitation** (workshops, brainstormings, focus groups, …)
  2. **Requirements structuring**
  3. **User experience design**
  4. **Requirements validation**

### 5.4 هيكلة المتطلبات (Requirements Structuring) [C02.00 س 12]
- **Goal:** *Improving **maintenance** of requirements over time.*
- **Tools:**
  1. **Isolated and made identifiable** (reason and manipulate each requirement more easily)
  2. **Organized and classified** (e.g., **FURPS**)
  3. **Annotated** (priority, importance, traceability, …)

### 5.5 تصميم تجربة المستخدم (User Experience Design) ⭐⭐ [C02.00 س 13]
- **Goal:** *Providing a **coherent and satisfying experience** on the different artifacts that constitute a software system, including its **design, interface, interaction, and manuals**.*
- **Tools:**

| الأداة | التعريف | الوسيلة |
|---|---|---|
| **User-centered analysis** | **understanding how users will interact** with the system | **focus groups, experiments** |
| **User-centered design** | **specifying how users will actually interact** with the system | **mock-ups** |

> ⚠️ **analysis = فهم** (understanding)، و**design = تحديد** (specifying). والـ **mock-ups** أداة **design**.

### 5.6 التحقق من المتطلبات (Requirements Validation) ⭐⭐⭐ [C02.00 س 14]

> Find (and address):

| المشكلة | التعريف / المثال |
|---|---|
| **Inconsistencies** | scenario 1: `R1. A; …; Rn: not A` · scenario 2: `R1. forall x. A(x); …; Rn: not A(c)` |
| **Incompleteness** | the behavior is **not specified for certain cases and situations** (**often non-nominal situations**) |
| **Duplicates** | the same requirement is **described twice** (possibly in different ways) |

> 💡 **Scenario 1:** متطلب يقول A، ومتطلب آخر يقول "ليس A". **Scenario 2:** متطلب يقول "A صحيحة لكل x"، وآخر يقول "A غير صحيحة لحالة معينة c"، وهذا تناقض أيضاً. **Non-nominal** تعني الحالات غير الاعتيادية (الأخطاء والاستثناءات).

---

## 6. نمذجة العمليات وإعادة هندستها (Business Process Modeling and Re-engineering) ⭐⭐ [C02.00 س 15–17]

### 6.1 المؤسسات والبرمجيات [C02.00 س 16]
- *Software has to be designed **to fit an organization's operational structure**.*
- *However: software **can also change the way in which an organization works**.*

| | التعريف |
|---|---|
| **Business process modeling** | **models** the way in which an organization works |
| **Business process re-engineering** | **plans** the way in which an organization works, to make its operations **more efficient** (**"as is" and "to be"**) |

> ⚠️ **Modeling = يصف الوضع (models)**، و**Re-engineering = يخطط لوضع جديد (plans)** عبر "as is" و"to be".

### 6.2 نمذجة العمليات [C02.00 س 17]
- *Articulated and complex, it is sometimes **planned and organized as an independent project**.*
- **Conducted with:** **interviews, document analysis, shadowing**
- **Information to collect (4):**
  1. **Organizational structure**: chain of responsibility and accountability
  2. **Business processes**
  3. **Existing IT infrastructure**: hardware, systems, databases
  4. **Business entities**: data produced and processed by the organization

> 💡 **Shadowing:** أن يرافق المحلل الموظف أثناء عمله ليراقب كيف يؤديه فعلاً.

---

## 7. تصميم النظام (System Design) ⭐⭐⭐ [C02.00 س 18–21]

### 7.1 الهدف والمخرجات [C02.00 س 19]
- **Goal:** *Defining **the structure of the software** to build (**= system architecture**).*
- **Outputs (3):**
  1. **components** which constitute the system
  2. **functions** each component implements
  3. **how the components are interconnected**
- ⭐ *The activity is relevant **also for managerial reasons**: the system architecture provides a **"natural" decomposition of work**.*

### 7.2 الأنماط المعمارية (Architectural Patterns) ⭐⭐⭐ [C02.00 س 20–21]

| النمط | الوصف | **Focus** | الرسمة [س 20] |
|---|---|---|---|
| **Pipe and filter** | **Composition of data processing units** | **I/O specification** | *A Pipeline Architecture*: C1 → C2 → C3 |
| **Layered/Hierarchical** | **Hierarchy of components** | **control and information flow; block responsibilities** | *A Layered Architecture*: شجرة مكونات |
| **Data-Centric** | **MVC: data, presentation, and logic** | **data model, operations** | *A Data-Centric application with two MVCs*: عدة V وC تتعامل مع M، وكل M متصل بـ database |
| **Client-server** | **Server (main functions)** and **clients (requesting services)** | **communication protocol/service specifications** | *A client-server Architecture*: Client 1، 2، 3 ↔ Server (request/response) |

- ⭐ *Many **web applications** and many **desktop applications** use the **data-centric** architectural style.*

> ⚠️ ربط الـ **Focus** بكل نمط سؤال امتحاني محتمل. احفظ الأربعة كما هي.
> في رسمة MVC: **C modifies M**، و**M updates V**.

---

## 8. التنفيذ (Implementation) ⭐⭐ [C02.00 س 22–23]

- **Goal:** *Writing the code!*
- **Some of the PM-relevant activities during implementation (4):**
  1. Collection of **productivity and size metrics**
  2. Collection of **quality metrics**
  3. Use of **coding and documentation standards**
  4. **Code management practices** (versioning; code releasing standards)

---

## 9. التحقق والمصادقة (Verification and Validation) ⭐⭐⭐ [C02.00 س 24–27]

### 9.1 التعريف [C02.00 س 25]

> **Validation = are we building the right system?**
> **Verification = did we build the system right?**

- *Collectively known with the acronym **V&V**.*
- *Part of **quality management**.*
- *The **main (but not the only)** way of performing V&V for software systems is **testing**.*

> ⚠️ **أهم فخ في الفصل:** **Validation = the right system** (هل نبني النظام الصحيح الذي يريده العميل؟). **Verification = the system right** (هل بنينا النظام بشكل صحيح؟).
> وفي [C02.00b س 10]: **Verification = does it work right?** (التنفيذ يعمل كما هو متوقع)، و**Validation = is it the right thing?** (النظام يفعل ما قصدته المتطلبات).
> ⚠️ "Testing هو الطريقة **الوحيدة** للـ V&V" عبارة **خاطئة**: النص *main (but not the only)*.

### 9.2 أنواع الاختبار ⭐⭐⭐ [C02.00 س 26]

| النوع | **Scope** | تفاصيل |
|---|---|---|
| **Unit testing** | **a piece of code, such as a class** | — |
| **Integration testing** | **the interaction between two components** | **Mars Climate Orbiter bug**: two components used **different units (metric and imperial)**; **~400M USD loss** |
| **System testing** | **the system behaves as expected and implements correctly all the requirements** | **Test cases** |
| **Usability testing** | verifying whether the **user experience and interaction is intuitive, effective, and satisfying** | **Used to reduce the probability of human errors (safety-critical systems)** |

> ⚠️ مثال **Mars Climate Orbiter** يخص **Integration testing**.
> 🔬 حدث ذلك عام 1999. والرقم المعتمد في الامتحان هو رقم السلايد **~400M USD**.

### 9.3 عملية اختبار النظام (The System Testing Process) ⭐⭐ [C02.00 س 27]

مخطط نشاط (activity diagram):

1. **Test Plan Definition** (المدخل: **Requirements**) ← المخرج: **Test Cases**
2. **Test Plan** (المدخل: Test Cases) ← المخرج: **Test Plan**
3. **Test Execution** (المدخلات: **System** + **Test Plan**) ← المخرج: **Test Report**
4. نقطة قرار:
   - **[errors]** ← **Fixing** ← يعدّل **System** ويعود إلى **Test Plan Definition**
   - **[no errors]** ← النهاية

---

## 10. النشر (Deployment) ⭐⭐⭐ [C02.00 س 28–31]

### 10.1 الهدف والاهتمامات والعوامل [C02.00 س 29]
- **Goal:** *Installing the new system and **making it operational**.*
- **Some concerns (3):**
  1. Ensuring **continuity of business operations**
  2. **Migrating data**
  3. **Transitioning to operations and maintenance**
- **Factors to consider (3):**

| العامل | السؤال |
|---|---|
| **The human factor** | is the people **ready to use** the system? |
| **The data factor** | is all the data which is needed for the system to run **available to the new software**? |
| **The hardware factor** | are all **interfaces ready and functional**? |

### 10.2 أساليب النشر (Approaches) ⭐⭐⭐ [C02.00 س 30]

| الأسلوب | التعريف (نص السلايد) |
|---|---|
| **Cut-over** | the new system **replaces** the old one |
| **Parallel Approach** | the old and the new system **operate simultaneously for a period** |
| **Piloting** | the new system is installed for a **limited number of users** or for a **specific business unit** |
| **Phased Approach** | **functions** are rolled out **incrementally** |

> ⚠️ **Piloting** = جزء من **المستخدمين أو الوحدات**. **Phased** = جزء من **الوظائف** على مراحل. لا تخلط بينهما.

### 10.3 إدارة تطور البرمجيات (Managing Software Evolution) ⭐⭐ [C02.00 س 31]

| البيئة | من يعمل عليها | محتواها |
|---|---|---|
| **Development Environment** | **Project Development Team** | System + **Fake Data** |
| **Testing Environment** | **Project Testing Team** | System + **Fake Data** |
| **Production Environment** | **Employees** | System + **Data** (حقيقية) |

**الانتقالات:**
- Development → Testing: **"System ready for testing"**
- Testing → Production: **"System, Project, and Organization ready for production"**

> ⚠️ البيانات **الحقيقية** في بيئة **Production** فقط. بيئتا Development وTesting تستخدمان **Fake Data**.

---

## 11. التشغيل والصيانة (Operations and Maintenance) ⭐⭐⭐ [C02.00 س 32–34]

### 11.1 الهدف والأنشطة [C02.00 س 33]
- **Goal:** *Ensuring **the system runs smoothly**.*
- **Activities (4):**
  1. Providing **Technical Support**
  2. **Monitoring system performance**
  3. **Collecting and managing tickets** (clarifications, bugs, requests for improvement)
  4. **Trigger maintenance activities**

**دورة حياة البلاغ عن الخطأ (bug lifecycle):**

```
[a user reports a bug] → Unconfirmed → ◇ → Confirmed → In Progress → Resolved → ◇ → Closed
                                       │                                ↑        │
                                       └─[bug is not present, e.g. ─────┘        │
                                          reported by mistake]                   │
                         Confirmed ←──────────[solution is not satisfactory]─────┘
```

- **Unconfirmed → Resolved** مباشرة إذا **[bug is not present, e.g. reported by mistake]**.
- **Resolved → Confirmed** (رجوع) إذا **[solution is not satisfactory]**.

### 11.2 أنواع الصيانة الأربعة ⭐⭐⭐ [C02.00 س 34]

| النوع | التعريف (نص السلايد) |
|---|---|
| **Corrective** | relative to **fixing an issue discovered after the release** of the system |
| **Preventive** | relative to **fixing an issue discovered, but not occurred** (or, at least, signaled by users) |
| **Adaptive** | relative to **adapt a system to changed external conditions** |
| **Perfective** | relative to **improve some characteristics** of a system, like, for instance, **performances** |

> ⚠️ **فخاخ:**
> - **Corrective** = مشكلة **ظهرت فعلاً** بعد الإصدار. **Preventive** = مشكلة **اكتُشفت لكنها لم تحدث** (أو لم يبلّغ عنها المستخدمون).
> - **Adaptive** = تغيّر **خارجي** (نظام تشغيل جديد، قانون جديد...). **Perfective** = **تحسين** (مثل الأداء).

---

## ملاحظات على نص السلايدات
- [C02.00b س 6]: "software **in** going to be run" صوابها **is**، و"what the user**s** sees" صوابها **user sees**.
- [C02.00 س 21]: "communication **protocolo**" صوابها **protocol**.
- [C02.00 س 14]: "the same requirement**s** is described twice" صوابها **requirement**.
- [C02.00b س 10]: "verifies that **the the** implementation" تكرار مطبعي.
- عنوان C02.00 في الشريحة الأولى "Processes" واسم ملفه "Activities"، والعكس تقريباً في C02.00b. المحتوى هو نفس الوحدة.

---

## 🎯 خلاصة للامتحان

1. **المراحل الست** بالترتيب، و**تكلفة التغيير تزداد** مع التقدم.
2. تعريف **Software Process** و**Process Model** (abstract representation, particular perspective)، و**الخصائص الأربع للعملية**.
3. **Building blocks:** what (Business Modeling، Requirements) · how (Architectural Design، Implementation) · v&v · going live (User Documentation، Distribution & Deployment، Maintenance). و**Maintenance كمشروع جديد** في الأساليب الحديثة.
4. **Transversal concerns الأربعة.**
5. **صيغ المتطلبات الثلاث** ومزايا وعيوب كل منها (جدول 5.2).
6. **أنشطة هندسة المتطلبات الأربعة**، وأدوات الهيكلة الثلاث، و**FURPS**.
7. **User-centered analysis (understanding) vs design (specifying، mock-ups).**
8. مشكلات **Requirements Validation** الثلاث، والسيناريوهان.
9. **BP Modeling (models) vs BP Re-engineering (plans، as is / to be)**، وطرق جمع المعلومات الثلاث، والمعلومات الأربع.
10. **مخرجات System Design الثلاثة**، و**natural decomposition of work**.
11. **الأنماط المعمارية الأربعة ومحور تركيز (Focus) كل منها**، وأن **data-centric** شائع في تطبيقات الويب وسطح المكتب.
12. **أنشطة Implementation الأربعة** المهمة لإدارة المشروع.
13. **Validation = right system** / **Verification = system right**، وV&V جزء من **quality management**، وtesting هي **الطريقة الرئيسية لا الوحيدة**.
14. **أنواع الاختبار الأربعة ونطاقها (Scope)**، وMars Climate Orbiter = **Integration**، وwhite box مقابل black box.
15. **عملية System Testing** (Test Plan Definition ← Test Plan ← Test Execution ← [errors] Fixing).
16. **Deployment:** الاهتمامات الثلاثة، والعوامل الثلاثة، و**الأساليب الأربعة**.
17. **البيئات الثلاث** (Fake Data مقابل Data).
18. **أنشطة O&M الأربعة**، ودورة حياة الـ bug، و**أنواع الصيانة الأربعة**.
