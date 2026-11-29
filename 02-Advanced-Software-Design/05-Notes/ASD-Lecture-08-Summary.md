# ملخص ASD_Lecture 8 — Observer Pattern (الجزء 2): Loose Coupling والحل بالكود

> المصدر: تفريغ المحاضرة (`01-Lectures/Transcripts/ASD-Lecture-08.md`) + `Design-Patterns.pdf` سلايد 21–24. الكود الكامل سيرفعه الدكتور على المودل، وما يلي مبني على شرحه وسلايد 23. **انتبه:** "Disability" في التفريغ = **display**، و"6 measurements" = **setMeasurements**.

## 1. مراجعة سريعة

- المشكلة: object يدير بيانات (حرارة، رطوبة، ضغط) وعدة classes تعتمد عليه. التنفيذ بـ **concrete implementation** يجبرنا على تعديل أكثر من class عند أي تغيير.
- الـ Subject فيه `registerObserver` و`removeObserver` و`notifyObservers`، والـ Concrete Observers تطبّق interface `Observer`.
- الدكتور يكرر منهجه: *نبدأ بشكل الـ Class Diagram قبل الـ pattern ثم نرى كيف تغيّر (interfaces وclasses وmethods جديدة)*.

## 2. The Power of Loose Coupling 🔥

> الـ Observer يحقق مبدأ **Loose Coupling**.

**المعنى:** كائنان بينهما علاقة وتبادل معلومات، لكن **معرفة كل منهما بالآخر قليلة**، فالترابط قليل.
- لو أردت **إعادة استخدام (reuse)** كلاس في مكان آخر: مع الـ **tight coupling** ستضطر لجلب كلاسات كثيرة لا تحتاجها. مع الـ loose coupling يخف هذا.
- يعطينا **مرونة** أكبر في بناء النظام.

**كيف يتحقق Loose Coupling في Observer؟**
1. الـ **Subject لا يعرف عن الـ Observer إلا شيئاً واحداً: أنه يطبّق interface `Observer` وفيها `update()`**. فالعلاقة بين الـ Subject والـ Concrete Observer loose.
2. **إضافة Observer جديد لا تتطلب تعديل الـ Subject أبداً**: يكفي أن نصنع كلاساً جديداً يطبّق الـ interface ثم يسجّل نفسه.
3. **الـ Observers والـ Subject يمكن استخدام كل منهما مستقلاً** عن الآخر، ويتفاعلان فقط عبر الـ interface.

> **من الكتاب (قرأه الدكتور):** *"Changes to either the subject or an observer will not affect the other."* لأن الـ Observer إذا أضاف methods جديدة أو وظائف، فلن يتأثر الـ Subject، فكل ما يفعله الـ Subject هو إرسال البيانات عبر `update`.

### Design Principle الرابع 🔥
> **"Strive for loosely coupled designs between objects that interact."**

- كلما زاد الـ loose coupling زادت **قابلية إعادة الاستخدام (reusability)**.
- *"Loosely coupled designs allow us to build **flexible OO systems that can handle change** because they **minimize the interdependency** between objects."*
- لماذا مهم؟ لأن **الثابت الوحيد هو التغيير**: لو كان النظام مبنياً بشكل سيء ستعدّل في أكثر من مكان، ويصعب إعادة استخدام الكلاس بسبب اعتماديته الكبيرة على غيره.

## 3. الحل بالكود: تصميم Weather Station

> ⚠️ **الكود التالي أعدت كتابته** من شرح الدكتور ومن سلايد 23 (والصيغة القياسية في Head First)، **وليس منقولاً حرفياً** من ملفه. اعتمد ملف الكود الذي سيرفعه على المودل عند الاختلاف.

### (أ) الـ Interfaces

```java
public interface Subject {
    public void registerObserver(Observer o);   // من نوع Observer، لا الكلاس الملموس
    public void removeObserver(Observer o);
    public void notifyObservers();
}

public interface Observer {
    public void update(float temp, float humidity, float pressure);
}

public interface DisplayElement {
    public void display();
}
```

**لماذا `registerObserver(Observer o)` وليس الكلاس الملموس؟** لأن كل Concrete Observer **من نوع Observer**، فأستطيع التعامل معه بالنوع الأعلى. وبهذا **أضمن أنه يملك `update()`**: أي كلاس يريد الاشتراك يجب أن يطبّق interface `Observer`.

**لماذا `DisplayElement` منفصلة؟** كل طريقة عرض تختلف عن الأخرى، فجعلنا `display()` في interface لوحدها.

### (ب) الـ Concrete Subject: WeatherData

```java
public class WeatherData implements Subject {
    private ArrayList<Observer> observers;       // مخزن للمسجّلين
    private float temperature, humidity, pressure;

    public WeatherData() { observers = new ArrayList<Observer>(); }

    public void registerObserver(Observer o) { observers.add(o); }
    public void removeObserver(Observer o)   { observers.remove(o); }

    public void notifyObservers() {
        for (Observer observer : observers) {    // enhanced for loop
            observer.update(temperature, humidity, pressure);
        }
    }

    public void measurementsChanged() { notifyObservers(); }

    public void setMeasurements(float t, float h, float p) {
        this.temperature = t; this.humidity = h; this.pressure = p;
        measurementsChanged();
    }
    // getTemperature(), getHumidity(), getPressure()
}
```

**الفرق عن الحل السيئ (محاضرة 7):** `measurementsChanged()` كان يستدعي `currentConditionsDisplay.update(...)` وأخواتها مباشرة. الآن **تستدعي `notifyObservers()` فقط**، فتمر على القائمة وتستدعي `update` على كل Observer دون أن تعرف نوعه.

### (ج) الـ Concrete Observer: CurrentConditionsDisplay

```java
public class CurrentConditionsDisplay implements Observer, DisplayElement {
    private float temperature, humidity;
    private WeatherData weatherData;

    public CurrentConditionsDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);       // تسجيل نفسه في الـ constructor
    }

    public void update(float temperature, float humidity, float pressure) {
        this.temperature = temperature;           // يأخذ ما يحتاجه فقط (هنا الحرارة والرطوبة)
        this.humidity = humidity;
        display();
    }

    public void display() { /* يطبع الشكل الخاص به */ }
}
```

- **لا يمكن إنشاء الـ display بدون تمرير `WeatherData`**، وفي الـ constructor يقول له: *"register me as an observer"*. أي أن التسجيل يتم بمجرد إنشاء الكائن.
- `update` تستقبل ثلاثة متغيرات، لكن هذا الـ Observer قرر أن يستفيد من **الحرارة والرطوبة** فقط.

### (د) التنفيذ في `main` (Tracing)

```java
WeatherData weatherData = new WeatherData();                       // 1) الـ Subject أولاً
CurrentConditionsDisplay current  = new CurrentConditionsDisplay(weatherData);  // يسجّل نفسه
StatisticsDisplay        stats    = new StatisticsDisplay(weatherData);
ForecastDisplay          forecast = new ForecastDisplay(weatherData);

weatherData.setMeasurements(80, 65, 30.4f);   // 2) قراءات جديدة
```

**تسلسل الاستدعاء:**
`setMeasurements()` ← `measurementsChanged()` ← `notifyObservers()` ← تمر على الـ **3 observers المسجّلين** وتستدعي `update()` على كلٍّ منهم ← كل واحد يحدّث نفسه ويعرض.

## 4. إضافة Observer جديد (مثلاً ForecastDisplay جديد)

- نكتب كلاساً **يطبّق `Observer` و `DisplayElement`** ويسجّل نفسه في الـ constructor.
- **لا نلمس `WeatherData` إطلاقاً** ← **Open for extension, closed for modification** ✅.

## 5. ربط الأقسام: الـ Observer وفق `Design-Patterns.pdf`

| | |
|---|---|
| **Pros** (سلايد 24) | يجرّد الـ coupling بين Subject و Observer، يدعم **broadcast communication**، يدعم **unexpected updates**، يسمح بإعادة استخدام الـ subjects والـ observers **كلٌّ على حدة** |
| **Cons** | **push:** يكشف الـ Observer للـ Subject، **pull:** يكشف الـ Subject للـ Observer |

> في مثالنا **push**: الـ Subject يدفع `(temp, humidity, pressure)` إلى كل Observer عبر `update()`.

## 6. المبادئ الأربعة حتى الآن (سلايد 14 و 20)

1. اعزل ما يتغير عمّا يبقى ثابتاً.
2. Program to an interface, not an implementation.
3. Favor composition over inheritance.
4. **Strive for loosely coupled designs between objects that interact.** ← جديد

## 7. توصيات الدكتور

- راجع الكود على المودل واعمل له **tracing** (تتبّع خطوة بخطوة).
- ابحث عن **أمثلة** في لغات البرمجة تطبّق Observer، وطبّقه بنفسك على مشاكل أخرى لتتضح الفكرة.

## أسئلة متوقعة

1. ما المقصود بـ **Loose Coupling**؟ وكيف يحققه Observer؟ (ثلاث نقاط)
2. لماذا `registerObserver` تأخذ باراميتر من نوع `Observer` وليس `CurrentConditionsDisplay`؟
3. اكتب كود `notifyObservers()` وفسّر كيف يحل مشكلة المحاضرة 7.
4. ما الذي يجب فعله **لإضافة شاشة عرض جديدة**؟ وما الذي **لا** يتغير؟
5. ما تسلسل الاستدعاء عند `setMeasurements()`؟
6. ما الفرق بين **push** و **pull**؟ وأيهما استُخدم هنا؟
7. اذكر Design Principle الرابع، وفسّر لماذا يعطي مرونة.
8. لماذا يطبّق كلاس العرض `DisplayElement` بجانب `Observer`؟
