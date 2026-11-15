# ملاحظات Singleton Pattern (فصل الكتاب)

> المصدر: `01-Lectures/Singleton-Pattern.md`، وهو نص الفصل 5 من Head First Design Patterns. الـ class diagram وكود الـ eager instantiation **ضاعا عند التحويل إلى نص**، فأكملتهما وأشرت إلى ذلك. يكمّل هذا الملف `Singleton-Demo-Notes.md` (السلايدات).

## 1. لماذا Singleton؟

**كائنات نحتاج منها نسخة واحدة:** thread pools، caches، dialog boxes، الإعدادات والـ registry، الـ logging، device drivers (طابعات، كروت شاشة). أكثر من نسخة يسبب: **incorrect behavior، overuse of resources، inconsistent results**.

**لماذا لا نستخدم global variable (static)؟**
1. المتغير العام يُنشأ **عند بدء التطبيق** حتى لو لم يُستخدم أبداً، وهذا هدر إذا كان الكائن **resource intensive**. أما Singleton فينشئ الكائن **فقط عند الحاجة (lazy)**.
2. المتغير العام يعطي **global access** لكنه **لا يضمن نسخة واحدة**. Singleton يضمن الاثنين.
3. المتغيرات العامة **تلوّث الـ namespace** بمراجع كثيرة لكائنات صغيرة.

## 2. The Little Singleton: الوصول إلى الحل خطوة بخطوة

1. `new MyObject()` يمكن استدعاؤه **أي عدد من المرات** ما دام الكلاس public.
2. `private MyClass() {}` ← **لا أحد من الخارج يستطيع الإنشاء**، فقط كود MyClass نفسه.
3. لكن لاستدعاء الـ constructor من داخل الكلاس أحتاج object... **مشكلة الدجاجة والبيضة**.
4. الحل: **static method**، وهي **class method** تُستدعى باسم الكلاس دون object: `MyClass.getInstance()`.
5. نجمع الاثنين، ونجعل الـ method تنشئ **نسخة واحدة فقط**.

## 3. الـ Implementation الكلاسيكي

```java
public class Singleton {
    private static Singleton uniqueInstance;   // static: يخزّن النسخة الوحيدة

    private Singleton() {}                     // private: فقط Singleton ينشئ نفسه

    public static Singleton getInstance() {    // نقطة الوصول العامة
        if (uniqueInstance == null) {
            uniqueInstance = new Singleton();  // تُنشأ أول مرة فقط
        }
        return uniqueInstance;
    }
    // other useful instance variables and methods
}
```

- إذا لم نحتج النسخة أبداً، فلن تُنشأ أبداً: **lazy instantiation**.
- ⚠️ الكتاب يحذّر: *"don't blindly type in this code"*، فله مشاكل مع الـ threads.

**التعريف:**
> *"The Singleton Pattern ensures a class has only one instance, and provides a global point of access to it."*
> الكلاس **يدير نسخته الوحيدة بنفسه** ويمنع أي كلاس آخر من إنشاء نسخة.

**الـ class diagram** (ضاع من النص، وهو نفسه في `Singleton-Demo.pdf` سلايد 10): كلاس واحد فقط، وهو **أبسط class diagram بين كل الـ patterns**:
`static uniqueInstance` + `private Singleton()` + `static getInstance()`

## 4. مثال Chocolate Boiler

`ChocolateBoiler` فيه `empty` و `boiled`، ودوال `fill()` و `drain()` و `boil()` تتحقق من الحالة لتمنع الكوارث: تفريغ خليط لم يغلِ، أو ملء غلاية ممتلئة، أو تسخين غلاية فارغة.

- **نسختان من الكائن** = حالتان منفصلتان لنفس الغلاية الحقيقية، فتنهار كل التحققات.
- الحل: تحويله إلى Singleton (constructor private + `uniqueInstance` + `getInstance()`).
- **ثم المفاجأة:** بعد إضافة **threads**، بدأت `fill()` تملأ غلاية تغلي أصلاً، فانسكب **500 جالون**.

## 5. مشكلة الـ Multithreading 🔥

خيطان يدخلان `getInstance()` في نفس اللحظة، وكلاهما يجد `uniqueInstance == null`، **فينشئ كل منهما نسخة**.

### الحلول الثلاثة

| الحل | الكود | متى نستخدمه | العيب |
|---|---|---|---|
| **1. synchronized method** | `public static synchronized Singleton getInstance()` | إذا كان أداء `getInstance()` غير حرج | **مكلف**: قد يبطئ الأداء **100 مرة**، والمزامنة لا نحتاجها إلا **أول مرة فقط** |
| **2. Eager instantiation** | `private static Singleton uniqueInstance = new Singleton();` *(الكود ضاع من النص، وهذه صيغته)* | إذا كان التطبيق **دائماً** ينشئ النسخة ويستخدمها، أو تكلفتها بسيطة | لا lazy: تُنشأ حتى لو لم تُستخدم |
| **3. Double-checked locking** | `volatile` + `synchronized` block مع فحص مزدوج | إذا كان **الأداء مهماً** | معقد، و**لا يعمل في Java 1.4 وما قبلها** |

**في الحل 2:** الـ **JVM تنشئ النسخة عند تحميل الكلاس**، وتضمن وجودها قبل أن يصل أي thread إلى المتغير.

**الحل 3 بالتفصيل:**
```java
public class Singleton {
    private volatile static Singleton uniqueInstance;
    private Singleton() {}
    public static Singleton getInstance() {
        if (uniqueInstance == null) {                 // فحص 1: بدون قفل
            synchronized (Singleton.class) {          // قفل أول مرة فقط
                if (uniqueInstance == null) {         // فحص 2: داخل القفل
                    uniqueInstance = new Singleton();
                }
            }
        }
        return uniqueInstance;
    }
}
```
- **لماذا فحصان؟** الأول يتجنب القفل بعد إنشاء النسخة (السرعة). الثاني يمنع خيطاً كان ينتظر عند القفل من إنشاء نسخة ثانية.
- **`volatile`** يضمن أن كل الخيوط تتعامل مع `uniqueInstance` بشكل صحيح أثناء تهيئته (راجع تعريفه في `Singleton-Demo.pdf` سلايد 11).

**حل الكتاب لـ Chocolate Boiler:**
- **synchronized:** خيار جيد، لأنه مضمون ولا توجد مشكلة أداء.
- **eager:** يعمل أيضاً، لأننا سننشئ الغلاية دائماً، لكنه أقل وضوحاً لمن يعرف الـ pattern القياسي.
- **double-checked locking:** **overkill**، لأنه لا توجد مشكلة أداء، ويحتاج Java 5 على الأقل.

## 6. أسئلة وأجوبة الكتاب (Q&A)

| السؤال | الجواب المختصر |
|---|---|
| كلاس كل methods ومتغيراته static، هل هو مثل Singleton؟ | نعم إذا كان بسيطاً بلا تهيئة معقدة، لكن ترتيب الـ static initialization في Java قد يسبب **bugs خفية**. الأفضل البقاء في عالم الـ objects |
| **Class loaders**؟ | كل class loader له namespace. **عدة class loaders = عدة نسخ**. الحل: حدّد الـ class loader بنفسك |
| **Reflection و serialization**؟ | يمكن أن تكسر الـ Singleton أيضاً |
| هل يخالف **loose coupling**؟ | **نعم**، وهذا نقد شائع: كل من يعتمد عليه **tightly coupled** به، وتغييره يغيّر كل ما يتصل به |
| هل يخالف **Single Responsibility Principle**؟ | **نعم**: مسؤول عن إدارة نسخته **وعن** وظيفته الأساسية. لكنه يبسّط التصميم وهو منتشر |
| هل يمكن **وراثة** Singleton؟ | صعب: الـ constructor private. إذا جعلته public/protected **لم يعد Singleton**، وكل الـ subclasses **تتشارك نفس المتغير static**. وإن كان عندك Singletons كثيرة فراجع تصميمك: **"meant to be used sparingly"** |

## 7. الحل الأبسط: enum

```java
public enum Singleton {
    UNIQUE_INSTANCE;
    // more useful fields here
}
Singleton singleton = Singleton.UNIQUE_INSTANCE;
```

يحل مشاكل **الـ synchronization والـ class loading والـ reflection والـ serialization** كلها. لماذا تعلمنا الطريقة الطويلة إذن؟ لنفهم كيف يعمل، ولسؤال المقابلة الشهير: *"How do you implement a Singleton without using enum?"*

## 8. الخلاصة (Bullet Points الكتاب)

- يضمن **at most one instance** ويوفّر **global access point**.
- في Java: **private constructor + static method + static variable**.
- اختر الـ implementation حسب قيود الأداء والموارد، و**اعتبر كل التطبيقات multithreaded**.
- double-checked locking **غير آمن قبل Java 5**.
- احذر من **multiple class loaders**.
- يمكن استخدام **enum** لتبسيط الـ implementation.

## أسئلة متوقعة

1. لماذا الـ constructor **private**، ولماذا `getInstance()` **static**؟
2. ما الفرق بين **lazy** و **eager** instantiation؟ ومتى نستخدم كلاً منهما؟
3. كيف ينكسر الـ Singleton الكلاسيكي مع الـ threads؟ اذكر الحلول الثلاثة وعيب كل منها.
4. لماذا يوجد **فحصان** في double-checked locking؟ وما دور `volatile`؟
5. ما الفرق بين Singleton و global variable؟
6. اذكر مبدأين قد يخالفهما Singleton.
7. لماذا يصعب عمل subclass من Singleton؟
