# ملخص ASD_Lecture 11 — Decorator Pattern (1): المشكلة ومبدأ Open-Closed

> المصدر: تفريغ المحاضرة (`01-Lectures/Transcripts/ASD-Lecture-11.md`) + `Decorator-Pattern.md` (نص فصل Head First الذي يشرحه الدكتور) + `Design-Patterns.pdf` سلايد 35–40. التفاصيل الكاملة في `Decorator-Pattern-Notes.md`. في التفريغ: "web / wipe" = **whip**، و"Button" = Pattern.

## 1. موضوع اليوم: Decorating Objects

- كل pattern جديد يحل **نوعاً مختلفاً من المشاكل**.
- في هذا الـ pattern سنعيد النظر في **الإفراط في استخدام الوراثة (overuse of inheritance)**: اعتدنا على استخدامها، لكنها في كثير من المواقف **خيار سيء**.
- سنتعلم أن **الـ composition أفضل من الـ inheritance** (Favor composition over inheritance).
- الفائدة: نضيف **مسؤوليات جديدة (responsibilities)** إلى object **دون تعديل أي class موجود**.

## 2. المثال: Starbuzz Coffee ☕

```
         «abstract» Beverage
         - description : String
         + getDescription()
         + cost()        ← abstract
              ▲
   ┌──────────┼───────────┬─────────┐
HouseBlend  DarkRoast   Decaf    Espresso     ← كل منها له سعر مختلف
```
- `description` متغير في كل subclass يصف المشروب.
- `cost()` **abstract**: سعر HouseBlend يختلف عن DarkRoast وهكذا.

## 3. المشكلة الأولى: الإضافات (Condiments)

الزبون يطلب مشروباً **مع إضافات**: milk, soy, mocha, whip، ولكل إضافة سعر. المبرمج صنع **class لكل تركيبة** (مشروب + إضافة).

**سؤال الدكتور:** *"أوقف الفيديو واسأل نفسك: ما المشكلة في هذا الـ class diagram؟ هل الوراثة حل مثالي هنا؟"*

**الجواب (لا):**
1. **انفجار في عدد الـ classes (class explosion).**
2. **تغيير سعر إضافة** (مثلاً الموكا من 20 سنت إلى 25) يجبرنا على الذهاب إلى **كل class** يحتويها وتعديل `cost()`.
3. **إضافة جديدة** (مثل Caramel): كم class نضيف؟ كل مشروب × كل تركيبة.

## 4. المحاولة الثانية: متغيرات boolean في الـ superclass

```java
public class Beverage {
    // instance variables: milk, soy, mocha, whip   (boolean)
    // + hasMilk()/setMilk(), hasSoy()/setSoy(), hasMocha()/setMocha(), hasWhip()/setWhip()

    public double cost() {                   // لم تعد abstract
        double condimentCost = 0.0;
        if (hasMilk())  condimentCost += milkCost;
        if (hasSoy())   condimentCost += soyCost;
        if (hasMocha()) condimentCost += mochaCost;
        if (hasWhip())  condimentCost += whipCost;
        return condimentCost;
    }
}

public class DarkRoast extends Beverage {
    public DarkRoast() { description = "Most Excellent Dark Roast"; }
    public double cost() { return 1.99 + super.cost(); }   // سعره + سعر الإضافات
}
```
- أفضل من الحل الأول: **5 classes فقط** (superclass + 4 مشروبات) بدل الانفجار.
- لكن الدكتور: *"قبل أن نتكلم عن design pattern، لنرَ ما المشاكل في الحلول المعتادة".*

### 🔥 عيوب هذا الحل (سؤال امتحان مباشر)

الدكتور يقول: **قد أعطيك في الاختبار class diagram، وأنت تكتشف المشكلة وتحلها** بناءً عليه. والعيوب:

| # | العيب | الشرح |
|---|---|---|
| 1 | **تغيير سعر إضافة** | يجبرنا على **تعديل كود موجود** (الـ superclass). وهذا يخالف مبدأ **Open-Closed**. |
| 2 | **إضافة جديدة (Caramel)** | يجب إضافة متغير + `hasCaramel()` + `setCaramel()` + **تعديل `cost()`** في الـ superclass. |
| 3 | **مشروب جديد (شاي مثلج / Iced Tea)** | يرث `hasWhip()` وغيرها وهو **لا يحتاجها**، وهذا عيب كبير في التصميم. |
| 4 | **Double Mocha** (موكا مرتين) | الـ boolean يقول فقط *"هل فيه موكا أم لا"*، فلا يمكنه تمثيل **عدد المرات**. |

## 5. الدرس: الوراثة ليست دائماً الحل

> *"While inheritance is powerful, I have learned that it doesn't always lead to the most flexible or maintainable designs."*

**حوار Guru و Student (قرأه الدكتور):**
- السؤال: إذا لم نحقق **reuse** عبر الوراثة، فكيف؟
- الجواب: **ننقل السلوك وقت التشغيل (runtime) عبر composition و delegation**.

| | **الوراثة (Subclassing)** | **Composition** |
|---|---|---|
| متى يتحدد السلوك؟ | **Statically at compile time** | **Dynamically at runtime** |
| السلوك | *"All subclasses must inherit the **same** behavior"* | كل object يأخذ ما يناسبه |
| إضافة وظيفة | تعديل كود قديم | **كتابة كود جديد فقط** |

> *"By dynamically composing objects, I can add new functionality by **writing new code rather than altering existing code**."*

**مثال الدكتور:** عندما يدخل زبون إلى المقهى ويطلب مشروباً، **نظامك يجب أن يسمح بإضافة responsibilities وقت التشغيل** حسب طلبه.

## 6. Design Principle الخامس 🔥: Open-Closed Principle

> **"Classes should be open for extension, but closed for modification."**

- **Open for extension:** يمكنك **توسيع** الكلاس بسلوك جديد.
- **Closed for modification:** **لا تعدّل الكود المكتوب** كلما ظهر متطلب جديد.
- *"Our goal is to allow classes to be easily extended to incorporate new behavior **without modifying existing code**."*

⚠️ **تحذير الدكتور:** تطبيق المبدأ **في كل مكان** *"wasteful"* وغير ضروري، وأحياناً **شبه مستحيل**. اختر **بحذر** الأجزاء التي سيتغير فيها الكود (أسئلة الكتاب Q&A).

## 7. الطريق إلى التصميم الجيد (The Road to Good Design)

```
Design Principles  →  Design Patterns  →  Good Design
(Separation of concerns, Open-Closed...)   (Strategy, Observer, Singleton, Decorator...)
```
النتيجة: **maintainability, extensibility, scalability, testability, reusability** (راجع المحاضرة 4).

## 8. المحاضرة القادمة

الحل بالـ **Decorator Pattern**: نغلّف المشروب بـ decorators وقت التشغيل (راجع `Decorator-Pattern-Notes.md`)، وكيف يتغير الـ class diagram.

## أسئلة متوقعة

1. لماذا كان حل "class لكل تركيبة" سيئاً؟ ← class explosion + صعوبة تغيير الأسعار
2. اذكر **أربعة عيوب** لحل الـ boolean في الـ superclass.
3. ما المقصود بأن الوراثة تحدد السلوك **statically at compile time**؟ وكيف تحل الـ composition ذلك؟
4. عرّف **Open-Closed Principle**. هل نطبقه في كل جزء من النظام؟ لماذا؟
5. أُعطيت class diagram لنظام Starbuzz بالـ boolean: حدّد المشاكل المحتملة عند: تغيّر سعر، إضافة condiment، مشروب جديد، double mocha.
6. ما الفرق بين إضافة وظيفة بـ **كتابة كود جديد** وبـ **تعديل كود قديم**؟
