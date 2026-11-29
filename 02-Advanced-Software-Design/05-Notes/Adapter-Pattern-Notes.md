# ملاحظات Adapter Pattern (فصل الكتاب)

> المصدر: `01-Lectures/Adapter-Pattern.pdf` (19 صفحة، صفحات الكتاب 237–255، من Head First Design Patterns الفصل 7). الملف **يغطي Adapter فقط ولا يشمل Facade**، رغم أن عنوان الفصل يذكرهما. ملخص Adapter و Façade في سلايدات `Design-Patterns.pdf` سلايد 52–56 و 46–51.
> ✍️ **الملف عليه تظليل أصفر وخطوط تحتية** على بعض الجمل، على الأرجح هي ما ركّز عليه الدكتور. ذكرتها أدناه تحت عنوان "المظلَّل".

## 1. الفكرة: Adapters في العالم الحقيقي 🔌

مثال **محوّل الكهرباء:** لابتوب أمريكي يريد التوصيل في مقبس بريطاني.
- المقبس البريطاني يعرض **interface** للحصول على الطاقة، واللابتوب يتوقع **interface آخر**.
- المحوّل **يقع بينهما** ويحوّل الـ interface من شكل إلى آخر.
- بعض المحوّلات بسيطة (تغيّر شكل المقبس فقط)، وبعضها أعقد (يرفع أو يخفض الجهد).

> **المظلَّل:** *"The adapter changes the interface of the outlet into one that your laptop expects."* و*"OO adapters take an interface and adapt it to one that a client is expecting."*

## 2. المشكلة في البرمجيات

نظام قائم يحتاج استخدام **مكتبة من vendor جديد**، لكن **الـ interface عندهم مختلف** عمّا كتبنا الكود ضده.
- **لا نريد** تعديل كودنا الحالي، **ولا نستطيع** تعديل كود الـ vendor.
- **الحل:** نكتب **كلاساً (Adapter)** يطبّق الـ interface الذي يتوقعه نظامنا، ويتحدث مع الـ vendor class ليخدم الطلبات.

```
Your Existing System  ──►  Adapter  ──►  Vendor Class
      (لا تغيير)         (كود جديد)      (لا تغيير)
```
> **المظلَّل:** *"The adapter acts as the middleman by receiving requests from the client and converting them into requests that make sense on the vendor classes."*

## 3. المثال: Duck و Turkey 🦆🦃

```java
public interface Duck   { void quack(); void fly(); }
public interface Turkey { void gobble(); void fly(); }     // الديك الرومي: يقاقي gobble ويطير مسافات قصيرة

public class MallardDuck implements Duck {
    public void quack() { System.out.println("Quack"); }
    public void fly()   { System.out.println("I'm flying"); }
}
public class WildTurkey implements Turkey {
    public void gobble() { System.out.println("Gobble gobble"); }
    public void fly()    { System.out.println("I'm flying a short distance"); }
}
```

**السيناريو:** عندك نقص في كائنات `Duck` وتريد **استخدام `Turkey` مكانها**. لا يمكن مباشرة لأن الـ interface مختلف ← نكتب Adapter:

```java
public class TurkeyAdapter implements Duck {        // 1) يطبّق الـ interface الذي يتوقعه الـ client
    Turkey turkey;                                  // 2) مرجع للكائن المُكيَّف (adaptee)

    public TurkeyAdapter(Turkey turkey) {           //    يُمرَّر عبر الـ constructor
        this.turkey = turkey;
    }
    public void quack() { turkey.gobble(); }        // 3) ترجمة بسيطة: quack ← gobble

    public void fly() {                             // fly موجودة في الاثنين، لكن الديك الرومي
        for (int i = 0; i < 5; i++) {               // يطير مسافات قصيرة ← نستدعيها 5 مرات
            turkey.fly();                           // لتعويض الفرق
        }
    }
}
```
> **المظلَّل:** *"First, you need to implement the interface of the type you're adapting to."* و*"we need to get a reference to the object that we are adapting."*

### الاختبار
```java
Duck duck = new MallardDuck();
Turkey turkey = new WildTurkey();
Duck turkeyAdapter = new TurkeyAdapter(turkey);     // الديك الرومي يبدو كـ Duck

testDuck(duck);             // Quack / I'm flying
testDuck(turkeyAdapter);    // Gobble gobble / I'm flying a short distance ×5

static void testDuck(Duck duck) { duck.quack(); duck.fly(); }
```
**النتيجة:** دالة `testDuck()` **لا تعرف أبداً** أنها تتعامل مع ديك رومي متنكّر في صورة بطة.

## 4. أدوار الـ Pattern 🔥

| الدور | في مثال Turkey | في مثال المقبس |
|---|---|---|
| **Client** | `testDuck()` | اللابتوب |
| **Target interface** | `Duck` | ما يتوقعه الـ client |
| **Adapter** | `TurkeyAdapter` | محوّل الكهرباء |
| **Adaptee** | `Turkey` / `WildTurkey` | المقبس البريطاني |

**كيف يستخدم الـ Client الـ Adapter (3 خطوات):**
1. الـ client يرسل طلباً إلى الـ adapter **عبر الـ target interface**.
2. الـ adapter **يترجم الطلب** إلى استدعاء أو أكثر على الـ adaptee **عبر الـ adaptee interface**.
3. الـ client يستلم النتيجة **ولا يعرف أن هناك adapter** يترجم.

> **المظلَّل/الملاحظة:** *"The Client and Adaptee are **decoupled**: neither knows about the other."*

## 5. 🔥 التعريف

> **"The Adapter Pattern converts the interface of a class into another interface the clients expect. Adapter lets classes work together that couldn't otherwise because of incompatible interfaces."**

(مطابق لتعريف `Design-Patterns.pdf` سلايد 52.)

**المظلَّل:** هذا الـ pattern يسمح باستخدام **client له interface غير متوافق** عبر Adapter يقوم بالتحويل، وهذا **يفصل (decouple) الـ client عن الـ interface المنفَّذ**. وإذا توقعنا أن الـ interface سيتغير مع الزمن، فالـ adapter **يغلّف هذا التغيير** فلا نضطر لتعديل الـ client.

### الـ Class Diagram (Object Adapter)
```
Client ───► «interface» Target
                 + request()
                     ▲  (implements)
                  Adapter ───────► Adaptee
                 + request()        + specificRequest()
              (composed with Adaptee: كل الطلبات تُفوَّض إلى الـ Adaptee)
```
مطابق لـ `Design-Patterns.pdf` سلايد 53.

### المبادئ التي يطبّقها (المظلَّل) 🔑
- **Object composition** لتغليف الـ adaptee بـ interface مختلف. **ميزة إضافية:** نستطيع استخدام الـ adapter مع **أي subclass من الـ adaptee**.
- يربط الـ client **بـ interface لا بـ implementation**: يمكن استخدام **عدة adapters** كل منها يحوّل مجموعة classes مختلفة، أو **إضافة implementations جديدة لاحقاً** طالما تلتزم بالـ Target interface.

## 6. Object Adapter مقابل Class Adapter 🔥

| | **Object Adapter** | **Class Adapter** |
|---|---|---|
| **كيف يكيّف؟** | **Composition**: يمرّر الطلبات إلى الـ Adaptee | **Inheritance**: يرث من **Target و Adaptee معاً** |
| **في Java** | ✅ ممكن (هو ما شرحه الفصل) | ❌ **غير ممكن**، لأنه يحتاج **multiple inheritance** |
| **المرونة** | يكيّف الـ Adaptee **وأي subclass منه** | مرتبط بـ **adaptee class واحد محدد** |
| **إعادة التنفيذ** | يكتب كوداً صغيراً للتفويض | **لا يعيد تنفيذ** كل الـ adaptee، ويستطيع **override** سلوكه |
| **الكفاءة** | كائنان (adapter + adaptee) | كائن واحد فقط |
| **أمثلة** | | لغات تدعم multiple inheritance |

> **المظلَّل:** *"There are actually two kinds of adapters: object adapters and class adapters."* و*"The only difference is that with a class adapter we subclass the Target and the Adaptee, while with an object adapter we use composition to pass requests to an Adaptee."*

**حوار Fireside (Object Adapter ضد Class Adapter):**
- Object: *"أستخدم composition، فأكيّف الـ adaptee **وأي subclass منه**."* ونحن نفضّل **composition على inheritance**.
- Class: *"أنا ملتزم بكلاس واحد، لكن **لا أحتاج لإعادة تنفيذ كل الـ adaptee** وأستطيع override سلوكه، وأنا كائن واحد أكفأ."*

## 7. مثال حقيقي: Enumeration ← Iterator 🔥

**الخلفية:** الـ collections القديمة في Java (`Vector`, `Stack`, `Hashtable`) فيها `elements()` التي ترجع **`Enumeration`**. أما الحديثة فتستخدم **`Iterator`** (وتضيف `remove`).

| Target (`Iterator`) | Adaptee (`Enumeration`) |
|---|---|
| `hasNext()` | `hasMoreElements()` |
| `next()` | `nextElement()` |
| `remove()` | ❌ **لا يوجد مقابل** (Enumeration للقراءة فقط) |

**المشكلة:** كود قديم يعرض `Enumeration` ونريد أن يستخدم كودنا الجديد **Iterator فقط** ← نبني adapter.

```java
public class EnumerationIterator implements Iterator<Object> {   // يطبّق الـ Target
    Enumeration<?> enumeration;                                   // الـ Adaptee (composition)

    public EnumerationIterator(Enumeration<?> enumeration) {
        this.enumeration = enumeration;
    }
    public boolean hasNext() { return enumeration.hasMoreElements(); }   // تفويض مباشر
    public Object  next()    { return enumeration.nextElement(); }       // تفويض مباشر

    public void remove() {
        throw new UnsupportedOperationException();                // لا نستطيع دعمه
    }
}
```

**الدرس (المظلَّل):** *"There's no way to implement a fully functioning `remove()` on the adapter. The best we can do is **throw a runtime exception**."* مصممو `Iterator` توقعوا هذا فجعلوا `remove()` تدعم `UnsupportedOperationException`.

> **هذه حالة الـ adapter فيها غير مثالي:** على الـ client **الانتباه لاحتمال الاستثناء**، وعلى الـ adapter أن يكون **موثّقاً جيداً**، وهذا *"حل معقول تماماً"*.

## 8. Q&A من الكتاب

| السؤال | الجواب |
|---|---|
| **كم "تكييف" يحتاج الـ adapter؟** لو الـ target interface كبيرة فالعمل كثير؟ | نعم، حجم العمل **يتناسب مع حجم الـ target interface**. لكن البدائل أسوأ: تعديل كل استدعاءات الـ client، أو **كلاس واحد يغلّف كل التغييرات**. |
| **هل يغلّف الـ adapter كلاساً واحداً دائماً؟** | لا. قد يحمل **adaptee أو أكثر** لتنفيذ الـ target interface. (وهذا يرتبط بـ **Facade**.) |
| **أجزاء قديمة وجديدة تتوقع واجهتين مختلفتين؟** | نصنع **Two Way Adapter**: يطبّق **الـ interface القديمة والجديدة معاً**، فيعمل كأي منهما. |

## 9. 🔥 Decorator مقابل Adapter (Fireside Chat)

| | **Decorator** | **Adapter** |
|---|---|---|
| **الهدف (intent)** | **إضافة مسؤوليات / سلوك جديد** للكائن | **تحويل الـ interface** |
| **هل يغيّر الـ interface؟** | **لا** | **نعم، دائماً** |
| **كلاهما** | يغلّف (wrap) كائناً | يغلّف كائناً |
| **قول كل منهما** | *"Adapters are just fancy decorators"* | *"A decorator is like an adapter that doesn't change the interface"* |

> **الخلاصة:** *"We seem to look somewhat similar on paper, but clearly we are **miles apart in our intent**."*

**سؤال Brain Power:** بعض محوّلات الكهرباء تضيف **حماية من الارتفاع المفاجئ للجهد ومصابيح بيان**. أي pattern نستخدم لإضافة هذه المزايا؟ ← **Decorator** (إضافة سلوك جديد، وليس تحويل interface).

## 10. تمارين الكتاب (غير محلولة في الملف)

1. **DuckAdapter** (يحوّل Duck إلى Turkey): كيف تتعامل مع `fly()` علماً أن البط يطير مسافة أطول؟ *(حل الكتاب في آخر الفصل، وهو غير موجود في هذا الملف.)*
2. **Iterator ← Enumeration:** اكتب adapter عكسي واختبره بـ `ArrayList`.

## 11. ربط مع سلايدات الدكتور (`Design-Patterns.pdf`)

| | السلايد |
|---|---|
| التعريف | سلايد 52 |
| الـ class diagram | سلايد 53 (`Client` ← `«interface» Target` ← `Adapter` ← composed with `Adaptee`) |
| المشكلة والحل | سلايد 54–55 (`SquarePeg` / `RoundPeg` / `PegAdapter`) |
| Pros | يزيد code reuse، يغلّف تغيير الـ interface، **يتعامل مع legacy code** |
| Cons | يزيد التعقيد إذا كثرت التغييرات |
| التصنيف | **Structural** (سلايد 69) |
| المطابقة (سلايد 57–61) | *Adapter ← "Wraps an object and provides a (different) interface to it"* |

## أسئلة متوقعة

1. عرّف **Adapter Pattern**، وحدّد أدواره الأربعة (Client, Target, Adapter, Adaptee) في مثال Turkey.
2. اكتب `TurkeyAdapter`، ولماذا تُستدعى `turkey.fly()` **خمس مرات**؟
3. ما الفرق بين **Object Adapter** و **Class Adapter**؟ ولماذا الثاني **غير ممكن في Java**؟
4. اشرح مثال **Enumeration ← Iterator**، وماذا تفعل بدالة `remove()`؟ ولماذا الحل مقبول رغم عدم كماله؟
5. ما الفرق بين **Adapter** و **Decorator**؟ (الهدف والـ interface)
6. ما هو **Two Way Adapter**؟
7. ما الذي يفصله الـ Adapter عن بعضه (decoupling)؟
8. أي pattern نستخدم لإضافة حماية الجهد في محوّل كهرباء؟ لماذا؟
