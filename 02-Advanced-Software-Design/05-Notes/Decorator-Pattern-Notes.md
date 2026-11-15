# ملاحظات Decorator Pattern

> المصدر: `01-Lectures/Decorator-Pattern.md`، وهو نص فصل *Decorating Objects* من كتاب Head First Design Patterns. الرسومات وبعض أجزاء الكود **ضاعت عند تحويل الملف إلى نص**، فأكملتها من `Design-Patterns.pdf` (سلايد 35–40)، وأشرت إلى ذلك في كل موضع.

## 1. المشكلة: Starbuzz Coffee

مقهى فيه مشروبات (HouseBlend, DarkRoast, Decaf, Espresso) وإضافات (condiments): steamed milk, soy, mocha, whip، ولكل إضافة سعر.

### المحاولة الأولى: كلاس لكل تركيبة
كلاس منفصل لكل مشروب مع كل تركيبة إضافات ← **class explosion** و *"maintenance nightmare"*. ماذا لو ارتفع سعر الحليب؟ أو أُضيفت إضافة caramel جديدة؟

### المحاولة الثانية: booleans في الـ superclass
`Beverage` فيها `milk, soy, mocha, whip` كـ boolean، و `cost()` في الـ superclass تجمع أسعار الإضافات، والـ subclass يستدعي `super.cost()`:

```java
public class DarkRoast extends Beverage {
    public DarkRoast() { description = "Most Excellent Dark Roast"; }
    public double cost() { return 1.99 + super.cost(); }
}
```

**مشاكلها (من النص):**
1. تغيّر أسعار الإضافات **يجبرنا على تعديل كود موجود**.
2. إضافة جديدة ← methods جديدة + **تعديل `cost()` في الـ superclass**.
3. مشروبات جديدة (شاي مثلج؟) **سترث** methods مثل `hasWhip()` حتى لو لم تناسبها.
4. ماذا لو طلب الزبون **double mocha**؟ boolean لا يعدّ.

> هذا هو مثال "Decorator - Problem" في `Design-Patterns.pdf` سلايد 38.

## 2. الوراثة مقابل الـ Composition (حوار Guru و Student)

- الوراثة (subclassing) تحدد السلوك **statically at compile time**، وكل الـ subclasses ترث نفس السلوك.
- الـ **composition و delegation** تسمح بإضافة سلوك **dynamically at runtime**، حتى مسؤوليات لم يفكر فيها مصمم الـ superclass، **دون لمس كوده**.
- النتيجة: نضيف وظائف **بكتابة كود جديد بدل تعديل كود موجود**، فتقل الأخطاء والآثار الجانبية.

## 3. Open-Closed Principle 🔥

> **"Classes should be open for extension, but closed for modification."**

- **Open:** أضف سلوكاً جديداً عبر الامتداد (extension) متى تغيرت المتطلبات.
- **Closed:** الكود المختبر والخالي من الأخطاء **لا يُعدَّل**.
- الهدف: تصاميم **resilient to change** ومرنة لاستيعاب متطلبات جديدة.

**أسئلة وأجوبة من النص:**
- *أليس هذا متناقضاً؟* لا. هناك تقنيات OO تسمح بالامتداد دون تعديل، مثل Observer (إضافة observers دون تعديل الـ Subject) و Decorator.
- *هل أطبقه في كل مكان؟* **لا.** تطبيقه في كل مكان *"wasteful and unnecessary"*، لأنه يضيف **مستويات abstraction** فيزيد التعقيد. طبّقه فقط في **المناطق الأكثر احتمالاً للتغير**.
- *كيف أعرف هذه المناطق؟* بالخبرة وبمعرفة مجال العمل (domain).

> ربط: نفس المبدأ يظهر في `Design-Patterns.pdf` سلايد 36 مع الـ Decorator.

## 4. فكرة الـ Decorator

نبدأ بالمشروب ثم **"نزيّنه" (decorate)** بالإضافات **وقت التشغيل**. مثال: DarkRoast مع Mocha و Whip:
1. أنشئ `DarkRoast`.
2. غلّفه (wrap) بـ `Mocha`.
3. غلّفه بـ `Whip`.
4. استدعِ `cost()` على الغلاف الخارجي، واعتمد على **delegation** لجمع الأسعار.

**ما نعرفه عن الـ Decorators (نص الكتاب):**
- للـ decorator **نفس الـ supertype** للكائن الذي يزيّنه.
- يمكن تغليف كائن **بـ decorator واحد أو أكثر**.
- لأن النوع واحد، **يمكن تمرير الكائن المزيَّن مكان الأصلي**.
- الـ decorator يضيف سلوكه **قبل و/أو بعد** تفويض العمل للكائن الذي يغلفه.
- التزيين ممكن **في أي وقت، dynamically at runtime**، وبأي عدد.

## 5. التعريف

> **"The Decorator Pattern attaches additional responsibilities to an object dynamically. Decorators provide a flexible alternative to subclassing for extending functionality."**

التصنيف: **Structural** (حسب `Design-Patterns.pdf` سلايد 66).

## 6. البنية والكود

> الـ class diagram ضاع من الملف النصي. البنية التالية من `Design-Patterns.pdf` سلايد 37 و 39.

| الدور | في المثال |
|---|---|
| **Component** (abstract) | `Beverage` |
| **ConcreteComponent** | `Espresso`, `HouseBlend`, `DarkRoast`, `Decaf` |
| **Decorator** (abstract) | `CondimentDecorator extends Beverage` |
| **ConcreteDecorator** | `Mocha`, `Soy`, `Whip`، كل منها يحمل `Beverage beverage` |

```java
public abstract class Beverage {
    String description = "Unknown Beverage";
    public String getDescription() { return description; }
    public abstract double cost();
}

public abstract class CondimentDecorator extends Beverage {
    Beverage beverage;
    public abstract String getDescription();
}

public class Espresso extends Beverage {
    public Espresso() { description = "Espresso"; }
    public double cost() { return 1.99; }
}

public class Mocha extends CondimentDecorator {
    public Mocha(Beverage beverage) { this.beverage = beverage; }
    public String getDescription() { return beverage.getDescription() + ", Mocha"; }
    public double cost() { return .20 + beverage.cost(); }   // سلوكه + delegation
}
```

### 🔥 الوراثة هنا لماذا؟ (حوار Mary و Sue)
`CondimentDecorator extends Beverage` تبدو وراثة، لكن:
- الوراثة هنا **لمطابقة النوع (type matching) فقط، وليس للحصول على السلوك**.
- **السلوك يأتي من الـ composition**: تركيب الـ decorators مع المكونات الأساسية ومع decorators أخرى.
- لماذا abstract class وليس interface؟ لأن Starbuzz كان عندها `Beverage` abstract أصلاً، **ونحن نتجنب تعديل كود موجود**. في Java يمكن استخدام interface.

## 7. التشغيل

```java
Beverage beverage = new Espresso();                // Espresso $1.99

Beverage beverage2 = new DarkRoast();
beverage2 = new Mocha(beverage2);
beverage2 = new Mocha(beverage2);                  // double mocha!
beverage2 = new Whip(beverage2);                   // Dark Roast Coffee, Mocha, Mocha, Whip $1.49

Beverage beverage3 = new HouseBlend();
beverage3 = new Soy(beverage3);
beverage3 = new Mocha(beverage3);
beverage3 = new Whip(beverage3);                   // House Blend Coffee, Soy, Mocha, Whip $1.34
```

> ⚠️ سعر DarkRoast هنا 0.99 (لأن 0.99 + 0.20 + 0.20 + 0.10 = 1.49)، بينما في مثال "المشكلة" كان 1.99. الأسعار تختلف بين أجزاء الفصل.

### تتبّع استدعاء `cost()`: "double mocha soy latte with whip"
**Whip ← Mocha ← Mocha ← Soy ← HouseBlend**
1. `cost()` على الغلاف الخارجي **Whip**، الذي يستدعي Mocha، ثم Mocha الثانية، ثم Soy، ثم HouseBlend.
2. HouseBlend يرجع **0.89**، ثم تُجمع القيم في طريق العودة: Soy **+0.15**، Mocha **+0.20**، Mocha **+0.20**، Whip **+0.10**.
3. **المجموع = $1.54**.

## 8. التمرين الإضافي: الأحجام (Sizes)

أُضيفت أحجام tall و grande و venti، وسعر الإضافة يتغير حسب الحجم (Soy: 10¢ / 15¢ / 20¢). الحل:
- `CondimentDecorator` يضيف `getSize()` التي ترجع `beverage.getSize()`، فينتقل الحجم حتى المشروب الأساسي.
- كل decorator يحسب سعره حسب الحجم:

```java
public double cost() {
    double cost = beverage.cost();
    if (beverage.getSize() == Size.TALL)        cost += .10;
    else if (beverage.getSize() == Size.GRANDE) cost += .15;
    else if (beverage.getSize() == Size.VENTI)  cost += .20;
    return cost;
}
```

## 9. الإيجابيات والسلبيات (من `Design-Patterns.pdf` سلايد 40)

- ✅ يمدّ وظائف الكلاس **at runtime**، ويبني أنظمة مرنة، ويعمل بشكل ممتاز إذا كُتب الكود **ضد الـ abstract component type**.
- ❌ مشاكل إذا كان هناك كود **يعتمد على النوع الملموس (concrete type)** للمكوّن، لأن الكائن الخارجي صار Whip وليس DarkRoast.

## أسئلة متوقعة

1. لماذا يرث `CondimentDecorator` من `Beverage` رغم أن الـ pattern يعتمد على الـ composition؟
2. اذكر ثلاث مشاكل لحل الـ booleans في الـ superclass.
3. عرّف الـ Open-Closed Principle. هل يجب تطبيقه في كل مكان؟ لماذا؟
4. تتبّع `cost()` لـ HouseBlend + Soy + Mocha + Mocha + Whip.
5. ما الفرق بين إضافة السلوك عبر الوراثة وعبر الـ Decorator (compile time مقابل runtime)؟
6. ما عيب الـ Decorator حسب السلايدات؟
