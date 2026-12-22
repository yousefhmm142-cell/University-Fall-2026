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
| 5 | — | مشكلة SimUDuck والـ Design Principle الأول | [YouTube](https://youtu.be/o5W7R2c-1iM) | [تفريغ](01-Lectures/Transcripts/ASD-Lecture-05.md) | [ملخص](05-Notes/ASD-Lecture-05-Summary.md) |
| 6 | — | Program to an Interface، حل SimUDuck، تعريف Strategy | [YouTube](https://youtu.be/lUOhckt6pYI) | [تفريغ](01-Lectures/Transcripts/ASD-Lecture-06.md) | [ملخص](05-Notes/ASD-Lecture-06-Summary.md) |
| 7 | — | مراجعة Strategy، مقدمة Observer (WeatherStation) | [YouTube](https://youtu.be/NxFSEUMaNPM) | [تفريغ](01-Lectures/Transcripts/ASD-Lecture-07.md) | [ملخص](05-Notes/ASD-Lecture-07-Summary.md) |
| 8 | — | Observer (2): Loose Coupling والحل بالكود | [YouTube](https://youtu.be/cUSylIQpn6g) | [تفريغ](01-Lectures/Transcripts/ASD-Lecture-08.md) | [ملخص](05-Notes/ASD-Lecture-08-Summary.md) |
| 9 | — | Singleton (1): المشكلة، مثال Counter، الحل الكلاسيكي | [YouTube](https://youtu.be/kczhCPmtxs4) | [تفريغ](01-Lectures/Transcripts/ASD-Lecture-09.md) | [ملخص](05-Notes/ASD-Lecture-09-Summary.md) |
| 10 | — | Singleton (2): Chocolate Boiler والـ Multithreading | [YouTube](https://youtu.be/YjMJzLTNesU) | [تفريغ](01-Lectures/Transcripts/ASD-Lecture-10.md) | [ملخص](05-Notes/ASD-Lecture-10-Summary.md) |
| 11 | — | Decorator (1): مشكلة Starbuzz ومبدأ Open-Closed | [YouTube](https://youtu.be/VaV0TdLtzj0) | [تفريغ](01-Lectures/Transcripts/ASD-Lecture-11.md) | [ملخص](05-Notes/ASD-Lecture-11-Summary.md) |
| 12 | — | Decorator (2): فكرة التغليف، تتبّع cost()، التعريف، الـ Class Diagram | [YouTube](https://youtu.be/BL0oqBffYC8) | [تفريغ](01-Lectures/Transcripts/ASD-Lecture-12.md) | [ملخص](05-Notes/ASD-Lecture-12-Summary.md) |
| 13 | — | Decorator (3): شرح الكود الكامل (⚠️ آخر 3 دقائق من التفريغ غير موثوقة) | [YouTube](https://youtu.be/q_Ud5_9HjDM) | [تفريغ](01-Lectures/Transcripts/ASD-Lecture-13.md) | [ملخص](05-Notes/ASD-Lecture-13-Summary.md) |
| 14 | — | — | [YouTube](https://youtu.be/_uV-vN971j8) | ⏳ بانتظار الصوت | — |
| 15 | — | — | [YouTube](https://youtu.be/_OfyP2htAuE) | ⏳ بانتظار الصوت | — |
| 16 | — | — | [YouTube](https://youtu.be/PJ7kToza_LM) | ⏳ بانتظار الصوت | — |
| 17 | — | — | [YouTube](https://youtu.be/zz4KEDCN1fM) | ⏳ بانتظار الصوت | — |
| 18 | — | — | [YouTube](https://youtu.be/dAyoDF2shuE) | ⏳ بانتظار الصوت | — |
| 19 | — | — | [YouTube](https://youtu.be/buSEzo3uDaI) | ⏳ بانتظار الصوت | — |
| 20 | — | — | [YouTube](https://youtu.be/BS0_CU36mms) | ⏳ بانتظار الصوت | — |

## السلايدات

| الملف | المحتوى | تغطيه المحاضرات |
|---|---|---|
| [Introduction-to-OOP.pdf](01-Lectures/Introduction-to-OOP.pdf) | أساسيات OOP، الأعمدة الأربعة، العلاقات بين الكائنات | 1–3 |
| [Design-Patterns.pdf](01-Lectures/Design-Patterns.pdf) ([.ppt](01-Lectures/Design-Patterns.ppt)) | مقدمة Design Patterns + Strategy, Observer, Singleton, Decorator, Proxy, Façade, Adapter | 4 (سلايد 1–11)، والباقي لاحقاً |
| [Singleton-Demo.pdf](01-Lectures/Singleton-Demo.pdf) ([.pptx](01-Lectures/Singleton-Demo.pptx)) | Singleton: الفكرة، مثال Counter و Visitors في الذاكرة، الـ UML، volatile، Multi-threading و Synchronization ([ملاحظات](05-Notes/Singleton-Demo-Notes.md)) | 9–12 (غالباً) |
| [Singleton-Pattern.md](01-Lectures/Singleton-Pattern.md) | نص فصل Singleton من Head First (بدون الرسومات): الـ implementation، Chocolate Boiler، حلول الـ multithreading، enum ([ملاحظات](05-Notes/Singleton-Pattern-Notes.md)) | 9–12 (غالباً) |
| [Adapter-Pattern.pdf](01-Lectures/Adapter-Pattern.pdf) | فصل Adapter من Head First (صفحات 237–255، عليه تظليل): Turkey/Duck، Object مقابل Class Adapter، Enumeration↔Iterator، Decorator مقابل Adapter. **لا يشمل Facade** ([ملاحظات](05-Notes/Adapter-Pattern-Notes.md)) | بعد 13 (غالباً) |
| [Decorator-Pattern.md](01-Lectures/Decorator-Pattern.md) | نص فصل Decorator من Head First (بدون الرسومات): Starbuzz، Open-Closed Principle، الكود ([ملاحظات](05-Notes/Decorator-Pattern-Notes.md)) | 9–12 (غالباً) |

**سلايدات غير منشورة:** المحاضرات 1–3 تشرح من سلايدات Class Diagram / UML Relationships، والمحاضرة 4 من سلايدات Coupling و Cohesion. هذه تظهر في الفيديو فقط ولم تُرفع على المودل (حتى 14 أكتوبر)، لذلك **التفريغ هو المصدر الوحيد لمحتواها**.

## طريقة الدراسة مع Claude

تعليمات الدور المستخدمة في محادثة المادة:

- التصرف كأستاذ متخصص في تصميم البرمجيات المتقدم، والالتزام **حصرياً** بالسلايدات وكلام الدكتور كمرجع، وأي إضافة من خارجها تُذكر صراحة مع تبرير.
- في أسئلة الامتحانات: تحليل خطوة بخطوة، وتوضيح القاعدة التي يقوم عليها الحل، وشرح سبب خطأ كل خيار آخر.
- الشرح متدرج: من التبسيط إلى المستوى الأكاديمي.
- عند التعارض بين مصدر خارجي وكلام الدكتور، **يُعتمد كلام الدكتور** (مثال: Car و Engine عنده Aggregation).

بعد كل محاضرة جديدة: يُضاف التفريغ إلى `01-Lectures/Transcripts/`، والملخص إلى `05-Notes/`، ويُحدَّث جدول المحاضرات أعلاه.
