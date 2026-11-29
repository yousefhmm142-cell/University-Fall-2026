# ملخص ASD_Lecture 12 — Decorator Pattern (2): فكرة التغليف والتعريف والـ Class Diagram

> المصدر: تفريغ المحاضرة (`01-Lectures/Transcripts/ASD-Lecture-12.md`) + `Decorator-Pattern.md` + `Design-Patterns.pdf` سلايد 35–40. التفاصيل الكاملة في `Decorator-Pattern-Notes.md`. **انتبه:** في التفريغ "wipe / Vibe / وايب" تعني **whip**.

## 1. مراجعة

تمثيل المشروبات والإضافات **بالوراثة** أدّى إلى مشاكل:
- **class explosion** لو مثّلنا كل مشروب مع كل إضافة محتملة.
- أو **متغيرات boolean** في الـ superclass (`hasMilk`...) والـ `cost()` تحسب الإضافات، فتصبح **غير مناسبة لبعض الـ subclasses** (مثال الدكتور: الشاي المثلج مع whip).

## 2. فكرة الـ Decorator 🔥

> نبدأ بالمشروب نفسه، ثم **نُزيّنه (decorate)** بالإضافات **وقت التشغيل (at runtime)**.

**مثال الدكتور:** زبون طلب **DarkRoast مع Mocha مع Whip**:
1. نبدأ بـ **كائن `DarkRoast`**.
2. نُغلّفه (**decorate**) بكائن **`Mocha`**.
3. نُغلّف الناتج بكائن **`Whip`**.
4. نستدعي **`cost()`** على **الغلاف الخارجي**، ونعتمد على **الـ delegation**: *تمرير المسؤولية إلى الكائن الذي بداخله لحساب السعر*.

> *"فكّر في الـ decorator كـ **wrapper** (غلاف)."* وسبب الحل: نحن **لا نعرف مسبقاً أي إضافات سيطلبها الزبون**.

## 3. خطوة بخطوة 📦

### (1) نبدأ بـ DarkRoast
كائن `DarkRoast` فيه دالة `cost()`.

### (2) الزبون يريد Mocha ← نصنع `Mocha` ونغلّف به الـ DarkRoast
- `Mocha` **هو decorator**.
- 🔑 **"Its type mirrors the object it is decorating"**: يجب أن يكون الـ decorator **من نفس النوع (type) للكائن الذي يزيّنه**، أي `Beverage`. كلمة *mirror* تعني **نفس النوع (same type)**.
- لـ `Mocha` أيضاً دالة `cost()`، وبفضل **الـ polymorphism** نستطيع التعامل مع أي `Beverage` مغلّف بـ `Mocha` **على أنه `Beverage`**، لأن `Mocha` **subtype من `Beverage`**.

### (3) الزبون يريد Whip ← نصنع `Whip` ونغلّف به الـ Mocha
- الـ `Whip` أيضاً من نوع `Beverage` وفيه `cost()`.
- 🔑 الـ DarkRoast المغلّف بـ Mocha و Whip **لا يزال `Beverage`**، ويمكننا أن نفعل به **كل ما نفعله بالـ DarkRoast**، **بما في ذلك استدعاء `cost()`**.

### (4) حساب السعر: تتبّع `cost()` 🔥
1. نستدعي `cost()` على **الغلاف الأخير (Whip)**.
2. `Whip` يستدعي `cost()` على **Mocha**.
3. `Mocha` يستدعي `cost()` على **DarkRoast**.
4. `DarkRoast` يرجع **0.99** إلى `Mocha`.
5. `Mocha` يضيف **0.20** فيرجع **1.19** إلى `Whip`.
6. `Whip` يضيف **0.10** فيرجع **1.29**: **السعر النهائي**.

> ⚠️ **سعر DarkRoast هنا 0.99** (وفي ملف الكتاب مثال آخر 1.99). اعتمد أرقام الدكتور: **0.99 + 0.20 + 0.10 = 1.29**.

## 4. ما نعرفه عن الـ Decorators 🔥 (من الكتاب، قرأه الدكتور)

1. للـ decorators **نفس الـ supertype** للكائنات التي يزيّنونها.
2. يمكن استخدام **decorator واحد أو أكثر** لتغليف كائن.
3. بما أن للـ decorator نفس الـ supertype، يمكننا **تمرير الكائن المزيَّن مكان الكائن الأصلي**.
4. 🔑 **الـ decorator يضيف سلوكه الخاص إما _قبل_ أو _بعد_** تفويض العمل إلى الكائن الذي يزيّنه. أي أن لك حرية الاختيار: تستدعي `cost()` ثم تضيف سعرك، أو العكس.
5. يمكن تزيين الكائنات **في أي وقت (at any time)**، أي **dynamically at runtime** وبأي عدد من الـ decorators.

## 5. 🔥 التعريف

> **"The Decorator Pattern attaches additional responsibilities to an object dynamically. Decorators provide a flexible alternative to subclassing for extending functionality."**

- عندنا كائن (المشروب) ونضيف عليه **أي إضافات نريدها في أي وقت**.
- *"Flexible alternative to subclassing"*: كان عندنا مشكلة في الاعتماد على **الوراثة**، وأعطتنا **inappropriate behavior** (سلوكاً غير صحيح).
- ⚠️ الدكتور نبّه: التعريف يصف **دور** الـ pattern لكنه **لا يعطي insight كافياً** عن التطبيق، لذلك ننظر إلى الـ class diagram.

## 6. الـ Class Diagram العام 🔥

```
            «Component»
            + methodA()
            + methodB()
              ▲          ▲
   ┌──────────┘          └─────────────┐
ConcreteComponent                  «Decorator»  ◇──► Component  (instance variable: wrappedObj)
 + methodA/B()                      + methodA/B()
                                       ▲          ▲
                              ConcreteDecoratorA  ConcreteDecoratorB
                               (+ newBehavior())
```

| الدور | المعنى | في مثال Starbuzz |
|---|---|---|
| **Component** | الـ super class (interface أو abstract class) | `Beverage` |
| **ConcreteComponent** | الكائن الذي **نضيف إليه سلوكاً جديداً ديناميكياً**، ويرث من Component | `HouseBlend`, `DarkRoast`, `Espresso`, `Decaf` |
| **Decorator** | يرث من Component **ولديه instance variable** من نوع Component (الكائن الذي يزيّنه) | `CondimentDecorator` |
| **ConcreteDecorator** | decorators فعلية، كل منها يمتد من الـ Decorator | `Mocha`, `Milk`, `Soy`, `Whip` |

**نقاط شرحها الدكتور:**
1. **ConcreteDecorator و ConcreteComponent من نفس النوع**، لأن أباهم الأعلى هو `Component`. فيمكنك كتابة `Component c = new ConcreteDecoratorA(...)`. وهذا شرط *"decorators have the same super type as the object they decorate"*.
2. **كل component يمكن استخدامه بمفرده**: زبون قد يطلب DarkRoast أو Espresso **دون أي إضافة**. أي لا يلزمك استخدام كل الـ decorators.
3. **كل decorator "has-a" Component**: لديه **متغير (instance variable) يحمل reference إلى component**. (لأن الـ decorator بمفرده بلا فائدة إلا إذا كان عنده كائن يغلّفه.)
4. الـ decorator يطبّق **نفس الـ interface (أو abstract class)** الذي يطبّقه الـ component الذي سيزيّنه.
5. الـ decorator يستطيع **أن يوسّع حالة (state) الـ component**، وأن **يضيف methods جديدة تماماً** (new behavior)، **قبل أو بعد** استدعاء الدالة الأصلية.

## 7. 🚨 "ألستم تقولون لا للوراثة؟": سؤال امتحاني

**الاعتراض:** نقول إننا لن نستخدم الوراثة، لكن `Decorator` يرث من `Component`!

**جواب الدكتور:** **لا نقصد ترك الوراثة تماماً.** المقصود ألا نستخدمها **بالشكل القديم** الذي أنتج *class explosion* أو *سلوكاً سيئاً*. هنا:
- الوراثة تُستخدم **لمطابقة النوع (type matching)** فقط.
- أما **إضافة السلوك فتتم بالـ composition**: نضيف السلوك الجديد **ديناميكياً وقت التشغيل** بتغليف كائن بكائن.

(راجع حوار Mary و Sue في `Decorator-Pattern-Notes.md`.)

## 8. تطبيق الـ Pattern على Starbuzz

```
        «abstract» Beverage
         description, getDescription(), cost()  (abstract)
          ▲                          ▲
 HouseBlend, DarkRoast,        CondimentDecorator
 Espresso, Decaf               (يحمل Beverage، ويعيد تعريف getDescription())
                                 ▲     ▲      ▲     ▲
                               Milk  Mocha  Soy   Whip
```
- المشروبات (`HouseBlend`...) تحسب سعرها بنفسها.
- الإضافات (`Milk, Mocha, Soy, Whip`) **كلها decorators**.

## 9. كيف حلّ الـ Pattern المشاكل السابقة؟ 🔥

الدكتور طلب أن نراجع المشاكل (من المحاضرة 11) ونرى كيف انحلّت:

| المشكلة السابقة | الحل بـ Decorator |
|---|---|
| **تغيّر سعر الحليب** (كان يتطلب تعديل أكثر من class وهذا يتعارض مع Open-Closed) | نعدّل **كلاس `Milk` وحده** |
| **إضافة Caramel جديدة** | نضيف **class جديداً `Caramel`**، فيه `cost()` و`getDescription()`، ويرث من `CondimentDecorator`. **لا نلمس أي كلاس قديم** ← مرونة |
| **استخدام HouseBlend بدون إضافات** | ممكن: ننشئ الكائن ولا نغلّفه |
| **إضافة Mocha واحدة** | نغلّف مرة واحدة |
| **Double Mocha** | نغلّف `HouseBlend` بـ `Mocha` ثم بـ `Mocha` مرة ثانية ✅ |
| **مشروب جديد (Iced Tea)** | لا يحتاج `hasWhip()` ولا أي شيء، فالمشكلة **انتهت** |

> 📝 **تلميح امتحاني من الدكتور:** *"لو أعطيتك الـ class diagram السابق (الـ boolean) يجب أن تحدّد فيه المشكلة وكيف تحلها."* (الحل = Decorator.)

## 10. ملاحظة تنظيمية

الدكتور: *"الآن عندك **ثلاث محاضرات** في شرح Decorator (11 و 12 والقادمة)، فراجعها **بالترتيب مع بعض**."*

## أسئلة متوقعة

1. عرّف **Decorator Pattern**، وعدّد أدوار الـ Class Diagram الأربعة.
2. **تتبّع `cost()`** لـ DarkRoast (0.99) + Mocha (0.20) + Whip (0.10).
3. لماذا يجب أن يكون الـ decorator **من نفس الـ supertype** للكائن الذي يزيّنه؟
4. هل يحدّد الـ decorator سلوكه **قبل** أم **بعد** استدعاء الكائن الداخلي؟ ← **كلاهما**
5. لماذا `Decorator` يرث من `Component` رغم أننا "نتجنّب الوراثة"؟ ← type matching فقط، والسلوك بالـ composition
6. كيف تمثّل **Double Mocha** بالـ Decorator؟ ولماذا لم يكن ممكناً بالـ boolean؟
7. أضف **Caramel**: ما الذي تفعله؟ وما الذي **لا** تغيّره؟
8. هل يمكن طلب مشروب **بدون إضافات**؟ لماذا؟
