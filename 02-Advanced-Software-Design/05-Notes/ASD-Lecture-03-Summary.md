# ملخص ASD_Lecture 3 — Composition و Dependency و Generalization و Realization

> المصدر: تفريغ المحاضرة (`01-Lectures/Transcripts/ASD-Lecture-03.md`) + `Introduction-to-OOP.pdf`.

## 1. تذكير بالـ Aggregation

- "Aggregate" = **يجمع** ← لا بد من **مكان للتجميع** (List / ArrayList / array).
- **النقطة الفيصل:** الـ object يُنشأ **خارج الكلاس** ثم يُمرَّر إليه.

## 2. Composition 🔥

> *"A whole-part relationship between two objects, one of which is composed of one or more instances of the other."*
> *"The component can only exist as a part of the container."*

وجود الجزء **مرتبط بوجود الكل**: إذا انتهى الكل انتهى الجزء (عكس الـ Aggregation). الوصول إلى الجزء **فقط من خلال الكل**.

| مثال | السؤال | الجواب |
|---|---|---|
| University ◆ Department | إذا ذهبت الجامعة هل يبقى القسم؟ | **لا** |
| House ◆ Room | هل يوجد بيت بلا غرفة؟ | **لا** ← غالباً `1..*` |

```java
public class House {
    private Room room;
    public House() {
        room = new Room();   // new داخل الكلاس = Composition
    }
}
```

- بمجرد إنشاء House يُنشأ Room تلقائياً، ولا يُستعمل في مكان آخر.
- **tightly dependent**: لا House بدون Room، ولا Room بدون House.

**مثال Window:**

```java
class Window {
    private ScrollBar scrollBar;
    private TitleBar titleBar;
    private ArrayList<Menu> menus;
    public Window() {
        scrollBar = new ScrollBar();
        titleBar  = new TitleBar();
        menus = new ArrayList<Menu>();
        menus.add(new Menu());   // new Menu داخل الكلاس
    }
}
```

| | Aggregation ◇ | Composition ◆ |
|---|---|---|
| الـ multiplicity المعتادة | `0..*` (ربما يجمع وربما لا) | `1..*` (إجباري جزء واحد على الأقل) |
| مكان `new` للجزء | في الخارج | داخل الكلاس |
| قوة العلاقة | ضعيفة | **أقوى** |

## 3. Dependency

> *"A weaker variant of association that usually implies that there's **no permanent link** between objects."*
> *"A dependency exists if **changes to the definition of one class result in modifications in another class**."*

**أشكالها (typically but not always):**
1. استقبال object آخر **كـ method parameter**.
2. **إنشاء (instantiates)** object آخر.
3. **استخدام (uses)** object آخر.

**الرسم:** سهم متقطّع `- - - ->`

> 💡 **الخلاصة: الـ Dependency علاقة على مستوى الـ methods فقط.**

- **CourseSchedule ⇢ Course:** `add(Course)` و `remove(Course)`.
- **ShoppingCart ⇢ Product:** `public void addProductToCart(Product p)`.
- **Order و PaymentGateway:** شكل "instantiates/uses"، وقال الدكتور إنه لن يُستخدم كثيراً.

## 4. Generalization (Inheritance)

- تربط **subclass بـ superclass** (Student يرث من Person).
- **مبدأ:** متى ما اضطررت لإعادة كتابة كود سبق أن كتبته، **قف**: هناك مشكلة تحتاج إعادة تفكير في البنية.
- الـ subclass يرث attributes و operations و **relationships**، ويستطيع إضافة attributes / operations / relationships، وعمل **override**.
- **Doctor Hierarchy:** HospitalDoctor و QualifiedDoctor و TraineeDoctor كلها **is-a Doctor**:
  ```java
  Doctor d1 = new QualifiedDoctor();
  Doctor d2 = new TraineeDoctor();
  ```
- ⚠️ الدكتور: *"إذا كنت ضعيفاً في الـ OOP ستواجه مشكلة في هذا المساق"*. راجع inheritance و polymorphism.

## 5. Multiple Inheritance و Realization

- **UML تسمح** بالوراثة من أكثر من superclass. **Java لا تسمح**، لكنها تسمح بتطبيق عدة interfaces.

> *"Realization connects a class with an **interface** that supplies its behavioral specification. It is rendered by a **dashed line with a hollow triangle**."*

- كلاسات مختلفة تطبّق نفس الـ interface (مثل ControlPanel) يمكن وضعها **في array واحدة من نوع الـ interface**.

## 6. أمثلة تطبيقية

- **TrafficPoliceman** يرث من Policeman، ويصدر **TrafficReport** يجمع `1..*` مخالفات (Aggregation): تقرير واحد لكل المخالفات.
- **Book ← Parts ← Chapters ← Sections** (Composition متداخلة): كل Section في Chapter واحد، وكل Chapter في Part واحد، وكل Part في Book واحد.

## 📊 جدول مراجعة شامل للعلاقات

| العلاقة | الرمز | قوة الارتباط | علامتها في الكود |
|---|---|---|---|
| Dependency | `- - - >` سهم متقطع | الأضعف، مؤقتة | الكلاس الآخر **parameter في method** فقط |
| Association | `———>` خط متصل | تواصل لفترة | **field** من نوع الكلاس الآخر |
| Aggregation | `◇———` | whole-part ضعيفة | field، والـ object **يُمرَّر من الخارج** |
| Composition | `◆———` | **الأقوى** | field، والـ object **يُنشأ بـ `new` داخل الكلاس** |
| Generalization | `———▷` خط متصل ومثلث فارغ | is-a | `extends` |
| Realization | `- - -▷` خط متقطع ومثلث فارغ | تطبيق interface | `implements` |

## أسئلة متوقعة

1. كلاس فيه `public void add(Course c)` فقط بلا field من نوع Course ← **Dependency**
2. `room = new Room()` داخل constructor كلاس House ← **Composition**
3. لماذا الـ multiplicity في Composition غالباً `1..*` وفي Aggregation `0..*`؟
4. Java لا تدعم multiple inheritance: ما البديل وكيف يُرسم؟ ← **Realization**
5. اذكر ثلاثة أشكال للـ Dependency.
