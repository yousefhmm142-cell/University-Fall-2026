# ملخص ASD_Lecture 10 — Singleton (2): Chocolate Boiler ومشكلة الـ Multithreading

> المصدر: تفريغ المحاضرة (`01-Lectures/Transcripts/ASD-Lecture-10.md`) + `Singleton-Pattern.md` (فصل الكتاب الذي يشرحه الدكتور) + `Singleton-Demo.pdf` سلايد 11–16 + `Design-Patterns.pdf` سلايد 25–30. التفاصيل الكاملة للكتاب في `Singleton-Pattern-Notes.md`. بعض مقاطع التفريغ مشوّشة (مذكورة في رأس ملف التفريغ).

## 1. مثال Chocolate Factory 🍫

**الغلاية (ChocolateBoiler):** وظيفتها أخذ **الحليب والشوكولاتة** وغليهما ثم تمريرهما للمرحلة التالية. فيها متغيران:
- `empty = true` و `boiled = false` عند الإنشاء (غلاية جديدة فارغة).

| الدالة | الشرط قبل التنفيذ | بعد التنفيذ |
|---|---|---|
| `fill()` | **فارغة** (`isEmpty()`) | `empty = false`, `boiled = false` |
| `boil()` | **ليست فارغة** و**لم تُغلَ بعد** | `boiled = true` |
| `drain()` | **ليست فارغة** و**مغلية** | `empty = true` |

الكود **يبدو آمناً**: يتحقق من الحالة ليمنع الأخطاء.

### 🔥 لكن المشكلة: يمكن إنشاء أكثر من object
الدكتور طلب أن نوقف الفيديو ونتخيل:
- الـ constructor **public**، فيمكن إنشاء `objectA` و `objectB`.
- A قام بـ `fill()` (الغلاية الحقيقية مليئة).
- B كائن **جديد**، حالته الافتراضية `empty = true`، فيظن أن الغلاية فارغة ويقوم بـ `fill()` أيضاً.
- **النتيجة:** تعبئة **ضعف السعة**، فينسكب الحليب والشوكولاتة على أرض المصنع (500 جالون في الكتاب) **بسبب خطأ تقني بسيط**: كود يسمح بإنشاء أكثر من object، والمفروض ألا يوجد إلا واحد.

> الدرس: هذا مثال على **incorrect behavior** بسبب تعدد النسخ.

## 2. تطبيق Singleton على ChocolateBoiler

**الخطوات (بالترتيب كما شرحها الدكتور):**
1. الـ constructor يصبح **private**، لأن كونه public هو سبب إنشاء أكثر من object.
2. دالة **`public static getInstance()`** ترجع object من `ChocolateBoiler`، فنستدعيها **باسم الكلاس** دون إنشاء object.
3. متغير **`private static ChocolateBoiler uniqueInstance`** لتخزين النسخة.
4. داخل `getInstance()`: إن كان `uniqueInstance == null` ننشئ `new ChocolateBoiler()`، ثم **نرجع `uniqueInstance`**.

```java
public class ChocolateBoiler {
    private boolean empty, boiled;
    private static ChocolateBoiler uniqueInstance;

    private ChocolateBoiler() { empty = true; boiled = false; }

    public static ChocolateBoiler getInstance() {
        if (uniqueInstance == null) {
            uniqueInstance = new ChocolateBoiler();
        }
        return uniqueInstance;
    }
    // fill(), boil(), drain() ...
}
```

**تتبّع الاستدعاء:**
- أول مرة `ChocolateBoiler.getInstance()`: `uniqueInstance == null` ← ننشئ ونرجع النسخة.
- المرة الثانية: ليست null ← **نرجع النسخة نفسها فوراً**.

## 3. 🚨 "Houston, we have a problem": الغلاية انسكبت رغم Singleton!

> *"Somehow, the ChocolateBoiler's `fill()` was able to start filling the boiler even though a batch of milk and chocolate was already boiling!"*

**السبب:** قاموا بإضافة **optimizations تستخدم عدة threads (Multi-threading)**.

### ما هو الـ Multi-threading؟ (شرح الدكتور)
- **Single thread:** مسار واحد للتعليمات يصل إلى الـ CPU.
- **Multi-threading:** عدة مسارات تُنفَّذ **في نفس الوقت** لتحسين **السرعة والأداء**.

### كيف ينكسر Singleton؟ 🔥
- خيطان (**Thread 1 و Thread 2**) يصلان إلى `getInstance()` **في نفس اللحظة**.
- كلاهما يفحص `uniqueInstance == null` ويجده **null** (لأن أحداً لم يُكمل الإنشاء بعد).
- **كلاهما ينشئ object**، فصار عندي **نسختان من نفس الكلاس**، رغم أن Singleton "يمنع" ذلك.

## 4. الحلول الثلاثة لتحسين الـ Multithreading 🔥🔥

> سلايد 11–16 من Singleton Demo، وفصل الكتاب `Singleton-Pattern.md`.

### الحل 1: `synchronized` على `getInstance()`
```java
public static synchronized Singleton getInstance() { ... }
```
- كلمة محجوزة في Java: **أول thread يدخل يحجز (block) الباقي** حتى يخرج. *"No two threads may enter the method at the same time."*
- **يحل المشكلة، لكن مكلف:**
  - إدارة الـ **lock/unlock** داخل الـ JVM تقلل الـ **throughput**.
  - يمنع الخيوط من العمل بالتوازي، وكل ما زاد عدد الخيوط ازداد السوء، وقد يصبح التطبيق **بطيئاً جداً أو لا يستجيب (unresponsive)**.
  - الكتاب: *"may decrease performance by a **factor of 100**"*.
- **متى نستخدمه؟** إذا كان أداء `getInstance()` **ليس مشكلة كبيرة** لتطبيقك: *"forget about it"*، فهو *straightforward and effective*.

### الحل 2: Eager instantiation (إنشاء مبكر)
```java
private static Singleton uniqueInstance = new Singleton();   // يُنشأ عند تحميل الكلاس
public static Singleton getInstance() { return uniqueInstance; }
```
- بدل **lazy** (الفحص عند الطلب) ننشئ النسخة **فوراً** في تعريف المتغير، ثم `getInstance()` ترجع الموجود فقط، دون فحص.
- **مضمون thread-safe** لأن الـ JVM تنشئ النسخة عند تحميل الكلاس **قبل** أن يصل أي thread.
- مناسب إذا كان التطبيق **دائماً** سينشئ النسخة ويستخدمها.

### الحل 3: Double-Checked Locking
```java
private volatile static Singleton uniqueInstance;

public static Singleton getInstance() {
    if (uniqueInstance == null) {                    // فحص أول بدون قفل
        synchronized (Singleton.class) {             // نقفل فقط إن كانت null
            if (uniqueInstance == null) {            // فحص ثانٍ داخل القفل
                uniqueInstance = new Singleton();
            }
        }
    }
    return uniqueInstance;
}
```
- نفحص أولاً: **إن كانت null فقط** ندخل الـ `synchronized`، فلا نتحمل كلفة المزامنة **إلا أول مرة**.
- `volatile` تضمن أن كل الخيوط ترى القيمة الصحيحة (راجع تعريفها في `Singleton-Demo-Notes.md`).
- ⚠️ لا يعمل في **Java 1.4 وما قبلها**.
- مناسب إذا كان **الأداء مهماً**.

**ملخص مقارنة:**

| الحل | الفكرة | العيب |
|---|---|---|
| **1. synchronized method** | قفل كل استدعاء | بطيء (قد يصل إلى 100×) |
| **2. Eager** | ننشئ مبكراً بلا فحص | تُنشأ حتى لو لم تُستخدم |
| **3. Double-checked locking** | فحصان وقفل أول مرة فقط | معقد، ويتطلب Java 5+ |

## 5. تكلفة الـ Synchronization (سلايد 16) 🔥

نوعان من الـ **overhead**:
1. إدارة **lock / unlock** في الـ JVM ← **lower throughput**.
2. خيط واحد فقط يدخل الـ synchronized block، فالاستخدام غير الضروري **يبطئ التطبيق**، ويزداد سوءاً مع كثرة الخيوط المتنافسة ← **slow / unresponsive**.

## 6. خلاصة Singleton

> **التعريف:** *"Ensures a class has only one instance, and provides a global point of access to it."*

**الـ Class Diagram:**
```
Singleton
 - uniqueInstance : Singleton
 - Singleton()
 + getInstance() : Singleton
```
- **تحذير:** من يطبّق Singleton ويترك الـ constructor **public** فقد **كسر كل قواعده**. (تأكيد لما قاله في المحاضرة 9.)

**المزايا (Pros، سلايد 30):**
- **يحسّن الأداء** ويمنع هدر الذاكرة (لا object جديد كل مرة).
- يزيد **global data sharing**.

**العيب (Cons):** **مشاكل في الـ multithreading** (راجع الحلول أعلاه).

## 7. المطلوب منك (توصية الدكتور)

بعد ثلاثة patterns (**Strategy ← Observer ← Singleton**):
- ابحث عن **أمثلة حقيقية** طُبّقت فيها هذه الـ patterns، أو **مشاكل قديمة** سببها عدم تطبيق pattern مناسب، وكيف تغيّرت الأمور بعد التطبيق، واستفد من **خبرة الخبراء**.

## 8. ربط المبادئ

| الـ pattern | المبدأ المرتبط |
|---|---|
| Strategy | Identify what varies · Program to an interface · Favor composition over inheritance |
| Observer | Strive for loosely coupled designs |
| Singleton | (التصنيف **Creational**، ويُنتقد لمخالفته loose coupling و Single Responsibility، انظر `Singleton-Pattern-Notes.md`) |

## أسئلة متوقعة

1. في مثال Chocolate Boiler: كيف سبّب وجود أكثر من object كارثة؟ ولماذا كان الحل **private constructor + getInstance()**؟
2. كيف ينكسر Singleton الكلاسيكي في بيئة **Multithreading**؟ (اشرح بخيطين)
3. اذكر **الحلول الثلاثة** واشرح كلاً منها وعيبه.
4. اكتب **Double-Checked Locking** واشرح الفحصين ودور `volatile`.
5. ما نوعا الـ **overhead** للـ synchronization؟
6. ما الفرق بين **lazy** و **eager** instantiation؟
7. متى لا يستحق الأمر التعقيد ونكتفي بـ synchronized؟
8. اذكر ميزة وعيباً لـ Singleton من `Design-Patterns.pdf`.
