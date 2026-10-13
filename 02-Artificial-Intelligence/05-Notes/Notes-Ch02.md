# Chapter 2 – Problem Solving and Searching

> المصدر: فيديو المحاضرة الثانية (L2 AI-ch2-p1) + AI Lecture Notes (ص 6–10، الأقسام 2.1–2.1.3) — Dr. Samy Abunaser
>
> 🎙️ = معلومة من شرح الدكتور الشفهي، وليست في نص الملزمة. 🔬 / 💡 = إضافة من خارج المقرر للفهم والتحقق فقط.
>
> أرقام الصفحات = ترقيم ملف PDF للملزمة. (ص 10 في الملف مكتوب في تذييلها 11.)
>
> **الجزء 1** (المحاضرة 2): مسألة الأوعية، والقواعد الإنتاجية، ونظام الإنتاج، والبحث الأعمى. الأجزاء التالية من الفصل تُضاف هنا لاحقاً.

---

## 1. مسألة الأوعية (2.1 Water Container Problem) ⭐⭐ (الملزمة ص 6)

### نص المسألة
> There is a 4l container and 3l container; neither has any measuring markers on it. There is a pump that can be used to fill the containers with water. Problem to solve is to get exactly **two liters** of water in the **4l container**.

**بشكل مبسط:** عندك وعاءان بلا تدريج: الأول سعته 4 لترات، والثاني سعته 3 لترات، ومضخة ماء. المطلوب أن يصبح في **وعاء الـ 4 لترات** لتران بالضبط.

### طريقة الحل
> **SOLUTION:** From initial state to goal state through appropriate sequence of moves or actions such as filling and emptying the containers.

### المصطلحات الأساسية (بنص الملزمة)

| المصطلح | النص |
|---|---|
| **Problem state** | Content of the two containers at any given time is a **problem state** |
| **المتغيرات** | x – content of the 4l container، y – content of the 3l container |
| **التمثيل** | (x,y) – problem state represented by an **ordered pair** |
| **State-space** | The set of all ordered pairs is the **space** of problem states or the **state-space** of the problem |
| **فضاء الحالات** | State-space : { (x,y) \| x = 0,1,2,3,4 y=0,1,2,3 } |
| **هياكل البيانات** | vectors, sets, arrays, lists, etc |

### Problem statement
- **Initial state:** (0,0)، أي أن الوعاءين فارغان.
- **Goal state:** (2,y) where y = any possible number. أي أن الوعاء الثاني لا يهم ما فيه.
- **Moves** transform from one state into another state.
- **Operators** determine the moves.

### العمليات الثماني (Operators for the problem state-space) ⭐

| # | النص الحرفي | المعنى |
|---|---|---|
| 1 | Fill the 4l container | املأ الوعاء الكبير |
| 2 | Fill the 3l container | املأ الوعاء الصغير |
| 3 | Empty the 4l container | فرّغ الكبير |
| 4 | Empty the 3l container | فرّغ الصغير |
| 5 | Pour water from 3l container into 4l container **until 4l container is full** | صبّ من الصغير في الكبير **حتى يمتلئ الكبير**، ويبقى الباقي في الصغير |
| 6 | Pour water from 4l container into the 3l container **until the 3l container is full** | صبّ من الكبير في الصغير **حتى يمتلئ الصغير** |
| 7 | Pour **all** the water from 3l container into the 4l container | صبّ **كل** ماء الصغير في الكبير، فيفرغ الصغير |
| 8 | Pour **all** the water from 4l container into the 3l container | صبّ **كل** ماء الكبير في الصغير، فيفرغ الكبير |

> ⚠️ **الفرق بين 5 و7، وبين 6 و8:** في 5 و6 يتوقف الصب عند امتلاء الوعاء المستقبِل (until … full). أما في 7 و8 فيُصب **كل** الماء (all the water).

### الشروط المسبقة (Preconditions) والقواعد الإنتاجية (Production Rules)

> Preconditions need to be satisfied before an operator can be applied.
> e.g: # 1 can be applied if there is less than 4l water in the container.
> IF there is less than 4l in the 4l container THEN fill the 4l container.
> **Adding pre-conditions to operators => generation of production rules.**
> Forwarded form of rule # 1 : IF (x,y| x<4) THEN (4,y)

🎙️ قال الدكتور: لا يمكن تنفيذ أي حركة إلا إذا تحقق شرطها. فإذا كان الوعاء الكبير ممتلئاً لا نستطيع ملأه، أما إذا كان فيه 1 أو 2 أو 3 لترات فنستطيع.

### القواعد الثماني R1–R8 ⭐⭐ (احفظها حرفياً)

**The forwarded set of production rules** (الملزمة ص 7):

| القاعدة | النص الحرفي | العملية | مثال متحقق منه |
|---|---|---|---|
| **R1** | IF (x,y\| x<4) THEN (4,y) | Fill x | (1,0) → (4,0) |
| **R2** | IF (x,y\| y<3) THEN (x,3) | Fill y | (4,0) → (4,3) |
| **R3** | IF (x,y\| x>0) THEN (0,y) | Empty x | (4,2) → (0,2) |
| **R4** | IF (x,y\| y>0) THEN (x,0) | Empty y | (1,3) → (1,0) |
| **R5** | IF (x,y\| x+y>=4 & y>0 ) THEN (4,y-(4-x)) | Fill x from y (حتى يمتلئ x) | (3,3) → (4, 3-(4-3)) = (4,2) |
| **R6** | IF (x,y\| x+y>=3 & x>0 ) THEN (x-(3-y),3) | Fill y from x (حتى يمتلئ y) | (4,0) → (4-(3-0), 3) = (1,3) |
| **R7** | IF (x,y\| x+y<=4 & y>0) THEN (x+y,0) | Pour all y into x | (0,3) → (3,0) |
| **R8** | IF (x,y\| x+y<=3 & x>0) THEN (0,x+y) | Pour all x into y | (1,0) → (0,1) |

**منطق الشروط (لتفهمها بدل أن تحفظها فقط):**
- **R5:** لكي يمتلئ x من y يجب أن يكون مجموع الماء ≥ 4، وأن يكون في y ماء (y>0). يأخذ x ما ينقصه وهو (4−x)، فيبقى في y: y−(4−x).
- **R6:** لكي يمتلئ y من x يجب أن يكون المجموع ≥ 3، وأن يكون في x ماء (x>0). يأخذ y ما ينقصه وهو (3−y)، فيبقى في x: x−(3−y).
- **R7:** لكي يتسع x لكل ماء y يجب أن يكون المجموع ≤ 4، وأن يكون y>0.
- **R8:** لكي يتسع y لكل ماء x يجب أن يكون المجموع ≤ 3، وأن يكون x>0.

### الجدول بصيغة الشريحة (Production Rules / Facts in Working Memory) (الملزمة ص 8)

| PRODUCTION RULES | FACTS IN WORKING MEMORY |
|---|---|
| IF (x<4) THEN FILL x | (4,y) |
| IF (y<3) THEN FILL y | (x,3) |
| IF (x>0) THEN EMPTY x | (0,y) |
| IF (y>0) THEN EMPTY y | (x,0) |
| IF (x+y>=4 AND y>0) THEN FILL x FROM y | (4,y-(4-x)) |
| IF (x+y>=3 AND x>0) THEN FILL y FROM x | (x-(3-y),3) |
| IF (x+y<=4 AND y>0) THEN FILL x FROM y | (x+y,0) |
| IF (x+y<=3 AND x>0) THEN FILL y FROM x | (0,x+y) |

> ⚠️ في هذا الجدول، الصفان 5 و7 كلاهما مكتوب "FILL x FROM y"، والصفان 6 و8 كلاهما "FILL y FROM x". الذي يفرّق بينهما **الشرط** (≥ أو ≤) و**الحالة الناتجة**.

### أكثر من قاعدة في نفس الحالة ⭐

> In certain states, more than one rule can be applied.
> e.g: **(4,0)** satisfies the preconditions of **R2, R3, & R6**

**التحقق خطوة بخطوة عند (4,0):**

| القاعدة | الشرط | النتيجة |
|---|---|---|
| R1 | x<4 → 4<4 | ❌ |
| R2 | y<3 → 0<3 | ✅ → (4,3) |
| R3 | x>0 → 4>0 | ✅ → (0,0) |
| R4 | y>0 → 0>0 | ❌ |
| R5 | x+y≥4 ✅ لكن y>0 ❌ | ❌ |
| R6 | x+y=4≥3 ✅ و x>0 ✅ | ✅ → (1,3) |
| R7 | y>0 ❌ | ❌ |
| R8 | x+y=4≤3 ❌ | ❌ |

---

## 2. استراتيجية التحكم أو البحث (2.1.1 Control or Search Strategy) ⭐ (الملزمة ص 7–8)

> Selecting rules; keeping track of those sequences of rules that have already been tried and the states produced by them.
> **Goal state provides a basis for the termination of the problem solving task.**

🎙️ أي أننا يجب أن نعرف الهدف، وهو هنا لتران في الوعاء الأول، فإذا وصلنا إليه نتوقف.

### المراحل الثلاث ⭐⭐

| المرحلة | النص الحرفي |
|---|---|
| **1- PATTERN MATCHING STAGE** | Execution of a rule requires a match. Preconditions match content of a rule <=====> the working memory. When match is found => rule is applicable. Several rules may be applicable |
| **2- CONFLICT RESOLUTION (SELECTION STRATEGY) STAGE** | Selecting one rule to execute from a group |
| **3- ACTION STAGE** | Applying the action part of the rule => changing the content of the workspace => new patterns, new matches => new set of rules eligible for execution (**Recognize-act control cycle**) |

🎙️ **شرح الدكتور لكلمة Conflict Resolution:**
- **Conflict:** أكثر من قاعدة يمكن تنفيذها في نفس الوقت.
- **Resolution:** الحل، أي اختيار قاعدة واحدة منها.

---

## 3. نظام الإنتاج (2.1.2 Production System) ⭐⭐ (الملزمة ص 8–9)

1. Content of workspace => candidate rules for execution (search strategy)
2. Each rule surveys the entire workspace
3. A rule activates itself when its condition matches the content of the workspace

**Advantages:** Adding, deleting, revising rules **without disturbing the rest of the system**.

### مخطط نظام الإنتاج

```
            MATCH
     ┌───────────────────┐
     ▼                   │
 ┌────────┐   SELECT   ┌──────────────────┐
 │ RULES  │            │ FACTS (DATABASE) │
 └────────┘            └──────────────────┘
     │                   ▲
     └───────────────────┘
           EXECUTE
```

🎙️ **كيف تعمل الدورة بحسب شرح الدكتور:**
1. نبدأ من الحقائق المعطاة (Facts)، مثلاً (0,0).
2. **Match:** نقارنها بالقواعد لنعرف أيها تحقق شرطها، فينتج **conflict set**، أي أكثر من قاعدة قابلة للتنفيذ.
3. **Select:** نختار واحدة منها.
4. **Execute:** ننفذها، ونخزّن نتيجتها في الحقائق (Facts/Database).
5. نكرر **حتى نجد الهدف، أو حتى لا تبقى قواعد جديدة قابلة للتنفيذ**.

### متى يُستخدم البحث الأعمى (Blind Search)؟ ⭐⭐ (الملزمة ص 9)

> When no information is available to judge that one rule is better than the rest of the applicable rules,
> when systematic search of the state-space is necessary for finding a solution,
> when no information which action is better than the others, and
> when no information on the progress towards solution, then **Blind Search (exhaustive search)** is being used.
>
> **When the number of states is high, Blind Search is not an efficient method to use.**

**الشروط الأربعة باختصار:**
1. لا توجد معلومة تحكم بأن قاعدة أفضل من باقي القواعد المنطبقة.
2. البحث المنظّم في فضاء الحالات ضروري لإيجاد الحل.
3. لا توجد معلومة عن أي فعل أفضل من غيره.
4. لا توجد معلومة عن مدى التقدم نحو الحل.

---

## 4. المصطلحات القياسية (2.1.3 Standard Terminology) ⭐ (الملزمة ص 9–10)

| النص الحرفي | المعنى |
|---|---|
| State j is an **immediate successor** of state i. | j تأتي **مباشرة** بعد i |
| State i is a **successor** of state k. | i تأتي بعد k (ليس بالضرورة مباشرة) |
| All states that can be reached from initial state are **search space**. | **فضاء البحث** = كل الحالات التي يمكن الوصول إليها من الحالة الابتدائية |
| Each intermediate state generates an **exhaustive set of successors**. | كل حالة وسيطة تولّد **كل** الحالات التالية لها |

**المخطط:** initial state → k → … → i → j → … → goal state (مع مسار آخر بديل إلى الهدف).

> Exhaustive search leading to **combinational explosion**.
> To prevent combinational explosion, information at each intermediate state to identify which immediate successor is **most promising**.
>
> **Blind search, exhaustive search, uninformed search mean the same thing.** ⭐

🔬 المصطلح الشائع في الكتب هو *combinatorial explosion*. في الامتحان استخدم مصطلح الدكتور **combinational explosion**.

---

## 5. 💡 إضافات متحقق منها بالكود (ليست في المحاضرة)

> تحققت منها ببرنامج يطبّق القواعد R1–R8 حرفياً. الدكتور سيحل المسألة لاحقاً في الملزمة (ص 14: Partial Search Graph، ثم A\* في ص 19)، **فطريقته هي المعتمدة في الامتحان**.

### State-space ≠ Search space
- **State-space** = 5 × 4 = **20** حالة (كل قيم x من 0 إلى 4، وكل قيم y من 0 إلى 3).
- **Search space** (ما يمكن الوصول إليه من (0,0)) = **14** حالة فقط:
  (0,0) (0,1) (0,2) (0,3) (1,0) (1,3) (2,0) (2,3) (3,0) (3,3) (4,0) (4,1) (4,2) (4,3)
- حالات مثل (1,1) و(2,2) موجودة في state-space، لكن **لا يمكن الوصول إليها**.

### أقصر حل = 6 حركات، وله طريقان

| # | المسار | القواعد |
|---|---|---|
| 1 | (0,0) → (4,0) → (1,3) → (1,0) → (0,1) → (4,1) → **(2,3)** | R1, R6, R4, R8, R1, R6 |
| 2 | (0,0) → (0,3) → (3,0) → (3,3) → (4,2) → (0,2) → **(2,0)** | R2, R7, R2, R5, R3, R7 |

### جدول مرجعي: القواعد المنطبقة عند كل حالة يمكن الوصول إليها

| الحالة (x,y) | القواعد المنطبقة → الحالة الناتجة |
|---|---|
| (0,0) | R1→(4,0)، R2→(0,3) |
| (0,1) | R1→(4,1)، R2→(0,3)، R4→(0,0)، R7→(1,0) |
| (0,2) | R1→(4,2)، R2→(0,3)، R4→(0,0)، R7→(2,0) |
| (0,3) | R1→(4,3)، R4→(0,0)، R7→(3,0) |
| (1,0) | R1→(4,0)، R2→(1,3)، R3→(0,0)، R8→(0,1) |
| (1,3) | R1→(4,3)، R3→(0,3)، R4→(1,0)، R5→(4,0)، R6→(1,3) (لا تغيير)، R7→(4,0) |
| (2,0) | R1→(4,0)، R2→(2,3)، R3→(0,0)، R8→(0,2) |
| (2,3) | R1→(4,3)، R3→(0,3)، R4→(2,0)، R5→(4,1)، R6→(2,3) (لا تغيير) |
| (3,0) | R1→(4,0)، R2→(3,3)، R3→(0,0)، R6→(0,3)، R8→(0,3) |
| (3,3) | R1→(4,3)، R3→(0,3)، R4→(3,0)، R5→(4,2)، R6→(3,3) (لا تغيير) |
| (4,0) | R2→(4,3)، R3→(0,0)، R6→(1,3) |
| (4,1) | R2→(4,3)، R3→(0,1)، R4→(4,0)، R5→(4,1) (لا تغيير)، R6→(2,3) |
| (4,2) | R2→(4,3)، R3→(0,2)، R4→(4,0)، R5→(4,2) (لا تغيير)، R6→(3,3) |
| (4,3) | R3→(0,3)، R4→(4,0)، R5→(4,3) (لا تغيير)، R6→(4,3) (لا تغيير) |

> ⚠️ **دقة:** شروط الملزمة لا تمنع القاعدة من الانطباق إذا كانت لا تغيّر الحالة. مثلاً R5 عند (4,2): الشرط 6≥4 و y>0 متحقق، لكن الناتج (4,2) هو نفسه. إذا سُئلت "أي القواعد تحقق شروطها؟" فطبّق الشروط **حرفياً** كما فعلت الملزمة في مثال (4,0).

---

## 6. ⚠️ ملاحظات على الشرح الشفهي

- أثناء القراءة الشفهية لـ R5، قال الدكتور "pour water from x into y". الصحيح بحسب الشريحة والملزمة: **من y إلى x** (Fill x from y).
- في R6 وR8 ظهرت في التفريغ عبارتا "x minus 3 minus 1" و"x plus one"، والأرجح أنهما سهو في النطق أو خطأ في التفريغ. **المعتمد نص الشريحة:** (x-(3-y),3) و(0,x+y).
- "pump" سُمعت في الفيديو "bomb"، والمقصود مضخة الماء.

---

## 🎯 خلاصة للامتحان

1. **تمثيل المسألة:** (x,y)، والـ state-space بصيغة المجموعة، والحالة الابتدائية (0,0)، والهدف (2,y).
2. **العمليات الثماني والقواعد R1–R8 حرفياً**، مع القدرة على تطبيقها على أي حالة.
3. "Adding pre-conditions to operators => generation of production rules".
4. مثال **(4,0) → R2, R3, R6**، وطريقة إيجاد القواعد المنطبقة عند أي حالة.
5. **المراحل الثلاث:** Pattern Matching ثم Conflict Resolution (Selection Strategy) ثم Action، وتسمى **Recognize-act control cycle**.
6. نقاط **Production System** الثلاث، وميزته (Adding, deleting, revising rules without disturbing the rest of the system)، ومخطط Match/Select/Execute.
7. **الشروط الأربعة لاستخدام Blind Search**، وأنه غير فعّال عندما يكبر عدد الحالات.
8. **Immediate successor مقابل successor**، وتعريف **search space**.
9. **Combinational explosion** وكيف نمنعه، وأن Blind = Exhaustive = Uninformed search.
