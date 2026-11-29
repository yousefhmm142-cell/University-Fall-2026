# ملخص ASD_Lecture 7 — مراجعة Strategy ومقدمة Observer Pattern

> المصدر: تفريغ المحاضرة (`01-Lectures/Transcripts/ASD-Lecture-07.md`) + `Design-Patterns.pdf` سلايد 19–24. الدكتور يعرض الـ class diagrams في الفيديو. **انتبه:** في التفريغ كلمة "Disability" تعني **display**، و"Button/Better" تعني **Pattern**.

## 1. مراجعة Strategy Pattern

لخّص الدكتور ما سبق، والنقاط التي ركّز عليها:
- التعريف: *defines a family of algorithms, encapsulates each one, and makes them interchangeable. Strategy lets the algorithm **vary independently from the client** that uses it.*
- في مثالنا: طرق الطيران وطرق الـ quack = **algorithms**، والـ **client** هو كلاس `Duck`.
- لو ظهرت طريقة طيران جديدة في المستقبل، **كلاس Duck لا يتأثر**: نضيف كلاساً جديداً يطبّق الـ interface فقط.
- 🔑 **متى تفكر في Strategy؟** عندما يكون في نظامك **أشياء ثابتة وأشياء متغيرة، وأشياء تحتاج تغييرها بشكل dynamic**. وإذا وجدت method موجودة في الـ superclass **وكل subclass يعمل لها override أو تعديل**، فعليك أن تفكر بوضعها في **interface مستقلة** وتربطها بالكلاس.
- ما أخذناه: Principle 1 (اعزل المتغير)، Principle 2 (Program to an interface)، Principle 3 (Favor composition over inheritance، لأن الوراثة ليست الحل المثالي دائماً).

## 2. Observer Pattern: الفكرة

> العنوان (من الكتاب): **"Keeping your objects in the know"**، أي نبقي الكائنات على دراية بما يحدث.

- أحياناً عندي كائن يهمّه **أن يعرف فوراً عندما تتغير بيانات في كائن آخر**.
- الدكتور: من **أكثر الـ patterns استخداماً** في الحياة العملية.
- هو يعكس علاقة **One-to-Many** ويدعم **Loose Coupling** (راجع تعريفها في المحاضرة 4).
- تصنيفه: **Behavioral**.

## 3. المثال: Weather Monitoring Application

```
 Weather Station ──(sensors: temperature, humidity, pressure)
        │  يجمع القراءات
        ▼
  WeatherData object ──► يسحب (pull) البيانات من المحطة
        │  ويحدّث
        ▼
  ثلاث شاشات عرض (display elements):
   • Current Conditions   (حرارة 72، رطوبة 60، ضغط ...)
   • Weather Statistics
   • Forecast (Simple Forecast)
```

- **WeatherStation**: عنده sensors (حرارة، رطوبة، ضغط) وهو مسؤول عن جمع القراءات.
- **WeatherData**: كائن **يسحب** البيانات من المحطة ثم **يعرضها** عبر شاشات.
- الدوال الثلاث `getTemperature()` و`getHumidity()` و`getPressure()` **ترجع آخر القراءات**.
- 🔑 الدالة `measurementsChanged()` **تُستدعى كلما تغيّرت أي قراءة**، **وهنا شغلنا**: نعدّلها لتحدّث الشاشات الثلاث.
- مهمتنا (*"our object, if we choose to accept it"*): بناء تطبيق يستخدم `WeatherData` ليحدّث **ثلاث شاشات**.

### التوسّع المتوقع (Extensibility)
- *"If the weather station is successful, you'll have **more display types in the future**."*
- مطورون آخرون قد يريدون **شاشات جديدة مخصصة**، فيجب أن نسمح بـ **add و remove** لأي شاشة، فالدكتور يذكّر مرة أخرى: **الثابت الوحيد هو التغيير**.

## 4. الحل الأول (السيئ): Coding to concrete implementations

```java
public void measurementsChanged() {
    float temp     = getTemperature();
    float humidity = getHumidity();
    float pressure = getPressure();

    currentConditionsDisplay.update(temp, humidity, pressure);   // ← كلاس ملموس
    statisticsDisplay.update(temp, humidity, pressure);
    forecastDisplay.update(temp, humidity, pressure);
}
```
(مطابق لـ `Design-Patterns.pdf` سلايد 22 "Observer – Problem".)

**الكود يعمل، لكنه ضعيف التصميم** (الدكتور: *"ليس معنى الـ design pattern أنك لا تستطيع كتابة كود بدونه، لكن جودة الكود لن تكون عالية، وأي تعديل أو متطلب مستقبلي سيكون صعباً"*).

**العيوب (سؤال امتحان 🔥):**
1. **Coding to concrete implementations**: تعاملنا مع `CurrentConditionsDisplay` و `StatisticsDisplay` مباشرة، ونحن نعرف مبدأ **Program to an interface, not an implementation**.
2. **لا نستطيع إضافة أو حذف شاشة** بدون **فتح الكلاس وتعديله**، وهذا يخالف **Open for extension, closed for modification**.
3. **لا نستطيع تغيير الشاشات وقت التشغيل (Runtime)**: الكود **hard coded**.
4. أي تغيير يعني **تعديل أكثر من مكان**.

**نقطة إيجابية ذكرها الكتاب:** الشاشات كلها تشترك في **واجهة عامة**: كلها فيها `update(temp, humidity, pressure)`. أي يمكن وضعها في **interface واحدة**، وهذا يمهّد للحل.

## 5. فكرة Observer: تشبيه الاشتراك في الجريدة 📰

الدكتور شرحها بتشبيه:
1. **الناشر (Publisher)** يطبع الجريدة. أنت (صاحب بسطة) تقول له: **"أريد أن أشترك"** (**subscribe**).
2. كلما صدرت **نسخة جديدة** يرسلها إليك **تلقائياً**. وإن لم تصدر نسخة فلا يرسل شيئاً.
3. إذا قررت التوقف تقول له **"unsubscribe"**، فلا تصلك النسخ بعدها.
4. **كثيرون** (أنت، الفنادق، الشركات) يشتركون ويتلقون النسخة نفسها طالما هم مشتركون.

**ترجمتها إلى كائنات:**

| التشبيه | الـ pattern |
|---|---|
| الناشر | **Subject** (يدير البيانات) |
| المشتركون | **Observers** |
| subscribe | `registerObserver()` |
| unsubscribe | `removeObserver()` |
| وصول نسخة جديدة | `notifyObservers()` ← `update()` على كل Observer |

**مثال الدكتور:** Subject عنده Observers (Dog و Cat و Duck...). عندما تصل بيانات جديدة (من 2 إلى 8) تُرسل لكل المسجّلين. ثم يقرر `Mouse` أن يتوقف، فيستدعي **remove / unsubscribe me**، فلا تصله البيانات بعدها، وتُرسل فقط لمن بقي. وكائن `Duck` الذي لم يسجّل **لا يصله شيء** حتى يسجّل نفسه.

## 6. تعريف Observer Pattern 🔥

> **"The Observer Pattern defines a one-to-many dependency between objects so that when one object changes state, all of its dependents are notified and updated automatically."**

- **object واحد** (Subject) يدير بيانات (state)، و**عدة objects** (Observers) تحتاج هذه البيانات.
- عند تغيّر الـ state يُبلَّغ كل التابعين (dependents) ويُحدَّثون **تلقائياً**.

## 7. الـ Class Diagram النموذجي

```
«interface» Subject                     «interface» Observer
 + registerObserver(o)                    + update(...)
 + removeObserver(o)                           ▲
 + notifyObservers()                           │ implements
        ▲                                ConcreteObserver
        │ implements                       (CurrentConditions, Statistics, Forecast)
 ConcreteSubject (WeatherData)
```
- الـ **Subject** فيه `register` و`remove` و`notifyObservers`.
- الـ **Observer** فيه `update`.
- كل Observer **يسجّل نفسه** أو **يلغي تسجيله** عند الـ Subject، والـ **ConcreteSubject** هو من ينفّذ الدوال الثلاث.
- مطابق لـ `Design-Patterns.pdf` سلايد 21.

## 8. المحاضرة القادمة

كيف يحلّ Observer مشكلة WeatherData (الحل الكامل بالكود)، وهو "Observer – Solution" في `Design-Patterns.pdf` سلايد 23.

## أسئلة متوقعة

1. عرّف **Observer Pattern**، وما نوع العلاقة التي يمثلها؟ ← One-to-Many
2. ما الـ pattern **التصنيفي** (Behavioral/Creational/Structural)؟
3. اذكر **ثلاثة عيوب** لتنفيذ `measurementsChanged()` بالاستدعاء المباشر للشاشات.
4. ما أدوار **Subject** و**Observer** في تشبيه الجريدة؟ وماذا يقابل subscribe و unsubscribe؟
5. ما الدوال الثلاث في interface الـ Subject؟ وما الدالة في interface الـ Observer؟
6. ماذا يحدث لـ Observer لم يسجّل نفسه؟ ولماذا يدعم الـ pattern **loose coupling**؟
