# ملخص ASD_Lecture 4 — Coupling و Cohesion ومقدمة Design Patterns

> المصدر: تفريغ المحاضرة (`01-Lectures/Transcripts/ASD-Lecture-04.md`) + `Design-Patterns.pdf` سلايدات 1–11.

## 1. خصائص التصميم الجيد (Good Design Characteristics)

> غير موجودة في السلايدات المتوفرة حالياً.

1. **Component Independence** ← **High Cohesion** و **Low Coupling**
2. **Exception Identification and Handling**
3. **Fault Prevention and Fault Tolerance**

### Coupling

> *"The degree of dependence among components."*

| النوع | المعنى |
|---|---|
| **Uncoupled** | لا اعتماديات |
| **Loosely Coupled** | بعض الاعتماديات (طبيعي، فالكلاسات بينها علاقات) |
| **Highly Coupled** | اعتماديات كثيرة متشابكة |

> *"High coupling makes modification of parts of the system **difficult**."*

عند تعديل component أو إعادة استخدامه تجده يعتمد على components أخرى، و**أي تعديل يؤثر على كل ما يتصل به**، فتدخل في دائرة من المشاكل.

### Cohesion

> *"The degree to which all elements of a component are directed towards a **single task**, and all elements directed towards that task are contained in a single component."*

- **Low Cohesion (مثال الدكتور):** كلاس Student فيه طباعة الكلية والرياضات والدورات التدريبية... **هدفه غير واضح**، وكل تعديل يعيدك إليه.
- **High Cohesion:** هدف الكلاس واضح ومحدد.

> 🎯 **الهدف: Low Coupling + High Cohesion**

## 2. ما هي Design Patterns؟ (سلايد 3)

- *"A general repeatable solution to a commonly occurring problem in software design."*
- المبرمجون واجهوا **نفس المشاكل تتكرر**، فوضعوا حلولاً قابلة لإعادة الاستخدام.
- 💡 **ليست code reuse بل experience reuse**: طريقة مجرّبة وليست كوداً تنسخه. لذلك *"without ever doing it the same way twice"*.
- **تشبيه النجّار:** الخبرة المتراكمة في خطوات العمل الصحيحة هي الـ "pattern".

## 3. لماذا نستخدمها؟ (سلايد 4–6)

```
Design Principles  ──►  Design Patterns  ──►  Good Design ("ilities")
(Program to interface,   (Singleton, Abstract    (Maintainability, Extensibility,
 High cohesion, Low       Factory, Strategy,      Scalability, Testability,
 coupling, Open-Closed,   Decorator...)           Reusability)
 Separation of concerns)
```

- الـ "ilities" هي نفسها **الـ Non-Functional Requirements** التي طلبها المستخدم.
- **تشبيه البيت:** بيت أسبستوس قديم لا يسمح بإضافة طابق (غير maintainable)، مقابل بيت صمّمه مهندس ليتحمل طوابق (extendable).
- **Extensibility:** *"How other people/systems can take the existing code and add on to it **without affecting the base**."*
- **Scalability:** *"How the application can **grow or shrink**."*
- **سلايد 6:** الصورة الأولى (سباغيتي) = كود بلا Design Patterns: coupling عالٍ و cohesion منخفض (**Spaghetti Code**). الثانية = بعد استخدام Design Patterns. *(تأكيد من الدكتور.)*

## 4. العناصر الأربعة (سلايد 7–8)

| العنصر | الشرح |
|---|---|
| **Name** | مصطلح متعارف عليه (common vocabulary). "استخدم Decorator" يكفي ليفهمك زميلك |
| **Problem** | **متى** تطبّق الـ pattern وما المشكلة التي يحلها |
| **Solution** | elements و relationships و responsibilities و collaborations |
| **Consequences** | benefits و costs، **نسبية** حسب السيناريو |

## 5. التصنيف (سلايد 9)

| التصنيف | المسؤولية | ملاحظة |
|---|---|---|
| **Creational** | **إنشاء الـ objects** | مثال الدكتور: أحياناً تريد **object واحداً فقط** من كلاس (تلميح لـ Singleton) |
| **Structural** | **تركيب** الـ objects والكلاسات وكيف **تتصل** | |
| **Behavioral** | **توزيع المسؤوليات** بين الكلاسات والـ objects | |

## 6. الإيجابيات والسلبيات (سلايد 10–11)

**Pros:**
- **Consistency** بغض النظر عن لغة البرمجة (أي لغة OOP).
- **Common vocabulary** داخل الـ development team.
- **Improve time to solution** عبر templates.
- **Improve reuse through composition.**

**Cons:**
- عواقب سلبية: **performance**، **layer جديدة** مكلفة، **زيادة عدد الكلاسات** (Object Proliferation).
- العواقب نسبية حسب السيناريو.
- ⚠️ **الإفراط في استخدامها مشكلة، وعدم استخدامها نهائياً مشكلة أيضاً.**

## المحاضرة القادمة

**Strategy Design Pattern**: الكود والـ Class Diagram قبل وبعد. في السلايدات: مثال **Duck و QuackBehavior** (سلايد 13–18).

## أسئلة متوقعة

1. عرّف الـ Coupling والـ Cohesion. ما الهدف في التصميم الجيد؟
2. لماذا الـ High Coupling سيئ؟
3. هل الـ Design Pattern إعادة استخدام للكود؟ ← لا، إعادة استخدام للخبرة
4. ما العناصر الأربعة للنمط حسب GoF؟
5. اذكر سلبيتين لاستخدام الـ Design Patterns.
