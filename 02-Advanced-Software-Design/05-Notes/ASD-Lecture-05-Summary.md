# ملخص ASD_Lecture 5 — مشكلة SimUDuck والـ Design Principle الأول

> المصدر: تفريغ المحاضرة (`01-Lectures/Transcripts/ASD-Lecture-05.md`). الدكتور يشرح من فصل Strategy في كتاب **Head First Design Patterns**، ومقدمة الأمثلة موجودة في `Design-Patterns.pdf` سلايد 13–18. الـ class diagrams يعرضها في الفيديو فقط.

## 1. كيف نتعلم الـ Design Patterns؟ (قاعدة مهمة)

- أفضل طريقة لاستخدام الـ pattern: **تفهمه جيداً**، ثم عندما يُعرض عليك تصميم قائم **تحلله وتكتشف أنه سيوقعك في مشكلة**، فتحلها بالـ pattern.
- 🔑 **الفكرة ليست أن تحفظ الكود.** مثال الدكتور: لا تحفظ كود الـ Singleton وتطبقه، بل **تعرف متى تستخدمه** وكيف توظّف خبرتك في هذا النوع من المشاكل. (تأكيد لقاعدة "experience reuse وليس code reuse" في المحاضرة 4.)
- يمكن أن يُعطى لك **Class Diagram** من الـ SRS **بدون كود**، فتحدد من فهمك للـ patterns **الأجزاء التي تحتاج إعادة تصميم** لأنها ستسبب مشاكل عند أي تعديل أو متطلب جديد.

## 2. القصة: تطبيق SimUDuck

شركة (JoeWorks) صنعت لعبة **محاكاة بِرْكة بط (Duck Pond Simulation)** نجحت جداً.

### التصميم الأول (يعمل 100%)
```
              ┌───────────────────┐
              │      Duck         │  ← superclass
              ├───────────────────┤
              │ quack()  (impl)   │  ← كل البط يعمل quack
              │ swim()   (impl)   │  ← كل البط يعمل swim
              │ display() ◄ abstract│ ← الشكل مختلف لكل نوع
              └─────────▲─────────┘
        ┌───────────────┴──────────────┐
   MallardDuck                    RedheadDuck      (+ أنواع كثيرة أخرى)
   display()                      display()
```
- `quack()` و `swim()` **مشتركتان** ← تنفيذهما في الـ superclass.
- `display()` **abstract** ← كل subclass ينفّذها (إشارة: method بدون implementation، فقط signature).

## 3. المتطلب الجديد: "نريد البط أن يطير!"

بسبب المنافسة، قرر المدراء إضافة ميزة تبهر المساهمين: **flying ducks**. (والدكتور يذكّر: **أي software لا يبقى ثابتاً**، وإن لم تطوّره سيغطي عليه غيره.)

### المحاولة 1: إضافة `fly()` في الـ superclass 🔥
المبرمج (Joe): *"I just need to add a fly method in the duck class and then all the ducks will inherit it."*

**النتيجة الكارثية:** في اجتماع المساهمين ظهرت **rubber ducks (البط المطاطي) تطير على الشاشة**. البط المطاطي بلا أجنحة أصلاً.

> **الدرس:** إضافة سلوك في الـ superclass **تفرضه على كل الـ subclasses**، حتى التي **لا يناسبها**. تعديل محلي له **side effect** غير متوقع على أجزاء أخرى.

### المحاولة 2: Override في الـ subclasses
- RubberDuck يعمل override لـ `quack()` (يصدر squeak) ولـ `fly()` (لا يفعل شيئاً).
- ثم يأتي **DecoyDuck** (بط خشبي): **لا يطير ولا يصدر صوتاً** ← override للاثنين أيضاً.
- كل نوع جديد = override لمجموعة methods، فنضطر إلى **الرجوع لكل subclass**. والدكتور يعلّق: الـ subclass الذي يعمل override لكل شيء **"ضاعت عليه فائدة الـ inheritance"**.

### المحاولة 3: interfaces: `Flyable` و `Quackable`
- `Flyable` فيها `fly()`، `Quackable` فيها `quack()`. كل subclass **ينفّذ فقط ما يناسبه**:
  - Mallard و Redhead: Flyable + Quackable.
  - RubberDuck: Quackable فقط. DecoyDuck: لا شيء.

**سؤال الدكتور للطلاب:** *"What do you think about this design؟ جيد أم سيئ؟"*

**جوابه: "أسوأ فكرة" (قالها الكتاب):**
- **Duplicate code:** Mallard و Redhead يطيران ويصدران الصوت **بنفس الطريقة**، لكن الـ interface **لا تحتوي implementation**، فسننسخ **نفس الكود** في كل subclass.
- **صعوبة التعديل:** لو غيّرنا سلوك الطيران (مثلاً مدة الطيران من 4 دقائق إلى أكثر)، يجب الرجوع إلى **كل subclass** وتعديله. والكتاب يقول: لو كان override لبعض الـ methods سيئاً، *"كيف ستشعر وأنت تعدّل الـ flying في **48 subclass**؟"*

> ✅ **الخلاصة:** الـ **inheritance لم يكن الحل المناسب** هنا، لأن ليس كل subclass يجب أن يطير أو يصدر صوتاً. والـ **interface** تحل مشكلة "من يملك السلوك" لكنها **تسبب تكرار الكود**.

## 4. الثابت الوحيد: التغيير

> *"The one true constant in software development is **change**."* لا يهم أي لغة تبرمج بها. كل نظام **يتغير ويتعدّل من فترة لأخرى**، لذلك يجب أن **نصمّم للتغيير**.

## 5. Design Principle الأول 🔥🔥

> **"Identify the aspects of your application that vary and separate them from what stays the same."**

- ابحث في نظامك عن **الأشياء الثابتة** (لا تتغير) و**الأشياء المتغيرة** (تتغير من subclass لآخر).
- **اعزل المتغير في مكان منفصل** (**encapsulate** what varies)، حتى تستطيع لاحقاً **تعديله أو توسيعه دون التأثير على الثابت**.

**تطبيقه على Duck:**
| الجزء | ثابت أم متغير؟ |
|---|---|
| `swim()` | ثابت (كل البط يسبح) |
| `fly()` | **متغير** (ليس كل البط يطير، وبطرق مختلفة) |
| `quack()` | **متغير** (quack / squeak / صمت) |

**الحل (مبدئياً):** نسحب `fly()` و `quack()` **خارج كلاس Duck**، ونصنع **مجموعة كلاسات جديدة تمثّل كل سلوك (behavior)**:
- أكثر من **طريقة للطيران** ← كلاس لكل طريقة.
- أكثر من **طريقة للـ quacking** ← كلاس لكل طريقة.

هذا يعني أن السلوك يصبح **كائناً مستقلاً** بدلاً من method مدفونة داخل subclass. (والدكتور لم يرسم الـ class diagram الجديد، بل أجّله للمحاضرة القادمة.)

## 6. ماذا بعد؟ (المحاضرة 6)

رسم الـ **Class Diagram بعد التحسين**، وتطبيق **Strategy Pattern** بشكل كامل، وهو الموجود في `Design-Patterns.pdf` سلايد 13–18: `Duck` + `QuackBehavior` + `Quack / Squeak / MuteQuack`.

## أسئلة متوقعة

1. لماذا لا نحفظ كود الـ pattern؟ وماذا يجب أن نعرف بدلاً من ذلك؟
2. أضاف مبرمج `fly()` إلى Duck فظهر البط المطاطي طائراً. ما سبب المشكلة؟ ولماذا الـ **inheritance** ليس مناسباً هنا؟
3. لماذا حل الـ interfaces (`Flyable` / `Quackable`) سيئ؟ اذكر مشكلتين. ← duplicate code + صعوبة التعديل
4. اذكر **Design Principle الأول**، وطبّقه على كلاس Duck: ما الثابت وما المتغير؟
5. ما "الثابت الوحيد" في تطوير البرمجيات؟ ولماذا يؤثر على التصميم؟
