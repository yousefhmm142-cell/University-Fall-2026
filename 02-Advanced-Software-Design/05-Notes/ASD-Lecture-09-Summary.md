# ملخص ASD_Lecture 9 — Singleton Pattern (1): المشكلة والفكرة

> المصدر: تفريغ المحاضرة (`01-Lectures/Transcripts/ASD-Lecture-09.md`) + `Singleton-Demo.pdf` + `Singleton-Pattern.md` + `Design-Patterns.pdf` سلايد 25–30. لتفاصيل أعمق انظر `Singleton-Demo-Notes.md` و `Singleton-Pattern-Notes.md`.

## 1. مراجعة سريعة (Observer)

عندما يكون عندك class مسؤول عن **data** وclasses أخرى تعتمد عليه، نستخدم Observer: **interface للـ Subject وinterface للـ Observer**، مع دالة `update` وآلية **التسجيل (register)**.

## 2. الفكرة: Singleton Pattern

### الوضع المعتاد وما يختلف اليوم
- المعتاد: نصنع class لننشئ منه **عدة objects** كلما احتجنا.
- اليوم: في سيناريوهات نحتاج **نسخة واحدة فقط**. الدكتور: *"تخيل أنك تبني class كاملاً لتنشئ منه object واحداً!"*

### أمثلة الدكتور

| الكائن | لماذا نسخة واحدة؟ |
|---|---|
| **Registry / preference settings** | هل يُعقل أن ننشئ object جديداً من الإعدادات كل مرة؟ |
| **Logging** | ننشئ object واحداً للـ logging ونستخدمه كلما احتجنا، ولا ننشئ جديداً لكل عملية. |
| **Device driver (الطابعة)** 🖨️ | طابعة مشتركة بين عدة مدرسين. لو كل مدرس أنشأ object منها: أحدهم يطبع وآخر يلغي وثالث يطفئها، فيحدث **تعارض**. |

**الحل في مثال الطابعة:** كل مدرس **يطلب** الـ object. إن لم يكن موجوداً يُنشأ ويُستخدم، وإن كان موجوداً يُعطى **نفس النسخة**، وإذا كانت مشغولة بطباعة **ينتظر** حتى تنتهي.

### المشاكل عند وجود أكثر من نسخة (من السلايد)
1. **Incorrect program behavior** (سلوك خاطئ): مثال الطابعة، تطبع من هنا وهناك ويوقفها غيرك.
2. **Overuse of resources** (هدر الموارد): memory أو CPU تُستهلك دون حاجة، فقط لأننا استطعنا إنشاء أكثر من object.
3. **Inconsistent results** (نتائج غير متسقة).

### التعريف 🔥
> **"The Singleton Pattern ensures a class has only one instance, and provides a global point of access to it."**

- *"There is power in ONE"*: كل أجزاء التطبيق تستخدم **نفس الـ object**، فلا تتعارض إعداداته.
- كلما احتجت النسخة **اطلبها من الـ class نفسه**، فيعيد لك النسخة الوحيدة الموجودة، ولا يُنشأ object ثانٍ.
- **التصنيف: Creational** (يتعلق بإنشاء الـ objects). والدكتور يوصيك أن تراجع كل pattern تعلمته وتعرف **لأي عائلة (Creational / Structural / Behavioral)** ينتمي.

## 3. مثال Counter (الذي في سلايدات Singleton Demo) 🔥

```csharp
public class Counter {
    public int count = 0;
    public void AddOne() { count++; }
}

Counter objA = new Counter();   // count = 0
objA.AddOne();                  // objA.count = 1

Counter objB = new Counter();   // كائن جديد: count = 0 !!
objB.AddOne();                  // objB.count = 1
```

**المشاكل التي طلب الدكتور أن نكتشفها (سؤال امتحان):**
1. **Incorrect behavior:** الـ Counter هدفه العدّ. استدعينا `AddOne()` مرتين، ومع ذلك كل object يطبع `1`، والمفروض **2**.
2. **Waste of resources:** في الذاكرة **object A و object B**، وكل `new` يضيف object جديداً **دون فائدة**.
3. المطلوب: عند `new` الثاني يجب أن نحصل على **نفس الـ object** (objA)، فيصبح `count = 2`.

> هذه مشكلة سبق أن تعرضت لها: أنشأت أكثر من object دون حاجة، وهذا ما يعالجه **Singleton**.

## 4. الوصول إلى الحل: "The Little Singleton" (حوار الكتاب)

**السؤال:** كيف نمنع إنشاء أكثر من object؟

| الخطوة | الفكرة |
|---|---|
| 1 | `new MyObject()` يمكن استدعاؤه **أي عدد من المرات** ما دام الكلاس **public**. |
| 2 | إذا لم يكن public (package-private) فيستطيع إنشاءه فقط الكلاسات **في نفس الـ package**، وبرضو أكثر من مرة. |
| 3 | 🔑 **الـ constructor هو الذي يُستدعى عند `new`**. إذا جعلناه **private** لن يستطيع أحد من الخارج الإنشاء، فقط كود الكلاس نفسه. |
| 4 | لكن كيف نستدعي الكود من داخل الكلاس بدون object؟ **مشكلة الدجاجة والبيضة**. |
| 5 | الحل: **`static` method** نستدعيها **باسم الكلاس**: `MyClass.getInstance()` دون object. |

```java
public class MyClass {
    private MyClass() {}                         // لا new من الخارج
    public static MyClass getInstance() {        // الوصول عبر اسم الكلاس
        return new MyClass();                    // ← لا تزال تنشئ نسخة جديدة كل مرة!
    }
}
```

> ⚠️ **لاحظ (قالها الدكتور): "لغاية الآن لم نحل المشكلة"**: `getInstance()` هنا لا تزال تنشئ object جديداً في كل استدعاء. فنحتاج خطوة أخيرة: **تخزين النسخة والتحقق منها**.

## 5. الحل الكلاسيكي 🔥

```java
public class Singleton {
    private static Singleton uniqueInstance;        // يخزّن النسخة الوحيدة

    private Singleton() {}                          // constructor private

    public static Singleton getInstance() {
        if (uniqueInstance == null) {               // لم تُنشأ بعد؟
            uniqueInstance = new Singleton();       // أنشئها مرة واحدة
        }
        return uniqueInstance;                      // أعد النسخة الوحيدة
    }
}
```

**كيف نقرؤه (شرح الدكتور):**
- `getInstance()` **public** و **static**، لنصل إليها **باسم الكلاس**.
- تفحص `uniqueInstance`: إن كان `null` فلم يُنشأ أي object، فننشئ ونخزّن. وإلا **نرجع النسخة الموجودة**.
- فلا يمكن إنشاء أكثر من object أبداً.

**تحذير امتحاني من الدكتور 🚨:**
> *"لو وجدت في الاختبار أحدكم جعل الـ constructor الخاص بـ Singleton **public**، فهل حُلّت المشكلة؟ **لا، لا، لا!** لأنني أستطيع إنشاء عدة objects من الكلاس دون أي مشكلة."*

أي أن **الـ constructor الـ private هو أساس الـ Singleton**.

## 6. الـ UML (من سلايدات Singleton Demo)

```
Singleton
 - uniqueInstance : Singleton
 - Singleton()
 + getInstance() : Singleton
```
كلاس واحد فقط، وهو **أبسط class diagram بين كل الـ patterns**.

## 7. متى نستخدم Singleton؟

الدكتور: هذا يرجع إليك **كمبرمج أو designer** عندما **تحلل النظام**: إذا اكتشفت أن هذا الـ class **لو كان منه أكثر من object فسيحدث خطأ**، فعليك تطبيق Singleton عليه، ليصل **كل من يحتاج النسخة** إلى نفس الموجودة.

> *"The Singleton is the simplest in terms of its class diagram"* لكنه *"يحتاج تفكيراً عميقاً في الـ implementation"* (الجزء القادم: مشاكل الـ multithreading).

## 8. المحاضرة القادمة

متابعة Singleton، وعلى الأغلب **مشكلة الـ Multithreading وحلولها** (synchronized و eager و double-checked locking) كما في `Singleton-Pattern-Notes.md`.

## أسئلة متوقعة

1. عرّف Singleton وصنّفه. ← Creational
2. اذكر ثلاثة أمثلة لكائنات نحتاج منها نسخة واحدة، واذكر المشاكل عند تعددها.
3. في مثال Counter: ما المشاكل في الكود؟ ← سلوك خاطئ + هدر موارد
4. لماذا الـ constructor **private**؟ ولماذا `getInstance()` **static**؟
5. لماذا لا يكفي وجود `getInstance()` مع constructor private إن كانت تعيد `new` دائماً؟
6. اكتب كود `getInstance()` الكلاسيكي واشرحه.
7. جعل الـ constructor **public** في Singleton: هل تُحلّ المشكلة؟ لماذا؟
8. مَن يقرر استخدام Singleton؟ وبناءً على ماذا؟
