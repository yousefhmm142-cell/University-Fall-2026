# ملاحظات سلايدات Singleton Demo

> المصدر: `01-Lectures/Singleton-Demo.pdf` (16 سلايد). أمثلة الكود في السلايدات مكتوبة بـ **C#** (`Main` و `Console.WriteLine`)، والسلايدات النظرية تتحدث عن **Java** (JVM و volatile).

## 1. الفكرة (سلايد 2–4)

- كائنات **نحتاج منها نسخة واحدة فقط**: إعدادات التفضيلات والـ registry، الـ **logging**، و**device drivers** (طابعات، كروت شاشة).
- إنشاء أكثر من نسخة منها يسبب: **incorrect program behavior**، **overuse of resources**، **inconsistent results**.
- *"There is power in ONE"*: كائن إعدادات واحد يضمن أن **كل أجزاء التطبيق تستخدم نفس المورد العام (same global resource)**.

> **التعريف:** *"The Singleton Pattern ensures a class has only one instance, and provides a global point of access to it."*
> كلما احتجت النسخة، **اسأل الكلاس فيعطيك النسخة الوحيدة**.

- التصنيف: **Creational Pattern**، *"Only create one instance of a class"*.

## 2. المشكلة في الذاكرة: مثال Counter (سلايد 5–7)

```csharp
public class Counter {
    public int count = 0;
    public void AddOne() { count++; }
}

Counter objA = new Counter();  objA.AddOne();
Counter objB = new Counter();  objB.AddOne();
```

| | بدون Singleton (سلايد 5) | مع Singleton (سلايد 7) |
|---|---|---|
| عدد الكائنات في الذاكرة | **كائنان منفصلان** ObjA و ObjB | **كائن واحد** يشير إليه المتغيران |
| النتيجة | ObjA: count=1، ObjB: count=1 | count=**2** |

**الفكرة:** كل `new` ينشئ كائناً جديداً بحالة مستقلة. مع Singleton، `objA` و `objB` **مرجعان لنفس الكائن**، فكل تعديل يراه الجميع.

## 3. مثال Visitors (سلايد 8–9)

عدّاد زوار بكائنين منفصلين يعطي **قيماً غير متسقة**: الطباعة تُظهر `Visitors count: 1` مرتين بدل عدد حقيقي واحد مشترك. هذا مثال على **inconsistent results** من سلايد 2.

> ⚠️ في سلايد 8 و 9 السطر الثاني مكتوب `objA.count=...` بينما الرسم يُظهر تغيير **ObjB**. على الأغلب خطأ مطبعي في السلايد والمقصود `objB`.

## 4. الـ UML (سلايد 10)

```
┌──────────────────────────┐
│        Singleton         │ ◄──┐  (self-association: الكلاس يحمل
├──────────────────────────┤    │   مرجعاً لنسخته الوحيدة)
│ - Instance : Singleton   │ ───┘
├──────────────────────────┤
│ - Singleton()            │  ← constructor **private**: لا new من الخارج
│ + GetInstance(): Singleton│ ← نقطة الوصول العامة الوحيدة
└──────────────────────────┘
```

| العنصر | الـ visibility | لماذا |
|---|---|---|
| `Instance` | `-` private (و static) | يخزّن النسخة الوحيدة |
| `Singleton()` | `-` **private** | يمنع إنشاء كائنات من خارج الكلاس |
| `GetInstance()` | `+` public (و static) | الـ global point of access |

```java
public class Singleton {
    private static Singleton instance;
    private Singleton() { }
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
```

> ربط بملف `Design-Patterns.pdf`: سلايد 26 يرسم الـ constructor كـ private، بينما الكود في سلايد 29 يكتبه `protected`. اعتمد **private** حسب الـ UML.

## 5. Multi-threading و volatile (سلايد 11–15)

- **Single Thread:** خيط تنفيذ واحد، فلا مشكلة.
- **Multi-Threading:** عدة خيوط تنفذ نفس الكود **في نفس الوقت**. إذا وصل خيطان إلى `if (instance == null)` معاً، قد **ينشئ كل منهما نسخة** (سلايد 14: "Instance" مرتين)، فينكسر الـ Singleton.
- هذا هو العيب المذكور في `Design-Patterns.pdf` سلايد 30: *"Results in multithreading issues"*.
- **volatile:** *"lets the JVM know that a thread accessing the variable must always merge its own private copy of the variable with the master copy in the memory."* أي أن كل خيط يرى القيمة الحقيقية الحالية لـ `instance`.

## 6. تكلفة الـ Synchronization (سلايد 16)

الحل المعتاد لمشكلة الخيوط هو الـ synchronization (خيط واحد فقط يدخل الكود في كل لحظة)، لكن له **نوعان من الـ overhead**:
1. إدارة **lock / unlock** داخل الـ JVM ← **lower throughput**.
2. خيط واحد فقط يدخل الـ synchronized block ← **الاستخدام غير الضروري يبطئ التطبيق**، ويزداد الأمر سوءاً كلما زاد عدد الخيوط المتنافسة، وقد يصل إلى **تطبيق بطيء جداً أو لا يستجيب (unresponsive)**.

> التفاصيل الدقيقة لحلول الخيوط (synchronized method، double-checked locking...) ليست مكتوبة في السلايدات، وتنتظر تفريغ شرح الدكتور.

## أسئلة متوقعة

1. لماذا يكون الـ constructor في Singleton **private**؟
2. ما الذي يحدث في الذاكرة عند `new Counter()` مرتين بدون Singleton؟
3. اذكر ثلاثة أمثلة لكائنات نحتاج منها نسخة واحدة فقط.
4. كيف ينكسر الـ Singleton في بيئة Multi-threading؟
5. ما وظيفة `volatile`؟ وما نوعا الـ overhead للـ synchronization؟
