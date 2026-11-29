# ملخص ASD_Lecture 6 — Program to an Interface وحل SimUDuck وتعريف Strategy

> المصدر: تفريغ المحاضرة (`01-Lectures/Transcripts/ASD-Lecture-06.md`) + `Design-Patterns.pdf` سلايد 13–18 (نفس مثال Duck). الـ class diagrams يعرضها الدكتور في الفيديو. الجزء الأخير من التفريغ مقطّع، فبعض الجمل مبنية على المعنى وليس النص الحرفي.

## 1. Design Principle الثاني 🔥

> **"Program to an interface, not an implementation."**

**المعنى:** نتعامل مع **النوع الأعلى (Super Type)**: superclass أو interface، وليس مع الكلاس الملموس.

```java
// ❌ Programming to an implementation
Dog d = new Dog();
d.bark();

// ✅ Programming to a supertype (interface)
Animal a = new Dog();
a.makeSound();          // يُنفَّذ سلوك Dog وقت التشغيل (polymorphism)
```

**لماذا؟ مثال الدكتور:** عندك `Dog` و `Cat` وتريد وضعهما في **array / ArrayList واحدة** ثم المرور عليهما ليصدر كل منهما صوته:
- لو كان كل منهما من نوع مختلف **لا يمكن وضعهما في array واحدة**.
- الحل: superclass / interface اسمه `Animal`. نعرّف الـ array من نوع `Animal`، ونستدعي `makeSound()`، فيُنفَّذ سلوك كل كائن حسب نوعه الفعلي.

> ربط: هذا هو الـ polymorphism في `Introduction-to-OOP.pdf` صفحة 10–11 (حقيبة القطط والكلاب).

## 2. تطبيق المبدأ على SimUDuck

في المحاضرة 5 عزلنا الجزء **المتغير** (`fly` و `quack`). الآن نصمّمه:

```
«interface» FlyBehavior            «interface» QuackBehavior
  + fly()                            + quack()
     ▲                                  ▲
 ┌───┴────────────┐              ┌──────┼────────┐
FlyWithWings   FlyNoWay         Quack   Squeak   MuteQuack
```

- **كل طريقة طيران = كلاس يطبّق `FlyBehavior`:** `FlyWithWings` (بالأجنحة)، `FlyNoWay` (لا يطير).
- **كل طريقة quack = كلاس يطبّق `QuackBehavior`:** `Quack` (صوت عادي)، `Squeak` (صرير المطاطي)، `MuteQuack` (صمت).
- هذا هو **أول تعديل على الـ Class Diagram**.

## 3. دمج السلوك مع الثابت: Delegation 🔥

> *"A Duck will now **delegate** its flying and quacking behavior, instead of using quacking and flying methods defined in the Duck class."*

كلاس `Duck` **يحتفظ بمتغيرين (instance variables)** من نوع الـ interface، **ويفوّض** إليهما العمل:

```java
public abstract class Duck {
    FlyBehavior   flyBehavior;       // ← من نوع الـ interface، لا الكلاس الملموس
    QuackBehavior quackBehavior;

    public Duck() { }
    public abstract void display();   // الشكل لا يزال في كل subclass
    public void swim() { ... }        // ثابت

    public void performFly()   { flyBehavior.fly(); }       // delegation
    public void performQuack() { quackBehavior.quack(); }
}

public class MallardDuck extends Duck {
    public MallardDuck() {
        quackBehavior = new Quack();           // يقرر الـ subclass نوع سلوكه
        flyBehavior   = new FlyWithWings();
    }
    public void display() { /* شكل المالارد */ }
}
```

- `performFly()` تذهب إلى المتغير `flyBehavior` وتستدعي `fly()` عليه، **والـ Duck لا يعرف أي نوع طيران**.
- كل subclass يختار سلوكه في الـ constructor (`new Quack()` / `new FlyWithWings()`)، ومن لا يطير يعطيه `new FlyNoWay()`.
- بذلك **انتهت مشكلة البط المطاطي**: يأخذ `FlyNoWay` و `Squeak` بلا override.

**تتبّع التنفيذ (Tracing) في `main`:**
```java
Duck mallard = new MallardDuck();
mallard.performQuack();   // → Quack.quack()  → "Quack"
mallard.performFly();     // → FlyWithWings.fly() → "I'm flying!"
```

## 4. المشكلة: تغيير السلوك وقت التشغيل (Runtime)

السلوك الآن يُحدَّد **في الـ constructor فقط**، فلا نستطيع تغييره بعد إنشاء الكائن. مثال الدكتور: بط ينتقل إلى مرحلة متقدمة في اللعبة ونريد تغيير سلوكه.

**الحل: دوال set** (التفريغ كتبها "6 behavior"، والمقصود `setBehavior`):

```java
// في كلاس Duck
public void setFlyBehavior(FlyBehavior fb)     { flyBehavior = fb; }
public void setQuackBehavior(QuackBehavior qb) { quackBehavior = qb; }

// في main
Duck model = new ModelDuck();            // يبدأ بـ FlyNoWay → "I can't fly"
model.performFly();
model.setFlyBehavior(new FlyRocketPowered());
model.performFly();                      // → "I'm flying with a rocket!"
```

> **النتيجة:** غيّرنا سلوك الطيران **وقت التشغيل** دون تعديل كلاس `ModelDuck`.

## 5. إضافة سلوك جديد بلا لمس الكود القديم

- **سلوك طيران جديد** (مثل `FlyRocketPowered`): كلاس جديد يطبّق `FlyBehavior`. **لا يتغير أي شيء آخر.**
- **نوع سلوك جديد تماماً** (مثال الدكتور: **Jump**): 
  1. interface جديدة `JumpBehavior`.
  2. كلاسات: `JumpShortDistance` و `JumpLongDistance`.
  3. في `Duck`: متغير `JumpBehavior` + `setJumpBehavior()` + `performJump()`.
- 🔑 *"التعديلات **اقتصرت على أجزاء بسيطة**، ولم نفتح كلاسات قديمة ونعدّل كودها، لأننا بنينا النظام بكفاءة عالية."* وهذا تطبيق لمبدأ **Open-Closed**.

## 6. Design Principle الثالث

> **"Favor composition over inheritance."**

- Duck **"has-a"** FlyBehavior (composition) بدل أن **يرث** السلوك من superclass.
- بالـ composition **نغيّر السلوك وقت التشغيل**، بينما الوراثة تحدده **عند الـ compile time** (راجع حوار Guru و Student في `Decorator-Pattern-Notes.md`).

## 7. تعريف Strategy Pattern 🔥

> **"The Strategy Pattern defines a family of algorithms, encapsulates each one, and makes them interchangeable. Strategy lets the algorithm vary independently from clients that use it."**

| عبارة | معناها في مثالنا |
|---|---|
| **family of algorithms** | طرق الطيران (`FlyWithWings`, `FlyNoWay`...) وطرق الـ quack |
| **encapsulates each one** | كل خوارزمية في كلاس مستقل خلف interface |
| **makes them interchangeable** | نبدّل السلوك بـ `setFlyBehavior()` وقت التشغيل |
| **vary independently from clients** | نغيّر السلوك **دون تعديل الـ client** (كلاس Duck والـ subclasses) |

التصنيف: **Behavioral**. وهو مطابق لتعريف `Design-Patterns.pdf` سلايد 13 ولـ class diagram سلايد 15 (`Context` ↔ `«interface» Strategy` ↔ `ConcreteStrategyA/B/C`).

**مطابقة الأدوار:**
| في الـ pattern | في مثال Duck |
|---|---|
| **Context** | `Duck` |
| **Strategy** (interface) | `FlyBehavior` / `QuackBehavior` |
| **ConcreteStrategy** | `FlyWithWings`, `FlyNoWay`, `Quack`, `Squeak`... |
| `algorithmInterface()` | `fly()` / `quack()` |

## 8. ملخص المبادئ الثلاثة المقابلة لـ Strategy (سلايد 14 من `Design-Patterns.pdf`)

1. **Identify the aspects that vary and separate them from what stays the same** (محاضرة 5)
2. **Program to an interface, not an implementation**
3. **Favor composition over inheritance**

## 9. تنبيه من الدكتور

نصح بـ **إعادة مشاهدة المحاضرات من البداية**، وسيرفق **ملفاً (من الكتاب)** يشرح الأمثلة، فالأفكار تحتاج تجمّعاً.

## أسئلة متوقعة

1. ماذا يعني **Program to an interface, not an implementation**؟ مثّل بـ Animal/Dog/Cat.
2. ما هو **delegation** في كلاس Duck؟ اكتب `performFly()`.
3. كيف نغيّر سلوك الطيران وقت التشغيل؟ ولماذا لم يكن ممكناً بالـ constructor فقط؟
4. أضف سلوك **Jump** لنظام البط: ما الكلاسات والتعديلات المطلوبة؟ وما الذي **لا** يتغير؟
5. عرّف **Strategy Pattern** وحدّد الـ Context والـ Strategy والـ ConcreteStrategy في مثال Duck.
6. لماذا نفضّل **composition على inheritance**؟
7. اذكر المبادئ الثلاثة التي ظهرت في Strategy.
