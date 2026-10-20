# Chapter 2 – Problem Solving and Searching

> المصدر: فيديوهات المحاضرات 2–4 (L2 AI-ch2-p1، L3 AI-ch2-P2، L4 AI-ch2-P3) + AI Lecture Notes (ص 6–20) — Dr. Samy Abunaser
>
> 🎙️ = معلومة من شرح الدكتور الشفهي، وليست في نص الملزمة. 🔬 / 💡 = إضافة من خارج المقرر للفهم والتحقق فقط.
>
> أرقام الصفحات = ترقيم ملف PDF للملزمة. (ص 10 في الملف مكتوب في تذييلها 11.)
>
> - **الجزء 1** (المحاضرة 2): مسألة الأوعية، والقواعد الإنتاجية، ونظام الإنتاج، والبحث الأعمى.
> - **الجزء 2** (المحاضرة 3): DFS وBFS والمقارنة بينهما، ومصطلحات الشجرة، والـ Partial Search Graph.
> - **الجزء 3** (المحاضرة 4): البحث الموجَّه: Best First وBranch and Bound وA\*.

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

## 🎯 خلاصة الجزء 1 للامتحان

1. **تمثيل المسألة:** (x,y)، والـ state-space بصيغة المجموعة، والحالة الابتدائية (0,0)، والهدف (2,y).
2. **العمليات الثماني والقواعد R1–R8 حرفياً**، مع القدرة على تطبيقها على أي حالة.
3. "Adding pre-conditions to operators => generation of production rules".
4. مثال **(4,0) → R2, R3, R6**، وطريقة إيجاد القواعد المنطبقة عند أي حالة.
5. **المراحل الثلاث:** Pattern Matching ثم Conflict Resolution (Selection Strategy) ثم Action، وتسمى **Recognize-act control cycle**.
6. نقاط **Production System** الثلاث، وميزته (Adding, deleting, revising rules without disturbing the rest of the system)، ومخطط Match/Select/Execute.
7. **الشروط الأربعة لاستخدام Blind Search**، وأنه غير فعّال عندما يكبر عدد الحالات.
8. **Immediate successor مقابل successor**، وتعريف **search space**.
9. **Combinational explosion** وكيف نمنعه، وأن Blind = Exhaustive = Uninformed search.

---
---

# الجزء 2 — البحث الأعمى: DFS وBFS (المحاضرة 3)

> 🔬 **ترقيم الأقسام في الملزمة غير متسق:** DFS تحت "2.2 UNINFORMED (BLIND) SEARCH / 2.2.1"، أما BFS فمرقّم "2.3.2" (والأرجح أن الصحيح 2.2.2)، ثم "2.3 HEURISTIC SEARCH". إن سُئلت عن الرقم، فاذكر اسم الخوارزمية لا رقمها.

🎙️ **تقسيم الدكتور:** البحث نوعان رئيسيان:
1. **Uninformed / Blind search**، وتحته **Depth First Search** و**Breadth First Search**.
2. **Heuristic / Informed search** (الجزء 3).

## 7. البحث بالعمق أولاً (Depth First Search) ⭐⭐ (الملزمة ص 10، الشريحة 10)

1. Form a one element queue consisting of the root node.
2. Until the queue is empty or the goal has been reached, determine if the first element in the queue is the goal node.
   - 2.1 If the first element is the goal node, do nothing
   - 2.2 if the first element is not the goal node, remove the first element from the queue and add first element's children, if any, to the **front** of the queue.
3. If the goal has been found, announce success; otherwise announce failure.

> **Such structure is stack data structure (LIFO).**

> nodes already on the closed list is not added to the open list to avoid recycling. (الملزمة ص 12، الشريحة 15)

### تعريفات Open وClosed (الملزمة ص 13، الشريحة 20)
- **open node:** node that has not yet been examined for possible expansion
- **closed node:** node that has already been examined and expanded.
- **search technique** => the order in which the open nodes are to be expanded.

### تتبّع DFS على مسألة الأوعية ⭐⭐ (الشرائح 11–17)

**اصطلاحات الدكتور في الحل:**
- الأبناء تُولَّد بترتيب القواعد R1→R8، **ولا تُكتب القاعدة التي لا تغيّر الحالة**. 🎙️ عند (4,3) قال إن R5 وR6 غير مفيدتين لأن الوعاءين ممتلئان.
- الابن الموجود في **Closed** لا يُضاف.
- الابن الموجود أصلاً في **Open** يُنقل إلى المقدمة. مثال ذلك (0,3) في الخطوة 3.

| خطوة | العقدة المُوسَّعة | الأبناء الجدد | Open | Closed |
|---|---|---|---|---|
| 0 | – | – | (0,0) | – |
| 1 | (0,0) | (4,0)(0,3) | (4,0)(0,3) | (0,0) |
| 2 | (4,0) | (4,3)(1,3) | (4,3)(1,3)(0,3) | (4,0)(0,0) |
| 3 | (4,3) | (0,3) | (0,3)(1,3) | (4,3)(4,0)(0,0) |
| 4 | (0,3) | (3,0) | (3,0)(1,3) | (0,3)(4,3)(4,0)(0,0) |
| 5 | (3,0) | (3,3) | (3,3)(1,3) | (3,0)(0,3)(4,3)(4,0)(0,0) |
| 6 | (3,3) | (4,2) | (4,2)(1,3) | (3,3)(3,0)(0,3)(4,3)(4,0)(0,0) |
| 7 💡 | (4,2) | (0,2) | (0,2)(1,3) | (4,2)(3,3)(3,0)(0,3)(4,3)(4,0)(0,0) |
| 8 💡 | (0,2) | (2,0) | (2,0)(1,3) | (0,2)(4,2)(3,3)(3,0)(0,3)(4,3)(4,0)(0,0) |
| 9 💡 | **(2,0) هدف ✅** | – | | |

- **الخطوات 1–6 مطابقة حرفياً لشرائح الدكتور** (open وclosed). الخطوات 7–9 لم تُرسم على الشرائح.
- 🎙️ قال الدكتور إن المكان لم يتسع لإكمال الشجرة، وإنه بقيت خطوتان: من (4,2) إلى (0,2)، ثم صبّ ماء الصغير في الكبير فنصل إلى الهدف. سمعتُ الحالة الأخيرة في التسجيل "four comma zero" **وهي غير واضحة**، لكن R7 من (0,2) تعطي **(2,0)**، وهي الهدف.
- **مسار DFS:** (0,0) → (4,0) → (4,3) → (0,3) → (3,0) → (3,3) → (4,2) → (0,2) → (2,0)، أي **8 حركات**، بينما أقصر حل 6. هذا يثبت أن DFS لا يضمن الحل الأمثل.

> ⚠️ **خطأ في الشريحة صححه الدكتور بنفسه** 🎙️: في الشريحة، ابن (0,3) بالقاعدة R4 مكتوب (3,0)، وقال الدكتور: "there's a mistake here … this is supposed to be zero and zero". **الصحيح:** R4 من (0,3) تعطي **(0,0)**، وهي في Closed فلا تُضاف. الابن الذي يُضاف هو (3,0) الناتج من R7.

## 8. البحث بالعرض أولاً (Breadth First Search) ⭐⭐ (الملزمة ص 12، الشريحة 18)

1. Form a one element queue consisting of the root node.
2. Until the queue is empty or the goal has been reached, determine if the first element in the queue is the goal node.
   - 2.1 If the first element is the goal node, do nothing
   - 2.2 If the first element is not the goal node, remove the first element from the queue and add first element's children, if any, to the **back** of the queue.
3. If the goal has been found, announce success; otherwise announce failure.

> **Nodes are examined level by level.** Open nodes are ordered in ascending order of their depth (nodes at the lowest level of the depth are at the front of the queue) **FIFO structure**

**الفرق الوحيد في النص بين DFS وBFS:** في DFS تُضاف الأبناء إلى **front**، أي مقدمة الطابور (Stack، LIFO). وفي BFS تُضاف إلى **back**، أي نهايته (Queue، FIFO).

> 🎙️ قال الدكتور سهواً "depth first we use FIFO". **الصحيح بحسب الملزمة:** DFS = **LIFO** (stack)، وBFS = **FIFO**.

### تتبّع BFS على مسألة الأوعية (الشريحة 19)

في الشريحة، **الخط المتقطع** يعني ابناً لا يُضاف، لأنه في Closed أو موجود أصلاً في Open.

| خطوة | العقدة المُوسَّعة | الأبناء الجدد | Open | Closed |
|---|---|---|---|---|
| 0 | – | – | (0,0) | – |
| 1 | (0,0) | (4,0)(0,3) | (4,0)(0,3) | (0,0) |
| 2 | (4,0) | (4,3)(1,3) | (0,3)(4,3)(1,3) | (4,0)(0,0) |
| 3 | (0,3) | (3,0) | (4,3)(1,3)(3,0) | (0,3)(4,0)(0,0) |
| 4 💡 | (4,3) | – | (1,3)(3,0) | +(4,3) |
| 5 💡 | (1,3) | (1,0) | (3,0)(1,0) | +(1,3) |
| 6 💡 | (3,0) | (3,3) | (1,0)(3,3) | +(3,0) |
| 7 💡 | (1,0) | (0,1) | (3,3)(0,1) | +(1,0) |
| 8 💡 | (3,3) | (4,2) | (0,1)(4,2) | +(3,3) |
| 9 💡 | (0,1) | (4,1) | (4,2)(4,1) | +(0,1) |
| 10 💡 | (4,2) | (0,2) | (4,1)(0,2) | +(4,2) |
| 11 💡 | (4,1) | (2,3) | (0,2)(2,3) | +(4,1) |
| 12 💡 | (0,2) | (2,0) | (2,3)(2,0) | +(0,2) |
| 13 💡 | **(2,3) هدف ✅** | – | | |

- **الخطوات 1–3 مطابقة لشريحة الدكتور.** الباقي أكملته ببرنامج يطبّق نفس الاصطلاحات.
- **مسار BFS:** (0,0) → (4,0) → (1,3) → (1,0) → (0,1) → (4,1) → (2,3)، أي **6 حركات**، وهو الحل الأمثل.
- 🎙️ قال الدكتور: "the tree is huge by the way, but it will find all answers to the puzzle".

> ⚠️ 🎙️ عند (0,3) قال الدكتور إن "rule 5 and rule 7 work here". **الصحيح بحسب شروط القواعد:** R5 تحتاج x+y≥4، وهنا 0+3=3، فلا تنطبق. **R7 وحدها** تعطي (3,0). في الامتحان طبّق الشروط حرفياً.

## 9. المقارنة بين DFS وBFS ⭐⭐⭐ 🎙️ (من شرح الدكتور، وليست في الملزمة)

| المعيار | **Depth First** | **Breadth First** |
|---|---|---|
| هيكل البيانات | Stack، **LIFO**: الأبناء في المقدمة | Queue، **FIFO**: الأبناء في النهاية |
| اتجاه البحث | عمودي، فرعاً فرعاً | أفقي، مستوى بعد مستوى |
| **الذاكرة** | **أقل**، لأنه يركّز على فرع واحد | **أكثر**، لأنه يأخذ كل الفروع في الحسبان معاً |
| **السرعة** | يعتمد على مكان الهدف: إذا كان **بعيداً عن الجذر** يجده DFS أسرع | إذا كان الهدف **قريباً من البداية** يجده BFS أسرع |
| **الحل الأمثل** | **غير مضمون**، فقد يدخل فرعاً بلا حل ويستمر فيه كحلقة لا نهائية (infinite loop) | **مضمون** (guaranteed to find the optimal solution)، لأنه يأخذ كل الفروع |

### أسئلة يطرحها الدكتور: أيهما تفضّل؟ ⭐⭐⭐

| المسألة | الاختيار | السبب بحسب الدكتور |
|---|---|---|
| لعبة **الشطرنج** | **DFS** | BFS يحتاج ذاكرة ضخمة |
| **تشخيص مرض** من أعراضه | **DFS** | ذاكرة ضخمة أيضاً |
| **إنتاج منتج** من مكوناته الأساسية، وعددها قليل | **BFS** | لا يحتاج ذاكرة كبيرة، ونريد **أفضل** منتج، والـ BFS يضمن الأمثل |

> 💡 **قاعدة الحل:** إذا كان فضاء البحث **ضخماً** فاختر **DFS** بسبب الذاكرة. وإذا كان **صغيراً** والمطلوب **الأفضل** فاختر **BFS**.

## 10. مصطلحات الشجرة (الملزمة ص 13، الشريحة 20)

| المصطلح | النص الحرفي |
|---|---|
| **Tree** | a directed graph |
| **root** | a node with no predecessor |
| **leaves** | nodes with no successors |
| **branches** | links between nodes |
| – | no node has, as its successor, a node which is also its predecessor. |
| – | each node has a level (called **depth**) |
| – | **root has the depth of 0** |
| **Search tree** | shows the paths that have currently been explored in a state space. |

## 11. Partial Search Graph for Water Container Problem (الملزمة ص 14، الشريحة 21)

مخطط (graph) وليس شجرة، لأن الحالات تتكرر وتتصل ببعضها. الأرقام على الأسهم هي أرقام القواعد:

```
(0,0) ─(1)→ (4,0) ─(2)→ (4,3)
  │           └─(6)→ (1,3) ─(1)→ (4,3)
  │                    ├─(5)(7)→ (4,0)
  │                    ├─(3)→ (0,3)
  │                    └─(4)→ (1,0) ─(8)→ (0,1) ─(1)→ (4,1) ─(8)*→ (2,3) ✅
  └─(2)→ (0,3) ─(1)→ (4,3)
              └─(7)→ (3,0)
```

🎙️ قال الدكتور: "We create such a thing in our solutions".

> ⚠️ **(\*) خطأ في رقم القاعدة على الشريحة:** السهم من (4,1) إلى (2,3) مكتوب عليه (8). لكن R8 تحتاج x+y≤3، وهنا 4+1=5، فلا تنطبق. **القاعدة الصحيحة R6:** (4−(3−1), 3) = (2,3). هذا تحقق مني بالشروط، والدكتور لم يعلّق عليه في التسجيل.

## 🎯 خلاصة الجزء 2 للامتحان
1. نص خوارزميتي DFS وBFS حرفياً، والفرق **front مقابل back**، و**LIFO مقابل FIFO**.
2. التتبّع بجدول Open/Closed، وأن **الموجود في Closed لا يُضاف** (to avoid recycling).
3. **جدول المقارنة** (الذاكرة، والسرعة، والأمثلية) و**أمثلة الاختيار**: الشطرنج، والتشخيص، والمنتج.
4. تعريفات Tree وroot وleaves وbranches وdepth، وopen node وclosed node وsearch technique.

---
---

# الجزء 3 — البحث الموجَّه (Heuristic / Informed Search) (المحاضرة 4)

## 12. تعريفات البحث الموجَّه ⭐ (الملزمة ص 13–14، الشرائح 20 و22)

> **2.3 HEURISTIC SEARCH (Informed Search):** All immediate successor states are sorted using heuristic information. The sort function is called the (heuristic) **evolution function**.

> Uninformed search eventually finds a solution to the problem but, with large problem spaces these methods are **not feasible** due to the problem of **combinational explosion**.

> A search, which uses information about the current situation to traverse a search tree, is called **heuristic search**.

🔬 كلمة "evolution function" في الملزمة، والمصطلح الشائع في الكتب "evaluation function". الملزمة نفسها تقول في ص 19: "Evaluation function". **استخدم كلمة الملزمة كما هي في السؤال.**

🎙️ قال الدكتور: heuristic تعني أن هناك وسيلة تساعدنا في البحث.

## 13. جدول التقدير h\*(i) ⭐⭐⭐ (الملزمة ص 15، الشريحة 24)

**h\*(i)** = التكلفة المقدّرة من هذه الحالة إلى الهدف (2,?)، أي عدد الحركات المتبقية تقديراً.

| الحالة | (0,0) | (4,3) | (4,0) | (0,3) | (1,3) | (3,0) | (1,0) | (3,3) | (4,2) | (0,1) | (4,1) | (0,2) | (2,?) |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| **h\*** | 8 | 8 | 5 | 5 | 4 | 4 | 3 | 3 | 2 | 2 | 1 | 1 | 0 |

🎙️ **"If you are asked to solve such a problem … you will be given this table"**، أي أن الجدول **يُعطى في الامتحان**.

🎙️ قال الدكتور: الرقم 8 من (0,0) "estimation, not very accurate but it's close … Heuristic … give an estimation. There is a small percentage of error".

> 💡 **تحقق بالكود:** التكلفة الحقيقية تساوي الجدول في كل الحالات **إلا** (0,0) و(4,3)، فالجدول يعطيهما 8 والحقيقة 6. **استخدم أرقام الجدول كما هي دائماً.**

## 14. Best First Search ⭐⭐⭐ (الملزمة ص 14–15، الشرائح 22–30)

1. Form a one element queue consisting of the root node.
2. Until the queue is empty or the goal has been reached, determine if the first element in the queue is the goal node.
   - 2.1 If the first element is the goal node, do nothing
   - 2.2 If the first element is not the goal node, remove the first element from the queue and add first element's children, if any, to the queue, and **sort the entire queue by estimated remaining cost (h\*(i))**.
3. If the goal has been found, announce success; otherwise announce failure.

**الدالة: F(i) = h\*(i)**، أي التقدير المتبقي **فقط**، بلا عمق.

### قاعدة التعادل عند الدكتور ⭐
🎙️ **"both are the same, we take the left"**: إذا تساوت قيمتا f، **خذ العقدة اليسرى** في الشجرة.

### الحل خطوة بخطوة (الشريحة 30)

| خطوة | العقدة المُوسَّعة | أبناؤها مع f = h\* | الأقل ← التالية |
|---|---|---|---|
| 1 | (0,0) f=8 | (4,0)=5، (0,3)=5 | تعادل، فنأخذ اليسرى **(4,0)** |
| 2 | (4,0) | (4,3)=8، (1,3)=4، (0,0)=8 | **(1,3)=4** |
| 3 | (1,3) | (4,3)=8، (4,0)=5، (0,3)=5، (1,0)=3 | **(1,0)=3** |
| 4 | (1,0) | (4,0)=5، (1,3)=4، (0,0)=8، (0,1)=2 | **(0,1)=2** |
| 5 | (0,1) | (4,1)=1، (0,3)=5، (0,0)=8، (1,0)=3 | **(4,1)=1** |
| 6 | (4,1) | (4,3)=8، (0,1)=2، (4,0)=5، (4,1)=1، **(2,3)=0** | **(2,3)=0 هدف ✅** |

- **المسار:** (0,0) → (4,0) → (1,3) → (1,0) → (0,1) → (4,1) → **(2,3)**، أي **6 حركات**.
- في Best First **لا يُشطب شيء**: كل الأبناء تُكتب، حتى المكررة.
- 🔬 الابن (4,1) f=1 تحت (4,1) هو R5 التي لا تغيّر الحالة. الدكتور كتبه في هذه الخطوة فقط، ولا يؤثر على النتيجة.

## 15. Branch and Bound ⭐⭐⭐ (الملزمة ص 17، الشرائح 31–38)

1. Form a queue of **partial paths**. Let the initial queue consists of the zero-length, zero-step path from the root node to nowhere.
2. Until the queue is empty or the goal has been reached, determine if the first path in the queue reaches the goal node.
   - 2.1 If the first path reaches the goal node do nothing.
   - 2.2 if the first path does not reach the goal node:
     - 2.2.1 Remove first path from the queue
     - 2.2.2 Form new paths from the removed paths by extending one step.
     - 2.2.3 Add new paths to the queue.
     - 2.2.4 Sort the queue by **sum of cost accumulated so far** with least-cost paths in the front.
     - 2.2.5 If 2 or more paths reach a common node, **delete all paths except the one that reaches the common node with minimum cost.**
3. If the goal has been found, announce success; otherwise announce failure.

> **For the heuristic function use f(n) = depth of the tree (i.e. each step cost 1).**

### كيف رسمها الدكتور (الشريحة 38)
- كل عقدة تحمل f = عمقها: الجذر f=0، والمستوى الأول f=1، وهكذا.
- نوسّع **المستوى بالكامل** قبل الانتقال إلى التالي، لأن كل عقد المستوى لها نفس f، مع أخذ اليسرى أولاً عند التعادل.
- **علامة ✗:** عقدة ظهرت من قبل بتكلفة أقل أو مساوية، فتُحذف بحسب القاعدة 2.2.5. 🎙️ قال: "we have used it before … we cross it out".
- **ترتيب التوسيع:** المستوى 0: (0,0)، ثم المستوى 1: (4,0) و(0,3)، ثم المستوى 2: (4,3) و(1,3) و(3,0)، ثم المستوى 3: (1,0) و(3,3)، ثم المستوى 4: (0,1) و(4,2)، ثم المستوى 5: (4,1) و(0,2)، ثم المستوى 6: **(2,3) f=6 هدف ✅**.
- 🎙️ قال الدكتور: "before we stop we have to explore this one because this is level 5 and this level 6". أي يجب توسيع (0,2) في المستوى 5 قبل إعلان الهدف (2,3) في المستوى 6، لأن مسارات المستوى 5 أرخص.
- **المسار:** (0,0) → (4,0) → (1,3) → (1,0) → (0,1) → (4,1) → **(2,3)**، و**التكلفة 6**.

## 16. A\* Search ⭐⭐⭐ (الملزمة ص 18–19، الشرائح 39–47)

نفس خطوات Branch and Bound حرفياً، **إلا الخطوة 2.2.4:**
> 2.2.4 Sort the queue by sum of cost accumulated so far **and an estimate of cost remaining**, with least-cost paths in the front.

> Ordering of successors (most promising successors are expanded first) A\* algorithm.
> Evaluation function, h, is used which measures the cost of going from the node to the goal node. Approximation of h\* is used.
> **f(i)=g\*(i)+h\*(i).**
> To be able to find a solution for the water container problem, you must use the following table which estimates the cost form a state to the goal.
> **g\*(i) = number of moves = i.**  **h\*(i) = cost remaining to the goal from state i.**

🎙️ أي أن g\* هو عدد الحركات، أي عمق العقدة، وh\* من الجدول.

### الحل خطوة بخطوة (الشريحة 47)

| المستوى | العقدة | f = g + h | الحالة |
|---|---|---|---|
| 0 | (0,0) | 0+8 = 8 | |
| 1 | (4,0) | 1+5 = 6 | ⬅ تعادل مع (0,3)، فنأخذ اليسرى |
| 1 | (0,3) | 1+5 = 6 | لم تُوسَّع |
| 2 | (4,3) | 2+8 = 10 | |
| 2 | (1,3) | 2+4 = 6 | ⬅ تُوسَّع |
| 3 | (4,3) | 3+8 = 11 | ✗ |
| 3 | (4,0) | 3+5 = 8 | ✗ |
| 3 | (0,3) | 3+5 = 8 | ✗ |
| 3 | (1,0) | 3+3 = 6 | ⬅ تُوسَّع |
| 4 | (4,0) | 4+5 = 9 | ✗ |
| 4 | (0,1) | 4+2 = 6 | ⬅ تُوسَّع |
| 5 | (4,1) | 5+1 = 6 | ⬅ تُوسَّع |
| 5 | (0,3) | 5+5 = 10 | ✗ |
| 6 | (4,3) | 6+8 = 14 | ✗ |
| 6 | **(2,3)** | **6+0 = 6** | **هدف ✅** |

- **المسار:** (0,0) → (4,0) → (1,3) → (1,0) → (0,1) → (4,1) → **(2,3)**، و**f = 6**.
- 🎙️ عند كل تعادل 6 مقابل 6 قال الدكتور "take the left one".
- في رسم A\* لم يكتب الدكتور الأبناء المزارة سابقاً بأقل تكلفة، مثل (0,0) تحت (4,0). 🎙️ قال: "we don't take empty the first container because we've seen it before".

## 17. مقارنة الخوارزميات الخمس على مسألة الأوعية ⭐⭐⭐

| الخوارزمية | النوع | ترتيب الطابور / الدالة | الهدف الذي وصلته | عدد الحركات | المصدر |
|---|---|---|---|---|---|
| **DFS** | Blind | الأبناء في **المقدمة** (LIFO) | (2,0) | 8 | الخطوات 1–6 من الشرائح، والباقي 💡 |
| **BFS** | Blind | الأبناء في **النهاية** (FIFO) | (2,3) | 6 | الخطوات 1–3 من الشرائح، والباقي 💡 |
| **Best First** | Heuristic | f = **h\*** فقط | (2,3) | 6 | الشريحة 30 |
| **Branch & Bound** | Heuristic | f = **العمق** (التكلفة المتراكمة) | (2,3) | 6 | الشريحة 38 |
| **A\*** | Heuristic | f = **g\* + h\*** | (2,3) | 6 | الشريحة 47 |

**الفرق الجوهري بين الثلاث الموجَّهة (يُسأل كثيراً):**
- **Best First:** يرتّب بالتقدير **المتبقي فقط**، أي h\*.
- **Branch and Bound:** يرتّب بالتكلفة **المتراكمة فقط**، أي g، وهي العمق هنا.
- **A\*:** يجمع الاثنين، أي **g\* + h\***.
- Best First يعمل على **عُقد** (element / node)، أما B&B وA\* فيعملان على **مسارات جزئية** (partial paths)، ولهما قاعدة حذف المسارات المكررة 2.2.5.

## 🎯 خلاصة الجزء 3 للامتحان
1. تعريف heuristic search، ولماذا لا يصلح uninformed search للمسائل الكبيرة (combinational explosion).
2. **نصوص الخوارزميات الثلاث حرفياً**، والفرق بينها في خطوة الترتيب: h\* أو accumulated cost أو الاثنان معاً.
3. **f(i) = h\*(i)** في Best First، و**f(n) = depth** في B&B، و**f(i) = g\*(i) + h\*(i)** في A\*.
4. حل مسألة الأوعية بكل خوارزمية مع حساب f لكل عقدة، و**جدول h\* يُعطى في الامتحان**.
5. **قاعدة التعادل: اليسرى أولاً.** وقاعدة الحذف 2.2.5 في B&B وA\*.
