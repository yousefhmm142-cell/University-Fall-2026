# تصميم البرمجيات المتقدم — Advanced Software Design

| البند | التفاصيل |
|---|---|
| الفصل | Fall 2026 |
| المحاضر | د. غسان أبو سمهدانة |
| التواصل | المودل فقط (إعلانات، واجبات، ملفات) |
| التقييم | Assignment + Project، وربما Quizzes |

## هيكل المجلد

```
02-Advanced-Software-Design/
├── 01-Lectures/          ← السلايدات
│   └── Transcripts/      ← تفريغ كلام الدكتور من فيديوهات المحاضرات
├── 05-Notes/             ← ملخصات كل محاضرة
```

## المحاضرات

| # | الأسبوع | الموضوع | الفيديو | التفريغ | الملخص |
|---|---|---|---|---|---|
| 1 | 10–16 أكتوبر | مقدمة المادة، مراجعة الـ Class Diagram | [YouTube](https://youtu.be/kJRJvl9bHMk) | [تفريغ](01-Lectures/Transcripts/ASD-Lecture-01.md) | [ملخص](05-Notes/ASD-Lecture-01-Summary.md) |
| 2 | 10–16 أكتوبر | Association، Multiplicity، Aggregation | [YouTube](https://youtu.be/g2kvjli00Zg) | [تفريغ](01-Lectures/Transcripts/ASD-Lecture-02.md) | [ملخص](05-Notes/ASD-Lecture-02-Summary.md) |
| 3 | 17–23 أكتوبر | Composition، Dependency، Generalization، Realization | [YouTube](https://youtu.be/jozWCtD5Z1s) | [تفريغ](01-Lectures/Transcripts/ASD-Lecture-03.md) | [ملخص](05-Notes/ASD-Lecture-03-Summary.md) |
| 4 | 17–23 أكتوبر | Coupling و Cohesion، مقدمة Design Patterns | [YouTube](https://youtu.be/kLLgcOE7bV4) | [تفريغ](01-Lectures/Transcripts/ASD-Lecture-04.md) | [ملخص](05-Notes/ASD-Lecture-04-Summary.md) |

## السلايدات

| الملف | المحتوى | تغطيه المحاضرات |
|---|---|---|
| [Introduction-to-OOP.pdf](01-Lectures/Introduction-to-OOP.pdf) | أساسيات OOP، الأعمدة الأربعة، العلاقات بين الكائنات | 1–3 |
| [Design-Patterns.pdf](01-Lectures/Design-Patterns.pdf) ([.ppt](01-Lectures/Design-Patterns.ppt)) | مقدمة Design Patterns + Strategy, Observer, Singleton, Decorator, Proxy, Façade, Adapter | 4 (سلايد 1–11)، والباقي لاحقاً |

**سلايدات غير منشورة:** المحاضرات 1–3 تشرح من سلايدات Class Diagram / UML Relationships، والمحاضرة 4 من سلايدات Coupling و Cohesion. هذه تظهر في الفيديو فقط ولم تُرفع على المودل (حتى 14 أكتوبر)، لذلك **التفريغ هو المصدر الوحيد لمحتواها**.

## طريقة الدراسة مع Claude

تعليمات الدور المستخدمة في محادثة المادة:

- التصرف كأستاذ متخصص في تصميم البرمجيات المتقدم، والالتزام **حصرياً** بالسلايدات وكلام الدكتور كمرجع، وأي إضافة من خارجها تُذكر صراحة مع تبرير.
- في أسئلة الامتحانات: تحليل خطوة بخطوة، وتوضيح القاعدة التي يقوم عليها الحل، وشرح سبب خطأ كل خيار آخر.
- الشرح متدرج: من التبسيط إلى المستوى الأكاديمي.
- عند التعارض بين مصدر خارجي وكلام الدكتور، **يُعتمد كلام الدكتور** (مثال: Car و Engine عنده Aggregation).

بعد كل محاضرة جديدة: يُضاف التفريغ إلى `01-Lectures/Transcripts/`، والملخص إلى `05-Notes/`، ويُحدَّث جدول المحاضرات أعلاه.
