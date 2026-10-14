# ملخص ASD_Lecture 2 — Association و Multiplicity و Aggregation

> المصدر: تفريغ المحاضرة (`01-Lectures/Transcripts/ASD-Lecture-02.md`) + `Introduction-to-OOP.pdf`.

## 1. Association

> *"If two classes in a model need to communicate with each other, there must be a relationship between them."*

- **تسمية العلاقة:** label في **منتصف الخط (midway)**، ويكون **فعلاً أو عبارة فعلية**. مثال: `Instructor ——instructs——> Student`
- **اكتشاف العلاقة:** من رسمة الـ UML **أو من الكود** (List من Student داخل Instructor).

**فكرة شدّد عليها الدكتور:** كل علاقة في الـ Class Diagram **لها مكان فعلي في الكود**. كلما تعبت في **refinement** للـ UML قلّت مشاكل البرمجة.

## 2. Multiplicity

عدد نسخ الكلاس المرتبطة **بنسخة واحدة من الكلاس على الطرف الآخر**.

| الرمز | المعنى |
|---|---|
| `1` | exactly one |
| `0..*` أو `*` | zero or more |
| `1..*` | one or more |
| `0..1` | zero or one |
| `2..4` | range محدد |
| `2, 4..6, 8` | **multiple disjoint ranges** |

**أمثلة:**
- *"An instructor can instruct **one or more** students"*، و *"each student has **at least one** instructor"*.
- الطالب يسجّل **3..7** مساقات (هل يمكن مساقان فقط؟ **لا**)، والمساق يحتاج **12..*** طالباً ليُفتح.
- المبرمج **لا يعرف قوانين الجامعة**، يكفيه الـ Class Diagram. و**كل قيمة multiplicity لها معنى مختلف في الكود** (`1` = متغير، `1..*` = List).

## 3. Navigability

- **بدون أسهم:** تُقرأ في الاتجاهين.
- **مع سهم:** في اتجاه السهم فقط. `Car ——> Door` (السيارة لها بابان أو أكثر).
  > *"The direction of the association indicates that **the Door has no knowledge of the Car** object."*

## 4. Self Association

- **Employee** يقود (**leads**) `0..*` Employees ← **List من Employee داخل Employee**.
- **Course** بعلاقة `0..3` ← مصفوفة Course بحجم 3 داخل Course (على الأغلب prerequisites).

## 5. Aggregation 🔥

علاقة **whole–part** خاصة من الـ Association، وتُرسم بـ **معيّن فارغ ◇** عند جهة الكل. "A aggregate B" = **وظيفة A أن يجمع كائنات من B**.

**مثال الجامعة والطالب:** لو أُغلقت الجامعة لا يختفي الطالب. الجزء **يعيش مستقلاً**.

### القاعدة الذهبية (قال الدكتور: "ركّز فيها جداً")

> **في الـ Aggregation يُنشأ الـ object من الخارج، ثم يُمرَّر عبر الـ constructor أو setter أو add().**
> **إذا كانت العلاقة Aggregation ووجدت `new` للجزء داخل الكلاس، فأنت لم تفهم الـ Aggregation.**

```java
// ❌ ليست Aggregation
class Car {
    Engine engine = new Engine();
}

// ✅ Aggregation
class Car {
    private Engine engine;              // متغير فقط، لا object
    private Transmission transmission;
    public Car(Engine e, Transmission t) {
        this.engine = e;
        this.transmission = t;
    }
}

// main: الأجزاء أولاً ثم الكل
Engine e = new Engine();
Transmission t = new Transmission();
Car c = new Car(e, t);
```

**مثال Airliner و CrewMember** (`Introduction-to-OOP.pdf` صفحة 16):

```java
public class Airliner {
    private ArrayList<CrewMember> crew;
    public Airliner() {
        crew = new ArrayList<CrewMember>();   // new للقائمة فقط
    }
    public void add(CrewMember crewMember) {  // الأعضاء من الخارج
        crew.add(crewMember);
    }
}
```

⚠️ `new ArrayList` داخل الكلاس **لا يلغي الـ Aggregation**: أنشأنا الحاوية فقط، والـ CrewMember objects تأتي من الخارج.

أمثلة أخرى: Department يجمع Professors، PatientRecord يحتوي List من Patients.

## مقارنة مع Composition (من `Introduction-to-OOP.pdf` صفحة 14)

| | Aggregation ◇ | Composition ◆ |
|---|---|---|
| مكان إنشاء الجزء | **خارج** الكلاس ويُمرَّر | **داخل** الكلاس: `room = new Room();` |
| عمر الجزء | يعيش مستقلاً | يموت مع الكل |
| مثال | University و Student، Car و Engine | House و Room، University و Department |

> ⚠️ الدكتور استخدم **Car و Engine كمثال Aggregation** (بعض الكتب تعتبره Composition). **في الامتحان اعتمد كلام الدكتور**: المعيار من أين يأتي الـ object.

## أسئلة متوقعة

1. معنى `3..7` على طرف Course في علاقة Student–Course؟
2. سهم من Car إلى Door: ماذا يعني للـ Door؟ ← لا يعرف شيئاً عن الـ Car
3. كلاس فيه `engine = new Engine()` داخل الـ constructor: هل هذه Aggregation؟ ← **لا**
4. كيف يُمثَّل Self Association في الكود؟ ← List من نفس نوع الكلاس داخله
5. اكتب main لإنشاء Airliner فيه CrewMember بالترتيب الصحيح.
