# ملخص ASD_Lecture 1 — مقدمة المادة ومراجعة الـ Class Diagram

> المصدر: تفريغ المحاضرة (`01-Lectures/Transcripts/ASD-Lecture-01.md`). الدكتور يشرح هنا من سلايدات Class Diagram غير موجودة في المجلد بعد.

## 1. موقع المادة من مراحل تطوير البرمجيات

حسب نموذج **Waterfall** الذي استخدمه الدكتور للتوضيح:

**Requirement Engineering** ← مخرجه **SRS** ← **Design** ← **Coding**

- مادة Software Design (الفصل السابق) غطّت أشياء مثل **Architecture Patterns**.
- Advanced Software Design **تكمّلها**، وموضوعها الأساسي **Design Patterns**.

## 2. المتطلبات تقود التصميم

- التصميم = **Solution يحقق المتطلبات** في الـ SRS (Functional و **Non-Functional**).
- المتطلبات غير الوظيفية (**availability, security, performance**) تؤثر مباشرة في **هيكلية النظام**.
- **مثال الدكتور:** مدرسة لأشخاص لديهم إعاقة حركية: متطلبهم سهولة الدخول والخروج، فيُبنى المبنى بمنحدرات بدل الدرج. أي أن **التصميم يتأثر بمتطلبات المستخدم**.
- وضع متطلبات غير وظيفية لا تحتاجها **يرفع تكلفة بناء النظام (budget) بلا داعٍ**، لذلك تُحدَّد بدقة.

## 3. ما هي Design Patterns حسب كلام الدكتور

- **متداخلة بين مرحلتي الـ Design والـ Coding**: أحياناً يكون الكود موجوداً ثم نطبّق عليه الـ pattern **لنحسّن جودة النظام**.
- طريقة التدريس: **الكود قبل تطبيق الـ pattern وبعده**.
- المبتدئ يهتم بأن "الكود يشتغل" فقط، لكن **جودة الكود تختلف من مبرمج لآخر** (مثل من يبني بيتاً وفق معايير مقابل من يبني عشوائياً).
- الكود العشوائي صعب القراءة والصيانة. ويؤكد الدكتور في المحاضرة 4 أن هذا ما تعنيه صورة **السباغيتي** في سلايد 6 (**Spaghetti Code**).
- الـ Design Patterns تعالج متطلبات مثل **Maintainability** و **Extensibility**.

## 4. لماذا نكتشف المشاكل في مرحلة التصميم؟

- بالنظر إلى **الـ Class Diagram فقط**، ومع معرفتك بالـ Design Patterns، تكتشف أن البنية ستسبب مشاكل، فتعيد التصميم (إضافة أو حذف كلاسات) **قبل كتابة الكود**.
- **تكلفة الخطأ تزداد كلما تقدمنا في المراحل**: قليلة في Requirements، أكبر في Design، أكبر في Coding.
- النتيجة: نظام **high quality**.

## 5. مراجعة الـ Class Diagram

- **بنية أي نظام OO** = مجموعة Classes + مجموعة **Relationships** بينها.
- **ترتيب المخططات:** Natural Language ← **Use Case Diagram** ← Class / Sequence / Object / Communication Diagrams حسب الحاجة.
- **الـ Class:** وصف لمجموعة كائنات **لها نفس الـ attributes ونفس الـ operations ونفس الـ relationships**.

| الجزء | المكان | تفاصيل |
|---|---|---|
| **Class Name** | الجزء العلوي (topmost compartment) | **الجزء الوحيد الإجباري**. يبدأ بحرف كبير وكل كلمة جديدة بحرف كبير |
| **Attributes** | الجزء الأوسط | `name : type`. مثال Person: name, address, birthDate, SSN, id |
| **Operations** | الجزء الثالث | تصف **behavior** الكلاس. تبدأ بحرف صغير. لها **signature**: الاسم، المعاملات (نوع وقيمة افتراضية)، و **return type**. مثال: `getPhone() : PhoneNumber` |

**Visibility:**
- **public:** من أي مكان.
- **private:** من داخل نفس الكلاس فقط، ونصل إليه من الخارج عبر **getters/setters** (encapsulation).
- **protected:** من نفس الـ **package**، أو من كلاسات بينها علاقة **inheritance**.

**نقاط أخرى:**
- **لا يلزم إظهار الـ attributes والـ operations في كل diagram.**
- **الكلاس في مرحلة Design أكثر تفصيلاً** من الكلاس في مرحلة Requirements: كلما انتقلت لمرحلة تالية تزيد التفاصيل.
- العلاقات المذكورة: Association, Dependency, Generalization, Realization (+ Constraints, Rules, Notes). قرأ الدكتور *"three kinds of relationships"* ثم عدّد أربعاً.

## 6. معلومات إدارية

- كتاب مرجعي عن الـ Design Patterns سيُرفق اسمه. **ملفات الـ PDF ستحتوي فقط على المطلوب.**
- التقييم: **Assignment** و **Project**، وربما **Quizzes**.
- **التواصل الرسمي عبر المودل فقط.**

## أسئلة متوقعة

1. ما الجزء الوحيد الإجباري في تمثيل الـ Class في UML؟ ← **Class Name**
2. في أي compartment تظهر الـ Operations؟ ← **الثالث**
3. ما الفرق بين private و protected؟
4. لماذا يُفضَّل اكتشاف مشاكل التصميم قبل الـ Coding؟ ← تكلفة الخطأ تزداد مع كل مرحلة
5. ما علاقة الـ Non-Functional Requirements بهيكلية النظام؟
