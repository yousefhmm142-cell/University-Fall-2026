# ملخص ASD_Lecture 13 — Decorator Pattern (3): شرح الكود الكامل

> المصدر: تفريغ المحاضرة (`01-Lectures/Transcripts/ASD-Lecture-13.md`) + `Decorator-Pattern.md` + `Design-Patterns.pdf` سلايد 35–40. التفاصيل الكاملة في `Decorator-Pattern-Notes.md`. **انتبه:** "wipe / وايب" = **whip**.
>
> 🚨 **تحذير الدقة:** **آخر ثلاث دقائق من التفريغ (من 20:40) غير موثوقة** (نص مشوّش ومكرر). ما أكتبه عن **تتبّع الطباعة والنتيجة النهائية** استنتجته من منطق الكود ومن ملف الكتاب، **وليس نصاً مؤكداً من كلام الدكتور**. راجع الفيديو (آخر 3 دقائق) إن أردت التأكد.

## 1. مراجعة (المحاضرة الثالثة في Decorator)

لخّص الدكتور رحلة المشكلة:
1. **class explosion** لو مثّلنا كل مشروب مع كل تركيبة إضافات (HouseBlend + steamed milk + mocha تختلف تكلفته عن HouseBlend + whip + soy).
2. **تغيّر سعر الموكا أو الحليب** يجبرنا على تعديل **كل الـ classes** التي فيها الإضافة، والثابت الوحيد هو التغيير.
3. **الحل بالـ boolean في الـ superclass** (`hasMilk`/`setMilk`...): أفضل، لكنه يحمل **`if / else if / else if`** كثيرة.

> 🆕 **مصطلح جديد: "Bad Smell"** (قاله الدكتور): الكود المليء بـ `if … else if … else if` **يسمى bad smell**، أي علامة على وجود جزء **يحتاج تحسيناً ويمكن كتابته بشكل أفضل**. (مطلوب منك أن تكتب *clean code*.)

4. **Double mocha** يحتاج عملاً إضافياً ويتعارض مع **Open-Closed**.
5. **الوراثة ليست دائماً الحل المثالي**: هي **static**، والـ subclass **يُجبر على وراثة ما لا يحتاجه** (Iced Tea لا يحتاج whip).
6. الفكرة: نكتسب السلوك **عبر Composition و Delegation** (Design Principle: *Favor composition over inheritance*).

**تذكير بآلية الـ Pattern:** نبدأ بـ `DarkRoast` ← نغلّفه بـ `Mocha` ← ثم بـ `Whip`. **شرط:** كل الـ decorators يجب أن تكون **من نفس نوع الكائن الذي تغلّفه** (`Beverage`)، وإضافة جديدة مثل Caramel = **كلاس يرث من `CondimentDecorator`** فقط.

## 2. شرح الكود الكامل 💻

### (أ) `Beverage`: الـ Component
```java
public abstract class Beverage {
    String description = "Unknown Beverage";               // قيمة افتراضية
    public String getDescription() { return description; }
    public abstract double cost();                         // abstract: كل مشروب/إضافة تحسب سعرها
}
```
> **لماذا `cost()` abstract؟** لأن حساب السعر **يتغير حسب إضافات الزبون وقت التشغيل**، وهو سبب حاجتنا إلى الـ Decorator.

### (ب) `CondimentDecorator`: الـ Decorator المجرّد
```java
public abstract class CondimentDecorator extends Beverage {   // يرث من Beverage (type matching)
    Beverage beverage;                                        // instance variable: الكائن المُغلَّف
    public abstract String getDescription();                  // abstract: يجبر كل إضافة على تعريفها
}
```
- `Beverage beverage;` **متغير فقط** (ليس object بعد) وسيحمل المشروب الذي نريد تغليفه.
- هو من نوع **`Beverage` الـ super type**، لا نوع مشروب محدد: فيمكن تغليف **أي** مشروب.
- جعل `getDescription()` **abstract** *"لأنه يجبر أي إضافة جديدة على تعديلها"*.

### (ج) المشروبات: `Espresso` و `HouseBlend` وأخواتهما
```java
public class Espresso extends Beverage {
    public Espresso() { description = "Espresso"; }       // يُحدَّد الوصف عند الإنشاء
    public double cost() { return 1.99; }                 // لا يحسب أي إضافات
}
```
| المشروب | السعر |
|---|---|
| **Espresso** | **1.99** (الدكتور) |
| **HouseBlend** | **0.89** (من ملف الكتاب؛ تفريغ الدكتور لهذا السعر مشوّش) |
| **DarkRoast** | **0.99** (الدكتور) |
| **Decaf** | **1.05** (الدكتور) |

🔑 **نقطة مهمة:** مشروب مثل Espresso **لا يرث أي شيء لا يحتاجه** (لا `hasWhip()`)، فيمكن للزبون **أن يطلب Espresso فقط بلا إضافات**، ولا يُجبَر على وراثة أشياء لا يريدها كما حدث مع Iced Tea في الحل القديم.

### (د) الإضافات (Concrete Decorators): `Mocha`
```java
public class Mocha extends CondimentDecorator {
    public Mocha(Beverage beverage) {                     // لا يمكن إنشاء Mocha بدون مشروب
        this.beverage = beverage;
    }
    public String getDescription() {
        return beverage.getDescription() + ", Mocha";     // يضيف وصفه إلى وصف الداخل
    }
    public double cost() {
        return beverage.cost() + .20;                     // delegation + سعره (20 سنت)
    }
}
```
- أي إضافة جديدة **يجب** أن تمتد من `CondimentDecorator` (وهي **تمتد من `Beverage`**، فهي من نوع Beverage).
- **لا يمكن طلب Mocha وحدها**: يجب أن يكون هناك مشروب، لذلك يُمرَّر `Beverage` في الـ **constructor** ويُخزَّن في `this.beverage`.
- `getDescription()`: ترجع **وصف المشروب الداخلي + `, Mocha`**.
- `cost()`: تستدعي **`beverage.cost()`** وتضيف **20 سنت**.
- الإضافات الأخرى (`Soy`, `Whip` (+0.10), `Milk`) **بنفس الفكرة**.

### (هـ) الاختبار: `StarbuzzCoffee`
```java
public static void main(String[] args) {
    Beverage beverage = new Espresso();                   // نوعه Beverage (الـ super type)
    System.out.println(beverage.getDescription() + " $" + beverage.cost());

    Beverage beverage2 = new DarkRoast();
    beverage2 = new Mocha(beverage2);                     // DarkRoast + Mocha
    beverage2 = new Mocha(beverage2);                     // + Mocha ثانية (double mocha)
    beverage2 = new Whip(beverage2);                      // + Whip
    System.out.println(beverage2.getDescription() + " $" + beverage2.cost());

    Beverage beverage3 = new HouseBlend();
    beverage3 = new Soy(beverage3);
    beverage3 = new Mocha(beverage3);
    beverage3 = new Whip(beverage3);
    System.out.println(beverage3.getDescription() + " $" + beverage3.cost());
}
```
**شرحه (الدكتور):**
- نُنشئ المشروب أولاً ونسنده إلى متغير من نوع **`Beverage`**، لأن `Mocha` **لا ينشأ إلا بعد تمرير object من نوع `Beverage`**.
- كل سطر `beverage2 = new Mocha(beverage2)`: **نمرّر المشروب الحالي** ونأخذ المشروب المغلَّف، ويبقى من نوع `Beverage`.
- بعد الأسطر الثلاثة يصير `beverage2` = **DarkRoast ← Mocha ← Mocha ← Whip**.
- يمكن بالطريقة نفسها صنع `beverage3` (HouseBlend + Soy + Mocha + Whip) **ومشروبات مختلفة بأي تركيبة**.

## 3. تتبّع `cost()` للـ beverage2 🔥

> ⚠️ هذا الجزء من الشرح في **المنطقة غير الموثوقة من التفريغ**؛ التتبّع **من منطق الكود** ومطابق لشرح الدكتور في المحاضرة 12.

```
beverage2.cost()      ← Whip  (الغلاف الخارجي)
  └─ Mocha #2 .cost()
       └─ Mocha #1 .cost()
            └─ DarkRoast.cost()  → 0.99
          Mocha #1: 0.99 + 0.20 = 1.19
       Mocha #2: 1.19 + 0.20 = 1.39
  Whip: 1.39 + 0.10 = 1.49
```
**الناتج: `Dark Roast Coffee, Mocha, Mocha, Whip $1.49`**

وهو **مطابق لناتج الكتاب** (`Dark Roast Coffee, Mocha, Mocha, Whip $1.49`، راجع `Decorator-Pattern.md`)، ويطابق سعر DarkRoast = 0.99 عند الدكتور.

وللمشروب الأول: **`Espresso $1.99`**.

## 4. الإيجابيات والسلبيات (من `Design-Patterns.pdf` سلايد 40)

| | |
|---|---|
| ✅ **Pros** | يوسّع وظائف الكلاس **at runtime**، يبني أنظمة **مرنة**، ويعمل بشكل ممتاز إذا كُتب الكود **ضد الـ abstract component type** |
| ❌ **Cons** | مشاكل إذا كان هناك كود **يعتمد على النوع الملموس (concrete type)** للمكوّن |

## 5. ملخص ثلاث محاضرات في Decorator (11 + 12 + 13)

| المحاضرة | المحتوى |
|---|---|
| **11** | المشكلة + عيوب حل الـ boolean + Open-Closed |
| **12** | فكرة التغليف + تتبّع cost + التعريف + الـ Class Diagram |
| **13** | الكود الكامل + الاختبار |

## 6. المبادئ الخمسة المطبّقة حتى الآن

1. اعزل ما يتغير.
2. Program to an interface.
3. Favor composition over inheritance.
4. Strive for loosely coupled designs.
5. **Open for extension, closed for modification.** (Decorator)

## أسئلة متوقعة

1. اكتب كلاس **`Mocha`** كاملاً، واشرح لماذا يأخذ `Beverage` في الـ constructor.
2. لماذا `getDescription()` في `CondimentDecorator` **abstract**؟
3. لماذا `Beverage beverage;` داخل `CondimentDecorator` **من نوع الـ super type** وليس نوعاً محدداً؟
4. اكتب كود لإنشاء **DarkRoast + double Mocha + Whip**، وتتبّع `cost()` (0.99 + 0.20 + 0.20 + 0.10).
5. أضف **Caramel** بالكود. ما الذي لا تغيّره؟
6. ما معنى **bad smell**؟ ومثال عليه في حل الـ boolean؟ ← `if/else if` المتتالية
7. لماذا يمكن طلب **Espresso بلا إضافات** مع Decorator، وكان يستحيل (Iced Tea مثلاً) مع الوراثة؟
8. ما عيب الـ Decorator؟ ← الكود الذي يعتمد على النوع الملموس
