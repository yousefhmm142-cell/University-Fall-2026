# Chapter 4 – Managing Changes, Risks, and Quality

> المصدر: سلايدات Adolfo Villafiorita (©2014):
>
> | الرمز | الملف | الشرائح |
> |---|---|---|
> | **[C04.01 س N]** | Managing Changes, Risks, and Quality (Change Control & Configuration Management) | 23 |
> | **[C04.02 س N]** | Risk Management | 44 |
> | **[C04.03 س N]** | Quality Management | 23 |
>
> 💡 = ربط أو توضيح للفهم. ✍️ = تحليل مني.
> لم يصلني فيديو للدكتور لهذه المحاضرات بعد، فكل ما هنا من نص السلايدات.
> الوحدات الثلاث هي الأشرطة الأفقية المستمرة في مخطط دورة الحياة ([P&S س 28]): **Change Control & Configuration Management** و**Quality Management** و**Risk Management**، وكلها **تعمل بالتوازي مع باقي أنشطة إدارة المشروع طوال المشروع**.

---

# الجزء الأول: إدارة التغييرات (C04.01)

## 1. أهداف الوحدة والإطار ⭐⭐ [C04.01 س 2–3]

**[س 2]:** *Requests for changes and changes **will occur** in your project.* الهدف فهم:
- **The importance of keeping a project under scope**
- How requests for changes can **positively or negatively** influence your project
- **The techniques to manage changes**

**الإطار [س 3]:**
- *The **scope document** formalizes the goals of a project.*
- *Ideally, once the goals are fixed, the project should move on to design/implementation and achieve the goals, through **a progressive refinement**.*
- ⭐ *Any deviation from such course of action is **a perturbation** (it changes goals, plans, costs, outputs, work to be performed, …).*
- ⭐ ***Changes, however, are inevitable.***
- *The goal of a sound project management, therefore, is **ensuring that the change process is properly managed**.*

## 2. المفاهيم الأساسية ⭐⭐⭐ [C04.01 س 4]

| المفهوم | التعريف (نص السلايد) |
|---|---|
| **Change Control** | **the set of practices to ensure requests for changes are properly taken care of** |
| **Configuration Management** | **the set of practices to ensure project outputs remain coherent over time** |

- *Change Control and Configuration Management **span over the lifecycle of the project outputs**.*
- *In software projects **artifacts are extremely simple to change** (e.g., editing a file).*
- *In software projects, connection with **bug reporting/bug lifecycle**.*

> ⚠️ **Change Control** يتعامل مع **طلبات التغيير**. **Configuration Management** يحافظ على **تماسك (coherence) المخرجات عبر الزمن**.

## 3. التحكم في التغيير (Change Control) ⭐⭐⭐ [C04.01 س 6–9]

**أسباب طلبات التغيير (6) [س 7]:**
1. **Incompleteness or incoherencies** in the project requirements or in the description of work
2. **A better comprehension** of the system to be developed
3. **A technical opportunity**
4. **A technical challenge**
5. **A change in the external environment**
6. **Non-compliance of a project deliverable**

**عملية التحكم في التغيير [س 8]** ⭐⭐⭐ (كل نشاط ومخرجه):

| # | النشاط | المخرج |
|---|---|---|
| 1 | **Request** | **Change Request** |
| 2 | **Check and Formally Record** | **Change Request (formally tracked)** |
| 3 | **Evaluate Impact** | **Impact Assessment** |
| 4 | **Approve / Reject** | **Directive / Action Items** |
| 5 | **Execute Changes** | **Artifacts (updated)** |
| 6 | **Record and Distribute** | (النهاية) |

- ⭐ ***It runs in parallel to the other PM activities throughout the project.***

**تعليقات [س 9]:**
- *A **change control board** might be appointed to approve/reject changes.*
- ⭐ ***The cost and risk of changes increase as the project moves to the delivery.***
- *The process ensures **a formal record is kept** and **a clear procedure is set to evaluate the impact** of changes.*
- ⭐ *Change and change management is **embraced by agile methodologies** (changes "treated" as requirements).*

## 4. نماذج تطور البرمجيات (Software Evolution Models) ⭐⭐⭐ [C04.01 س 10–14]

**ما الذي يكوّن النظام البرمجي؟ [س 11]**
- *Software systems are made of **many different artifacts** (sources, libraries, external libraries, documentation, conversion scripts, databases).*
- *Software systems run in **many different configurations** (e.g., base/pro, versions 1 and 2, Linux/OSX/Windows).*
- ⭐ **Two sources of complexity** to develop or maintain a software product:
  1. **Identification of the artifacts**
  2. **Evolution**

**النموذج الخطي (Linear Development Model) [س 12]:**

```
Source Code V1  ←replaces─  Source Code V2  ←replaces─  Source Code V3
     │produces                   │produces                    │produces
Application V1              Application V2              Application V3
```

**النموذج المتفرع (Branching Development Model) [س 13]:**
- نفس السلسلة الرئيسية (V1 ← V2 ← V3 بعلاقة **replaces**).
- ومنها **فروع**: Source Code **Version 1.1** مشتق من Version 1 (وينتج Application 1.1)، وSource Code **Version 2.1** مشتق من Version 2 (وينتج Application 2.1).

**المقارنة [س 14]** ⭐⭐⭐

| النموذج | المعنى | مثال |
|---|---|---|
| **Linear development** | **Only one version** of an application is running at any given time | **one-offs; many web applications are one-offs** |
| **Branching development** | **Various versions** of an application are running at a given time | ✍️ برنامج يُباع بعدة إصدارات مدعومة في نفس الوقت |

## 5. إدارة التهيئة (Configuration Management) ⭐⭐⭐ [C04.01 س 15–23]

### 5.1 التعريف [س 16]
> **Configuration Management (CM) is a set of activities running in parallel to the development process, whose goal is establishing and maintaining system's coherency over time.**

- **Part of the project management plan.**
- **Helps define project standards and best practices.**

### 5.2 الأهداف الرئيسية (4) ⭐⭐⭐ [س 17]
1. Being able to **build a system from a consistent set of components**
2. Being able to **retrieve a software component when needed** (consider: storage time, storage means)
3. Being able to **view the history of changes** a system has undergone
4. Being able to **retrieve a previous version** of a system

- *Remark: **closely related to the change management process**.*

**أمثلة [س 18]:**
- A bug is reported by a user on **a COTS software we have been selling for ten years**.
- A client requests an enhancement to **a one-off system we sold in 2005**.
- We need to reproduce/understand an odd behavior of **the control software of a space exploration probe now orbiting Jupiter**.

> 💡 في كل مثال نحتاج **استرجاع النسخة القديمة بالضبط** (الهدفان 2 و4 من القسم 5.2).

### 5.3 الخطوة الأولى: تحديد خط الأساس (Establish Baseline) ⭐⭐⭐ [س 19]
*The first step is **"establishing what a product is"**.* A good CM requires to:
1. **Clearly identify the items** which constitute a product
2. **Identify the relationships** among these items
3. Choose an appropriate **identification and numbering scheme for versions**
4. **Take "snapshots": baseline records**

### 5.4 الخطوة الثانية: إدارة التغييرات (Manage Changes) ⭐⭐⭐ [س 20]
*The second step is **"maintaining coherency over time"**.* A good CM process requires to:
1. Define **the "baseline record"** (the starting point)
2. **Identify and approve requests for changes** (see change control)
3. **Formally record changes and history** of each item
4. **Maintaining old versions**

- ⭐ *For **family of products** there could be **different baselines**. Changes might need to be applied to **one or more baselines*** (consider **a security fix to a browser**).

### 5.5 الأدوات [س 21]
- *For software development, **a version control system** implements various of the functions described above.*
- ⭐ ***Tools are not sufficient: an adequate process has to be in place.***
- ***Semantic versioning** is an example of numbering schema.*

> 💡 Semantic versioning بالشكل MAJOR.MINOR.PATCH (مثل 2.4.1).

### 5.6 أنظمة التحكم في الإصدارات (VCS) ⭐⭐⭐ [س 22–23]

| المفهوم | التعريف |
|---|---|
| **Working version** | **the file (or set of files) we are currently editing** |
| **Repository** | **the storage where all versions of a file (or set of files) are kept together with additional information** |

- **الرسمة [س 22]:** Working version ← **commit** ← Repository (Files، **History Log**، **Tags**، **Version N.**) ← **checkout** ← Working version ← **commit** ← Repository' (نسخة جديدة).

**[س 23]**
- *In the simple case (**early VCS**) **each file would have an independent repository**.*
- ⭐ ***Coherence is kept by assigning the same tags to all artifacts constituting a baseline.***
- *More recent VCS **manage sets of artifacts in an integrated way**.*
- ⭐ ***Tagging is used to mark important baseline records.***
- *A VCS typically supports **parallel access and editing** of artifacts.*

---

# الجزء الثاني: إدارة المخاطر (C04.02)

## 6. الدوافع والتعريفات ⭐⭐⭐ [C04.02 س 2–7]

**الدوافع [س 2]:**
- When we looked at **project selection** we just took into account **financial data**.
- In the scope document we emphasized making our goals **achievable** (the **A** in SMART)... ⭐ ***however between achievable and achieved there is a big difference.***
- In the planning phase we dealt with uncertainties (estimation) **generically** (e.g. time buffers).
- ⭐ *We stuck to one plan (**the nominal plan**), but **the world is non-nominal**: changes, both negative and positive, will occur!*

**التعريف [س 3]** ⭐⭐⭐
> **Risk management collects techniques, know-how and processes to help identify, assess, manage, and monitor risks.**
>
> **The objectives of Project Risk Management are to increase the probability and the impact of positive events and decrease the probability and impact of events adverse to the project.**

**بعض الأهداف [س 4]:**
- Understanding **whether a project is worth taking**
- Help **refining the budget** for the project
- Increase chances of **ending the project successfully**
- Increase chances of terminating the project as planned: **Within scope · Within quality · Within budget · On time**

**تعريفان للخطر [س 5]** ⭐⭐⭐

| السياق | التعريف |
|---|---|
| **"Traditionally"** | **Risk is the possibility of suffering loss** |
| **In project management** | **(Project) Risk is an event or condition that, if it occurs, has positive or negative influence on an objective** |

- ⭐ **Negative outcome: menace** · **Positive outcome: opportunity**

> ⚠️ **فخ:** في إدارة المشاريع الخطر **ليس سلبياً فقط**. قد يكون **فرصة (opportunity)**.

**مجالات الاستخدام والمعايير [س 6]:**
- Fields: **Finance · Insurance · Engineering** (safety critical, security, …)
- Standards:
  - **ISO/IEC 12207** (Information Technology – Software life cycle processes)
  - **UNI EN 29000-3** (Guidelines for the application of ISO 9001 to software development and maintenance)
  - **UNI ISO 10006** (Guidelines for managing projects)
- Techniques: **FMEA, FTA, simulation**, …

**أهداف الوحدة [س 7]:** Learning techniques to **identify, assess, prioritize, manage and control** project risks · **the most common risks** in software projects · **how to budget for project risks**.

## 7. عملية إدارة المخاطر ⭐⭐⭐ [C04.02 س 10]

| # | النشاط | المخرج |
|---|---|---|
| 1 | **Define Risk Management Standards** | **Risk Management Standards** |
| 2 | **Identify Risks** | **Risk Register** |
| 3 | **Classify Risks** | **Risk Register (updated) and Risk Matrix** |
| 4 | **Define Management Strategies** | **Risk Plan** |
| 5 | **Monitor Risks** | **Risk Log (updated)**. وإذا **[new risk identified]** نعود إلى **Identify Risks** |

- ⭐ ***It runs in parallel to the other PM activities throughout the project.***

## 8. تحديد معايير إدارة المخاطر ⭐⭐ [C04.02 س 11–12]

> **Goal: describing how risk management will be structured and performed on the project.**

- **Output:** a document (or set of documents and templates) · **Part of the project management plan** · Helps define project standards and best practices.

**[س 12]: The document includes, at a minimum:**
1. **The procedures to monitor and update risks**
2. **The procedures to apply contingency plans**
3. **Who is in charge of what**

**Added value:** **Definition of risk probabilities and impacts** · **Risk Categories** or other sources to identify risks · **Reporting formats**.

- *A risk management plan could be **standardized and adopted organization-wide**.*
- *Different projects require **different levels of formality** in risk management.*

## 9. تحديد المخاطر (Risk Identification) ⭐⭐⭐ [C04.02 س 13–18]

> **Goal: understanding what are the risks that could potentially influence the project and document their characteristics.** [س 13]

- ⭐ *Risk identification is **an iterative process** (new risks may be identified as the project progresses; old risks may become "obsolete").*
- **Output: Risk Register**, basis for qualitative/quantitative risk analysis.

**العملية (iterative) [س 14]:**
- **Collect:** identify specific project risks · describe the risk
- **Analyze:**
  - ⭐ **Identify the root causes (do not misinterpret effects as causes)**
  - Define **the risk category (impact) and probability**
  - Identify other useful characteristics: **when it can occur or frequency** · **how it manifests**
- **Output: Risk Register**

**تقنيات التحديد (4) [س 15]:**
1. **Meetings**
2. **Document Analysis**
3. **Risk Breakdown Structures, Checklists, Templates**
4. **Analogy**

**أهم عشرة أسباب لفشل المشاريع حسب Boehm [س 16]** ⭐⭐
- *Boehm developed a list of **the ten most common causes** for projects to fail.* Some can be used as a starting point to identify risks.
- **Risks include:**
  - **Personnel or subcontractors shortfall**
  - **Unrealistic schedule and budget**
  - **Developing the wrong software functions/user interface**
  - ⭐ **Gold plating (getting priorities wrong)**
  - **Ineffective change control**
  - **Technical risks**

> 💡 **Gold plating** = إضافة مزايا أو تحسينات لم يطلبها العميل.

**تقنيات تحليل السبب الجذري [س 17]:**
- **Cause-Effect Diagram (Ishikawa)**: مخطط **عظمة السمكة (Fishbone)**
- **Fault Trees / Failure Modes and Effect Analysis**
- رسمة Ishikawa: الفروع **Machine، Method، Material، Measurement، Man، Mother Nature**، تنتهي إلى رأس السمكة **Risk**.

**نقاط بداية لمخططات Fishbone [س 18]** ⭐⭐⭐

| المجموعة | العناصر | يُوصى بها لـ |
|---|---|---|
| **The 6 M's** | Machine, Method, Materials, Measurement, Man, Mother Nature (Environment) | **manufacturing industry** |
| **The 8 P's** | Price, Promotion, People, Processes, Place/Plant, Policies, Procedures, Product (or Service) | **administration and service industry** |
| **The 4 S's** | Surroundings, Suppliers, Systems, Skills | **service industry** |

## 10. تقييم المخاطر (Risk Assessment) ⭐⭐⭐ [C04.02 س 19–22]

> **Goal: prioritize risks according to their impact and likeness on the project.** [س 20]

- **Output:** **a prioritized list of risks** (priority defined according to **probability and impact**) · Information on **whether a project is worth taking** · Information about **what risks must be monitored**.

**الاحتمال مقابل الأثر [س 21]:** رسم بياني فيه **Frequency** (رأسي) مقابل **Impact** (أفقي)، والمخاطر تقع على منحنى متناقص. وسؤالان:
- **Why projects don't have risks here?** (أعلى اليمين: احتمال عالٍ وأثر عالٍ)
- **Why projects do not have risks here?** (أسفل اليسار: احتمال منخفض وأثر منخفض)

> ✍️ **التفسير:**
> - **أعلى اليمين** فارغ لأن المشروع الذي فيه خطر **محتمل جداً وكارثي** لا يُبدأ أصلاً (أو يُعالَج الخطر فوراً).
> - **أسفل اليسار** فارغ لأن المخاطر **قليلة الاحتمال وقليلة الأثر** لا تستحق أن تُسجَّل.

**التقنيات [س 22]** ⭐⭐⭐

| **Qualitative risk analysis** | **Quantitative risk analysis** |
|---|---|
| **Simpler** | **More systematic** |
| Can be used **when no precise information about probabilities** is available | **Suitable for mathematical analysis** |
| | Provide **figures on the (economical) impact** of risks |

## 11. التحليل النوعي (Qualitative Risk Analysis) ⭐⭐⭐ [C04.02 س 23–30]

**[س 24]**
- **Start from:** the **Risk Management Standard** (which defines the scales for probability and impact) · the outputs of **risk identification** (where we assigned a probability to each risk).
- **Highlight most significant risks:** **By organizing risks into a risk matrix** · **By scoring risks**.
- **Output:** Assess **whether the project is worthwhile** · Decide **what risks must be monitored**.

### 11.1 مصفوفة المخاطر (Risk Matrix) ⭐⭐⭐ [س 25–27]

الصفوف = **الاحتمال (Probability)**، والأعمدة = **الأثر (Impact)**. وألوان السلايد [س 27]:

| Probability \ Impact | **Negligible** | **Low** | **Moderate** | **Severe** | **Catastrophic** |
|---|---|---|---|---|---|
| **Very High** | 🟢 **R1** | 🔴 | 🔴 | 🔴 | 🔴 **R5** |
| **High** | 🟢 | 🟠 | 🔴 **R2** | 🔴 **R6, R7, R8** | 🔴 |
| **Moderate** | 🟢 | 🟠 **R3** | 🟠 | 🔴 | 🔴 |
| **Low** | 🟢 | 🟢 | 🟠 | 🟠 **R4** | 🔴 |
| **Very Low** | 🟢 | 🟢 **R9, R10** | 🟢 | 🟠 | 🔴 |

- **[س 26]:** ***Decide where to set the "bar"...***
- **[س 27]: معنى الألوان:**
  - 🔴 **RED: Require special treatment (or drop the project)**
  - 🟠 **ORANGE: Need close monitoring**
  - 🟢 **GREEN: LOW: Standard in a project... nuisances**

> ✍️ **تصنيف المخاطر في المثال:**
> - 🔴 أحمر: **R2، R5، R6، R7، R8**
> - 🟠 برتقالي: **R3، R4**
> - 🟢 أخضر: **R1، R9، R10**
>
> ⚠️ **لاحظ:**
> - **R1** احتماله **Very High** لكنه **أخضر**، لأن أثره **Negligible**.
> - عمود **Catastrophic** كله **أحمر** حتى عند احتمال Very Low.
> - عمود **Negligible** كله **أخضر** حتى عند احتمال Very High.

### 11.2 تسجيل المخاطر بالنقاط (Risk Scoring) ⭐⭐⭐ [س 28]
- Define **classes of probabilities** and **qualitative or numeric classes of impact**.
- **Probability:** very low, low, moderate, high, very high
- **Impact:** negligible, low, moderate, severe, catastrophic
- **Risk Score:** low, medium, high (حسب ألوان المصفوفة) **or numeric: SCORE = P × I**

| Probability | قيمة | أو | Impact | قيمة | أو |
|---|---|---|---|---|---|
| Very Low | 0.1 | 1 | Negligible | 0.1 | 1 |
| Low | 0.3 | 2 | Low | 0.3 | 2 |
| Moderate | 0.5 | 3 | Moderate | 0.5 | 3 |
| High | 0.7 | 4 | Severe | 0.7 | 4 |
| Very High | 0.9 | 5 | Catastrophic | 0.9 | 5 |

> ✍️ **أمثلة:**
> - R5 (Very High × Catastrophic): **0.9 × 0.9 = 0.81**، أو **5 × 5 = 25**.
> - R4 (Low × Severe): **0.3 × 0.7 = 0.21**، أو **2 × 4 = 8**.
> - R1 (Very High × Negligible): **0.9 × 0.1 = 0.09**، أو **5 × 1 = 5**.

### 11.3 الخطر المبني اجتماعياً (Socially constructed risk) ⭐⭐ [س 29–30]
**Two problems with qualitative risk:**
- **Modelers:** ***we are "risk illiterate"*** (we believe some things are riskier than others, sometimes even when statistics tell us otherwise).
- **Models:** *who says what the probabilities are? How do we calculate risk exposures objectively?* (**projects are one-offs**)

**[س 30]: مثال أسباب الوفاة (CDC، بيانات 2011):** Heart disease 597,689 · Cancer 574,743 · Chronic lower respiratory diseases 138,080 · Stroke 129,476 · Accidents 120,859 · Alzheimer's 83,494 · Diabetes 69,071 · Nephritis 50,476 · Influenza and Pneumonia 50,097 · Suicide 38,364.

> 💡 الفكرة: الناس يخافون من مخاطر نادرة ويستهينون بالشائعة. وهذا مثال على أننا **"risk illiterate"**.

## 12. استراتيجيات إدارة المخاطر (Risk Response Planning) ⭐⭐⭐ [C04.02 س 31–38]

> **a.k.a. Risk Response Planning: how do we take care and exploit risks**

> **Goal: find a treatment for the unacceptable risks and decide the strategies to apply for the remaining risks, should they occur during the project.** [س 32]

- **Output:** ⭐ **a plan with only acceptable risks** · **a contingency plan for each remaining significant risk**.
- **[س 33] The Scenario:** نفس مصفوفة الألوان، والهدف نقل المخاطر من الأحمر.

### 12.1 الاستراتيجيات ⭐⭐⭐ [س 34–36]

**للتهديدات (Menaces) [س 34]:**

| الاستراتيجية | المعنى (نص السلايد) | أمثلة |
|---|---|---|
| **Avoid** | **Change the plan to eliminate the threat** | increase time, relax objectives, take corrective actions (increase time to do requirements) |
| **Transfer** | **Shift the negative outcome to a third party.** ⭐ It **transfers responsibility, it does not eliminate the risk** | **insurance**, contracts to transfer liability… (they require you to pay a price) |
| **Mitigate** | **Reduce probability or impact** (often better than trying to repair the damage) | **prototyping** |

**للفرص (Opportunities) [س 35]:**

| الاستراتيجية | المعنى (نص السلايد) | أمثلة |
|---|---|---|
| **Exploit** | **Eliminate uncertainty related to the occurrence** of the opportunity | assign more talented people, provide better quality |
| **Share** | **Allocate responsibility of exploitation to a third party** | **joint-ventures, partnerships**, … |
| **Enhance** | **Modify the size of an opportunity** by **increasing probability and/or positive impact** | |

**مشتركة (Common) [س 36]:**

| الاستراتيجية | النوع |
|---|---|
| **Accept** | **Passive:** just let the team deal with the risks · **Active:** provide some **buffer** (time, money, …) |

- **Why accept?** ... **Low impact or probability** ... **Simpler to deal with the risk, if it occurs, than planning a response in advance**.

> ⚠️ **التقابل بين الاستراتيجيات:**
>
> | للتهديد | للفرصة | الفكرة المشتركة |
> |---|---|---|
> | **Avoid** | **Exploit** | إلغاء عدم اليقين: Avoid يجعل التهديد لا يحدث، وExploit يجعل الفرصة تحدث بالتأكيد |
> | **Transfer** | **Share** | طرف ثالث |
> | **Mitigate** | **Enhance** | تغيير الاحتمال/الأثر: Mitigate يخفّضهما، وEnhance يزيدهما |
> | **Accept** | **Accept** | مشتركة بين الاثنين |

### 12.2 مخرجات التخطيط للاستجابة [س 37]
**Risk Response Plan:**
- **Strategy (strategies)** for dealing with the risks: ⭐ **must be concrete!**
- **Triggers** (elements used to monitor and understand **whether a risk has occurred**)
- **People responsible of monitoring** the risk
- **People responsible of applying contingency plans**

### 12.3 سجل المخاطر (The Risk Register) ⭐⭐⭐ [س 38]
- *The most common tool to list and manage risks is **a spreadsheet**.*
- **One row per risk.**
- **Each risk characterized by:**
  - **ID, Title, Description**
  - **Risk Category** (if you are inclined to classifications)
  - **Probability, Impact** and, possibly, **Score (P×I)**
  - **Root cause**
  - **Time-frame**
  - **Monitoring modalities** (periodicity, person, reporting)
  - **Status (active, occurred, inactive)**

## 13. مراقبة المخاطر والتحكم بها ⭐⭐⭐ [C04.02 س 39–40]

- **Input:** **The risk register**
- **Process:**
  1. **Analyze deviations** from the nominal plan
  2. **Identify causes**
  3. **Evaluate corrective actions**
  4. **Modify current plan**
- **Mind:**
  - ⭐ ***Planned risks** must be dealt with as above (**use contingency plans**).*
  - ⭐ ***Unplanned risks require the full process!***

## 14. أخطاء شائعة في إدارة المخاطر ⭐⭐⭐ [C04.02 س 41–44]

**أثناء التخطيط (During the Planning Phase) [س 42]:**

| الخطأ | التوضيح |
|---|---|
| **Not identifying a maximum risk value** | Give up a project if too risky |
| **Not writing a balanced risk management plan** | Size and complexity have to be **at the right level** for the project |
| **Misinterpreting effects as causes** | You end up caring for the wrong event and not looking at the actual problem. **Example 1:** *We might be late with the project.* **Example 2:** *We may be charged 100.000 euros as a penalty.* |

> 💡 المثالان في السلايد **نتائج (effects)** وليسا أسباباً. "سنتأخر" و"سندفع غرامة" نتيجتان. السبب الحقيقي مثلاً: "نقص مطورين ذوي خبرة".

**أثناء المراقبة (During Risk Monitoring) [س 43–44]:**

| الخطأ | المعنى |
|---|---|
| **Risk homeostasis** | **we tend to increase our risk-taking** |
| **Anchors and frames** | we tend to **stick to anchors and frames**, overlooking opportunities or the need to change course (e.g. **sticking to past decisions**) |
| **Sunk costs** | an incorrect economical assumption (***"I have spent so much… it is more convenient to keep going!"***) |
| **Cognitive dissonance** | we do not like inconsistencies; our brain creates consistent theories, sometimes altering (or not considering) facts (***"I know smoking is bad … but (another) cig won't hurt me"***) |
| **Do not apply contingency plans** | Dealing with risk when they occur is **more error-prone** than thinking about the strategies before |
| **Do not involve actors** | Make sure stakeholders understand consequences of the risk (**share the risk**); involve stakeholders in dealing with them |
| **Do not update the plan** | Updating helps keep the contingency plans **really applicable** |

> ⚠️ احفظ **الأخطاء الأربعة النفسية** بأمثلتها: **Risk homeostasis** و**Anchors and frames** و**Sunk costs** و**Cognitive dissonance**.

---

# الجزء الثالث: إدارة الجودة (C04.03)

## 15. أهداف الوحدة [C04.03 س 2]
- Understand **the importance of quality management** in software projects
- Learn the main techniques to manage quality **in projects**
- Learn the main techniques to manage quality **of project deliverables**
- ⭐ Understand **the differences between software testing and quality management**

## 16. ضمان جودة البرمجيات (Software Quality Assurance) ⭐⭐⭐ [C04.03 س 4–7]

**التعريف [س 5]** ⭐⭐⭐
> **Software quality assurance is the planned and systematic application of activities to ensure conformance of software life cycle processes and products to requirements, standards, and procedures.**

**تعليقات [س 6]:**
- ⭐ *The definition applies **both to the process and the products**.*
- *Quality assurance (like many other activities) is **planned and systematic**.*
- *Conformance is required w.r.t. **all the elements characterizing the software operational environment**.*

**عملية ضمان الجودة: 3 مراحل [س 7]** ⭐⭐⭐

| المرحلة | التعريف (نص السلايد) |
|---|---|
| **Quality planning** | **identifies the relevant standards and practices and the way to implement them** |
| **Quality assurance** | **focuses on ensuring that the project applies and follows the quality standards** identified at the previous step |
| **Quality control** | **ensures that the products respect the quality standards** identified during the planning phase |

> ⚠️ **أهم تمييز في الوحدة:**
> - **Quality Assurance = المشروع (العملية/process)**: هل نتّبع المعايير؟
> - **Quality Control = المنتجات (products)**: هل المنتج يحقق المعايير؟

## 17. تخطيط الجودة (Quality Planning) ⭐⭐⭐ [C04.03 س 8–10]

**[س 9]**
- **Goal:** ensure the goals of quality management are met in a project.
- **Means:**
  1. Identification of **constraints and quality goals in scope**
  2. Identification of **standards and procedures** to be applied
  3. Identification of **techniques** to be applied
  4. **Allocation of resources** (time, people, budget) to quality assurance activities
  5. **Roles and responsibilities**
- **Output:** ⭐ **quality assurance planning document**

**تعليقات [س 10]:**
- *Quality needs to be **balanced with the other project constraints** (e.g. time and costs).*
- *Not all systems are equally critical: **NASA distinguishes eight different classes** of software systems.*
- ⭐ ***The quality assurance team should be independent from the development team.***
- **Different "levels" of independence:**
  1. **different roles** in the project
  2. **different structures** in the organization
  3. **independent organizations**

## 18. ضمان الجودة (Quality Assurance) ⭐⭐⭐ [C04.03 س 11–15]

**[س 12]**
- **Goal:** ensure that **the project applies and follows** the quality standards.
- ⭐ **Main tool: quality audits**
- **Triggers:** **time, milestones, or critical events** in the project (according to the quality plan)
- **Quality audits include:** **Inspections · Reviews · Walkthroughs**
- **Output:** ⭐ **Main findings and recommendations**

**تنظيم اجتماع التدقيق [س 13]:**
- *Audit and review meetings are held to **assess the status of a product or project**.*
- ⭐ **Three "conflicting" roles:**

| الدور | المسؤولية |
|---|---|
| **The auditors** | **analysis of products and project documentation** |
| **The project members** | responsible for **providing clarifications and explaining choices** and project status |
| **The moderator** | ensures **the agenda is followed** and the meeting environment **remains productive** |

**هيكل عملية التدقيق (6 خطوات) [س 14]:**
1. **Definition of the goals and boundaries** of the audit
2. **Identification of the auditing committee** (independence, competence, professionalism)
3. **Distribution of all the relevant material**
4. **Preparation of the auditing by the auditors**
5. **Auditing meeting**
6. **Preparation of the final report**

**علامات المشاريع المتعثرة حسب NASA [س 15]** ⭐⭐
- **Frequent changes in milestones**
- **Unexplained fluctuations in personnel**
- **Continued delays in software delivery**
- **Unreasonable number of non-conformance reports or change requests**

## 19. ضبط الجودة (Quality Control) ⭐⭐⭐ [C04.03 س 16–18]

**[س 16]**
- **Goal:** ensure that **the products respect the quality standards** identified during the planning phase.
- **Main tools:** **Inspections · Analyses · Testing**
- **Triggers:** **milestones or critical events** in the project (according to the quality plan)
- **Output:** ⭐ **List of non-conformance reports**

**مقارنة QA وQC** ✍️ (من س 12 وس 16):

| | **Quality Assurance** | **Quality Control** |
|---|---|---|
| **يتحقق من** | **the project applies and follows** the standards | **the products respect** the standards |
| **الأداة الرئيسية** | **quality audits** (Inspections، Reviews، Walkthroughs) | **Inspections، Analyses، Testing** |
| **المحفزات** | **time**، milestones، critical events | milestones، critical events |
| **المخرج** | **Main findings and recommendations** | **List of non-conformance reports** |

> ⚠️ **Inspections** موجودة في **الاثنين**. **Testing** أداة **QC** (وليس QA). و**time** محفز في **QA** فقط.

**لماذا ضبط جودة البرمجيات صعب جداً؟ (6 أسباب) [س 17]** ⭐⭐⭐
1. **The enormous number of states** a software system can be in (**exhaustive testing is impractical/impossible**)
2. **The operating environment is unpredictable**
3. ⭐ **Discontinuity:** little changes in inputs can cause enormous changes in outputs
4. **Non-functional requirements can be difficult to assess** (e.g., maintainability, usability)
5. **Test automation can be difficult or very costly** (e.g., testing a GUI)
6. Today's systems are **composed by using different technologies** (e.g., HTML/CSS, Javascript, PHP, WebServer, OS)

**تقنيات ضبط الجودة للبرمجيات [س 18]** ⭐⭐⭐

| التقنية | الوصف |
|---|---|
| **Walkthroughs and code inspections** | the system is analyzed by **an independent team** |
| **Analyses – static checkers** | verify **the correct use of certain syntactic constructs** (e.g., no assignments in conditions) |
| **Analyses – dynamic checkers** | verify anomalies and suspect situations **by executing instrumented code** |
| **Analyses – code metrics** | collected to measure other quality characteristics (e.g., **comments/lines; unit test coverage**) |
| **Analyses – formal verification** | (**theorem proving, model checking**) **proves properties about abstract representations** of the system |
| **Testing** | tests are performed on a system to **verify the behavior under specific circumstances** |

> ⚠️ **Static** = بدون تشغيل الكود. **Dynamic** = بتشغيل كود مُجهَّز (instrumented). **Formal verification** = إثبات رياضي على تمثيل مجرد.

## 20. برنامج المقاييس (Establishing a Metrics Program) ⭐⭐⭐ [C04.03 س 19–23]

**[س 20]**
- *A metrics collection program **quantitatively assesses how the project goals are being achieved**.*
- ⭐ **Process metrics:** measure different characteristics **of a project**.
- ⭐ **Product metrics:** measure different characteristics **of a project product**.
- ⭐ ***Trends often more important than point-wise numbers.***
- ***Better if automated.***

**مقاييس الحجم (Size) [س 21]:**

| النوع | الأمثلة |
|---|---|
| **Size oriented metrics** | **Source lines of code** · **Number of classes** |
| **Function oriented metrics** | **Function Points** · **Object Points** |

- **Comments:**
  - **Size metrics can be automatically collected.**
  - **The count of SLOC, however, is "controversial".**
  - **Function oriented metrics require trained personnel** for their collection.

> 💡 الربط بالفصل 3: Size metrics مقابل Function-based metrics ([C03.04a س 7–9]).

**مقاييس التعقيد (Complexity) [س 22]:**
- **Cyclomatic complexity**
- **Coupling between objects**
- **Depth of inheritance**
- **Fan-in, fan-out**

**مقاييس الجودة (Quality Metrics) [س 23]** ⭐⭐⭐

| المقياس | ماذا يقيس |
|---|---|
| **Ratio between lines of comments and lines of code** | indication of **the maintainability** of a system |
| **Cumulative number of open issues** | whether the project is **"converging"** |
| **Error density** (number of errors found **per source line of code**) | helps understand whether **the development process has some systematic faults** |

---

## 🎯 خلاصة للامتحان

1. **Change Control** (التعامل مع طلبات التغيير) مقابل **Configuration Management** (تماسك المخرجات عبر الزمن). وكلاهما يمتد على **دورة حياة المخرجات**.
2. **التغيير حتمي (inevitable)**، وأي انحراف = **perturbation**.
3. **أسباب طلبات التغيير الستة.**
4. **عملية Change Control:** Request ← Check & Formally Record ← Evaluate Impact ← Approve/Reject ← Execute ← Record & Distribute.
   - المخرجات بالترتيب: Change Request، ثم Formally tracked، ثم Impact Assessment، ثم Directive/Action Items، ثم Artifacts updated.
5. **Change control board.** و**تكلفة التغيير وخطره يزيدان كلما اقتربنا من التسليم.** و**Agile يتبنّى التغيير** (التغيير يُعامَل كمتطلب).
6. **مصدرا التعقيد:** Identification of artifacts، وEvolution. **Linear** (نسخة واحدة تعمل، مثل one-offs وتطبيقات الويب) مقابل **Branching** (عدة نسخ تعمل معاً).
7. **تعريف CM** و**أهدافه الأربعة**:
   - build from a consistent set
   - retrieve a component
   - view history
   - retrieve a previous version
8. **خطوتا CM:**
   - **Establish Baseline** ("ما هو المنتج"): items، وrelationships، وnumbering scheme، وsnapshots.
   - **Manage Changes** ("التماسك عبر الزمن"): baseline record، وapprove changes، وrecord history، و**keep old versions**.
9. **VCS:**
   - Working version مقابل Repository.
   - commit وcheckout.
   - **Tags تعلّم baseline records**.
   - **الأدوات وحدها لا تكفي**.
   - **Semantic versioning**.
10. **تعريف الخطر:** تقليدياً = **possibility of suffering loss**. وفي إدارة المشاريع = **event or condition with positive or negative influence** (**menace** أو **opportunity**).
11. **هدف إدارة المخاطر:** **زيادة** احتمال وأثر الأحداث الإيجابية، و**تقليل** احتمال وأثر السلبية. و"**between achievable and achieved there is a big difference**".
12. **عملية إدارة المخاطر:** Standards ← Identify (**Risk Register**) ← Classify (**Risk Matrix**) ← Strategies (**Risk Plan**) ← Monitor (**Risk Log**)، وعند **new risk** نعود إلى Identify.
13. **Risk Management Standards** (الحد الأدنى): procedures to monitor/update، وprocedures for contingency plans، و**who is in charge of what**.
14. **Risk Identification:**
    - **iterative**.
    - **لا تخلط النتيجة بالسبب**.
    - التقنيات: Meetings، وDocument Analysis، وRBS/Checklists/Templates، وAnalogy.
15. **أسباب Boehm للفشل.** و**Ishikawa/Fishbone**:
    - **6 M's** للتصنيع.
    - **8 P's** للإدارة والخدمات.
    - **4 S's** للخدمات.
16. **Qualitative** (أبسط، بلا احتمالات دقيقة) مقابل **Quantitative** (منهجي، رياضي، أرقام اقتصادية).
17. **Risk Matrix:**
    - الاحتمال × الأثر.
    - 🔴 special treatment أو drop المشروع، 🟠 close monitoring، 🟢 nuisances.
    - في المثال: الأحمر R2 وR5 وR6 وR7 وR8، والبرتقالي R3 وR4، والأخضر R1 وR9 وR10.
18. **Risk Score = P × I** (0.1/0.3/0.5/0.7/0.9 أو 1–5).
19. **Socially constructed risk:** نحن **risk illiterate**، والمشاريع **one-offs**.
20. **الاستراتيجيات:**
    - للتهديد: **Avoid، Transfer** (ينقل المسؤولية ولا يزيل الخطر، مثل التأمين)، **Mitigate** (مثل prototyping).
    - للفرصة: **Exploit، Share** (joint-venture)، **Enhance**.
    - مشتركة: **Accept** (Passive أو Active مع buffer).
21. **Risk Response Plan:** strategy (**concrete**)، و**Triggers**، ومسؤولو المراقبة، ومسؤولو تطبيق contingency plans.
22. **Risk Register:**
    - spreadsheet، وصف لكل خطر.
    - الحقول: ID، Category، P، I، Score، Root cause، Time-frame، Monitoring.
    - **Status: active / occurred / inactive**.
23. **Monitoring:** المخاطر **المخطط لها** تُعالَج بـ contingency plans، و**غير المخطط لها تحتاج العملية كاملة**.
24. **الأخطاء الشائعة:**
    - **في التخطيط:** max risk value، وbalanced plan، و**effects as causes**.
    - **في المراقبة:** **Risk homeostasis**، و**Anchors & frames**، و**Sunk costs**، و**Cognitive dissonance**، وعدم تطبيق contingency، وعدم إشراك الأطراف، وعدم تحديث الخطة.
25. **تعريف SQA** (planned and systematic، **process and products**).
26. **المراحل الثلاث:**
    - **Planning** (المعايير).
    - **Assurance** (**المشروع يتّبعها**).
    - **Control** (**المنتجات تحققها**).
27. **Quality Planning:**
    - المخرج **quality assurance planning document**.
    - **فريق QA مستقل عن التطوير**، بثلاثة مستويات للاستقلال.
    - NASA تميز **8 فئات** من الأنظمة.
28. **QA:**
    - الأداة **quality audits** (Inspections، Reviews، Walkthroughs).
    - المخرج **findings and recommendations**.
    - **3 أدوار متعارضة:** auditors، وproject members، وmoderator.
    - **6 خطوات** للتدقيق.
29. **علامات NASA للمشاريع المتعثرة (4).**
30. **QC:**
    - الأدوات Inspections وAnalyses وTesting.
    - المخرج **non-conformance reports**.
    - **6 أسباب للصعوبة** (منها **discontinuity**).
    - التقنيات: static، وdynamic، وmetrics، وformal verification.
31. **Metrics:**
    - **Process** (المشروع) مقابل **Product** (المنتج).
    - **Trends أهم من الأرقام المفردة**.
    - Size (SLOC، classes، FP، OP).
    - Complexity (cyclomatic، coupling، inheritance depth، fan-in/out).
    - Quality:
      - comments/LOC تقيس **maintainability**.
      - open issues تقيس **converging**.
      - error density تكشف **أخطاء منهجية في العملية**.
