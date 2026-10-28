# Chapter 3 (Part 2) – COCOMO, Scheduling, Optimizing, Budgeting, Monitoring (EVA), Agile, Closing

> الجزء الأول من الفصل 3 (Feasibility، Goals، WBS، Estimating، FP، OP) في [Notes-Ch03.md](Notes-Ch03.md).
>
> المصدر: سلايدات Adolfo Villafiorita (©2014)، الضغط الثاني (C03):
>
> | الرمز | الملف | الشرائح |
> |---|---|---|
> | **[C03.04b س N]** | COCOMO – Constructive Cost Modeling | 29 |
> | **[C03.05 س N]** | Project Scheduling | 37 |
> | **[C03.06 س N]** | Optimizing the Plan | 25 |
> | **[C03.07 س N]** | Costing and Budgeting | 24 |
> | **[C03.08 س N]** | Project Execution, Monitoring, and Control (ملف C03.08-09) | 39 |
> | **[C03.09 س N]** | Agile Monitoring and Control | 13 |
> | **[C03.10 س N]** | Project Closing | 13 |
>
> 🔬 / 💡 = إضافة من خارج السلايدات للفهم فقط. ✍️ = تحليل أو حساب مني. ✅ = حسبته بنفسي وتحققت منه ببرنامج.
> لم يصلني فيديو للدكتور لهذه المحاضرات بعد، فكل ما هنا من نص السلايدات.

---

# الجزء الأول: COCOMO (C03.04b)

## 1. نموذج COCOMO: الأساسيات ⭐⭐⭐ [C03.04b س 2–4]

**[س 2]**
- *A **family of empirical models** based on analysis of projects of different companies.*
- *Long history from **COCOMO-81 (1981)** up to **COCOMO-II (1999, 2000)**.*
- *Extended to cover different development processes and other aspects, such as quality (**COQUALMO**).*

**[س 3]**
- *COCOMO is based on **a physical measure (source lines of code)**.*
- *Estimations become **more precise as we move with development**.*
- **Estimation errors:** *Initial estimations can be wrong by **a factor of 4x**.* As we move with the development process, estimations become more precise (and the model takes into account more detailed parameters).

**البنية العامة [س 4]** ⭐⭐⭐

```
OUTPUT = A · (size)^B · M
```

- *All COCOMO models have **the same basic structure**.*
- *OUTPUT can be **effort or time**.*
- *The fundamental measure is **code size** (expressed in **source lines of code**).*
- *Code size has **an exponential effect** on effort (**although very close to 1**).*
- ***Various adjustment factors** are used to make the model more precise* (هذا هو M).

## 2. COCOMO 81 ⭐⭐⭐ [C03.04b س 5–18]

### 2.1 ثلاثة نماذج وتعريفات [س 6]

| النموذج | الوصف |
|---|---|
| **BASIC** | **quick estimation, early development stage** |
| **INTERMEDIATE** | **more accurate**, needs **some product characteristics**, more mature development stage |
| **ADVANCED** (Detailed) | **most detailed**, requires more information |

- **In all COCOMO models:**
  - ⭐ ***1 person month = 152 work-hours***
  - ⭐ ***SLOC is DSI (delivered source instructions)***: only the code **delivered to the client**. E.g. **unit testing, conversion code, utilities, ... do not count**.

> ⚠️ في COCOMO: **الشهر = 152 ساعة**. أما في وحدة التقدير (C03.04) فالشهر = 20 يوماً.

### 2.2 أنواع المشاريع الثلاثة ⭐⭐⭐ [س 7]

| النوع | الوصف | الصعوبة |
|---|---|---|
| **ORGANIC** | **small teams, familiar environment, well-understood applications, simple non-functional requirements** | **EASY** |
| **SEMI DETACHED** | project team may have **experience mixture**, system may have **more significant non-functional constraints**, organization may have **less familiarity** with application | **HARDER** |
| **EMBEDDED** | **tight constraints**, including local regulations and operational procedures; **unusual for team to have deep application experience** | **HARD** |

### 2.3 النموذج الأساسي (Basic Model) ⭐⭐⭐ [س 8–10]

```
PM   = A_PM · (KSLOC)^B_PM
TDEV = A_TDEV · (PM)^B_TDEV
```
- **KSLOC** = thousands of delivered source lines of code
- **M is equal to 1** (and therefore it does not appear in the formulae)

| النوع | A_PM | B_PM | A_TDEV | B_TDEV |
|---|---|---|---|---|
| **Organic** | **2.4** | **1.05** | **2.5** | **0.38** |
| **Semi-detached** | **3** | **1.12** | **2.5** | **0.35** |
| **Embedded** | **3.6** | **1.2** | **2.5** | **0.32** |

> 💡 **طريقة الحفظ:** A_TDEV = **2.5 دائماً**. A_PM يزيد بمقدار 0.6 (2.4، 3، 3.6)، وB_PM يزيد (1.05، 1.12، 1.2)، وB_TDEV يقل (0.38، 0.35، 0.32).

**[س 9]: COCOMO exponential effect (vs. linear):** منحنى effort مقابل size، والجهد ينمو **أسرع من الخطي**.

**مثال السلايد [س 10]: 50 KDSI لمشروع organic** ✅

| | PM | TDEV | Team |
|---|---|---|---|
| **Organic** | **146** | **16.6** | **8.8** |
| **Semi-detached** | **240** | **17.0** | **14.1** |
| **Embedded** | **394** | **16.9** | **23.3** |

**الحساب الصحيح ✍️✅ (Organic):**
- PM = 2.4 × 50^1.05 = 2.4 × 60.8 ≈ **146 person-months**
- TDEV = 2.5 × 146^0.38 ≈ **16.6 months**
- Team = PM / TDEV = 146 / 16.6 ≈ **8.8 ≈ 9 persons**

> ⚠️ **خطأ في السلايد:** أسطر المثال تكتب `TDEV = 2.5 (371.54)^0.38` و`Team = 371.54 / 23.69`. الرقم 371.54 **لا علاقة له بالمثال**: 2.5 × 371.54^0.38 = 23.69 وليس 16، و371.54 / 23.69 = 15.7 وليس 9. النتائج النهائية في السلايد (16 month و9 person) والجدول **صحيحة**، فاحسب كما في الحساب الصحيح أعلاه: **TDEV من PM نفسه (146)**.
>
> 💡 **لاحظ في الجدول:** PM يتضاعف تقريباً من Organic إلى Embedded، لكن TDEV شبه ثابت (~17 شهراً). إذن الفرق يذهب إلى **حجم الفريق**.
> ⭐ **Team Size = PM / TDEV** ([س 28]: *Team Size = PDEV / TDEV*).

### 2.4 النموذج المتوسط (Intermediate COCOMO) ⭐⭐⭐ [س 11–14]

**[س 11]**
- More fine grained characterization, which uses attributes (**effort multipliers**) to take into account: **functional and non-functional requirements** · **project attributes**.
- ⭐ ***The effort multipliers are organized in 4 classes and 15 sub-items.***
- *The importance of each attribute is qualitatively evaluated between **1 (very low) and 6 (extra high)**.*
- *Each value corresponds to a multiplier, in the range **[0.7, 1.66]** (**multiplier < 1 implies reduced cost**).*
- *All the values are **multiplied together** to modulate effort.*

**الصيغ [س 12]:**
```
PM_nominal = A_PM · (KSLOC)^B_PM
PM         = PM_nominal · Π (i=1..15) EM_i
TDEV       = A_TDEV · (PM)^B_TDEV
```

| النوع | A_PM | B_PM | A_TDEV | B_TDEV |
|---|---|---|---|---|
| **Organic** | **3.2** | 1.05 | 2.5 | 0.38 |
| **Semi-detached** | **3.0** | 1.12 | 2.5 | 0.35 |
| **Embedded** | **2.8** | 1.2 | 2.5 | 0.32 |

> ⚠️ **فخ:** في **Intermediate** تتغير قيم **A_PM فقط** (3.2، 3.0، 2.8)، وتصبح **تتناقص** بعد أن كانت تتزايد في Basic (2.4، 3، 3.6). باقي الثوابت كما هي.

**جدول المعاملات (15) [س 13]:**

| الفئة | المعامل | Very Low | Low | Nominal | High | Very High | Extra High |
|---|---|---|---|---|---|---|---|
| **Product** | **RELY** Required Software Reliability | 0.75 | 0.88 | 1.00 | 1.15 | 1.40 | |
| | **DATA** Database Size | | 0.94 | 1.00 | 1.08 | 1.16 | |
| | **CPLX** Product Complexity | 0.70 | 0.85 | 1.00 | 1.15 | 1.30 | 1.65 |
| **Computer** | **TIME** Execution Time Constraints | | | 1.00 | 1.11 | 1.30 | 1.66 |
| | **STOR** Main Storage Constraints | | | 1.00 | 1.06 | 1.21 | 1.56 |
| | **VIRT** Virtual Machine Volatility | | 0.87 | 1.00 | 1.15 | 1.30 | |
| | **TURN** Computer Turnaround Time | | 0.87 | 1.00 | 1.07 | 1.15 | |
| **Personnel** | **ACAP** Analyst Capability | 1.46 | 1.19 | 1.00 | 0.86 | 0.71 | |
| | **AEXP** Applications Experience | 1.29 | 1.13 | 1.00 | 0.91 | 0.82 | |
| | **PCAP** Programmer Capability | 1.42 | 1.17 | 1.00 | 0.86 | 0.70 | |
| | **VEXP** Virtual Machine Experience | 1.21 | 1.10 | 1.00 | 0.90 | | |
| | **LEXP** Programming Language Experience | 1.14 | 1.07 | 1.00 | 0.95 | | |
| **Project** | **MODP** Use of Modern Programming Practices | 1.24 | 1.10 | 1.00 | 0.91 | 0.82 | |
| | **TOOL** Use of Software Tools | 1.24 | 1.10 | 1.00 | 0.91 | 0.83 | |
| | **SCED** Required Development Schedule | 1.23 | 1.08 | 1.00 | 1.04 | 1.10 | |

> 💡 **النمط:** في **Product** و**Computer**: كلما **ارتفع** التقييم **زاد** الجهد (أكثر تعقيداً = أصعب). في **Personnel** و**Project** (عدا SCED): كلما **ارتفع** التقييم **قلّ** الجهد (فريق أكفأ وأدوات أفضل = أسهل). **Nominal = 1.00 دائماً.** و**SCED** يكون أقل قيمة (1.00) عند Nominal، فأي ضغط على الجدول أو إرخاء له يزيد الجهد.

**الفئات الأربع [س 14]:**
- **PRODUCT** = RELY × DATA × CPLX
- **COMPUTER** = TIME × STOR × VIRT × TURN
- **PERSONNEL** = ACAP × AEXP × PCAP × VEXP × LEXP
- **PROJECT** = MODP × TOOL × SCED
- *The impact of the parameters is between **[0.09, 73.28]**.*
- *The PM (or team) estimates the values of parameters to predict actual effort.*
- **مثال:** *If the "required software reliability" is **low**, the predicted effort is **0.88** of the one computed with the basic formula.*

> ✅ حاصل ضرب أصغر القيم = **0.089 ≈ 0.09** (يطابق السلايد). وحاصل ضرب أكبر القيم من الجدول ≈ **72.38**، والسلايد يكتب **73.28** (غالباً تبديل أرقام). في الامتحان اعتمد رقم السلايد **[0.09, 73.28]**.
>
> ✍️ **مثال كامل:**
> - المعطيات: 50 KSLOC، organic intermediate، وRELY = High (1.15)، وPCAP = High (0.86)، وباقي المعاملات Nominal.
> - PM_nom = 3.2 × 50^1.05 = 3.2 × 60.8 ≈ **194.6**
> - EAF = 1.15 × 0.86 = **0.989**
> - PM = 194.6 × 0.989 ≈ **192.5**
> - TDEV = 2.5 × 192.5^0.38 ≈ **18.4 شهراً**

### 2.5 النموذج التفصيلي (Detailed/Advanced Model) [س 15–16]
- Has **more detailed multipliers for each development phase**.
- **Organizes the parameters hierarchically**, to simplify the computation of systems made of **several modules**.
- **Projects are organized in four phases:**
  1. **Requirements Planning and Product Design (PRD)**
  2. **Detailed Design (DD)**
  3. **Code and Unit Test (CUT)**
  4. **Integration Test (IT)**
- **EM are given and estimated per phase**. Phase data is then **aggregated** to get the total estimation.
- **مثال [س 16]: ACAP** لكل مرحلة:

| Rating | RPD | DD | CUT | IT |
|---|---|---|---|---|
| Very Low | 1.8 | 1.35 | 1.35 | 1.5 |
| Low | 0.85 | 0.85 | 0.85 | 1.2 |
| Nominal | 1 | 1 | 1 | 1 |
| High | 0.75 | 0.9 | 0.9 | 0.85 |
| Very High | 0.55 | 0.75 | 0.75 | 0.7 |

### 2.6 الصيانة في COCOMO ⭐⭐ [س 17–18]
- *COCOMO can also be applied to predict effort during **system maintenance** (= small updates and repairs during the operational life of a system).*
- *Most development parameters apply both to development and maintenance (**some do not: SCED, RELY, MODP**).*
- *One essential input is an estimation of the **ACT (annual change traffic)**.*

```
ACT = (%Added + %Modified) / 100
PM  = ACT · PM_nom · EAF_maint
```

> ✍️ **مثال:** إذا أُضيف 10% وعُدّل 5% سنوياً، فإن ACT = 0.15. وإذا كان PM_nom = 146 وEAF_maint = 1، فإن جهد الصيانة السنوي ≈ **21.9 person-months**.

## 3. COCOMO II ⭐⭐⭐ [C03.04b س 19–25]

**لماذا COCOMO II؟ [س 20]** — يبني على COCOMO 81 ليأخذ في الحساب:
- **New development processes** (e.g., spiral)
- **Increased flexibility** in software development (e.g. **reuse, automatic code generation**)
- **Need for decision making with incomplete information**
- **New data** about projects (**161 projects vs. 61**)

**النماذج الفرعية [س 21]:**

| النموذج | متى يُستخدم |
|---|---|
| **Application Composition Model** | **For prototyping** |
| **Early Design Model (ED)** | Used when **requirements are available but design has not yet started** |
| **Post-architecture model (PA)** | Used **once the system architecture has been designed** and more information is available |
| **Reuse model** | Used to compute the effort of **integrating reusable components** |

**مراحل النموذج [س 22]** (على خط System Development):

| Concept Ready | Requirements Ready | Design Ready |
|---|---|---|
| **Object Points** | **Revised COCOMO (13 pars.)** | **Revised COCOMO (23 pars.)** |

> 💡 هنا تتصل **Object Points** (من الجزء الأول) بـ COCOMO II: تُستخدم في مرحلة **المفهوم (Concept)**.

**صيغ ED وPA [س 23]** ⭐⭐⭐

```
PM_NS   = 2.94 · (SIZE)^E · Π (i=1..n) EM_i
E       = 0.91 + 0.01 · Σ (j=1..5) SF_j
TDEV_NS = 3.67 · (PM_NS)^F
F       = 0.28 + 0.01 · Σ (j=1..5) SF_j
```

- ⭐ ***The exponent depends on adjustment factors (rather than being just a constant as in COCOMO '81).***
- *All constants can (need to) be adjusted with organization-dependent values.* (Strongly recommended: **2.94, effort multiplier** and **3.67, schedule multiplier**)
- ⭐ ***The difference between ED and PA is the number of parameters.***

> 🔬 في المرجع الأصلي لـ COCOMO II.2000: F = 0.28 + **0.2 × 0.01** × ΣSF. السلايد يكتب 0.01. **في الامتحان اعتمد صيغة السلايد.**

**Effort Multipliers [س 24]:**
- **From 7 (Early Design) to 17 (Post Architecture)**, according to the level of detail needed.
- Nominal level always has EM = **1.0**.
- **مثال:** نظام يتحكم في طيران طائرة: **RELY = 'very high'**، أي **EM = 1.26**، أي **26% more effort** than a typical project.
- جدول الربط (Early Design ← Post-Architecture):

| Early Design | المعنى | Post-Architecture المقابلة |
|---|---|---|
| **RCPX** | Product reliability and complexity | RELY, DATA, CPLX, DOCU |
| **RUSE** | Required reuse | RUSE |
| **PDIF** | Platform difficulty | TIME, STOR, PVOL |
| **PERS** | Personnel capability | ACAP, PCAP, PCON |
| **PREX** | Personnel experience | AEXP, PEXP, LTEX |
| **FCIL** | Facilities | TOOL, SITE |
| **SCED** | Required Development Schedule | SCED |

**Scale Factors (5) [س 25]** ⭐⭐ — تحدد الأس E:

| العامل | المعنى |
|---|---|
| **PREC – Precedentedness** | how **novel** the project is for the organization |
| **FLEX – Flexibility** | development flexibility (e.g. rigidity of compliance to requirements) |
| **RESL – Design/Risk** | **thoroughness of design and risk resolution** |
| **TEAM – Team Cohesion** | |
| **PMAT – Process Maturity** | maturity with respect to the **CMMI questionnaire** |

## 4. خلاصة التقنيات الخوارزمية ⭐⭐⭐ [C03.04b س 27–29]

**COCOMO Considerations [س 27]:**
- *A series of **progressively more complex models**.*
- ⭐ *COCOMO computes **both D and E**, and **manpower is derived from D and E**.* (we often estimate E, decide M, and compute only D)
- ⭐ ***Project cost estimates may be self-fulfilling**: the estimate defines the budget and the product is adjusted to meet the budget.*
- *A precise application requires organizations to **setup their own measurement programs** (to fine-tune parameters).*
- *Models need to be **adapted to changing technologies**, and technology changes fast... it might be difficult to keep it up to date.*

**Recap [س 28]:** *Based on **system characteristics** and **productivity metrics collected about past projects**.*

| النموذج | المسار |
|---|---|
| **Function Points** | Req → UFP → FP, MM/FP · أو: Req → UFP → SLOC/UFP and COCOMO |
| **Object Points** | Screens, Reports, Modules → NOP, NOP/Month |
| **COCOMO** | SLOC → PDEV, TDEV → **Team Size = PDEV / TDEV** |

**The Improvement "factory" [س 29]:** ثلاثة مسارات:
- **Development:** Product Specification ← Estimation ← (إذا كان *estimation not ok* نعود إلى Specification) ← Development.
- **Measurement Program:** Estimations Collection (من Specification ومن Estimation)، وActual Data Collection (من Development).
- **Improvement Program:** **Model Tuning** و**Organization Tuning**.

---

# الجزء الثاني: الجدولة (Project Scheduling) (C03.05)

## 5. نظرة عامة ⭐⭐⭐ [C03.05 س 2–6]

**أهداف الوحدة [س 2]:** Making the WBS into a schedule · Understanding **dependencies** · Learning the **Critical Path** technique · Learning how to **level resources**.

**[س 4]**
- **We have:** A **WBS** (activities) · **Effort (duration) estimations** for each element.
- **We want:** when each activity starts and ends, when we need resources, when we deliver.
- **Process (3):**
  1. **Identify constraints (dependencies)**
  2. **Allocate and level resources**
  3. **Find the critical path and iterate** till the plan is satisfactory
- ⭐ **Output: Gantt Chart**

**The modern Gantt chart [س 5]:**
- **Textual Outline + Calendar Graph**
- **Activities as bars** (possibly annotated with names and resources)
- **Deliverables (as diamonds)**
- **Activities can be grouped** (information of group is **derived by lower level activities**)
- **Dependencies among tasks**

**[س 6]:** الـ Gantt الحديث يتبع بنية الـ WBS (Project ← 1. Group 1 ← 1.1 Task 1 ...).

## 6. الاعتماديات (Dependencies) ⭐⭐⭐ [C03.05 س 7–13]

**[س 8]**
- *The execution of activities is constrained by **the logic of the plan*** (you do not build the roof before the foundations).
- **Hard and soft dependencies.**
- ⭐ When using planning tools: **Specify only "hard" dependencies**. **"Soft" dependencies are typically inserted by the planning tool.**

| | **Hard Dependencies** [س 9] | **Soft Dependencies** [س 10] |
|---|---|---|
| **الطبيعة** | *Not much you can do about it...* | ***Due to a choice** among all possible alternative plans* |
| **المصدر** | • From **the project "logic"** (e.g. testing has to come after coding) • From **external dependencies** (e.g. a contract sign-off; a particular alignment of planets to launch a spacecraft) | • From **discretionary choices** (e.g., the PM chooses the order in which modules are developed) • From **resource availability and leveling** (e.g., two tasks relying on the same resource) |
| **ملاحظة** | Eliminating hard dependencies can be done, **at a cost** (e.g., increased risk, re-work) | As time progresses, it might become **difficult or impossible to "undo"** soft dependencies (e.g. a resource shared by different projects) |

### 6.1 أنواع علاقات الاعتماد الأربعة ⭐⭐⭐ [س 11]

| العلاقة | المعنى | ملاحظة |
|---|---|---|
| **Finish-to-Start (FS)** | **B cannot start till A finishes** | ⭐ **Most commonly used** |
| **Start-to-Start (SS)** | **B cannot start till A starts** | مثال: Perform experiment; monitor experiment |
| **Finish-to-Finish (FF)** | **B cannot finish till A finishes** | |
| **Start-to-Finish (SF)** | **B cannot finish till A starts** | ⭐ **(rare)** |

### 6.2 Lead وLag ⭐⭐ [س 12]
- *Dependencies between activities can have **a non zero duration**.*
- **Lag time** = the delay introduced by the dependency is **positive** (some time passes between the two tasks).
- **Lead time** = the duration of the dependency is **negative** (the activities **partially overlap**).

### 6.3 قواعد عملية [س 13]
- Use **milestones (and deliverables)** to clearly mark **"phase" transitions**.
- **Try and minimize task dependencies** (to minimize delays).
- **Evaluate alternatives.**
- Certain activities might just **depend on calendar** (constrained by dates).
- **Take into account all dimensions (cost, quality, and time)**: minimizing time might increase costs and risks, and compromise quality.

## 7. طريقة المسار الحرج (Critical Path Method) ⭐⭐⭐ [C03.05 س 14–28]

### 7.1 التعريف [س 15]
- *Not all activities are equally important or critical in a plan.*
- *The critical path method looks at **those activities which determine the duration of a plan**.* These activities constitute **the critical path**.
- ⭐ ***Any arbitrarily small delay in any activity in the critical path will delay the finish date of a project.***
- *The computation is based on **Network Diagrams** (a graph representation of the plan).*

### 7.2 مخططات الشبكة (Network Diagrams) ⭐⭐⭐ [س 16–21]

**[س 16]**
- **Developed in the 1950's.**
- A graphical representation of the tasks (plan as graph). Visualize the flow of tasks & relationships.
- **Two classic formats:** **AOA** (Activity on Arc/Arrow) · **AON** (Activity on Node).
- **Conventions:** Each task labeled with an **identifier and a duration** · There is **one start and one end event** · **Time goes from left to right**.

| | **AOA** (Activity on Arrow) | **AON** (Activity on Node) |
|---|---|---|
| **اسم آخر** | **ADM** (Activity Diagramming Method) | **PDM** (Precedence Diagramming Method) |
| **الدوائر/العُقد** | **Circles represent Events** (e.g. 'start' or 'end' of a task) | **Tasks are on Nodes** |
| **الأسهم** | **Lines represent Tasks**, such as 'Design' | **Arcs represent dependencies** between tasks |
| **المقارنة [س 19]** | **Initially used by Walker and Kelly for PERT** · **Simpler to use for certain algorithms** | **More flexible and easier to draw** |

- ⭐ *"... we will stick (mostly) to **AON**."*

**مثال المقارنة [س 20–21]:**

| Activity | Predecessors | Duration |
|---|---|---|
| A | None | 3 months |
| B | None | 4 months |
| C | A | 3 months |
| D | A, B | 1 month |
| E | B | 2 months |

- في **AOA**: 1→2 (A)، و1→3 (B)، و2→5 (C)، و3→5 (E)، و4→5 (D)، مع **سهمين وهميين (dummy)** منقطين: 2→4 و3→4، لأن D تعتمد على A **و**B معاً.
- ⭐ *In the AOA notation, some dependencies might require **"dummy" arcs and nodes**.*
- ⭐ *Since we can/have to add nodes and arcs, **a plan does not have a unique AOA** associated to it.*

> ✍️✅ **حل المثال:**
> - مدة المشروع = **6 أشهر**.
> - يوجد **مساران حرجان**: **A→C** (3+3=6) و**B→E** (4+2=6).
> - النشاط **D** وحده له slack = **1**: يبدأ مبكراً عند 4 (بعد B) وينتهي عند 5، والنهاية 6.

### 7.3 الفائض (Slack & Float, synonyms) ⭐⭐⭐ [س 23]

| النوع | التعريف |
|---|---|
| **Free Slack** | slack an activity has **before it delays next task** |
| **Total Slack** | slack an activity has **before delaying whole project** |

```
Slack Time  TS = TL − TE
```
- **TE** = **earliest** time an event can take place
- **TL** = **latest** date it can occur without extending the project's completion date or next activity

### 7.4 حساب المسار الحرج ⭐⭐⭐ [س 24–25]

**الهدف:** given a plan (activities, duration, dependencies), determine **Slack, Earliest and Latest dates** of each activity.

**شكل العقدة (AON):**

```
┌──────────────┬──────────┬──────────────┐
│ EARLIEST     │ DURATION │ EARLIEST     │
│ START        │          │ END          │
├──────────────┴──────────┴──────────────┤
│            ACTIVITY NAME               │
├──────────────┬──────────┬──────────────┤
│ LATEST       │  SLACK   │ LATEST       │
│ START        │          │ END          │
└──────────────┴──────────┴──────────────┘
```

**الخطوات [س 25]:**
1. **A forward pass** determines **the earliest start and end** dates of each activity.
2. **A backward pass** determines **the latest start and end** dates of each activity.
3. **The difference between earliest start (end) and latest start (end) is the slack** of an activity.
4. ⭐ ***The critical path is the path in which all activities have zero slack.***
5. ⭐ ***A plan always has a critical path... changing the plan changes what activities are in the critical path.***

> ✍️ **القواعد بالتفصيل:**
> - **Forward pass:** ES = **أكبر** EF بين السوابق (أو 0 للبداية)، ثم EF = ES + Duration.
> - **Backward pass:** LF = **أصغر** LS بين اللواحق (أو نهاية المشروع)، ثم LS = LF − Duration.
> - **Slack** = LS − ES = LF − EF.

**المثال الأول [س 26]** ✅
- الشبكة: S ← P (10) ← E · وS ← A (7) ← C (2) ← E · وS ← B (3) ← C.

| النشاط | Duration | ES | EF | LS | LF | **Slack** |
|---|---|---|---|---|---|---|
| **P** | 10 | 0 | 10 | 0 | 10 | **0** ⭐ |
| **A** | 7 | 0 | 7 | 1 | 8 | **1** |
| **B** | 3 | 0 | 3 | 5 | 8 | **5** |
| **C** | 2 | 7 | 9 | 8 | 10 | **1** |
| **E** (End) | 0 | 10 | 10 | 10 | 10 | **0** |

- **المسار الحرج: S → P → E** (المدة **10**).
- الأسهم المنقطة في الرسمة (a، b، c، d) توضح ترتيب الحساب:
  - a: من S إلى ES لـ P.
  - b: من EF لـ P (10) وEF لـ C (9) إلى E، ويُؤخذ **الأكبر = 10**.
  - c: من LS لـ E (10) إلى LF لـ C.
  - d: من LS لـ C (8) إلى LF لـ B.

> ⚠️ **فخ:** C تعتمد على A (EF=7) وB (EF=3)، فإن **ES لـ C = 7** (الأكبر). وفي الرجوع: LF لـ A = LF لـ B = **LS لـ C = 8**.

**المثال الثاني [س 27]** (Gantt) ✅
- Task 1 (4w) ← Task 2 (8w) وTask 3 (2w) وTask 5 (10w) · وTask 3 ← Task 4 (2w) · وTask 5 ← Task 6 (1w) ← Project End.
- **"Informal approach":** have a look at what activities **can slide** in a plan without moving the end date (**e.g. Task 3 is not in the critical path**).
- ⭐ ***CPM highlighted automatically by many Gantt charting tools.***
- ✍️ **المسار الحرج: Task 1 → Task 5 → Task 6** (4 + 10 + 1 = **15w**). Task 2 تنتهي عند 12w، وTask 3 وTask 4 تنتهيان عند 8w.

### 7.5 ملاحظات على CPM ⭐⭐⭐ [س 28]
- ***Critical path refers just to duration** and not to other characteristics such as **risk or difficulty**.*
- ***Activities which are not in the critical path can delay a plan, if the delay is long enough.***
- ***Watch out for (nearly) critical paths**: a delay in an activity in a non-critical path may make another path critical.*

## 8. تخصيص الموارد وتسويتها (Resource Allocation and Leveling) ⭐⭐⭐ [C03.05 س 29–37]

**العملية [س 30]:**
- **Inputs:** the plan (activities, constraints, effort) · project team (number, types, availability) · delivery dates.
- **Resource allocation:** *the process by which **a resource is assigned to a task**, that is, is tasked with carrying out part of the work (effort) defined in a task.*
- **Constraints:** according to availability and needs: ***no over-allocation (above maximum availability) (resource leveling)***.
- *If no solution is found, **variate some hypotheses** (e.g. increase team size, relax constraints) and iterate.*

**مثال التخصيص [س 31]** (each slot: 1 week):
- Task 1 (1w): **R1 @ 50%**.
- Task 2 (2w): **R2 full time**.
- Task 3 (1w): **R1 @ 50% + R2 @ 50%**.
- **What it means:**
  - **R1** will work **20 hours on week 1 and 2** and **20 hours on week 3**.
  - **R2** will work **40 hours on week 1 and 2** and **20 hours on week 3**.

> ✍️ Task 1 جهدها 1w (40 ساعة)، وR1 يعمل عليها بنسبة 50%، فتستغرق **أسبوعين** (D = E/M = 40/0.5 = 80 ساعة تقويمية = أسبوعان).

**استخدام الموارد (Resource Usage) [س 32]:**
- **Manpower:** **the amount of time** each resource is needed at a given time.
- **Equipment:** **the number of items** necessary at any given time.
- **Material:** **the amount of material required (consumed)** at any given time.

**كيف يُحسب؟ [س 33]**
- *Resource usage is computed by **summing the amount of work required for any given period**: a **"vertical" sum** over work assignments.*
- ⭐ ***Overallocation:** a situation in which a resource is used **above his/her/its maximum capability**.*

**مثال [س 34]** ✅ (أُضيفت Task 4: 2w، R1 full time، من T+1w):

| | W1 (T) | W2 (T+1w) | W3 (T+2w) |
|---|---|---|---|
| R1 – T1 | 20 | 20 | |
| R1 – T3 | | | 20 |
| R1 – T4 | | 40 | 40 |
| **Total R1** | 20 | **60** ⚠️ | **60** ⚠️ |
| R2 – T2 | 40 | 40 | |
| R2 – T3 | | | 20 |
| **Total R2** | 40 | 40 | 20 |

- ⭐ ***R1 is over allocated in W2 (T+1w) and W3 (T+2w)*** (60 ساعة > 40).

**المثال الكامل [س 35–37]:**
- **[س 35]:** We draw the plan highlighting **hard constraints**. The deliverable has **an unmovable delivery date**. **Allocating two resources to Task 2** allows us to satisfy the constraints.
- **[س 36]:** Problem: **Task 1 and Task 3 require the same resource**, so we are **over-allocating Resource 1**.
- **[س 37]:**
  - **Solution 1. Resource leveling:** ***insert soft constraints in your plan*** so that no resource is over allocated (does not work above 100%).
  - **Solution 2. Compression techniques** (القسم التالي).
  - **Considerations:** Resource 1 will work on the project full time. Resource 2 and Resource 3 are needed just towards the end of the project (for Task 2).

> 💡 **الربط:** تسوية الموارد **تضيف soft dependencies**، وهذا ما قصده [س 8]: الأداة تضيفها تلقائياً.

---

# الجزء الثالث: تحسين الخطة (Optimizing the Plan) (C03.06)

## 9. الاعتبارات الأولية ⭐⭐⭐ [C03.06 س 2–5]

**أهداف الوحدة [س 2]:** Learning **the techniques to shorten a plan** · Understanding **the risks** of shortening a plan.

**[س 4]**
- *The first version of your plan will **most likely show that you will not be able to deliver** according to the deadline set by the sponsor.*
- On the hypothesis that the plan is accurate, **two options**:
  1. **The project is not started** (not feasible, given the constraints).
  2. **The project is shortened**, using one of the techniques in this unit.
- ⭐ ***The "third" option (the estimations are revised) is a bad idea.***

**جعل الخطة ممكنة: 8 طرق [س 5]** ⭐⭐⭐

**أ. Change some of the hypotheses:**

| # | الطريقة | الأثر |
|---|---|---|
| 1 | **Reduce scope** | it makes some activities shorter or useless |
| 2 | **Reduce quality** | it makes some activities shorter or useless |
| 3 | **Outsource some activities** | it increases risk and, possibly, costs |

**ب. Act on the logic of the plan:**

| # | الطريقة | الاسم | الأثر |
|---|---|---|---|
| 4 | **Increase resources** | ⭐ **[PROJECT CRASHING]** | it makes the project **more costly** |
| 5 | **Evaluate alternative courses of actions** (e.g. change development process) | | might be difficult if the team is accustomed to a specific process |
| 6 | **Substitute activities** | | |
| 7 | **Break the rules: eliminate hard constraints** | ⭐ **[FAST TRACKING]** | it increases **risk**, and possibly costs, due to **re-work** |
| 8 | **Work on probability of delivering on time** | ⭐ **[CRITICAL CHAIN MANAGEMENT]** | |

> ⚠️ **الربط الامتحاني الأهم:**
> - **Crashing** = زيادة **الموارد**، فتزيد **التكلفة**.
> - **Fast Tracking** = كسر **hard constraints** وتنفيذ الأنشطة **بالتوازي/بتداخل**، فيزيد **الخطر وإعادة العمل (re-work)**.
> - **CCM** = العمل على **احتمال** التسليم في الوقت.

## 10. ضغط المشروع بزيادة الموارد (Project Crashing) ⭐⭐⭐ [C03.06 س 6–11]

**[س 7]**
- *Project duration can (often) be reduced by **assigning more labor** to project activities, in the form of **over time**, and by **assigning more resources**, such as material, equipment, etc.*
- *However, the additional labor and resources **increase the project cost**.*
- *So, the decision to reduce the project duration must be based on **an analysis of the trade-off between time and cost**.*
- > ⭐ **Project crashing is a method for shortening the project duration by reducing the time of one or more of the critical project activities to less than its normal activity time.** The objective of crashing is **to reduce project duration while minimizing the cost of crashing**.

**المثال الأول [س 8]** ✅
- Before: Task 2 cost = $3000، وTask 3 cost = $4000.
- Project crashing: **we allocate more people to Task 2 and 3**. After: Task 2 = $6000، وTask 3 = $8000.
- **CRASH TIME = 2 calendar units** (e.g. months)
- **CRASH COST = (6000 + 8000) − (3000 + 4000) = 14000 − 7000 = 7000**
- ⭐ ***Crashing convenient according to costs of delivering late.***

> ✍️ **القاعدة:** Crash Cost = (تكلفة الأنشطة بعد الضغط) − (تكلفتها قبل الضغط). والضغط مُجدٍ إذا كانت **غرامة التأخير ≥ تكلفة الضغط**.

**المثال الثاني (simple) [س 9–11]** ✅
- المشروع متأخر **4 أسابيع**، وكل أسبوع تأخير له غرامة.
- **تكلفة تقليص Task 2 وTask 3:** 10K لأسبوع · 60K لأسبوعين · 90K لثلاثة · 120K لأربعة.

| تقليص بعدد أسابيع | 4 | 3 | 2 | **1** | 0 |
|---|---|---|---|---|---|
| **Overrun Cost** (غرامة التأخير المتبقي) | 0K | 20K | 40K | **60K** | 80K |
| **Project crashing costs** | 120K | 90K | 60K | **10K** | 0K |
| **Cumulative Costs** | 120K | 110K | 100K | **70K** ⭐ | 80K |

- ⭐ ***Best solution (only if costs matter): shorten by a week** (cumulative costs is the minimum value).*
- **Other considerations** might make other choices more appealing:
  - **Delivering on time might be essential to keep a client** → we might decide to incur increased expenditures.
  - We might decide to **deliver late** (and keep activities as they are) **to avoid having our team work overtime** or because **risks associated to decreased quality** might increase with shortening activities.

> ⚠️ **تعارض في السلايدات:** [س 9] تقول الغرامة **20K euro per week**، و[س 10] تقول **10K euro per week**، لكن أرقام جدول [س 10] نفسه (0، 20، 40، 60، 80) مبنية على **20K/أسبوع**. **اعتمد 20K** لأنها المستخدمة في الحساب، والنتيجة: **الأمثل تقليص أسبوع واحد بتكلفة إجمالية 70K**.
> ✍️ **طريقة الحساب:** لكل خيار: Cumulative = غرامة (الأسابيع المتأخرة المتبقية × الغرامة الأسبوعية) + تكلفة الضغط. ثم اختر **الأقل**.

## 11. التنفيذ المتداخل (Fast Tracking) ⭐⭐⭐ [C03.06 س 12–16]

**[س 13]**
- *Fast tracking is based on the fact that **deliverables of activities are incrementally produced (and refined) during the execution** of the activity.*
- **مثال:** a requirement document is **not written on the last day** of the "requirement writing" activity. Rather it gets written **a bit at a time**.
- الرسمة: منحنى تقدم الـ Deliverable. ⭐ ***Example: in the last 20% of the time only 5% of the progress is achieved.***

**[س 14]:** *If the last 5% is **not the critical part** of your deliverable, then we could **start the activities depending on the requirement document earlier**.*

**[س 15]:** ⭐ ***Fast tracking works by overlapping activities which would otherwise be sequential.***

**المخاطر وقواعد عملية [س 16]:**
- ⭐ ***Fast tracking is risky and it might cause rework.***
- When deciding **what dependencies are better to break**, consider:
  - **How the deliverable production will progress** (will it produce intermediate outputs?) **and consolidate** (will the intermediate output be stable?)
  - **The risk involved in changes to the output** (what is the consequence of re-work in the subsequent activity; how will it affect the rest of the plan?)

> 💡 الربط: Fast tracking يحوّل علاقة **FS** إلى علاقة فيها **Lead time** (تداخل)، انظر القسم 6.2.

## 12. إدارة السلسلة الحرجة (Critical Chain Management – CCM) ⭐⭐⭐ [C03.06 س 17–25]

**الفكرة [س 18]**
- *CCM starts from the assumption that **estimations are average guesses**.*
- *Saying that an activity lasts X means that **most of the times** the activity will take X. There could be cases in which it takes shorter or longer.*
- *To manage contingencies (and contrast their optimism), **project managers pad their estimations**, moving them to the **"pessimistic" side**.*
- ⭐ ***However, only some of the buffers will actually be needed.***

**لماذا CCM فعّال؟ سببان إحصائيان [س 19]** ⭐⭐⭐

| | الفكرة |
|---|---|
| **Item 1 (Estimations)** | We reason on **most probable estimates rather than pessimistic** estimates: ⭐ we call **contingency the difference in duration between a 50% probable estimate and a 90% probable estimate** |
| **Item 2 (Chains)** | We reason on **chains of activities**. ⭐ **The standard deviation of a chain of activities is less than the sum of the standard deviations** of the activities in the chain |

```
σ(a+b) = √(σa² + σb²)
σ(a+b) < σa + σb
```

- **[س 20] Item 1:**
  - **Traditional Estimation** = duration (مبطَّنة بالاحتياط).
  - **CCM estimation** = **duration + contingency** (منفصلين).
  - ⭐ *Notice that **the contingency depends upon the standard deviation**!*
- **[س 21] Item 2:** ثلاثة أنشطة A1 وA2 وA3، لكل منها duration وcontingency:
  - **duration = duration1 + duration2 + duration3**
  - ⭐ **contingency < contingency1 + contingency2 + contingency3**

> ✍️ **مثال للتحقق:**
> - ثلاثة أنشطة، احتياط كل منها (σ) = 3 أيام.
> - **التقليدي:** 3 + 3 + 3 = **9 أيام**.
> - **CCM:** √(9 + 9 + 9) = √27 ≈ **5.2 يوم**.
> - إذن خطة CCM **أقصر**.

**الفكرة الأساسية [س 22]**
- *When planning we **reason and monitor chains** and we **make the contingency buffer explicit**.*
- *Item 1 + Item 2 ensures that **the plan is shorter** than those obtained from the standard approach.*
- *During execution, statistical variation will make some activities last longer. These activities will make **the chain overflow into the contingency buffer, which is ok up to a point**.*
- ⭐ ***The manager manages the chains, not activities.***

**مثال [س 23]:**
1. A1 lasts longer than planned, so the chain **enters the contingency buffer**.
2. A2 lasts longer, so the chain **continues entering** the buffer.
3. **However A3 lasts as planned and some buffer is spared.**

**إدارة السلاسل: سؤالان [س 24]:**
- **Buffer definition:** *What chains are best to consider, or **where we put the buffers**.*
- **Buffer management:** ***When do we need to start worrying** about overflow in the contingency buffer.*

**جدول إدارة الاحتياط (Buffer Management) [س 25]** ⭐⭐⭐

| **Task Execution Status** \ **Buffer Penetration** | **First Third** | **Second Third** | **Final Third** |
|---|---|---|---|
| **First Third** | NO ACTION | **Serious problem** | **Very serious problem** |
| **Second Third** | NO ACTION | **Could be a problem: identify and formulate solution** | **Serious problem** |
| **Final Third** | **Very good! We are early** | NO ACTION | **Monitor the situation** |

> 💡 **القاعدة:** **استهلاك الاحتياط أسرع من تقدم التنفيذ = مشكلة.**
> - **أسوأ حالة:** ما زلنا في الثلث الأول من التنفيذ واستهلكنا الثلث الأخير من الاحتياط، فهي **Very serious problem**.
> - **أفضل حالة:** في الثلث الأخير من التنفيذ ولم نستهلك إلا الثلث الأول من الاحتياط، فهي **Very good! We are early**.

---

# الجزء الرابع: التكاليف والميزانية (Costing and Budgeting) (C03.07)

## 13. تعريفات ⭐⭐⭐ [C03.07 س 2–4]

**أهداف الوحدة [س 2]:** How much does the development of the software cost? · Is the project on budget? → **Budgeting** · **Managing Project Costs**.

| المصطلح | التعريف (نص السلايد) |
|---|---|
| **Costing** | determining **the bare costs** to deliver a project |
| **Budgeting** (and cost control) | determining **the financial needs** of a project and **preparing the books to monitor expenditures (and incomes)** |
| **Pricing** | determining **how much you will charge** for the project |
| **Life Cycle Cost (LCC)** (also called **Total Cost of Ownership**) | costs to be sustained to **operate (use) a system throughout its lifecycle** |

> ⚠️ **Costing ≠ Pricing:** التكلفة لا تشمل الربح، أما السعر فهو ما تطلبه من العميل.

## 14. تكلفة المشروع (Project Costing) ⭐⭐⭐ [C03.07 س 5–12]

**[س 6]**
- **Project cost:** the expenses we will incur to finish a project · ⭐ **It does not take into account profit** · Made of **direct and indirect costs**.
- **Cost Element Structure (CES):** *Hierarchical structure which defines the cost items which determine the project budget.* It helps structure the costing and monitoring processes and ⭐ **reduces the risk of double accounting** the same expenses.

| | **Direct Costs** [س 7] | **Indirect Costs** [س 8] |
|---|---|---|
| **التعريف** | costs related to **the production of the project outputs** | expenses necessary **to run the facility and make work actually doable** |
| **العناصر** | • **Personnel**: salaries of people directly involved (⭐ **gross, not net!**) • **Materials and Supply** (usually accounted if the project has specific needs) • **Hardware and software**: systems required for developing the system (usually accounted if specific needs) • **Travel, meetings and events** • **Other Costs**: Books, Training, Renting equipment, … | • **General Overheads**: Office space costs (rent, heating, ...), Consumables, Standard equipment, Administrative Staff • **Project Overheads**: for larger projects, overheads directly accountable to a project |

**حساب التكاليف غير المباشرة [س 9]:**
- Identification of the expenses contributing to the indirect costs.
- Identification of **a strategy to allocate indirect costs** to a project:
  - **According to the effort** (more effort = more indirect expenses): **flat or proportional rate**
  - **According to the project budget** (as a percentage of the project budget)
- **On a regular basis:** Assessment of the expenses of the previous year(s) · Estimation of the indirect expenses for the year(s) to come · Estimation of the effort which can be produced · **Determination of the overhead rate**.

**Gross مقابل Net [س 10]** ⭐⭐
- **Employer cost: €60K ← GROSS!** (يشمل Retirement Funds وRegional/National Tax وNational/Federal Tax)
- **Employee salary: €30K ← NET!** (+ Bonuses)
- ⚠️ تكلفة الموظف على المشروع = **Gross** (ما يدفعه صاحب العمل)، وليس ما يصل الموظف.

**صيغة تكلفة المشروع [س 11]** ⭐⭐⭐

```
Project Cost = Σ (j=1..n) Hours_j × (PC_j + O_j)  +  Σ (i=1..n) C_i
```

| الرمز | المعنى |
|---|---|
| **H (Hours_j)** | Total number of hours for profile j |
| **PC** | Cost of profile j |
| **O** | Overhead of profile j |
| **C** | Cost Element i (e.g. hardware) |

> ✍️ **مثال:**
> - **المعطيات:** محلل 200 ساعة × (50 + 20 overhead)، ومبرمج 500 ساعة × (30 + 20)، وأجهزة 5,000.
> - **التكلفة** = 200×70 + 500×50 + 5,000 = 14,000 + 25,000 + 5,000 = **44,000**.

**ثلاث وجهات نظر للتكلفة [س 12]:**
- **Cost Element Structure** (how much do I need for hardware?)
- **Project Structure** (how much do I need for "Writing Requirements"?)
- **Expenditure over time** (how much do I need in 2014?)

## 15. إدارة تكاليف المشروع ⭐⭐⭐ [C03.07 س 13–24]

**الأهداف والوسائل [س 14]:**
- **Goals:** Ensuring that **the money is available when it needs to be spent** · **Monitoring project expenditures** so that the project remains within budget, or appropriate actions can be taken.
- **Means:** **Definition of a baseline/cash flow** · **Expense Authorization** · **Expense book keeping** (double entry accounting is quite fine).

**[س 15]: التكاليف وبنية المشروع:** مصفوفة تربط **CES** (الصفوف: CES1، CES2.1، ...) بـ **WBS** (الأعمدة: A1.1، A1.2، A2.1، ...)، وكل خلية فيها Cost.

**التكاليف والزمن: التدفق النقدي [س 16]** ✅

| | Q1 | Q2 | Q3 | Q4 | Total |
|---|---|---|---|---|---|
| Expense 1 | 10,000 | 30,000 | 50,000 | 10,000 | 100,000 |
| Expense 2 | 20,000 | 40,000 | 60,000 | | 120,000 |
| **Total Expenses** | 30,000 | 70,000 | 110,000 | 10,000 | **220,000** |
| Payment (Incomes) | 50,000 | 0 | 0 | 200,000 | **250,000** |
| **Balance** | 20,000 | −70,000 | −110,000 | 190,000 | **30,000** |
| **Financial Need** (تراكمي) | | −50,000 | **−180,000** (في السلايد) | | |

> ⚠️ **خطأ حسابي في السلايد:** Financial Need = الرصيد **التراكمي** عندما يكون سالباً:
> - Q1: +20,000
> - Q2: 20,000 − 70,000 = **−50,000** ✓
> - Q3: −50,000 − 110,000 = **−160,000** (وليس −180,000)
> - Q4: −160,000 + 190,000 = +30,000 ✓ (يطابق Total)
>
> إذن أقصى احتياج تمويلي = **160,000**. في الامتحان احسب بنفسك. المفهوم: **Financial Need = أسوأ رصيد تراكمي سالب**، أي المال الذي يجب توفيره قبل وصول الدفعات.

**توزيع التكلفة على الزمن [س 17]** ✅

| النشاط | Planned Cost | M1 | M2 | M3 | M4 | M5 | M6 |
|---|---|---|---|---|---|---|---|
| A | 1000 | 500 | 500 | | | | |
| B | 2000 | | 1000 | 1000 | | | |
| C | 400 | | | 100 | 100 | 100 | 100 |
| **Total** | | 500 | 1500 | 1100 | 100 | 100 | 100 |
| **Cumulative** | | 500 | 2000 | 3100 | 3200 | 3300 | **3400** |

**[س 18]: منحنى التكلفة التراكمية** على شكل **S**. ومع **Early Start** و**Late Start** لكل الأنشطة نحصل على منحنيين يشكلان ⭐ **"Banana Shape"**: Early Start فوق، وLate Start تحت، ويلتقيان في البداية والنهاية.

**توزيع الجهد والإنفاق (Expenditure/Load Profile) [س 19]:**
- *In general we assume **workload distributes uniformly** during an activity*: a resource in an activity requiring **40 hours of effort and 1 week of duration** is assumed to work **8 hours per day**.
- *However, different profiles can be defined:* **front-end loaded** · **linear distribution** · **back-end loaded**.
- وللدفعات: **1 month up-front** (الدفع قبل النشاط) · **1-month credit** (الدفع بعد النشاط بشهر).

**اعتماد المصروفات (Expense Authorization) [س 20–21]:**
- *Project management and financial management are usually **allocated to different structures**.*
- *The power to authorize expenditures might be **solely on the project manager** or require **a more complex workflow**.*
- **Rules take into account:** **funds availability** · whether the expense is **budgeted or not** · **the amount of money** (expenditures higher than a threshold might require special authorization).
- **مثال [س 21]:** Project Manager يطلب الشراء ← Finance يؤكد توفر المال ← Procurement يطلب عرض سعر ← PM يوافق على العرض ← Area Head يعتمد (yes/no) ← Procurement يصدر purchase order ← Finance يخفض المتاح، ثم يعدّله بالمصروف الفعلي ← PM يطّلع على المتاح الحالي.

**تقرير نهاية الفترة (End of period Report) [س 22]:**
- At the end of each reporting period, documentation is produced about a project financial status.
- **Two information are available:** **Budgeted expenditure vs. actual expenditure** · **Expenditure accounting**.
- **Used:** to **analyze deviations** · to **confirm/update projections to end** · to **evaluate project health** and take actions.

**[س 23] The Workflow:** Expected Expenditures (Budget) ← Actual Expenditures (من invoices وledger) ← End of Period Report & Revision.

**المعلومات المطلوبة [س 24]** ✅
- **Budget:** the amount initially budgeted · **Transfers:** the variations performed on the budget · **Actual:** the amount actually spent.

| Budget | Budget | Variations | New | Spent | Available |
|---|---|---|---|---|---|
| Personnel | 4000 | +2000 | 6000 | 5000 | 1000 |
| Hardware | 3000 | −2000 | 1000 | 0 | 1000 |
| Subcontracting | 1000 | | 1000 | 400 | 600 |

> ✍️ **New = Budget + Variations**، و**Available = New − Spent**.

---

# الجزء الخامس: التنفيذ والمتابعة والتحكم (C03.08)

## 16. تنفيذ المشروع (Project Execution) ⭐⭐⭐ [C03.08 س 2–8]

**أهداف الوحدة [س 2]:** *Plans have little value if not executed and, during execution, monitored and updated.*
- الوحدة تقدم: أنشطة التنفيذ · تقنيات المتابعة والتحكم (progress and costs against schedule and budget) · **Earned Value Analysis** (monitoring in **an integrated way**).

**[س 5]:** *Project execution is where work is performed.* **Three main management activities:**
1. **Kicking activities off**
2. **Collecting the output of activities**
3. **Collecting information about the project health**

| النشاط | الهدف | الوسيلة |
|---|---|---|
| **Kicking Activities Off** [س 6] | • Ensure there is **a formal start** for a significant portion of a project • Ensure **the team is aligned** on the goals and modalities | ⭐ **kick-off meeting** (any communication mean can be used, but it risks being **less effective**) · Choose an adequate **level of granularity** |
| **Collecting the Output** [س 7] | • **Systematic collection of project outputs (deliverables)** • **Occasion to assess the lesson learned** | ⭐ For software: **a repository + tagging/versioning** · A meeting to assess lessons learned can "formalize" the collection |
| **Collecting Information about Status** [س 8] | **Systematic collection of data to assess the project status** | • **On a regular basis** (frequency chosen according to **the project size**) • **On a need basis** (for exceptional events, e.g., risks) • **Quantitative data** based on monitoring means • ⭐ **Qualitative data (e.g., team morale, "feeling" about the status) must also be collected** |

## 17. المتابعة والتحكم (Monitoring and Control) ⭐⭐⭐ [C03.08 س 9–16]

**الأهداف [س 10]:**
- **For the project:** assessing project status (scope, time, cost, quality, ...), **analyzing deviations**, and **taking corrective actions**, if necessary.
- **For the organization:** collecting data helps **building better and more accurate plans for future projects**.

**العملية (on a regular basis) [س 10]:**
1. **Collect.** Get the data about the current status.
2. **Measure and Compare.** Compare with **baseline plan**, highlight any deviation, make a **projection** based on current data.
3. **Assess and Re-plan.** Decide whether corrective actions are necessary. If so, plan, document, and take them.

**دورة المتابعة [س 11]:** Plan P1 (**baseline**) ← compare مع A1 (**actual plan**، الذي يلتقط العمل في العالم الحقيقي) ← deviations & assessment ← replan ← P2 (**new baseline**) ← ... and the cycle repeats.

**النهجان [س 12]** ⭐⭐⭐

| | **Non-integrated approach** | **Integrated approach** |
|---|---|---|
| **ماذا يفعل** | **Monitor schedule** (late or early?) + **Monitor costs** (over or under budget?) **كلٌّ على حدة** | **Earned Value Analysis**: measure **schedule, costs, and progress together** |
| **التقييم** | **Simple, but partial views** | **More complex, but a more comprehensive view** |

### 17.1 متابعة الجدول (Monitoring Schedule) [س 13–16]

**مفاهيم أساسية [س 14]:**
- **Baseline (planned values):** *A snapshot of the plan at a given time.* ⭐ **Many baselines can be taken.**
- **Actual Values:** actual status of the schedule: **actual start, actual end, actual effort/actual progress**.

**العملية [س 15]:**
1. **Build the plan**
2. **Save a baseline**
3. On a regular basis, **assess the plan**: actual start and end · actual effort spent · **technical progress (may be difficult to assess)**
4. **Re-plan:**
   - Estimate effort and duration **to end**
   - **Technique 1:** efficiency with which **actual effort** has been expressed w.r.t. planned effort
   - **Technique 2:** efficiency with which **technical progress** is expressed w.r.t. planned progress
   - Share the new plan, and **GOTO 2**

**جمع بيانات الجهد [س 16]:**
- People may be required to provide data about **effort spent on activities**.
- ⭐ **Usually best on a weekly basis.**
- Need to **reference activities of the plan**.
- ⭐ **It will contain "noise".**
- مثال جدول John Doe: W1–W4، وفيه Requirements M1/M2، وMeeting، وResearch، وIndirect activities.

### 17.2 متابعة التكاليف: النهج البسيط ⭐⭐ [C03.08 س 17–19]

**[س 18]:** *The budget table defines your **baseline**. Actual costs define your **current status**. It can be split over years (or reporting periods).*

| CBS Item | Budgeted | Actual | Status | New Budget |
|---|---|---|---|---|
| Hardware | 10,000 | 5,000 | 5,000 | 5,000 |
| Software | 4,000 | 2,000 | 2,000 | 2,000 |
| Travel | 5,000 | 6,000 | **−1,000** | **1,000** |
| Project Bfr | 3,000 | | 3,000 | **1,000** |
| **Total** | 22,000 | 13,000 | 9,000 | 9,000 |

- ⭐ ***Overruns drawn from other funds** (e.g. project buffer, a different CES item) or from other projects.*
- ✍️ Status = Budgeted − Actual. تجاوز Travel بمقدار 1,000، فنُقل **2,000** من Project Buffer (3,000 ← 1,000): ألف تغطي العجز وألف للمصاريف القادمة، فصار New Budget للسفر 1,000. المجموع المتبقي (9,000) **لم يتغير**.

**[س 19] Remarks:**

| Advantages | Disadvantages |
|---|---|
| **Relatively simple** (however, **delays between commitment of expenditures and cash flow**) | ⭐ **Not sufficient to have an idea on the overall status** of the project (**will we make it with the remaining money?**) |
| For various CES items **probably the best way** of monitoring (e.g. hardware, software, ...) | |

## 18. تحليل القيمة المكتسبة (Earned Value Analysis – EVA) ⭐⭐⭐ [C03.08 س 20–39]

### 18.1 التعريف [س 21]
> **Earned Value Analysis provides an integrated view of the project by measuring planned effort (costs), actual progress (earned value), and effort (actual costs) in terms of monetary values.**

- *Measuring plan, work, and progress **with the same unit makes them comparable**.*
- **Useful because:**
  - **Progress becomes comparable with effort.**
  - **Budget and actual costs are put in context:** ⭐ ***being under budget is not necessarily good, if the technical progress is even lower***.

### 18.2 الافتراضات والتعريفات ⭐⭐⭐ [س 22]

**Assumptions:**
- **Manpower = Cost**: plotting effort or cost is equivalent.
- Corollary: **Actual manpower = Actual Cost**.
- **Progress = Money**.

| المصطلح | الاسم الآخر | التعريف |
|---|---|---|
| **Planned Value (PV)** | **BCWS** – Budgeted Cost of Work Scheduled | **the cumulative costs planned** for the project |
| **Actual Costs (AC)** | **ACWP** – Actual Cost of Work Performed | **the cumulative costs actually incurred** |
| **Earned Value (EV)** | **BCWP** – Budgeted Cost of Work Performed | **the actual progress, expressed as the quantity of planned value which has generated results** |
| **BAC** | Budget at Completion | **project budget** |

> ⚠️ **احفظ الترجمة:** **PV = BCWS** (المخطط حتى الآن)، **EV = BCWP** (الإنجاز الفعلي مقوَّماً بالميزانية)، **AC = ACWP** (المصروف فعلاً).

**[س 23] Planned Cost Computation:** نفس جدول [C03.07 س 17] (A وB وC وCumulative 500 ← 3400).

### 18.3 حساب القيمة المكتسبة ⭐⭐⭐ [س 24]
- **Rule 1.** ***Earned value should be determined by examining products.***
- **Rule 2.** قواعد اعتماد التقدم:
  - **50/50 Rule**: 50% of Planned Value **at start** and 50% **at end**
  - **20/80 Rule**: 20% at start and 80% at end
  - **0/100 Rule**: 0% at start and 100% at end

### 18.4 الرسم البياني [س 25]
- المحور الأفقي **Time** (حتى **planned end**)، والرأسي **Money** (حتى **BAC = project budget**).
- عند **monitoring date**: ثلاث نقاط **AC** (الأعلى في المثال، متقطع) و**PV** و**EV** (الأدنى).
- **Schedule Variance** = المسافة بين **PV وEV**.
- **Cost Variance** = المسافة بين **AC وEV**.

### 18.5 المؤشرات ⭐⭐⭐ [س 26–30]

| المؤشر | الصيغة | المعنى | التفسير |
|---|---|---|---|
| **SV** Schedule Variance | **BCWP − BCWS** = **EV − PV** | comparison of amount of work performed during a period to what was scheduled | ⭐ **negative = behind schedule** |
| **CV** Cost Variance | **BCWP − ACWP** = **EV − AC** | comparison of budgeted cost of work performed with actual cost | ⭐ **negative = over budget** |
| **CPI** Cost Performance Index | **EV / AC** | compares **work performed to actual costs**: *How much are we getting for each euro we spend?* | **CPI > 1: efficient** · **CPI < 1: inefficient** |
| **SPI** Schedule Performance Index | **EV / PV** | compares **work performed to work planned**: *How fast does the project progress w.r.t. how fast we expected?* | **SPI > 1: ahead of schedule** · **SPI < 1: behind schedule** |
| **CSI** Cost Schedule Index | **CPI × SPI** = (EV/AC) × (EV/PV) | | ⭐ ***The further CSI is from 1.0, the less likely project recovery becomes*** |

> ⚠️ **أهم قاعدة للحفظ:** **EV دائماً في البسط/أولاً.** SV = EV − **P**V (**S**chedule ↔ **P**lanned)، وCV = EV − **A**C (**C**ost ↔ **A**ctual). وكذلك SPI = EV/**P**V، وCPI = EV/**A**C.

**مخطط SPI/CPI [س 30]:**

| | **CPI < 1 (over budget)** | **CPI > 1 (under budget)** |
|---|---|---|
| **SPI > 1 (early)** | **early, but over budget** | **early and under budget** |
| **SPI < 1 (late)** | **late and over budget** | **late, but under budget** |

- النقطة (1, 1) = **exactly like scheduled and budgeted**.

### 18.6 مثال EVA: دهان غرفة ⭐⭐⭐ [س 31–39] ✅

**الخطة [س 32–33]:**

| Task | Effort | Resources Cost (المخطط) | Task Cost (الفعلي حتى الآن) |
|---|---|---|---|
| 1) Paint Wall | 4w | €3,200 | €3,600 |
| 2) Paint Ceiling | 4w | €3,200 | €2,000 |
| 3) Refurnish | 2w | €800 | €400 |
| 4) Clean | 1w | €400 | — |

- **Remarks:** Lower part = **baseline**; upper part: **actual & progress**. **تاريخ المتابعة = الأسبوع 5** (الخط الأحمر).
- **[س 33]:**
  - Activity 1: **as scheduled (time)**.
  - Activity 2: **started late; ahead of schedule**.
  - Activity 3: **started earlier; progress same as time elapsed**.
  - Activity 4: **not started yet**.

**BCWS / PV [س 34]:** Paint Wall 800/أسبوع (w1–w4)، وPaint Ceiling 800/أسبوع (w4–w7)، وRefurnish 400/أسبوع (w7–w8)، وClean 400 (w9).

| | w1 | w2 | w3 | w4 | w5 | w6 | w7 | w8 | w9 |
|---|---|---|---|---|---|---|---|---|---|
| **BCWS** | 800 | 1600 | 2400 | 4000 | 4800 | 5600 | 6800 | 7200 | 7600 |

**BCWP / EV بقاعدة 50/50 [س 35]:**
- Paint Wall: 1600 عند البداية (w1) و1600 عند النهاية (w4).
- Paint Ceiling: 1600 عند بدايتها الفعلية (w5).
- Refurnish: 400 عند بدايتها (w5).

| | w1 | w2 | w3 | w4 | w5 |
|---|---|---|---|---|---|
| **BCWP** | 1600 | 1600 | 1600 | 3200 | 5200 |

**ACWP / AC [س 37]:** Paint Wall 900/أسبوع، وCeiling 2000 (w5)، وRefurnish 400 (w5).

| | w1 | w2 | w3 | w4 | w5 |
|---|---|---|---|---|---|
| **ACWP** | 900 | 1800 | 2700 | 3600 | 6000 |

**الخلاصة [س 38]** ✅

| | w1 | w2 | w3 | w4 | w5 |
|---|---|---|---|---|---|
| **BCWS (PV)** | €800 | €1,600 | €2,400 | €4,000 | €4,800 |
| **BCWP (EV)** | €1,600 | €1,600 | €1,600 | €3,200 | €5,200 |
| **ACWP (AC)** | €900 | €1,800 | €2,700 | €3,600 | €6,000 |
| **CPI (BCWP/ACWP)** | 178% | 89% | 59% | 89% | **87%** |
| **SPI (BCWP/BCWS)** | 200% | 100% | 67% | 80% | **108%** |
| **Cost Variance** | €700 | −€200 | −€1,100 | −€400 | **−€800** |
| **Schedule Variance** | €800 | €0 | −€800 | −€800 | **€400** |

> ✅ تحقق w5: CPI = 5200/6000 = 0.867 · SPI = 5200/4800 = 1.083 · CV = 5200 − 6000 = −800 · SV = 5200 − 4800 = +400 · (CSI = 0.867 × 1.083 ≈ 0.94).

**التعليقات [س 36، 39]:**
- **Ahead of schedule on week 1 because of the noise of the 50%-50% rule** (analogously the delay on w2 and w3).
- **w4: behind schedule** (activity 2 did not start as expected).
- **w5: ahead of schedule again, because of activity 3.**
- ⭐ ***Since the 50%-50% rule only counts start and end of activities, the fact that progress in activity 2 is better than expected is not taken into account.***
- **[س 39]: الخلاصة النهائية:** ⭐ ***we are now a bit over budget, but early in schedule (last column)***. However: actual costs efficiency is due to the 50%-50% rule on activity 2 (we accrued 1600)... the data will get more accurate when we finish activity 2.

> ⚠️ **أخطاء تسمية في السلايدات:** [س 35] عنوان الصف "Budgeted Cost of Work Scheduled (BCWS)" لكن الأرقام هي **BCWP**. و[س 38] تكتب "ACWS" والصواب **ACWP**.

---

# الجزء السادس: المتابعة في Agile (C03.09)

## 19. التقدير في Agile ⭐⭐⭐ [C03.09 س 2–5]

**[س 3]: Simplifying a bit, SCRUM and other agile methodologies:**
- **Move away from the effort as a perfect measure.**
- **Structure development in sprints of fixed duration.**
- ⭐ **Focus on remaining work, rather than work to be performed.**
- **Examples:**
  - **Extreme Programming** estimates using **"ideal programming hours"**.
  - **SCRUM** estimates using **"points"** (an abstract measure, which **deliberately moves away from traditional effort** estimations).

**[س 4]**
- The estimation process assigns **a number of ideal hours or points to each feature**.
- Features are then **assigned to a sprint**, determining the number of points to be burned.
- During the sprint **points are "burned" as features are delivered**.
- ⭐ *One management goal is **measuring the speed at which features are delivered** and ensuring the estimation process **keeps the speed constant between sprints**.*

**مخطط Burndown [س 5]:**
- المحور الأفقي: **ESTIM.** ثم sprints 1، 2، ...، 9. والمحور الرأسي: النقاط المتبقية (0–160).
- **Ideal burndown** = **constant speed** (خط مستقيم نازل).
- **Actual burndown** = **actual progress**.

## 20. Agile EVM ⭐⭐⭐ [C03.09 س 6–13]

**[س 7]:** *A mix of Agile and Earned Value Management.*
- **Motivations:**
  - **Substantial:** *Are we making enough progress, but only by blowing the budget with overtime?* · *If we are running late, was it due to problems in the project, or due to other projects "borrowing" our people?*
  - **Substantial/Formal:** *Certain projects require the application of EVM* (e.g. **defense projects in the US > 20M$**).
- At least two different methodologies have been proposed.

**الطريقة [س 8]: John Rusk – Earned Value for Agile Development**
- **Works with SCRUM.**
- **Simple and informal:** **No special terms**; it just **assigns colors** to the different curves · ⭐ **It uses percentages rather than money**.
- **Three lines:**

| الخط | يمثل | المعنى |
|---|---|---|
| **Grey line** | **= planned value** | progress we expect to make, as a percentage of the total project. **Starts at zero and slopes up to 100%** at the end |
| **Green line** | **= earned value** | how much of the product we have built, as a percentage of **the total product size** |
| **Red line** | **= actual costs** | cost incurred so far, as a percentage of **the total project budget** |

**قراءة الرسم [س 10]** ⭐⭐⭐
- **In a perfect world, the three lines are perfectly aligned.**
- ⭐ **The green line measures the schedule** (مقارنة بالرمادي):
  - **green above grey: ahead of schedule**
  - **green below grey: behind schedule**
- ⭐ **The red line measures efficiency** (مقارنة بالأخضر):
  - **red above green:** spending the budget faster than we're building the software. **Cost overrun!**
  - **red below green:** building the software faster than we are spending the money. **Under budget!**

> ⚠️ **فخ:** الأحمر يُقارَن بـ **الأخضر** (وليس بالرمادي)، والأخضر يُقارَن بـ **الرمادي**. وهذا يطابق CV = EV − AC وSV = EV − PV.

**حساب الخطوط [س 11]:**
- **Planned Value** is computed **from the backlog (sum of story points)**. **Velocity is assumed constant**, and the result is **a straight line** (simplification, but good enough).
- **Actual Costs** are computed from **costs of hours worked as a percentage of the total project budget**.
- **Earned value is the sum of completed story points.** ⭐ ***No points for partial completion of a task.*** Consistent with agile burn charts and referred to as **the 0/100 rule in EVM**.
- ⭐ ***Only working software features earn value: you only score points when it is designed, built and tested.***

**ملاحظات [س 12]:**
- Works best for **a period big enough to feel like the "big picture" (e.g., 3 to 6 months)**.
- Different levels of granularity are possible (e.g. daily progress).
- ⭐ ***The technique requires scope to be available up-front*** (the backlog has to be known before starting).
- ⭐ ***Delivery of value must be linear*** (e.g. testing is not at the very end)... otherwise **the 0-100% rule does not allow one to measure progress**.

**إدارة التغييرات [س 13]:** نوعان:

| النوع | النهج |
|---|---|
| **Nuances in requirements** | **do not account them** (they are "sunk" in the known requirements) |
| **Actual scope changes** (e.g.: new ideas) | **Measure scope changes and revise EVM plot**. مثال: scope increases by 20%، فيرتفع خط 100% (new scope) وتتأخر **نهاية المشروع (new project end)** |

---

# الجزء السابع: إغلاق المشروع (Project Closing) (C03.10)

## 21. الأهداف وأنواع الإغلاق ⭐⭐⭐ [C03.10 س 2–5]

**[س 2]**
- **All projects come to an end.**
- ⭐ *Many projects, however, live a long period in **"limbo" land, not active but neither properly closed**.*
- *The goal of a good project manager is ensuring projects are **properly closed**.*

**أنواع الإغلاق [س 4]** ⭐⭐⭐

| النوع | المعنى |
|---|---|
| **Termination by integration** and **Termination by addition** | ⭐ **Successful cases:** project outputs **integrated** and/or **used as input for another project/production** |
| **Termination by starvation** | Project ends because **resources run out** |
| **Termination by extinction** | **Termination by management because the project failed** (objectives not met, superseded, not profitable) |

> ⚠️ **starvation = نفاد الموارد**. **extinction = قرار الإدارة بسبب الفشل**. أما **integration/addition** فهما حالتا **النجاح**.

**التعريف [س 5]** ⭐⭐⭐
> **Project closing is the last phase of a project, when the project outputs are handed over to the stakeholders, contractual agreements properly taken care of, and project records elicited and stored for future reference.**

**الأهداف الرئيسية:**
1. **Ensuring project outputs can be used**
2. **Ensuring there are no pending/further obligations**
3. **Taking stock and learning**

## 22. لماذا لا تُغلق المشاريع بشكل صحيح؟ ⭐⭐ [C03.10 س 6]
- **For unsuccessful projects:** **Little interest by the team**.
- **For all projects:**
  - **Decreasing interest** by the project team
  - **Cost** of performing closing activities
  - Closing activities require **little or no creativity**
  - **Underestimation of how much implicit knowledge** there is
  - **Underestimation of how fast know-how can get lost**
  - **Reluctance to release resources** for opportunistic reasons
  - **Emotional factor**

## 23. عملية الإغلاق (7 خطوات) ⭐⭐⭐ [C03.10 س 7]
1. **Getting client acceptance**
2. **Installing Project Deliverables**
3. **Archiving old Deliverables**
4. **Documenting the Project**
5. **Performing a Financial Closure**
6. **Performing Post-Implementation Audit**
7. **Releasing Staff**

**قبول العميل (Getting Client Acceptance) [س 8]** ⭐⭐

| | **Ceremonial acceptance** | **Formal acceptance** |
|---|---|---|
| **الوصف** | **No formal procedure or formal record** for accepting project deliverables | **Formal procedure** for accepting project deliverables |
| **أمثلة** | **gentlemen agreement**; **reaching project deadlines** | **System testing/client approval** |

## 24. التدقيق بعد التنفيذ (Post-Implementation Audit / Post-mortem) ⭐⭐⭐ [C03.10 س 9–12]

**[س 9]**
- *We hate doing the same mistakes over and over again.*
- ⭐ *The goal of a post-mortem is **a critical analysis of the project in order to learn and improve, avoiding to repeat the same mistakes**.*
- Different formats and levels of formality are possible.
- ⭐ ***Unsuccessful projects provide a lot of information.***
- ***Useful lessons also from successful projects*** (what worked, what we could have done better).

**هيكل الـ Post-Mortem (5 خطوات) [س 10]:**

| الخطوة | الهدف |
|---|---|
| 1. **Conduct project survey** | Elicit **main issues and strengths** of the project |
| 2. **Collect objective information** | Elicit **quantitative measures** about the project |
| 3. **Hold a debriefing meeting** | |
| 4. **Conduct a project history day** | ⭐ Find **the root causes** of problems |
| 5. **Publish the results** | Make sure your organization, your team, and you **can learn** from the experience |

**مقاييس الـ Post-Mortem [س 11]:**
- *A quantitative assessment allows **a more precise evaluation** of the project. Data can be used **for future estimations**.*

| **Cost Metrics** | **Schedule Metrics** | **Quality Metrics** |
|---|---|---|
| Planned Effort and Estimated SLOC | Original Schedule | |
| Actual Effort and Actual SLOC | Final Schedule | |
| History of changes to requirements and code | History of schedule slippage events | **Errors at each stage** |

**هيكل تقرير النتائج [س 12]** ⭐⭐⭐
- Outputs are published in **a document** to disseminate the lessons learned and work as **a reference for future similar projects**.
- **Structure:**
  - **Project description:** information about the project, to give context
  - **The good:** what worked well
  - **The bad:** ⭐ **the three worst factors** that impeded the team to meet goals
  - **The ugly:** ⭐ **a prescription for improvement**

> ⚠️ **فخ:** **The ugly** ليس "أسوأ شيء"، بل **وصفة للتحسين (prescription for improvement)**. والأسوأ هو **The bad** (أسوأ 3 عوامل).

## 25. تسريح الفريق (Releasing Staff) [C03.10 س 13]
- *Transition to new activities **can be disruptive** for the team (e.g., a project lasting for years).*
- **Two important aspects:**
  1. Ensuring **proper recognition** to experience gained in the project and results obtained.
  2. Ensuring **proper tasks are assigned** to the team members.

---

## 🎯 خلاصة للامتحان

1. **COCOMO:**
   - البنية **OUTPUT = A·(size)^B·M**، والقياس الأساسي **SLOC**.
   - **1 PM = 152 ساعة**، و**DSI** (المسلَّم للعميل فقط).
   - الأخطاء الأولية قد تصل إلى **4x**.
2. **أنواع المشاريع:** **Organic** (EASY)، و**Semi-detached** (HARDER)، و**Embedded** (HARD).
3. **Basic COCOMO:**
   - الثوابت: A_PM = 2.4/3/3.6، وB_PM = 1.05/1.12/1.2، وA_TDEV = 2.5، وB_TDEV = 0.38/0.35/0.32.
   - **Team = PM/TDEV**.
   - مثال 50 KDSI organic: **146 PM، 16.6 شهراً، 8.8 أشخاص**.
4. **Intermediate COCOMO:**
   - **15 EM في 4 فئات** (Product، Computer، Personnel، Project).
   - A_PM = **3.2/3.0/2.8**.
   - المضاعفات في المدى [0.7, 1.66]، وأثرها الكلي [0.09, 73.28].
   - RELY Low = **0.88**.
5. **Detailed COCOMO:** 4 مراحل (**PRD، DD، CUT، IT**)، وEM لكل مرحلة. **Maintenance:** ACT = (%Added + %Modified)/100، والمعاملات التي لا تنطبق: **SCED وRELY وMODP**.
6. **COCOMO II:**
   - 161 مشروعاً مقابل 61.
   - النماذج الفرعية: Application Composition (prototyping)، وEarly Design، وPost-architecture، وReuse.
   - المراحل: Object Points ← 13 معاملاً ← 23 معاملاً.
   - **الأس يعتمد على 5 Scale Factors** (PREC، FLEX، RESL، TEAM، PMAT).
   - الثوابت 2.94 و3.67.
   - EM من 7 إلى 17.
   - **الفرق بين ED وPA = عدد المعاملات**.
7. **COCOMO** يحسب D وE معاً. والتقديرات قد تكون **self-fulfilling**.
8. **Scheduling:**
   - المخرج **Gantt Chart**.
   - **Hard** dependencies (منطق المشروع أو خارجية) مقابل **Soft** (اختيار أو موارد)، وفي أدوات التخطيط **حدد hard فقط**.
   - **FS** الأكثر شيوعاً، و**SF** نادر.
   - **Lag** موجب، و**Lead** سالب (تداخل).
9. **CPM:**
   - أي تأخير في المسار الحرج يؤخر المشروع.
   - **Forward pass** يحسب الأبكر، و**Backward pass** يحسب الأحدث.
   - **Slack = LS − ES**، والمسار الحرج = **كل أنشطته slack = 0**.
   - **الخطة لها دائماً مسار حرج**.
   - CPM يخص **المدة فقط** (لا الخطر ولا الصعوبة).
   - انتبه للمسارات **شبه الحرجة**.
10. **AOA** (ADM: الأحداث في الدوائر، والأنشطة على الأسهم، وفيه **dummy**، و**ليس فريداً**، واستخدمه Walker وKelly لـ PERT) مقابل **AON** (PDM: الأنشطة في العُقد، **أسهل وأمرن**).
11. **Free slack** (قبل تأخير النشاط التالي) مقابل **Total slack** (قبل تأخير المشروع).
12. **Resource allocation/leveling:**
    - **Overallocation** = استخدام المورد فوق طاقته.
    - **Usage** = مجموع **رأسي (vertical sum)**.
    - **الحل: إضافة soft constraints** أو استخدام تقنيات الضغط.
13. **Optimizing:**
    - مراجعة التقديرات **فكرة سيئة**.
    - **8 طرق** لجعل الخطة ممكنة.
    - **Crashing** = موارد أكثر، أي **تكلفة** أعلى.
    - **Fast Tracking** = تداخل الأنشطة، أي **خطر وإعادة عمل**.
    - **CCM** = العمل على **الاحتمال**.
14. **Crash cost = (بعد الضغط) − (قبله)**. في المثال: **7000**، و**الأمثل تقليص أسبوع (70K)**.
15. **CCM:**
    - **contingency = الفرق بين تقدير 50% وتقدير 90%**.
    - **σ السلسلة < مجموع σ الأنشطة**.
    - **المدير يدير السلاسل، لا الأنشطة**.
    - جدول **Buffer Management** (3×3).
16. **Costing** (التكلفة المجردة) مقابل **Budgeting** مقابل **Pricing** مقابل **LCC/TCO**. **Project cost لا يشمل الربح.**
17. **Direct** (Personnel **gross**، وMaterials، وHW/SW، وTravel، وOther) مقابل **Indirect** (General وProject Overheads). وتوزيع غير المباشرة: حسب **الجهد** أو حسب **الميزانية**.
18. **Project Cost = Σ Hours × (PC + O) + Σ C**.
19. **CES يمنع الحساب المزدوج.** ووجهات النظر الثلاث: CES، وProject Structure، و**Expenditure over time**.
20. **Financial Need** = أسوأ رصيد تراكمي سالب. **Banana Shape** (Early Start مقابل Late Start). وتوزيعات الجهد: **front-end** و**linear** و**back-end**.
21. **Execution:**
    - **3 أنشطة**: Kick-off، وCollecting outputs (**repository + versioning**)، وCollecting status (**كمّي ونوعي**).
22. **Monitoring:**
    - العملية: **Collect ← Measure & Compare ← Assess & Re-plan**.
    - النهج **non-integrated** (بسيط وجزئي) مقابل **integrated (EVA)**.
    - **Many baselines** ممكنة.
    - بيانات الجهد **أسبوعية** وفيها **noise**.
23. **EVA:**
    - **PV = BCWS**، و**EV = BCWP**، و**AC = ACWP**، و**BAC**.
    - **SV = EV − PV**، و**CV = EV − AC** (السالب سيئ في الاثنين).
    - **CPI = EV/AC**، و**SPI = EV/PV**، و**CSI = CPI × SPI**.
    - قواعد **50/50 و20/80 و0/100**.
    - "**تحت الميزانية ليس جيداً بالضرورة**".
24. **مثال الدهان:** في w5 كانت CPI = **87%** وSPI = **108%**، أي **فوق الميزانية قليلاً لكن متقدمون في الجدول**.
25. **Agile:**
    - Burndown، و**التركيز على العمل المتبقي**.
    - **XP يستخدم ideal hours، وSCRUM يستخدم points**.
    - **Agile EVM (John Rusk):** **نسب مئوية لا مال**.
    - **Grey = PV، Green = EV، Red = AC**. الأخضر مقابل الرمادي = **الجدول**، والأحمر مقابل الأخضر = **الكفاءة**.
    - **قاعدة 0/100**، و**يتطلب نطاقاً معروفاً مسبقاً وتسليماً خطياً**.
26. **Closing:**
    - "**limbo**".
    - الأنواع: **integration/addition** (نجاح)، و**starvation** (نفاد الموارد)، و**extinction** (فشل وقرار إدارة).
    - التعريف والأهداف الثلاثة.
    - **7 خطوات**.
    - القبول: **Ceremonial** مقابل **Formal**.
27. **Post-mortem:**
    - الخطوات الخمس، و**project history day = الأسباب الجذرية**.
    - المقاييس: Cost وSchedule وQuality.
    - التقرير: **Good / Bad (أسوأ 3) / Ugly (prescription for improvement)**.
