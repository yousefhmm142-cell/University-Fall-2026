# Chapter 3 – Prolog

> **المصدر:** فيديوهات المحاضرات 5–12 (Prolog Ch1–Ch5)، وملزمة **Prolog Programming** للدكتور سامي أبو ناصر (`06-Resources/Prolog-Lecture-Notes.pdf`، 224 صفحة).
> ملزمة المقرر العامة تقول في ص 21: *"Chapter 3 PROLOG — See the text book of Ivan Bratko"*. والكتاب المعتمد في ملزمة Prolog: *Prolog Programming for Artificial Intelligence*، Ivan Bratko، Third Edition.
>
> **الإحالات:** [PN ChX س N] تعني ملزمة Prolog، الفصل X، الشريحة N، كما هو مطبوع على الشريحة. كل فصل في الملزمة يبدأ ترقيمه من 1. صفحة ملف PDF = الإزاحة + N، والإزاحات: Ch1 = 0، Ch2 = 55، Ch3 = 128، Ch4 = 178، Ch5 = 211.
>
> 🎙️ = من شرح الدكتور الشفهي، وليس في الملزمة. 💡 = إضافة للفهم أو للتحقق.
>
> ✅ **كل برامج الملزمة شُغّلت فعلاً على SWI-Prolog**، والمخرجات المكتوبة هنا هي المخرجات الفعلية. نسخة المقرر **SWI-Prolog 5.6.39 مع SWI-Prolog-Editor** (ملف `Setup-edit+Prologc.zip`)، والتشغيل كان على SWI-Prolog 9.0.4، وهي نفس اللغة.

---

# Prolog Ch1 — Introduction to Prolog (المحاضرة 5)

## 1. ما هي Prolog؟ [PN Ch1 س 3–4]

- **Programming in Logic.** 🎙️ "PRO" من Programming و"LOG" من Logic.
- Developed in early 1970, by Robert Kowalski, Maarteen van Emden, and David D.H. Warren at Edinburgh, U.K., Alain Colmerauer at Marseilles.
- **For symbolic, non-numeric computation.**
- **Suited for solving problems that involve objects and relations between objects.**
- **Language Design:** centered around a small set of basic mechanisms including **pattern matching, tree-based data structuring and automatic backtracking**.

**محتويات الفصل:** Defining relations by facts، وDefining relations by rules، وRecursive rules، وHow Prolog answers questions، وDeclarative and procedural meaning of programs.

## 2. تعريف العلاقات بالحقائق (1.1 Defining relations by facts) [PN Ch1 س 6–20]

> The fact that "Tom is a parent of Bob" can be written in Prolog as: `parent(tom,bob).`
> **parent is the relation; tom and bob are its arguments.**

### شجرة العائلة والبرنامج [س 7–8]

```
 pam     tom
   \    /   \
    bob      liz
   /   \
 ann    pat
          \
          jim
```

```prolog
parent(pam,bob).
parent(tom,bob).
parent(tom,liz).
parent(bob,ann).
parent(bob,pat).
parent(pat,jim).
```

> 💡 الإجابات تخرج بترتيب الحقائق. ترتيب ann قبل pat (كما في س 36 و48) يعطي X = ann ثم X = pat.

### Clauses [س 9]
- **A clause declares one fact about a relation.**
- parent(tom,bob) is a particular **instance** of the parent relation; an instance is also called a **relationship**.
- **A relation is defined as the set of all its instances.**

### أسئلة لـ Prolog ⭐ (المخرجات مُتحقق منها)

| السؤال بالعربية | في Prolog | الإجابة |
|---|---|---|
| هل Bob أب لـ Pat؟ | `?- parent(bob,pat).` | yes |
| هل Liz أب لـ Pat؟ | `?- parent(liz,pat).` | no |
| من والد Liz؟ | `?- parent(X,liz).` | X = tom |
| من أبناء Bob؟ | `?- parent(bob,X).` | X = ann ; X = pat |
| من أب لمن؟ | `?- parent(X,Y).` | الأزواج الستة بترتيب الحقائق: X=pam Y=bob ; X=tom Y=bob ; X=tom Y=liz ; … |
| من جدّ Jim؟ (Composed query) | `?- parent(Y,jim), parent(X,Y).` | Y = pat, X = bob |
| من أحفاد Tom؟ | `?- parent(tom,X), parent(X,Y).` | X=bob Y=ann ; X=bob Y=pat |
| هل لـ Ann وPat والد مشترك؟ | `?- parent(X,ann), parent(X,pat).` | X = bob |

**بناء سؤال الجد (س 17):** لإيجاد الجد نحتاج خطوتين: من والد jim؟ نفترض أنه Y. ثم من والد Y؟ نفترض أنه X.

### Important Points ⭐ [س 19–20]
- Easy to define a relation, by stating the **n-tuples** of objects that satisfy the relation.
- **A Prolog program consists of clauses. Each clause terminates with a full stop.**
- Arguments of relations can be **concrete objects, or constants** (such as tom and ann), or **general objects** such as X and Y.
- **Concrete objects or constants are called atoms and general objects are called variables.**
- Questions to the system consist of **one or more goals**.
- Answer can be **positive (if satisfiable) or negative (if unsatisfiable)**.
- If several answers satisfy the question then Prolog will find as many of them as desired by the user.

## 3. تعريف العلاقات بالقواعد (1.2 Defining relations by rules) [PN Ch1 س 21–32]

### Unary وBinary [س 21]

| Unary relations | Binary relations |
|---|---|
| `female(pam).` `male(tom).` `male(bob).` `female(liz).` | `sex(pam,feminine).` `sex(tom,masculine).` … |

> **Unary relations are simple yes / no properties of objects.**

### القاعدة (Rule) ⭐⭐
```prolog
offspring(Y,X) :- parent(X,Y).
```
- For all X and Y, **Y is an offspring of X if X is a parent of Y** … is called a **Rule**.
- **الفرق بين fact وrule [س 25]:** A fact like parent(tom,liz) is something **always, unconditionally true**. Rules specify things that are **true if some condition is satisfied**.
- **أجزاء القاعدة [س 26]:** **body** = a condition part (the **right-hand side**)، و**head** = a conclusion part (the **left-hand side**).

```
offspring(Y,X) :- parent(X,Y).
---------------   -------------
     head             body
```

### قواعد العائلة ⭐⭐

```prolog
mother(X,Y)      :- parent(X,Y), female(X).
grandparent(X,Y) :- parent(X,Z), parent(Z,Y).
sister(X,Y)      :- parent(Z,X), parent(Z,Y), female(X).
```

- 🎙️ للأب (father) نغيّر `female(X)` إلى `male(X)`. وللأخ (brother) كذلك.
- **سؤال: من أخت pat؟** `?- sister(X,pat).` الإجابة: **X = ann ; X = pat**.
  - We need to modify the program since **pat is a sister of herself**.
  - 🎙️ الحل الذي ذكره الدكتور: نضيف شرطاً بأن X لا يساوي Y. في SWI-Prolog يُكتب: `sister(X,Y) :- parent(Z,X), parent(Z,Y), female(X), X \= Y.`

### Some Important Points ⭐⭐ [س 31–32]
- Prolog program can be added new clauses.
- **Clauses are of three types: facts, rules, and questions.**
- Facts declare things that are always, unconditionally true.
- Rules declare things that are true depending on a given condition.
- Questions are to be asked by the user.
- **Clauses consist of head and body.** Body is a list of goals separated by commas.

| النوع | Head | Body |
|---|---|---|
| **Fact** | موجود | **فارغ** (empty body) |
| **Rule** | موجود | **غير فارغ** (non-empty body) |
| **Question** | **لا يوجد** | موجود (only have the body) |

- **A variable can be substituted by another object, that is called, variable is instantiated.**

## 4. القواعد التعاودية (1.3 Recursive Rules) ⭐⭐⭐ [PN Ch1 س 34–41]

علاقة **predecessor** (السَّلَف):
- **Fig 1 (Rule 1):** `predecessor(X,Z) :- parent(X,Z).` (direct predecessor فقط).
- **Fig 2 (Rule 2):** `predecessor(X,Z) :- parent(X,Y), parent(Y,Z).`
- **Fig 3 (Rule 3):** `predecessor(X,Z) :- parent(X,Y1), parent(Y1,Y2), parent(Y2,Z).`
- إضافة مستويات أعمق: *"The program will be lengthy and work to some extent."*
- So **Tom is a direct predecessor of Liz and indirect predecessor of Pat.**

**الصيغة الأنيقة الصحيحة (An Elegant and Correct Formation) [س 39–40]:**
> For all X and Z, X is a predecessor of Z if there is a Y such that (1) X is a parent of Y and (2) Y is a predecessor of Z.

```prolog
predecessor(X,Z) :- parent(X,Z).                    % for direct predecessor   (pr1)
predecessor(X,Z) :- parent(X,Y), predecessor(Y,Z).  % for indirect predecessor (pr2)
```

`?- predecessor(pam,X).` → **X = bob ; X = ann ; X = pat ; X = jim** ✅

## 5. كيف تجيب Prolog؟ (1.4 How Prolog answers questions) ⭐⭐ [PN Ch1 س 43–51]

- A question to Prolog is always **a sequence of one or more goals**.
- **To satisfy a goal means to demonstrate that the goal is true**, that is, that it **logically follows from the facts and rules** in the program.
- If the question contains variables, Prolog also has to find the particular objects for which the goals are satisfied. **The particular instantiation of variables is displayed to the user.**
- If Prolog cannot demonstrate … then Prolog's answer will be **"no"**.

**رياضياً [س 45]:** Prolog accepts **facts and rules as a set of axioms**، و**the user's question as a conjectured theorem**، ثم يحاول برهان النظرية، أي إثبات أنها تُشتق منطقياً من البديهيات.

**مثال سقراط [س 46–47]:**
```prolog
fallible(X) :- man(X).   % All men are fallible
man(socrates).           % Socrates is a man
?- fallible(socrates).   % yes
```

### شجرة التنفيذ لـ `?- predecessor(tom,pat).` ⭐⭐⭐ [س 50]

```
                 predecessor(tom,pat)
        by rule pr1 /            \ by rule pr2
     parent(tom,pat)        parent(tom,Y), predecessor(Y,pat)
           no                    | Y = bob (by fact parent(tom,bob))
                           predecessor(bob,pat)
                                 | by rule pr1
                           parent(bob,pat)
                                yes
```

🎙️ **الخطوات كما شرحها الدكتور:**
1. تجرّب Prolog القاعدة الأولى pr1: هل توجد علاقة مباشرة parent(tom,pat)؟ لا.
2. تنتقل إلى pr2، فيصبح الهدفان parent(tom,Y) وpredecessor(Y,pat).
3. أول حقيقة تطابق parent(tom,Y) هي parent(tom,bob)، فيصبح Y = bob.
4. الهدف الجديد predecessor(bob,pat) يُحل بالقاعدة pr1 مباشرة، لأن parent(bob,pat) موجودة، فالجواب **yes**.

### Important Points [س 51]
- **Procedure:** *A set of clauses about the same relation is called a procedure.* مثلاً predecessor تُعدّ procedure لأنها معرّفة بـ clause-ين.
- **Comments:** `/* This is a comment */` و`% This is also a comment`.

## 6. المعنى التصريحي والإجرائي (1.5 Declarative and procedural meaning) ⭐⭐ [PN Ch1 س 53]

| | المعنى |
|---|---|
| **Declarative meaning** | concerned with the relations defined in the program: **what** will be the output of the program |
| **Procedural meaning** | **how** this output is obtained, that is, how the relations are actually evaluated by the Prolog system |

### Summary [س 54]
- Prolog programming consists of **defining relations and querying about relations**.
- A program consists of clauses (facts, rules, questions).
- A relation can be specified by facts or by stating rules about the relation.
- **procedure** is a set of clauses about the same relation.
- To establish whether an object satisfies a query … involves **logical inference, exploring among alternatives and possibly backtracking**. All this is done **automatically** by the Prolog system and is hidden from the user.
- **The declarative view is advantageous** from the programming point of view. Nevertheless, the procedural details often have to be considered by the programmer as well.

---

# Prolog Ch2 — Syntax and Meaning of Prolog Programs (المحاضرتان 6 و7)

**محتويات الفصل:** Data Objects، وMatching، وDeclarative meaning، وProcedural meaning، وExample: monkey and banana، وOrder of clauses and goals، وThe relation between Prolog and logic.

## 7. كائنات البيانات (2.1 Data objects) ⭐⭐⭐ [PN Ch2 س 3–20]

Atoms and Variables can be strings of: upper-case letters A…Z، وlower-case letters a…z، وdigits 0…9، و**special characters** such as `+ - * / < > = : . & _ ~`.

### تصنيف كائنات البيانات [س 4]
```
               data objects
              /            \
      simple objects     structures
       /          \
  constants     variables
   /      \
 atoms   numbers
```

### Atoms: ثلاث طرق للبناء ⭐⭐ [س 5]

| الطريقة | أمثلة |
|---|---|
| 1. String of letters, digits and the underscore character `_`, **starting with a lower-case letter** | `anna` `nil` `x_25` `x_25AB` `x_` `miss_Jones` |
| 2. **Strings of special characters** | `<--->` `======>` `...` `.:.` `::=` |
| 3. **Strings of characters enclosed in single quotes** | `'Tom'` `'South_America'` `'Sarah Jones'` |

> 💡 🎙️ قال الدكتور "single or double quote". في SWI-Prolog، الذرّة تكون بعلامة **مفردة** `'Tom'`. أما `"abc"` بعلامة مزدوجة فهي في SWI-Prolog 9 من نوع string، لا atom.

### Numbers [س 6]
- **Integer Numbers** (limited range): `1` `1313` `0` `-97`
- **Real Numbers** (not used heavily): `3.14` `-0.0035` `100.2`

### Variables ⭐ [س 7]
> Variables are strings of letters, digits and underscore characters. They **start with an upper-case letter or an underscore character**: `X` `Result` `Object2` `Participant_list` `_x23` `_23`

### المتغير المجهول (Anonymous variable) ⭐⭐ [س 8–10]
> When a variable appears in a clause **once only**, we do not have to invent a name for it.

```prolog
hasachild(X) :- parent(X,Y).   % can be written as
hasachild(X) :- parent(X,_).
somebody_has_child :- parent(_,_).   % equivalent to  :- parent(X,Y).
```
- **If the anonymous variable appears in a question clause then its value is not output.** مثال: `?- parent(X,_).` يعطي أسماء من لهم أبناء دون أسماء الأبناء.
- 🎙️ نستخدم `_` عندما لا نحتاج قيمة المتغير، بل يهمنا فقط هل يوجد أم لا.

### النطاق المعجمي (Lexical Scope) ⭐⭐ [س 11]
- **lexical scope of variable names is one clause.** If X1 occurs in two clauses, then it signifies **two different variables**.
- Each occurrence of X1 within the **same clause** means the **same variable**.
- **The same atom always means the same object in any clause**, that is, throughout the whole program.

### البُنى (Structures) ⭐⭐ [س 12–16]
- **Structured objects (structures)** are objects that have several components. Components themselves can, in turn, be structures. Structures are treated in the program as **single objects**.
- **Functor:** to combine the components into a single object. مثال: `date(1, may, 2003)`، وdate هو الـ functor.
- Components can also be variables: `date(Day, may, 2003)`، أي أي يوم في مايو.
- **All data objects in Prolog are terms.** مثلاً `may` و`date(1,may,2003)` كلاهما term.

```prolog
P1 = point(1,1)
P2 = point(2,3)
S  = seg(P1,P2) = seg(point(1,1),point(2,3))
T  = triangle(point(4,2),point(6,4),point(7,1))
```

- **Note about functors ⭐:** إذا استُخدم نفس الاسم بعدد معاملات مختلف، مثل `point(X1,Y1)` و`point(X,Y,Z)`، فإن Prolog **تميّز بينهما بعدد المعاملات (the number of arguments)**، وتعدّهما functor-ين مختلفين.

### تمثيل التعابير بالشجرة [س 17–20]
- `(a+b) * (c-5)` تُكتب `*( +(a,b), -(c,5) )`. الجذر هو `*`، وابناه `+(a,b)` و`-(c,5)`.
- 🎙️ **الدوائر الكهربائية:**
  - (a) `seq(r1,r2)`، أي على التوالي.
  - (b) `par(r1,r2)`، أي على التوازي.
  - (c) `par(r1,par(r2,r3))`
  - (d) `par(r1,seq(par(r2,r3),r4))`

## 8. المطابقة (2.2 Matching) ⭐⭐⭐ [PN Ch2 س 22–25]

> Given two terms **match** if: they are **identical**, or the variables in both terms can be instantiated to objects in such a way that after the substitution of variables by these objects the terms become identical.

`?- date(D,M,2001) = date(15,may,Y1).` → **D = 15, M = may, Y1 = 2001** ✅

### القواعد العامة للمطابقة بين S وT ⭐⭐⭐ [س 24]
1. If S and T are **constants** then S and T match **only if they are the same objects**.
2. If S is a **variable** and T is anything, then they match and **S is instantiated to T**. Conversely, if T is a variable then T is instantiated to S.
3. If S and T are **structures** then they match only if: S and T have the **same principal functor** and **all their corresponding components match**. The resulting instantiation is determined by the matching of the components.

### مثال vertical/horizontal [س 25]
```prolog
vertical(seg(point(X,Y),point(X,Y1))).     % same X value
horizontal(seg(point(X,Y),point(X1,Y))).   % same Y value
```
| السؤال | الإجابة |
|---|---|
| `?- vertical(seg(point(1,1),point(1,2))).` | yes |
| `?- vertical(seg(point(1,1),point(2,Y))).` | no، لأن 1 ≠ 2 في x |
| `?- horizontal(seg(point(1,1),point(2,Y))).` | **Y = 1** |

## 9. المعنى التصريحي (2.3 Declarative meaning) ⭐⭐ [PN Ch2 س 27–32]

- **Declarative meaning:** To determine **whether** a given goal is true and if so, **for what values** it is true.
- **Instance:** An instance of a clause C is the clause C with each of its variables substituted by **some term**.
- **Variant:** Variant of a clause C is such an instance of the clause C where each variable is substituted by **another variable**.

| للـ clause `hasachild(X) :- parent(X,Y).` | |
|---|---|
| **Variants** | `hasachild(A) :- parent(A,B).` و`hasachild(X1) :- parent(X1,X2).` |
| **Instances** | `hasachild(peter) :- parent(peter,Z).` و`hasachild(barry) :- parent(barry,small(caroline)).` |

**التعريف الرسمي ⭐⭐ [س 29]:** A goal G is true (satisfiable, or logically follows from the program) **if and only if**: there is a clause C in the program such that there is a clause instance I of C such that **the head of I is identical to G**, and **all the goals in the body of I are true**.

### قراءة `P :- Q , R.` ⭐⭐ [س 30]

| **Declarative reading** | **Procedural reading** |
|---|---|
| P is true if Q and R is true | to solve problem P, **first** solve the sub-problem Q **and then** the sub-problem R |
| From Q and R follows P | to satisfy P, **first** satisfy Q **and then** R |

### Conjunction وDisjunction ⭐⭐ [س 31–32]
- **Conjunction (comma)** `P :- Q , R.`: **both** Q and R must be true. 🎙️ الفاصلة تعني AND.
- **Disjunction (semicolon)** `P :- Q ; R.`: **any one** of the goals has to be true. 🎙️ الفاصلة المنقوطة تعني OR.
- **Comma is stronger than Semicolon:** `P :- Q , R ; S , T , U.` تعني `P :- (Q , R) ; (S , T , U).`، وتُكتب كـ clause-ين:
  ```prolog
  P :- Q , R.
  P :- S , T , U.
  ```

## 10. المعنى الإجرائي (2.4 Procedural meaning) ⭐⭐⭐ [PN Ch2 س 34–41]

- To answer a question means to try to **satisfy a list of goals**.
- **Input:** a program and a goal list. **Output:** a **success/failure indicator** and an **instantiation of variables**.
- The success/failure indicator is "yes" if the goals are satisfiable and "no" otherwise.
- **An instantiation of variables is only produced in the case of a successful termination**: in the case of failure there is no instantiation.

### مثال التتبّع ⭐⭐⭐ [س 37–41]
```prolog
big(bear).            % Clause 1
big(elephant).        % Clause 2
small(cat).           % Clause 3
brown(bear).          % Clause 4
black(cat).           % Clause 5
gray(elephant).       % Clause 6
dark(Z) :- black(Z).  % Clause 7
dark(Z) :- brown(Z).  % Clause 8
?- dark(X), big(X).   % who is dark and big?
```

| خطوة | ما يحدث | قائمة الأهداف |
|---|---|---|
| 1 | Initial goal list | `dark(X), big(X)` |
| 2 | Scan top to bottom: `dark(X)` يطابق **Clause 7**، فيُستبدل بجسمها | `black(X), big(X)` |
| 3 | `black(X)` يطابق **Clause 5** `black(cat)`، ولا جسم لها، فيصبح **X = cat** | `big(cat)` |
| 4 | لا توجد clause لـ `big(cat)`، فـ **Backtrack** إلى الخطوة 3 ونلغي X = cat. لا يوجد بعد Clause 5 ما يطابق، فنرجع إلى الخطوة 2 ونكمل بعد Clause 7، فنجد **Clause 8** | `brown(X), big(X)` |
| 5 | `brown(X)` يطابق `brown(bear)` | `big(bear)` |
| 6 | `big(bear)` موجودة بلا جسم، فتصبح القائمة فارغة: **successful termination** | **X = bear** ✅ |

## 11. مثال القرد والموز (2.5 Example: monkey and banana) ⭐⭐⭐ [PN Ch2 س 43–59]

**المسألة:** There is a monkey at the door into a room. In the middle of the room, a banana is hanging from the ceiling. The monkey is hungry and wants to get the banana, but he cannot stretch high enough from the floor. At the window of the room, there is a box the monkey may use.

**أفعال القرد الممكنة [س 45]:** walk on the floor، وclimb the box، وpush the box around (if it is already at the box)، وgrasp the banana (if standing on the box directly under the banana).

### تعريف الحالة ⭐⭐ [س 46–47]

`state(A, B, C, D)`

| الموضع | المعنى | القيم |
|---|---|---|
| A | horizontal position of monkey | middle, atdoor, atwindow, … |
| B | vertical position of monkey | onfloor, onbox |
| C | position of box | middle, atwindow, … |
| D | monkey has or has not banana | hasnot, has |

- **Initial state:** `state(atdoor, onfloor, atwindow, hasnot)`
- **Goal:** any state in which the last component is 'has': `state(_, _, _, has)`

### تعريف الحركة [س 49]
`move(State1, Move, State2)`: State1 is the state **before** the move، وState2 is the state **after** the move، وMove is the move executed.

### برنامج القرد كاملاً ⭐⭐⭐ [س 57]
```prolog
move(state(middle,onbox,middle,hasnot),   % before
     grasp,                               % move
     state(middle,onbox,middle,has)).     % after
move(state(P,onfloor,P,H),
     climb,                               % climb box
     state(P,onbox,P,H)).
move(state(P1,onfloor,P1,H),
     push(P1,P2),                         % push box from P1 to P2
     state(P2,onfloor,P2,H)).
move(state(P1,onfloor,B,H),
     walk(P1,P2),                         % walk from P1 to P2
     state(P2,onfloor,B,H)).
canget(state(_,_,_,has)).                 % can1: monkey already has it
canget(State1) :-                         % can2: Do some work to get it
     move(State1, Move, State2),          % Do something
     canget(State2).                      % get it now
```

**شرح الحركات:**
- **grasp:** ممكنة فقط إذا كان القرد على الصندوق في الوسط تحت الموز، وليس معه الموز بعد.
- **climb:** يجب أن يكون القرد والصندوق في **نفس الموضع P**، والقرد على الأرض.
- **push:** القرد والصندوق في نفس الموضع P1، فيتحرك الاثنان معاً إلى P2.
- **walk:** القرد على الأرض يمشي من أي موضع P1 إلى أي موضع P2، **بغض النظر عن مكان الصندوق** وعن حالة الموز. B وH لا يتغيران.

**Schema [س 53]:** *a specification that specifies a whole set of possible moves because it is applicable to any situation that matches the specified state before the move.* مثاله حركة walk بالمتغيرات P1 وP2 وB وH.

### سؤال القرد وشجرة البحث ⭐⭐⭐ [س 58–59]
`?- canget(state(atdoor, onfloor, atwindow, hasnot)).` → **yes**

```
state(atdoor,onfloor,atwindow,hasnot)
        | walk(atdoor,P2)
state(P2,onfloor,atwindow,hasnot)
   climb /                       \ push(P2,P2')   P2 = atwindow
state(atwindow,onbox,             state(P2',onfloor,P2',hasnot)
      atwindow,hasnot)                 | climb
 No move possible → backtrack     state(P2',onbox,P2',hasnot)
                                       | grasp     P2' = middle
                                  state(middle,onbox,middle,has)
```

- ✅ **التشغيل الفعلي** يعطي الخطة: `walk(atdoor,atwindow), push(atwindow,middle), climb, grasp`.
- 🎙️ **قال الدكتور: Prolog uses depth-first search.** هذا هو الـ DFS من الفصل الثاني في ملزمة الذكاء الاصطناعي. عند كل اختيار تأخذ Prolog الخيار الأول (الأيسر)، فإن فشل تتراجع (backtrack) إلى الخيار التالي.

## 12. ترتيب الـ clauses والأهداف (2.6 Order of clauses and goals) ⭐⭐⭐ [PN Ch2 س 61–69]

### 1. خطر الحلقة اللانهائية (Danger of infinite looping)
```prolog
p :- p.
?- p.        % حلقة لا تنتهي
```

**ترتيب clauses القرد مهم:** الترتيب في البرنامج 'grasp' ثم 'climb' ثم 'push' ثم 'walk'، فالقرد procedurally *would prefer grasping to climbing, climbing to pushing, etc.*

**إذا جاءت walk أولاً قبل grasp [س 63–64]:**
1. يُطبَّق can2 على `canget(state(atdoor,onfloor,atwindow,hasnot))`.
2. أول حركة تُجرَّب هي walk(atdoor,P2')، فنصل إلى `canget(state(P2',onfloor,atwindow,hasnot))`.
3. يُطبَّق can2 مرة أخرى، وwalk تُجرَّب أولاً من جديد، فنصل إلى `canget(state(P2'',onfloor,atwindow,hasnot))`.
4. ثم `canget(state(P2''',onfloor,atwindow,hasnot))`، وهكذا.

> In (3), (5) and (7), the clauses canget are the same except P2', P2'', and P2'''. **There is no progress and leads to a loop.**

### 2. تغيير الترتيب (Program variations through reordering) ⭐⭐
- **The declarative meaning will be the same but not the same procedural meaning.**
- According to the declarative semantics we can, without affecting the declarative meaning, change: (1) the order of clauses in the program، و(2) the order of goals in the bodies of clauses.

### النسخ الأربع لـ predecessor ⭐⭐⭐ [س 67–69]
```prolog
% version 1 : the original version
pred1(X,Z) :- parent(X,Z).
pred1(X,Z) :- parent(X,Y), pred1(Y,Z).
% version 2 : swap clauses of the original version
pred2(X,Z) :- parent(X,Y), pred2(Y,Z).
pred2(X,Z) :- parent(X,Z).
% version 3 : swap goals in the second clause of the original version
pred3(X,Z) :- parent(X,Z).
pred3(X,Z) :- pred3(X,Y), parent(Y,Z).
% version 4 : swap goals and clauses of the original version
pred4(X,Z) :- pred4(X,Y), parent(Y,Z).
pred4(X,Z) :- parent(X,Z).
```

| السؤال: هل Tom سَلَف لـ Pat؟ | النتيجة ✅ (متحقق منها بالتشغيل) |
|---|---|
| version 1 | **Yes** |
| version 2 | **Yes** |
| version 3 | **Yes** |
| version 4 | **'More core needed or stack overflow'** (في SWI-Prolog 9: `resource_error(stack)`) |

💡 **لماذا تفشل النسخة 4؟** أول ما تفعله `pred4(tom,pat)` هو استدعاء `pred4(tom,Y)` مرة أخرى قبل أي شرط parent، فتستدعي نفسها بلا نهاية دون أي تقدم.

## 13. Prolog والمنطق (2.7 The relation between Prolog and logic) ⭐ [PN Ch2 س 70]
- Prolog is related to **mathematical logic**.
- Prolog's syntax is that of the **first-order predicate logic** formulas, **Clause**.
- **Clause form is a conjunctive normal form in which quantifiers are not explicitly written.**
- **The procedural meaning of Prolog is based on the resolution principle for mechanical theorem proving.**

## Summary — Prolog Ch2 [PN Ch2 س 71–73]
- Simple objects are atoms, variables, and numbers. Structured objects are used for objects with several components. **Structures are constructed by means of functors.**
- **Lexical scope of variables is one clause.**
- The declarative semantics defines whether a goal is true with respect to a given program, and if it is true, for what instantiation of variables it is true.
- **A comma between goals means the conjunction of goals. A semicolon between goals means the disjunction of goals.**
- The procedural semantics is a procedure for satisfying a list of goals in the context of a given program. It outputs the truth or falsity of the goal list and the corresponding instantiation of variables, and **automatically backtracks** to examine alternatives.
- **The declarative meaning in 'pure Prolog' does not depend on the order of clauses and the order of goals in clauses.**
- **The procedural meaning does depend on the order of goals and clauses.** The order can affect the efficiency and infinite recursive calls. **Reordering is one of the methods of preventing indefinite looping.**

---

# Prolog Ch3 — Lists, Operators, Arithmetic (المحاضرتان 8 و9)

**محتويات الفصل:** Representation of lists، وSome operations on lists، وOperator notation، وArithmetic.

## 14. تمثيل القوائم (3.1 Representation of lists) ⭐⭐⭐ [PN Ch3 س 3–8]

- **The list is a simple data structure widely used in non-numeric programming.** A list is a sequence of any number of items: `[ann, tennis, tom, skiing]`.
- **حالتان:** Empty list، وNon-empty list.
- **The empty list is written as a Prolog atom, `[ ]`.**
- **A non-empty list contains two things:** **head**, the first item of the list؛ و**tail**, the remaining part of the list.

### القائمة كشجرة ⭐⭐ [س 5–6]
List can be written as `.(Head, Tail)`:

```
[ann, tennis, tom, skiing]  =  .( ann, .( tennis, .( tom, .( skiing, [ ] ) ) ) )

        .
       / \
    ann   .
         / \
   tennis   .
           / \
        tom   .
             / \
       skiing   [ ]
```

> 💡 في SWI-Prolog 7 فما بعد، الـ functor الداخلي للقائمة اسمه `'[|]'` بدل `.`. الفكرة نفسها: رأس وذيل. في نسخة المقرر 5.6.39 هو `.` كما في الملزمة.

### أمثلة [س 7–8] (متحقق منها)
```prolog
?- Hobbies1 = .(tennis, .(music, [])), Hobbies2 = [skiing, food],
   L = [ann, Hobbies1, tom, Hobbies2].
L = [ann, [tennis, music], tom, [skiing, food]]
```
- عنصر القائمة يمكن أن يكون قائمة.
- If `L = [a,b,c]` then `Tail = [b,c]` and `L = .(a, Tail)`، وبترميز آخر `L = [a | Tail]`.

**الصيغ المتكافئة ⭐⭐:** `[a,b,c] = [a | [b,c]] = [a,b | [c]] = [a,b,c | [ ]]` ✅

> 💡 في شريحة 8 كُتبت إحدى الصيغ `[a, b, [c]]`. **عند التشغيل `[a,b,c] = [a,b,[c]]` تعطي no**، لأن العنصر الثالث هناك قائمة `[c]` وليس `c`. الصحيح `[a,b|[c]]`.

**In summary, lists can be written as:**
- `[Item1, Item2, …]`
- `[Head | Tail]`
- `[Item1, Item2, … | Others]`

## 15. عمليات على القوائم (3.2 Some Operations) ⭐⭐⭐ [PN Ch3 س 10–32]

### Membership ⭐⭐⭐ [س 11–13]
```prolog
member(X, [X | Tail]).
member(X, [Head | Tail]) :- member(X, Tail).
```
**X is a member of L if either:** (1) X is the head of L, or (2) X is a member of the tail of L.

| السؤال | النتيجة ✅ |
|---|---|
| `member(b, [a,b,c])` | true |
| `member(b, [a,[b,c]])` | **not true**، لأن عناصرها a و[b,c] فقط |
| `member([b,c], [a,[b,c]])` | true |
| `?- member(X, [a,b,c]).` | X = a ; X = b ; X = c |

### Concatenation (conc) ⭐⭐⭐ [س 15–20]
```prolog
conc([ ], L, L).
conc([X | L1], L2, [X | L3]) :- conc(L1, L2, L3).
```

| الاستخدام | السؤال | النتيجة ✅ |
|---|---|---|
| **الربط** | `?- conc([a,b,c],[d,e,f],L).` | L = [a,b,c,d,e,f] |
| **التفكيك (Decomposition)** | `?- conc(L1,L2,[a,b,c]).` | L1=[] L2=[a,b,c] ; L1=[a] L2=[b,c] ; L1=[a,b] L2=[c] ; L1=[a,b,c] L2=[] |
| **البحث عن نمط** | `?- conc(Before,[may|After],[jan,feb,…,dec]).` | Before = [jan,feb,mar,apr]، After = [jun,jul,…,dec] |
| **الحذف بعد نمط** | `?- L1=[a,b,z,z,c,z,z,z,d,e], conc(L2,[z,z,z|_],L1).` | L2 = [a,b,z,z,c]: يحذف كل ما يلي أول ثلاث z متتالية، ويحذفها معه |
| **العضوية** | `member1(X,L) :- conc(_,[X|_],L).` | X = a ; X = b ; X = c |

> 🎙️ الملزمة تعرض بعض المخرجات بعلامات تنصيص مثل `["jan","feb",...]`. قال الدكتور: *"some Prolog compiler gives with the quotation, but the Prolog we use does not"*. في SWI-Prolog تظهر هكذا: `[jan,feb,mar,apr]`.

### Adding an item [س 21]
```prolog
add(X, L, [X | L]).
?- add(a,[b,c],L).      % L = [a,b,c]
```

### Deleting an item (del) ⭐⭐⭐ [س 22–25]
```prolog
del(X, [X | Tail], Tail).                              % case 1
del(X, [Y | Tail], [Y | Tail1]) :- del(X, Tail, Tail1). % case 2
```
- (1) If X is the head of the list then the result after the deletion is the tail of the list.
- (2) If X is in the tail then it is deleted from there.

| السؤال | النتيجة ✅ |
|---|---|
| `?- del(a,[a,b,a,a],L).` | L=[b,a,a] ; L=[a,b,a] ; L=[a,b,a]: **يحذف ظهوراً واحداً في كل مرة** |
| `?- del(5,L,[2,3,4]).` (الاتجاه العكسي: الإضافة) | L=[5,2,3,4] ; L=[2,5,3,4] ; L=[2,3,5,4] ; L=[2,3,4,5] |

```prolog
insert(X, List, BiggerList) :- del(X, BiggerList, List).
member2(X, List) :- del(X, List, _).
```

### Sublist ⭐⭐ [س 26–28]
S is a sublist of L if: (1) L can be decomposed into two lists, L1 and L2, and (2) L2 can be decomposed into two lists, S and some L3.
```prolog
sublist(S, L) :- conc(L1, L2, L), conc(S, L3, L2).
```
- `sublist([c,d,e],[a,b,c,d,e,f])` true، و`sublist([c,e],[a,b,c,d,e,f])` **not true**، لأن العناصر يجب أن تكون متتالية.
- 🎙️ **طريقة بديلة ذكرها الدكتور:** بدل تقسيم L2 نقسم **L1**، فنضع L3 في البداية وS في القائمة الثانية: `sublist(S,L) :- conc(L1,_,L), conc(_,S,L1).` وقال "it will also work fine". ✅ تعطي **نفس الإجابات العشر** بترتيب مختلف.
- `?- sublist(S,[a,b,c]).` ✅ → S = [] ; [a] ; [a,b] ; [a,b,c] ; [] ; [b] ; [b,c] ; [] ; [c] ; []، أي **10 إجابات**، و`[]` تظهر 4 مرات.

### Permutations ⭐⭐⭐ [س 29–32]
**حالتان:** إذا كانت القائمة الأولى فارغة فالثانية فارغة. وإذا لم تكن فارغة فشكلها [X|L]: نبدّل L أولاً فنحصل على L1، ثم ندخل X في أي موضع من L1.
```prolog
permutation([ ], [ ]).                                       % case 1
permutation([X | L], P) :- permutation(L, L1), insert(X, L1, P). % case 2

permutation2([ ], [ ]).                                      % case 1
permutation2(L, [X | P]) :- del(X, L, L1), permutation2(L1, P).  % case 2
```
`?- permutation2([a,b,c],P).` ✅ → [a,b,c] ; [a,c,b] ; [b,a,c] ; [b,c,a] ; [c,a,b] ; [c,b,a]

> 💡 النسخة الأولى (insert) تعطي نفس التبديلات الست بترتيب آخر: [a,b,c] ; [b,a,c] ; [b,c,a] ; [a,c,b] ; [c,a,b] ; [c,b,a].

## 16. ترميز المعاملات (3.3 Operator notation) ⭐⭐⭐ [PN Ch3 س 34–39]

- **The operator with the highest precedence is the principal functor of the term.**
- 🎙️ `2*a + b*c` تُكتب prefix بالشكل `+(*(2,a), *(b,c))`: نحسب `2*a` و`b*c` أولاً ثم نجمعهما.
- `2*a + b*c` تُكتب `+(*(2,a), *(b,c))`. الـ functor الرئيسي هو `+` لأن أولويته أعلى، أي أضعف ارتباطاً.
- `peter has information` تُكتب `has(peter, information)`.

### تعريف معامل جديد ⭐⭐⭐ [س 35–37]
```prolog
:- op(600, xfx, has).
```
- 🎙️ `op` اختصار operator، والـ `f` في الوسط في `xfx` تعني **infix**.
- Directives act as operator definitions. **'has' as an operator, whose precedence is 600, and its type is xfx, which is a kind of infix operator.**
- **operator names are atoms.**
- **precedence is in the range between 1 and 1200.**
- **three groups of operators: infix, prefix and postfix.**

| المجموعة | الأنواع |
|---|---|
| **infix** | `xfx` `xfy` `yfx` |
| **prefix** | `fx` `fy` |
| **postfix** | `xf` `yf` |

**Some Predefined Operators [س 38]:**
```prolog
:- op(1200, sfs, [:-, -->]).
:- op(1200, fx,  [:-, ?-]).
:- op(1100, xfy, ';').
:- op(1050, xfy, '->').
:- op(1000, xfy, ',').
:- op(900,  fy,  [not, '\+']).
```

### Summary [س 39] ⭐⭐
- Operators can be infix, prefix, or postfix.
- **Operators, as functors, only hold together components of structures.**
- A programmer can define his or her own operators. **Each operator is defined by its name, precedence and type.**
- The precedence is an integer within some range, usually between 1 and 1200.
- **The type of an operator depends on two things:** the position of the operator with respect to the argument، و**the precedence of the arguments compared to the precedence of the operator itself**.

> 💡 **لفهم الرموز:** f = موضع المعامل. x = معامل أولويته **أقل تماماً** من أولوية المعامل. y = معامل أولويته **أقل أو تساوي**. لذلك `yfx` يجمع من اليسار (`a-b-c` = `(a-b)-c`)، و`xfy` يجمع من اليمين، و`xfx` لا يقبل تكرار نفس المعامل بلا أقواس.

## 17. الحساب (3.4 Arithmetic) ⭐⭐⭐ [PN Ch3 س 40–50]

| المعامل | المعنى | مثال ✅ |
|---|---|---|
| `+` | addition | |
| `-` | subtraction | |
| `*` | multiplication | |
| `/` | division | `X is 7/2` → 3.5 |
| `**` | power | `X is 2**3` → 8 |
| `//` | integer division | `X is 7//2` → 3 |
| `mod` | modulo, the remainder of integer division | `X is 7 mod 2` → 1 |

### `is` و`=` ⭐⭐⭐ [س 41]
- **In Prolog:** `?- X is 1 + 2.` → **X = 3**
- **In Visual Prolog:** `X = 1 + 2` → X = 3
- ✅ **في SWI-Prolog:** `X = 1 + 2` تعطي `X = 1+2`، أي البنية نفسها بلا حساب. **الحساب يتم فقط بـ `is`.**

### مقارنة الأعداد ⭐⭐ [س 42–43]
```prolog
born(george,1955). born(mary,1975). born(joyce,1962).
?- born(Name,Year), Year >= 1950, Year =< 1960.
Name = george, Year = 1955   ✅
```

| المعامل | المعنى | Visual Prolog |
|---|---|---|
| `>` | greater than | |
| `<` | less than | |
| `>=` | greater than or equal | |
| `=<` | less than or equal | `<=` |
| `=:=` | equal | `=` |
| `=\=` | not equal | `<>` أو `><` |

> 💡 في الملزمة كُتب `Year <= 1960` بأسلوب Visual Prolog. **في SWI-Prolog الصحيح `=<`.** أما `<=` فتعطي syntax error ✅.

### القاسم المشترك الأكبر (GCD) ⭐⭐⭐ [س 44–45]
ثلاث حالات: (1) If X and Y are equal then D is equal to X. (2) If X < Y then D is equal to the gcd of X and the difference Y − X. (3) If Y < X then do the same as in case 2 with X and Y interchanged.
```prolog
gcd(X,X,X).
gcd(X,Y,D) :- X < Y, Y1 is Y - X, gcd(X,Y1,D).
gcd(X,Y,D) :- Y < X, gcd(Y,X,D).
?- gcd(20,12,D).     % D = 4  ✅
```
> 💡 في الشريحة كُتب `Y1 = Y - X` (أسلوب Visual Prolog). في SWI-Prolog يجب `Y1 is Y - X`، وإلا تفشل `gcd(20,12,D)` ✅.

### طول القائمة ⭐⭐ [س 46]
```prolog
length([ ], 0).
length([_ | Tail], N) :- length(Tail, N1), N is N1 + 1.
?- length([b,c,d,e],N).     % N = 4  ✅
```
> 🎙️ قال الدكتور عن الشريحة: *"this must be `is` by the way, because in our Prolog compiler we use `is`, not equal; this is Visual Prolog"*. ✅ بالصيغة `N = N1 + 1` تعطي SWI-Prolog `N = 0+1+1+1+1`، أي بنية غير محسوبة. ولأن `length/2` مبني مسبقاً في SWI-Prolog، فإن تعريفه من جديد يعطي خطأ صلاحيات، فنسمّيه مثلاً `len`.

### مسائل محلولة ⭐⭐⭐ [س 47–50]
```prolog
max(X, Y, X) :- X >= Y.
max(X, Y, Y) :- X < Y.

sumlist([], 0).
sumlist([First|Rest], Sum) :- sumlist(Rest, SumRest), Sum is First + SumRest.

ordered([X]).
ordered([X,Y|Rest]) :- X =< Y, ordered([Y|Rest]).
```
✅ `max(3,7,M)` → M = 7. و`sumlist([1,2,3,4],S)` → S = 10. و`ordered([1,2,2,5])` → yes. و`ordered([1,3,2])` → no.
> 💡 في الشريحة كُتب `X <= Y` داخل ordered، والصحيح في SWI-Prolog `X =< Y`.

---

# Prolog Ch4 — Controlling Backtracking (المحاضرتان 10 و11)

**محتويات الفصل:** Preventing backtracking، وExamples using cut، وNegation as failure، وProblems with cut and negation.

## 18. منع التراجع (4.1 Preventing backtracking) ⭐⭐⭐ [PN Ch4 س 3–10]

- **Prolog will automatically backtrack if this is necessary for satisfying a goal.**
- **Uncontrolled backtracking may cause inefficiency in a program.**
- **'Cut' can be used to control or prevent backtracking.** يُكتب `!`.
- 🎙️ **تشبيه الدكتور المتكرر:** الـ cut مثل **`break` في switch في Java وC**. إذا نسيت الـ break نُفّذت باقي الحالات وأعطت نتائج خاطئة، وكذلك إذا نسيت الـ cut جرّبت Prolog باقي القواعد. وصف نسيانه بأنه "disaster".

### Experiment 1: دالة الدرجتين (Double step function) ⭐⭐⭐ [س 4–7]
- Rule 1: if X < 3 then Y = 0
- Rule 2: if 3 ≤ X and X < 6 then Y = 2
- Rule 3: if 6 ≤ X then Y = 4

```prolog
f(X,0) :- X < 3.              % Rule 1
f(X,2) :- 3 =< X, X < 6.      % Rule 2
f(X,4) :- 6 =< X.             % Rule 3
```
**`?- f(1,Y), 2 < Y.`** الهدف الأول يعطي Y = 0، فيصبح الثاني 2 < 0 ويفشل. **Prolog tries through backtracking two useless alternatives (Rule 2 and Rule 3).**

**القواعد الثلاث mutually exclusive**، أي تنجح واحدة على الأكثر. فإذا نجحت إحداها فلا فائدة من تجربة الباقي، وهنا نستخدم **cut**:
```prolog
f(X,0) :- X < 3, !.             % Rule 1
f(X,2) :- 3 =< X, X < 6, !.     % Rule 2
f(X,4) :- 6 =< X.               % Rule 3
```
> Prolog chooses rule 1 since 1 < 3, and the goal 2 < Y fails. **Prolog will try to backtrack, but not beyond the point marked ! in the program.** Rule 2 and rule 3 will not be generated.

🎙️ لا نضع cut في القاعدة الأخيرة (Rule 3) لأنه لا توجد بعدها قواعد.

### Experiment 2 ⭐⭐ [س 8–9]
`?- f(7,Y).` → **Y = 4** ✅
1. try rule 1: 7 < 3 fails, backtrack, try rule 2.
2. try rule 2: 3 ≤ 7 succeeds, but 7 < 6 fails, backtrack and try rule 3.
3. try rule 3: 6 ≤ 7 succeeds.

**غير فعّال**، فالصيغة الأوفر: *if X < 3 then Y = 0, otherwise if X < 6 then Y = 2, otherwise Y = 4.*

🎙️ لا نحتاج الشرط `3 =< X` في القاعدة 2، لأننا لا نصل إليها إلا إذا فشل `X < 3`، فالشرط متحقق ضمنياً. وكذلك القاعدة 3 بلا شرط، لأنها "otherwise". هذا مثل if-else في C وJava.
```prolog
f(X,0) :- X < 3, !.     % Rule 1
f(X,2) :- X < 6, !.     % Rule 2
f(X,4).                 % Rule 3
```

### حذف الـ cut من الصيغة الأوفر ⭐⭐⭐ [س 10]
```prolog
f(X,0) :- X < 3.
f(X,2) :- X < 6.
f(X,4).
?- f(1,Y).      % Y = 0 ; Y = 2 ; Y = 4 ; no   ✅  (producing multiple solutions)
```
**الدرس:** في الصيغة الأوفر، الـ cut **ضروري للمعنى**، لا للكفاءة فقط.

## 19. أمثلة على الـ cut (4.2 Examples using cut) ⭐⭐⭐ [PN Ch4 س 12–18]

### Finding maximum [س 12–14]
```prolog
max(X,Y,X) :- X >= Y.          % mutually exclusive
max(X,Y,Y) :- X < Y.

max(X,Y,X) :- X >= Y, !.       % more economical with cut
max(X,Y,Y).
```
**Handle with care:** `?- max(3,1,1).` → **yes** ✅، و*"Actually it should be no since 3 > 1."*

السبب: Max أُعطيت مسبقاً 1، فلم تطابق الـ clause الأولى `max(X,Y,X)` (لأن 3 ≠ 1)، فلم نصل إلى الـ cut، وطابقت الثانية مباشرة.

**الحل (reformulation):**
```prolog
max(X,Y,Max) :- X >= Y, !, Max = X ; Max = Y.
?- max(3,1,1).      % no  ✅
```

### Single-solution membership ⭐⭐ [س 15]
```prolog
member(X,[X|L]) :- !.            % Deterministic
member(X,[Y|L]) :- member(X,L).
```
- بدون cut: **Non-deterministic**، يجد X كلما تكرر.
- مع cut: `?- member(X,[a,b,c]).` → X = a **فقط** ✅.

### إضافة عنصر بلا تكرار ⭐⭐ [س 16]
If X is a member of list then L1 = L, otherwise L1 is equal to L with inserted X.
```prolog
add(X,L,L) :- member(X,L), !.
add(X,L,[X|L]).
```
✅ `add(a,[b,a,c],L)` → L = [b,a,c]. و`add(d,[b,a,c],L)` → L = [d,b,a,c].

### التصنيف (Classification into categories) ⭐⭐⭐ [س 17–18]
```prolog
beat(tom,jim).  beat(ann,tom).  beat(pat,jim).
class(X,fighter)   :- beat(X,_), beat(_,X), !.
class(X,winner)    :- beat(X,_), !.
class(X,sportsman) :- beat(_,X).
```
- 🎙️ **fighter:** يفوز أحياناً ويخسر أحياناً. **winner:** يفوز دائماً. **sportsman:** يخسر دائماً.
- **Handle with care:**
  - `?- class(tom,C).` → **C = fighter** (as intended) ✅
  - `?- class(tom,sportsman).` → **Yes** (**not as intended**) ✅. السبب: النوع أُعطي مسبقاً sportsman، فلم تطابق clause الـ fighter أصلاً، ولم يُنفَّذ الـ cut.
- ✅ للمقارنة: `class(ann,C)` → winner، و`class(jim,C)` → sportsman.

## 20. النفي كفشل (4.3 Negation as failure) ⭐⭐⭐ [PN Ch4 س 20–25]

**"Mary likes all animals but snakes":**
```prolog
likes(mary, X) :- snake(X), !, fail.
likes(mary, X) :- animal(X).
```
If X is a snake then 'Mary likes X' is not true, otherwise if X is an animal then Mary likes X.

🎙️ **`fail`** هدف يفشل دائماً، أي "return false". و**`true`** هدف ينجح دائماً. فالتركيب `!, fail` يعني: توقّف ولا تجرّب غيرها، وأعد false.

> 💡 ✅ عند التشغيل: `likes(mary,dog)` → yes، و`likes(mary,snake)` → no. لكن السؤال بمتغير `?- likes(mary,X).` يعطي **no**، لأن snake(X) تربط X بـ snake ثم يقطع الـ cut ثم يفشل. فهذا التعريف يصلح عندما يكون X معروفاً.

### different ⭐⭐ [س 22–23]
different يمكن أن تُفهم بعدة معانٍ: X وY ليسا نفس الشيء حرفياً، أو X وY لا يتطابقان، أو قيمتا التعبيرين الحسابيين X وY غير متساويتين.
```prolog
different(X,X) :- !, fail.
different(X,Y).
% أو في clause واحدة:
different(X,Y) :- X = Y, !, fail ; true.     % true is goal that always succeeds
```

### not ⭐⭐⭐ [س 24–25]
**not(Goal) is true if Goal is not true:** If Goal succeeds then not(Goal) fails, otherwise not(Goal) succeeds.
```prolog
not(P) :- P, !, fail ; true.
likes(mary, X) :- animal(X), not snake(X).
```
> 🎙️ قال الدكتور: *"in some Prolog compilers not without parentheses will work, but **in our compiler you need to put parentheses**"*، أي تُكتب `not(snake(X))`. ✅ وهذا ما يحدث فعلاً في SWI-Prolog: `not snake(X)` تعطي syntax error. وبالأقواس يعطي `likes(mary,X)` → X = dog ; X = cat.
>
> 🎙️ وقال إن هذه الصيغة أفضل من صيغة `!, fail`، لأنها بلا cut.

## 21. مشاكل الـ cut والنفي (4.4 Problems with cut and negation) ⭐⭐⭐ [PN Ch4 س 27–33]

| **Advantages of cut** | **Disadvantages** |
|---|---|
| improve the **efficiency** of the program | **lose the valuable correspondence between the declarative and the procedural meaning** |
| able to specify **mutually exclusive rules**: *if condition P then conclusion Q, otherwise conclusion R* | **change of order of clauses may affect the declarative meaning** |

### Green cuts وRed cuts ⭐⭐⭐ [س 28]
- **Green cuts:** **no effect** on declarative meaning.
- **Red cuts:** **do affect** the declarative meaning.

```prolog
p :- a, !, b.          % declarative meaning: p <=> (a & b) v (~a & c)
p :- c.

p :- c.                % declarative meaning: p <=> c v (a & b)
p :- a, !, b.
```
💡 ✅ **تحقق:** مع a=true وb=false وc=true، النسخة الأولى تعطي **no**، والثانية تعطي **yes**. تبديل الترتيب غيّر المعنى، فهذا **red cut**.

### Negation 'not' وفرضية العالم المغلق ⭐⭐⭐ [س 29]
- When processing a not goal, Prolog **does not try to prove this goal directly**. It tries to prove the opposite, and **if the opposite cannot be proved then Prolog assumes that the not goal succeeds**.
- **Closed world assumption:** everything that exists is stated in the program or can be derived from the program. **If something is not in the program or cannot be derived from it then it is not true and consequently its negation is true.**

### مثال المطاعم ⭐⭐⭐ [س 30–31]
```prolog
good_standard(jeanluis).
expensive(jeanluis).
good_standard(francesco).
reasonable(Restaurant) :- not expensive(Restaurant).

?- good_standard(X), reasonable(X).   % X = francesco   ✅
?- reasonable(X), good_standard(X).   % no              ✅
```
**Why?**
- In the first case **X is already instantiated** when reasonable(X) is executed، whereas **X is not yet instantiated** in the second case.
- **In general: not Goal works safely if the variables in Goal are instantiated at the time not Goal is called.**

### التكميم (Quantification) ⭐⭐ [س 32]
- `?- expensive(X).` means: **Does there exist X** such that expensive(X) is true? فـ X **existentially quantified**، والجواب X = jeanluis.
- `?- not expensive(X).` Prolog does **not** interpret it as "does there exist X such that not expensive(X)?". It interprets it as: **not (exists X such that expensive(X))**, that is, **For all X: not expensive(X)**. لذلك الجواب **no** ✅.

### Summary — Prolog Ch4 [س 33] ⭐⭐
- **cut prevents backtracking.** It improves the efficiency of the programs and enhances the expressive power of the language.
- cut makes it possible to formulate **mutually exclusive conclusions** through rules of the form: *if Condition then Conclusion1 otherwise Conclusion2*.
- **cut may affect the declarative meaning, and needs to be used with care.**
- **not defined through failure does not exactly correspond to negation in mathematical logic.** The use of not also requires special care.

---

# Prolog Ch5 — Input and Output (المحاضرة 12)

**محتويات الفصل:** Communicating with files، وProcessing files of terms، وDatabase manipulation in Prolog.

## 22. التواصل مع الملفات (5.1 Communication with files) ⭐⭐ [PN Ch5 س 3–5]
- input of data in forms other than questions.
- output of information in any format desired.
- input from and output to any computer files.

```prolog
% reading
see(file1),                    % open input file
read_from_file(Information),
seen,                          % close file
% writing
tell(file3),                   % open output file
write_on_file(Information),
told,                          % close output file
```

| | فتح | إغلاق |
|---|---|---|
| **قراءة (input)** | `see(File)` | `seen` |
| **كتابة (output)** | `tell(File)` | `told` |

## 23. الدوال المبنية (5.2 Processing files of terms) ⭐⭐⭐ [PN Ch5 س 6–9]

| الدالة | النص الحرفي |
|---|---|
| **`read(X)`** | cause the next term, T, to be read and this term will be matched with X. If X is a variable then X will become instantiated to T. **deterministic, in case of failure, no backtracking**. Each term in the input file **must be followed by a full stop and a space or carriage-return**. When the end of the current input file has been reached then X will become instantiated to the atom **`end_of_file`**. |
| **`write(X)`** | output the term X on the current output file |
| **`tab(N)`** | cause N spaces to be output |
| **`nl`** | cause the start of a new line at output |

🎙️ **ملاحظات الدكتور:**
- **`read` تأخذ معاملاً واحداً فقط**، بخلاف لغات أخرى. لقراءة عدة قيم نكرر: `read(X), read(Y), read(Z)`.
- **وكذلك `write`:** لكتابة عدة أشياء نكرر `write(X), write(Y)`. النص بين علامتي تنصيص يُعدّ معاملاً واحداً.
- `nl` تعني new line، مثل `\n` في Java وC.

### مثال المكعب ⭐⭐⭐ [س 8–9]
```prolog
cube :-
    write('Next item, please: '),
    read(X),
    process(X).
process(stop) :- !.
process(N) :-
    C is N * N * N,
    write('Cube of '), write(N), write(' is '), write(C), nl,
    cube.
```
```
?- cube.
Next item, please: 5.
Cube of 5 is 125
Next item, please: 12.
Cube of 12 is 1728
Next item, please: stop.
yes
```
✅ مُشغَّل فعلياً بنفس المدخلات، والمخرجات مطابقة. **لاحظ:** المستخدم يكتب نقطة بعد كل مُدخل (`5.`)، لأن read تقرأ term كاملاً.

🎙️ `process(stop) :- !.` تعني: عند إدخال stop نقطع ونتوقف عن التنفيذ. أما الحالة الثانية فتطبع المكعب ثم تستدعي cube من جديد، وهذه هي الحلقة (loop).

## 24. التعامل مع قاعدة البيانات (5.3 Database manipulation) ⭐⭐⭐ [PN Ch5 س 10–12]
- **`assert(N)`:** *assert is a meta-predicate that adds its single argument, which may be a fact or a rule, to the Prolog database.*
- **`retract(N)`:** *retract is a built-in meta-predicate used to remove facts or rules from the Prolog database while a program is executing. It is most often used in partnership with assert.*

### مثال معدل الطلاب ⭐⭐⭐ [س 11–12]
> Write a prolog Program that read students grades in AI class. Keep reading until a negative grade is read. Display the average of the class.

```prolog
stat(0,0).
do :-
    write('Enter a grade [negative to stop]:'),
    read(G),
    process(G).

process(G) :-                          process(G) :-
    G < 0,                                 G >= 0,
    retract(stat(Sum, Count)),             retract(stat(Sum, Count)),
    Average is Sum / Count,                Sum1 is Sum + G,
    write('Average ='),                    Count1 is Count + 1,
    write(Average), !.                     assert(stat(Sum1,Count1)),
                                           nl,
                                           do.
```
```
?- do.
Enter a grade [negative to stop]: 60.
Enter a grade [negative to stop]: 90.
Enter a grade [negative to stop]: 70.
Enter a grade [negative to stop]: 80.
Enter a grade [negative to stop]: -20.
Average = 75
```
✅ مُشغَّل فعلياً، والنتيجة **Average = 75**.

🎙️ **لماذا assert وretract؟** قال الدكتور إن المتغيرات في Prolog **محلية (local) لا عامة (global)**، ولا تُحفظ في الذاكرة بين الاستدعاءات. فلكي نحتفظ بعدّاد أو مجموع نستخدم assert وretract: *"without these two, this job cannot be done"*. وهي *"the only way we can store and keep values of variables dynamically"*. ووصف المثال بأنه **"very important"**.

🎙️ **لا يمكن كتابة `Sum is Sum + G`**، لأن المتغير لا يُعاد إسناده في Prolog. لذلك نستخدم متغيراً جديداً `Sum1 is Sum + G`، وكذلك `Count1 is Count + 1`.

🎙️ اسم `stat` واسم `do` واسم `process` ليست كلمات محجوزة، ويمكن استخدام أي اسم.

**الفكرة:** `stat(Sum,Count)` حقيقة واحدة تحفظ المجموع والعدد. مع كل علامة موجبة: retract للقديمة، ثم حساب الجديد، ثم assert للجديدة. وعند العلامة السالبة: retract، ثم حساب المعدل، ثم طباعته.
> 💡 في SWI-Prolog، الحقيقة التي تُعدَّل بـ assert/retract تُعلَن بـ `:- dynamic stat/2.` في أعلى الملف.


---

# 🎯 خلاصة الفصل 3 (Prolog) للامتحان

**Ch1:**
1. Prolog = Programming in Logic: لـ symbolic, non-numeric computation، ومبنية على pattern matching وtree-based data structuring وautomatic backtracking.
2. **fact وrule وquestion:** جدول head/body (fact = جسم فارغ، question = بلا رأس).
3. atoms مقابل variables (الحرف الأول).
4. كتابة الأسئلة المركبة: grandparent، وsister، وmother، و**predecessor التعاودية بقاعدتين**.
5. شجرة تنفيذ `predecessor(tom,pat)`.
6. procedure، والتعليقات، وdeclarative (**what**) مقابل procedural (**how**).

**Ch2:**
1. **شجرة كائنات البيانات**، وطرق بناء الـ atom الثلاث، والمتغيرات، و`_`، و**النطاق = clause واحدة**.
2. structures وfunctors، وتمييز الـ functor بعدد المعاملات.
3. **قواعد المطابقة الثلاث** وأمثلة vertical/horizontal.
4. instance مقابل variant، والتعريف الرسمي للمعنى التصريحي، وقراءة `P :- Q , R` تصريحياً وإجرائياً.
5. `,` = AND، و`;` = OR، و**comma stronger than semicolon**.
6. **تتبّع dark(X), big(X)** خطوة بخطوة مع backtracking.
7. **برنامج القرد والموز** وشجرة بحثه (**DFS**).
8. **ترتيب clauses القرد**، و**نسخ predecessor الأربع** (الرابعة stack overflow).
9. Prolog والمنطق: first-order predicate logic، وclause form = CNF بلا مكممات، وresolution principle.

**Ch3:**
1. القائمة: `[]` atom، وhead/tail، وتمثيل الـ dot كشجرة، وصيغ `|` المتكافئة.
2. **member وconc وdel وinsert وsublist وpermutation** وكل الاستخدامات العكسية ومخرجاتها.
3. **المعاملات:** `op(Precedence, Type, Name)`، والمدى 1–1200، وأنواع infix/prefix/postfix السبعة، و*the operator with the highest precedence is the principal functor*.
4. **الحساب:** `is` (وليس `=`)، والمعاملات `//` و`mod` و`**`، ومعاملات المقارنة (`=<` و`=:=` و`=\=`).
5. gcd، وlength، وmax، وsumlist، وordered.

**Ch4:**
1. **الـ cut:** دالة الدرجتين (التجربتان والصيغة الأوفر)، وما يحدث بلا cut.
2. **Handle with care:** `max(3,1,1)` → yes، و`class(tom,sportsman)` → yes.
3. member الحتمي، وadd بلا تكرار.
4. **`!, fail`** (Mary والثعابين)، وdifferent، و**not** (بأقواس في مترجمنا).
5. **مزايا الـ cut وعيوبه**، و**green مقابل red cuts** مع مثال p.
6. **Closed world assumption**، و**مثال المطاعم** (ترتيب الأهداف، وأن not آمنة فقط مع متغيرات مُسندة)، والتكميم.

**Ch5:**
1. **see/seen وtell/told.**
2. **read وwrite وtab وnl** (معامل واحد فقط، وend_of_file).
3. **برنامج cube.**
4. **assert وretract وبرنامج معدل الطلاب (75)**، ولماذا نحتاجهما.
