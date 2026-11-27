# ورقة مراجعة — Prolog Chapter 3: Lists, Operators, Arithmetic

> **المصدر:** ملزمة Prolog (الفصل 3، الشرائح 1–50) + شرح الدكتور في المحاضرتين **8** و**9**. التفصيل الكامل في `05-Notes/Notes-Ch03.md` (الأقسام 14–17).
> 🎙️ = ما قاله الدكتور شفهياً. ✅ = مخرجات شُغّلت فعلاً على SWI-Prolog. الملزمة تكتب بعض الأمثلة بأسلوب Visual Prolog، والدكتور نبّه إلى ذلك، وقواعد مترجمه مكتوبة هنا بصيغة SWI-Prolog.

**محاور الفصل الأربعة:** 1) Representation of lists. 2) Some operations on lists. 3) Operator notation. 4) Arithmetic.

---

## 1) تمثيل القوائم

| النقطة | التفصيل |
|---|---|
| تعريف | قائمة = تسلسل من أي عدد من العناصر، وتُستخدم كثيراً في الحوسبة غير العددية (non-numeric programming) |
| الحالتان | **Empty list** تُكتب ذرّة `[ ]`، و**Non-empty list** = **head** (أول عنصر) + **tail** (الباقي، وهو قائمة) |
| صيغة الشجرة | `.(Head, Tail)` |
| مثال | `[ann,tennis,tom,skiing]` = `.(ann,.(tennis,.(tom,.(skiing,[]))))` |

```
Tail يكون دائماً قائمة. L = [a,b,c]  →  Head = a ، Tail = [b,c]
```

**الصيغ المتكافئة (الدكتور قال: all these four are equivalent):**
```prolog
[a,b,c]  =  .(a,.(b,.(c,[])))  =  [a | [b,c]]  =  [a,b | [c]]  =  [a,b,c | []]
```

**ثلاث طرق للكتابة:** `[Item1, Item2, …]` ، `[Head | Tail]` ، `[Item1, Item2, … | Others]`

**القائمة داخل قائمة (مثال الهوايات):**
```prolog
?- Hobbies1 = .(tennis,.(music,[])), Hobbies2 = [skiing,food],
   L = [ann, Hobbies1, tom, Hobbies2].
Hobbies1 = [tennis,music]
Hobbies2 = [skiing,food]
L = [ann,[tennis,music],tom,[skiing,food]]
```
🎙️ العنصر الثاني والرابع في L **قائمتان كاملتان، لا عناصر منفردة**.

⚠️ ✅ `[a,b,c] = [a,b,[c]]` → **no**، لأن العنصر الثالث هناك هو القائمة `[c]`.

---

## 2) العمليات على القوائم

### أ) member
```prolog
member(X, [X | Tail]).
member(X, [Head | Tail]) :- member(X, Tail).
```
**X عضو في L إذا:** (1) X هو head القائمة، أو (2) X عضو في tail القائمة.
🎙️ شرح الدكتور: نقسم القائمة إلى head وtail. إن كان X هو الأول نتوقف. وإن لم يكن (X لا يساوي Head) نبحث عنه في الـ tail.

| السؤال | النتيجة ✅ | السبب 🎙️ |
|---|---|---|
| `member(b,[a,b,c])` | **true** | b موجود كعنصر |
| `member(b,[a,[b,c]])` | **no** | b ليس عنصراً منفرداً، بل داخل قائمة فرعية |
| `member([b,c],[a,[b,c]])` | **true** | `[b,c]` نفسها عنصر في القائمة |
| `member(X,[a,b,c])` | X=a ; X=b ; X=c | **ثلاث إجابات** |

### ب) conc (concatenation)
```prolog
conc([ ], L, L).
conc([X|L1], L2, [X|L3]) :- conc(L1, L2, L3).
```
🎙️ إذا كانت **القائمة الأولى فارغة** فالناتج هو القائمة الثانية كما هي. وإذا لم تكن: نقسم الأولى إلى X وL1، ويكون الناتج X متبوعاً بـ L3، حيث L3 = ربط L1 مع L2 (استدعاء تعاودي).

| الاستخدام | السؤال | النتيجة ✅ |
|---|---|---|
| ربط | `conc([a,b,c],[d,e,f],L)` | `L = [a,b,c,d,e,f]` |
| **تفكيك** (الاتجاه العكسي) | `conc(L1,L2,[a,b,c])` | `[]`+`[a,b,c]` ; `[a]`+`[b,c]` ; `[a,b]`+`[c]` ; `[a,b,c]`+`[]` (**4 إجابات**) |
| بحث عن نمط | `conc(Before,[may|After],[jan,…,dec])` | `Before=[jan,feb,mar,apr]` ، `After=[jun,jul,aug,sep,oct,nov,dec]` |
| حذف ما بعد نمط | `L1=[a,b,z,z,c,z,z,z,d,e], conc(L2,[z,z,z|_],L1)` | `L2=[a,b,z,z,c]` و`L1` تبقى كما هي |
| عضوية | `member1(X,L) :- conc(_,[X|_],L).` | X=a ; X=b ; X=c |

🎙️ في نمط `may`: القائمة الثانية تبدأ بـ may، لكننا لا نحتاج may نفسها، بل **ما قبلها وما بعدها** فقط.
🎙️ في الحذف: نحذف **كل ما يلي** ثلاث z متتالية، والمتبقي `d,e` لا نحتاجه. و`_` لا تحتفظ بقيمة.
🎙️ في المخرجات: *"some Prolog compiler gives with the quotation, but the Prolog we use does not"*، فلا توجد علامات تنصيص.

### ج) add
```prolog
add(X, L, [X | L]).
?- add(a,[b,c],L).      % L = [a,b,c]
```
🎙️ `add` ليست كلمة محجوزة. يُضاف X **في بداية** القائمة.

### د) del
```prolog
del(X, [X | Tail], Tail).                                % case 1
del(X, [Y | Tail], [Y | Tail1]) :- del(X, Tail, Tail1).  % case 2
```
- (1) X هو head → الناتج tail. (2) X في الـ tail → يُحذف من هناك.

| السؤال | النتيجة ✅ |
|---|---|
| `del(a,[a,b,a,a],L)` | `[b,a,a]` ; `[a,b,a]` ; `[a,b,a]` |
| `del(5,L,[2,3,4])` | `[5,2,3,4]` ; `[2,5,3,4]` ; `[2,3,5,4]` ; `[2,3,4,5]` |

🎙️ الحالة الأولى "confusing": يوجد ثلاثة a، فثلاثة اختيارات، والقاعدة **تحذف a واحدة فقط** (الأولى أو الثانية أو الثالثة)، لا كل الـ a.
🎙️ الحالة الثانية: `del` تعمل **بالعكس لإضافة عنصر في أي موضع**، "not like other programming languages".

### هـ) insert وmember2 (بواسطة del)
```prolog
insert(X, List, BiggerList) :- del(X, BiggerList, List).
member2(X, List) :- del(X, List, _).
```
🎙️ `member2` لا تُرجع قائمة: *"we just need an answer, yes or no"*. إن أمكن حذف X من القائمة فهو عضو فيها.

### و) sublist
**S sublist من L إذا:** (1) L تتفكك إلى L1 وL2، و(2) L2 تتفكك إلى S وL3.
```prolog
sublist(S, L) :- conc(L1, L2, L), conc(S, L3, L2).
```
- ✅ `sublist([c,d,e],[a,b,c,d,e,f])` **true**. ✅ `sublist([c,e],[a,b,c,d,e,f])` **no**: يجب أن تكون العناصر **متتالية** (بينهما d).
- 🎙️ **طريقة بديلة ذكرها الدكتور:** بدل تقسيم L2 نقسم **L1**: نضع L3 في البداية وS في القائمة الثانية: `sublist(S,L) :- conc(L1,_,L), conc(_,S,L1).` وقال "it will also work fine". ✅ تعطي **نفس الإجابات العشر** بترتيب مختلف.
- ✅ `sublist(S,[a,b,c])` تعطي **10 إجابات**: `[]` ; `[a]` ; `[a,b]` ; `[a,b,c]` ; `[]` ; `[b]` ; `[b,c]` ; `[]` ; `[c]` ; `[]`. 🎙️ الدكتور عدّدها: empty وa وab وabc وb وbc وc.

### ز) permutation
**حالتان:** القائمة الأولى فارغة → الثانية فارغة. وإلا `[X|L]`: نبدّل L فنحصل على L1، ثم نُدخل X **في أي موضع** من L1.
```prolog
permutation([ ], [ ]).                                              % case 1
permutation([X | L], P) :- permutation(L, L1), insert(X, L1, P).    % case 2

permutation2([ ], [ ]).                                             % case 1
permutation2(L, [X | P]) :- del(X, L, L1), permutation2(L1, P).     % case 2
```
✅ `permutation2([a,b,c],P)` → `[a,b,c]` ; `[a,c,b]` ; `[b,a,c]` ; `[b,c,a]` ; `[c,a,b]` ; `[c,b,a]` (**6 إجابات**).
✅ `permutation` (النسخة الأولى) تعطي نفس الست بترتيب: `[a,b,c]` ; `[b,a,c]` ; `[b,c,a]` ; `[a,c,b]` ; `[c,a,b]` ; `[c,b,a]`.
🎙️ فكرة `permutation2`: نحذف X من L (الناتج L1)، ونبدّل L1، ونضع X **في مقدمة** التبديل.

---

## 3) المعاملات (Operator notation)

- **The operator with the highest precedence is the principal functor of the term.**
- 🎙️ `2*a + b*c` تُكتب prefix بالشكل `+( *(2,a), *(b,c) )`: نحسب `2*a` و`b*c` أولاً ثم نجمعهما. ✅ الـ functor الرئيسي `+`.
- `peter has information` تُكتب `has(peter, information)` ✅.

**تعريف معامل جديد (directive):**
```prolog
:- op(600, xfx, has).
```
🎙️ "op" اختصار operator. has معامل أولويته **600**، ونوعه **xfx**، وهو **infix**، لأن الـ f **في الوسط** بين الـ x-ين.

| قاعدة | قيمة |
|---|---|
| أسماء المعاملات | **atoms** |
| الأولوية (precedence) | عدد صحيح من **1 إلى 1200** |
| مجموعات الأنواع | **infix** (3 أنواع) ، **prefix** (نوعان) ، **postfix** (نوعان) |

| المجموعة | الأنواع |
|---|---|
| **infix** | `xfx` `xfy` `yfx` |
| **prefix** | `fx` `fy` |
| **postfix** | `xf` `yf` |

**المعاملات المعرّفة مسبقاً (الشريحة 38، وفي تشغيل SWI ✅):**
```prolog
:- op(1200, xfx, [:-, -->]).   % infix، أعلى أولوية 1200
:- op(1200, fx,  [:-, ?-]).    % prefix
:- op(1100, xfy, ';').
:- op(1050, xfy, '->').
:- op(1000, xfy, ',').
:- op(900,  fy,  [not, '\+']).
```
🎙️ السهم `:-` له أعلى أولوية 1200 ونوعه infix، ولهذه الرموز نفسها صيغة prefix أيضاً.

**فهم رموز النوع (تحقق ✅):**
- `f` = موضع المعامل. `x` = وسيط أولويته **أقل تماماً** من المعامل. `y` = أولويته **أقل أو تساوي**.
- `yfx` يجمع من **اليسار**: ✅ `a-b-c` = `(a-b)-c`، و`10-3-2 = 5`.
- `xfx` **لا يقبل التكرار** بلا أقواس: ✅ `a has b has c` → syntax error (operator clash).

**ملخص الفصل (الملزمة س 39):**
- المعاملات infix أو prefix أو postfix.
- **Operators, as functors, only hold together components of structures.** أي أنها تجمع مكونات البنية، ولا تحسب شيئاً بنفسها.
- كل معامل يُعرَّف بـ **name وprecedence وtype**.
- نوع المعامل يعتمد على أمرين: **موضعه بالنسبة لوسائطه**، و**أولوية وسائطه مقارنة بأولويته هو**.

---

## 4) الحساب (Arithmetic)

**المعاملات المعرّفة مسبقاً:**

| `+` | جمع | `-` | طرح | `*` | ضرب |
|---|---|---|---|---|---|
| `/` | قسمة ✅ `7/2 = 3.5` | `**` | قوة ✅ `2**3 = 8` | `//` | قسمة صحيحة ✅ `7//2 = 3` |
| `mod` | باقي القسمة الصحيحة ✅ `7 mod 2 = 1` | | | | |

**`is` هو الأساس:**
- `?- X is 1 + 2.` → `X = 3`.
- 🎙️ في Visual Prolog تُكتب `X = 1 + 2` وتعطي `X = 3`، "but this is how we write in Visual Prolog". ✅ **في مترجمنا `X = 1+2` تبقى `1+2` بلا حساب.**

**معاملات المقارنة:**

| المعنى | SWI-Prolog (مترجم الدكتور) | Visual Prolog 🎙️ |
|---|---|---|
| أكبر من | `>` | `>` |
| أصغر من | `<` | `<` |
| أكبر أو يساوي | `>=` | `>=` |
| أصغر أو يساوي | **`=<`** | `<=` |
| يساوي (حسابياً) | **`=:=`** | `=` |
| لا يساوي | **`=\=`** | `<>` أو `><` |

🎙️ المعاملات في Visual Prolog "written like Delphi".

**مثال المقارنة:**
```prolog
born(george,1955).  born(mary,1975).  born(joyce,1962).
?- born(Name,Year), Year >= 1950, Year =< 1960.
Name = george, Year = 1955            % ✅ من وُلد بين 1950 و1960 شاملاً
```

### GCD
**ثلاث حالات:** (1) X = Y → D = X. (2) X < Y → D = gcd(X, Y−X). (3) Y < X → نبدّل X وY ونكرر.
```prolog
gcd(X,X,X).
gcd(X,Y,D) :- X < Y, Y1 is Y - X, gcd(X,Y1,D).
gcd(X,Y,D) :- Y < X, gcd(Y,X,D).
?- gcd(20,12,D).      % D = 4  ✅
```
🎙️ مثال الدكتور: `gcd(5,5)` = 5.

### Length
```prolog
length([ ], 0).
length([_ | Tail], N) :- length(Tail, N1), N is N1 + 1.
?- length([b,c,d,e], N).       % N = 4  ✅
```
🎙️ الشرطة السفلية: لا نحتاج قيمة الـ head، فقط نعرف أن هناك عنصراً. وعن `N = N1 + 1` في الشريحة: *"this must be `is`… in our Prolog compiler we use `is`"*.
(ملاحظة تشغيل: `length/2` مبنية في SWI-Prolog، فعند التجربة سمّها `len`.)

### مسائل "Think about some problems" وحلولها
```prolog
% max: أكبر العددين
max(X, Y, X) :- X >= Y.
max(X, Y, Y) :- X < Y.

% sumlist: مجموع قائمة أعداد
sumlist([], 0).
sumlist([First|Rest], Sum) :- sumlist(Rest, SumRest), Sum is First + SumRest.

% ordered: هل القائمة مرتّبة تصاعدياً
ordered([X]).
ordered([X,Y|Rest]) :- X =< Y, ordered([Y|Rest]).
```
✅ `max(3,7,M)` → 7 ، `sumlist([1,2,3,4],S)` → 10 ، `ordered([1,2,2,5])` → yes ، `ordered([1,3,2])` → no.
🎙️ max: إن كان X ≥ Y رجّعنا X، وإلا رجّعنا Y. sumlist: قائمة فارغة → 0، وإلا head + مجموع الـ tail. ordered: عنصر واحد → مرتّبة، وإلا نقارن الأول والثاني ثم نكمل على `[Y|Rest]` (القائمة بلا الأول)، وإذا استمر ذلك حتى النهاية فهي مرتّبة، وإلا فالجواب no.

---

## ملخص ما يجب ألا يفوتك
1. head وtail، و`.(H,T)`، والصيغ الأربع المتكافئة، و`[]` ذرّة.
2. member (3 إجابات، وmember(b,[a,[b,c]]) = no).
3. conc واستخدامها العكسي: تفكيك (4 إجابات)، نمط may، حذف 3 z، member1.
4. add في المقدمة. del تحذف **واحدة** (3 إجابات للمثال)، وبالعكس تضيف في أي موضع (4 إجابات). insert وmember2 بالـ del.
5. sublist (10 إجابات، والعناصر متتالية) + البديلة. permutation (6 إجابات) بالنسختين.
6. `op(600,xfx,has)`: precedence 1–1200، وأنواع infix/prefix/postfix السبعة.
7. `is` وليس `=`. `=<` وليس `<=`. `//` و`mod` و`**`.
8. gcd وlength وmax وsumlist وordered مع شرح الدكتور لكل منها.
