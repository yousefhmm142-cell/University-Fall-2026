# Chapter 1 – Introduction

> المصدر: فيديو المحاضرة الأولى (L1 AI-ch1) + AI Lecture Notes (ص 2–10) — Prof. Samy Abu-Naser

---

## 0. مقدمة المقرر: أجيال لغات البرمجة ⭐

**بشكل مبسط:** كلما ارتفع الجيل، قلّ ما تشرحه للحاسوب بنفسك.

| الجيل | المثال | تقول له **What**؟ | تقول له **How**؟ | الخاصية المميزة |
|---|---|---|---|---|
| 1st | Machine Language | – | – | – |
| 2nd | Assembly Language | – | – | – |
| 3rd | Procedural: Java, C, Pascal, Delphi | ✅ | ✅ | البرنامج يُقسم إلى procedures/subroutines/methods |
| 4th | SQL، ودوال Excel | ✅ | ❌ | يعرف بنفسه كيف ينفّذ |
| 5th | **Prolog** | ❌ | ❌ | خاصيتان جديدتان: **Why** و**How** |

**مثال الدكتور لحساب معدل علامات الطلاب:**
- **في الجيل الثالث** تكتب الخطوات بنفسك: حلقة تكرار، ثم قراءة العلامات، ثم الجمع والعد، ثم قسمة المجموع على العدد.
- **في الجيل الرابع** تكتب `SELECT AVG(grade)` في SQL، أو دالة `AVERAGE` في Excel.
- **في الجيل الخامس** (مثال النظام الخبير، Expert System): مريض في الطوارئ يسأله الطبيب أسئلة تشخيصية.
  - **Why**: أثناء التشخيص يسأل المريض: "لماذا تسألني هذا السؤال؟"
  - **How**: بعد الوصول إلى النتيجة يسأل: "كيف وصلت إلى هذا الاستنتاج؟"

> **🎓 المستوى الأكاديمي:** خاصيتا Why وHow تُسمّيان **Explanation Facility**، أي قدرة النظام الخبير على تبرير أسئلته وشرح طريقة استنتاجه.

---

## 1. تعريفات الذكاء الاصطناعي

*"There are as many definitions of AI as there are researchers"*

**التعريف الأول (الأشهر بحسب الدكتور):**
> AI is the attempt to build **computational models of cognitive processes**; in AI the aim is to make computers perform tasks that would be considered **intelligent if done by a human being**.

- **بشكل مبسط:** أي مهمة نعدّها ذكاءً لو قام بها إنسان، ثم جعلنا الحاسوب يقوم بها، فهذا ذكاء اصطناعي.

**التعريف الثاني (B. Raphael):**
> AI is a collective name for problems which we **do not yet know how to solve properly** by computer. As soon as convincing success is attained in any domain, that domain is **transformed into an established category of computer science**. e.g. pattern recognition, expert systems.

- **بشكل مبسط:** الذكاء الاصطناعي اسم لما لم نُتقن حلّه بعد. فإذا نجحنا في مجال ما، يخرج المجال من الذكاء الاصطناعي ويصبح فرعاً مستقلاً في علوم الحاسوب.

> **⚠️ ملاحظة الدكتور:** لا توجد علاقة بين التعريفين، ولهذا تكثر تعريفات الذكاء الاصطناعي.

---

## 2. لماذا ندرس الذكاء الاصطناعي؟ (Why Study AI?)

- السبب العملي: **extend the range of things computers can do**، أي الاهتمام بالتطبيقات التقنية.
- المجال يهم تخصصات متعددة:

| التخصص | سبب اهتمامه بالذكاء الاصطناعي |
|---|---|
| **Engineers** | يبنون الروبوت ميكانيكياً |
| **Computer Scientists** | يبرمجون الروبوت ليمشي ويتكلم وينفذ المهام |
| **Psychologists** | برنامج **ELIZA** يحاكي معالجاً نفسياً في حوار مع مريض |
| **Linguists** | كيف يفهم الحاسوب اللغة المكتوبة، وكيف تُخزَّن الجملة وتُصنَّف بنيتها ومعناها |
| **Philosophers** | المنطق (Logic) يربط الفلسفة بالحاسوب |

> **🔬 تصحيح علمي:** ELIZA اسم البرنامج نفسه، وكتبه **Joseph Weizenbaum** في معهد MIT نحو عام 1966.

### هل يوجد تعريف للذكاء؟ ⭐
- **الجواب: لا.** تعريف الذكاء ليس أسهل على باحث الذكاء الاصطناعي من تعريف **الحياة (LIFE)** على عالم الأحياء.
- كلا المفهومين له **معنى سياقي معقد (complex CONTEXTUAL meaning)** في الحديث اليومي، لكن **لا يوجد لأيٍّ منهما تعريف علمي دقيق**.
- لا يوجد تعريف للذكاء، **لكن توجد خصائص له**.

---

## 3. اختبار تورنغ (The Turing Test) ⭐⭐

> An ideal version of a **behavioral test** for intelligence, first offered by the British mathematician and one of the founders of AI, **Alan Turing**.

**الأطراف الثلاثة** (متصلة عبر telephone lines، واليوم عبر الإنترنت):
1. **Experimenter:** الشخص الذي يسأل.
2. **Control (human):** إنسان يجيب من جهاز آخر.
3. **Computer:** الحاسوب الذي يجيب.

**آلية الاختبار:**
1. يرسل الـ Experimenter أسئلة مناسبة إلى الطرفين، وهدفه أن يعرف أيهما الإنسان.
2. **كلاهما يحاول خداعه.** مثلاً، **قد يتظاهر الحاسوب بأنه ضعيف في الحساب (pretend to be bad at arithmetic)**، أو يتأخر في الكتابة ويرتكب أخطاء إملائية.
3. **القاعدة:** إذا عجز الـ Experimenter عن التمييز بين الإنسان والآلة، فالحاسوب ذكي بحسب تورنغ.

> We are **not meant to take the Turing Test too literally**. It is another way of saying that **intelligence is judged on the basis of behavior**.

---

## 4. الآلات الفيزيائية والآلات العقلية (Mental and Physical Machines)

| | **Computer** | **Human** |
|---|---|---|
| **Mental Machines** | Computer Programs (Software) | Human Mind |
| **Physical Machines** | Computer Hardware | Human Brain |

- **Physical machine:** مكونات إلكترونية يمكن لمسها، تنفذ ملايين التعليمات في الثانية دون خطأ (*faultlessly*).
- **Mental machine:** البرمجيات، وهي أكثر إثارة وتعقيداً. يمكن أن تكون **creative** و**imaginative** و**emotional**، أي أنها تتصرف تقريباً كالعقل البشري.
- الحاسوب يهم أهل الذكاء الاصطناعي **فقط لأنه يوفر أساساً فيزيائياً للآلات العقلية**.
- يحاول باحثو الذكاء الاصطناعي بناء برامج **تفكر كالبشر، دون المرور بالعمليات الكهربائية والكيميائية نفسها التي تجري في الدماغ**.

**الفكرة المحورية ⭐**
- الذكاء الاصطناعي **لا يهتم** بالتشابه بين العتاد والدماغ، **لأنه تشابه ضعيف (rather weak)**.
- يهتم **فقط** بالتشابه بين البرامج والعقل البشري، أي بين الآلتين العقليتين، **لأنه تشابه أقوى بكثير (much stronger)**.
- **السؤال المطروح:** هل يمكن تنفيذ آلتين عقليتين متشابهتين على آلتين فيزيائيتين مختلفتين؟ **الجواب:** نعم، **إلى حدٍّ ما (to a certain extent)**.

---

## 5. مسح سريع لما يستطيعه الحاسوب (A Quick Survey) ⭐

| المهمة | النوع | الملاحظة |
|---|---|---|
| Playing chess | **\* Intellectual** | أفضل برنامج بمستوى Grand Master |
| Proving mathematical theorems | **\* Intellectual** | تمارين بسيطة في Group Theory وTopology وGeometry وMechanics |
| Expert Systems | **\* Intellectual** | قابلة للتطبيق في كل المجالات تقريباً |
| Writing computer programs | **\*\* Everyday** | يُحدَّد البرنامج المطلوب بأمثلة مدخلات ومخرجات (Input/Output)، وكُتبت آلياً بضعة برامج بسيطة فقط |
| Understanding written language | **\*\* Everyday** | محادثة مقنعة في مجال محدود جداً |
| Visual perception | **\*\* Everyday** | فهم جمل بسيطة بمفردات محدودة في مجال محدود جداً |

- نجاح الحاسوب في المهام الفكرية (\*) كبير، أما في المهام اليومية (\*\*) فنجاحه **محدود جداً**.
- **هل يعني هذا أن المهام اليومية تحتاج ذكاءً أكبر؟** **No, but they are unconscious.** نحن نؤديها دون وعي بطريقة أدائها، ولأننا لا نعرف خطواتها، يصعب علينا برمجتها.
- القائمة **ليست شاملة (not an EXHAUSTIVE LIST)**، لكنها تعطي فكرة عن مستوى التقنية الحالي (state-of-the-art) وعن محور الاهتمام (focus of attention).

> **💡 للربط:** هذه هي **مفارقة Moravec**. وقصة هزيمة الحاسوب لبطل الشطرنج الروسي هي مباراة **Deep Blue** ضد **Kasparov** عام 1997.

---

## 🎯 خلاصة للامتحان

1. خصائص What وHow في أجيال اللغات، وخاصيتا **Why/How** في الجيل الخامس.
2. التعريف الأول للذكاء الاصطناعي، وتعريف **Raphael** وأمثلته.
3. لماذا لا يوجد تعريف للذكاء؟ (المقارنة مع الحياة **LIFE**)
4. **Turing Test:** أطرافه، وآليته، وأنه **behavioral test**، ومثال *bad at arithmetic*.
5. جدول **Mental vs Physical** وأي التشابهين strong وأيهما weak.
6. الفرق بين المهام الفكرية (\*) واليومية (\*\*)، ولماذا يصعب على الحاسوب أداء اليومية (**unconscious**).

## ✍️ اختبر نفسك

1. لغة تكتب فيها **ماذا** تريد دون أن تحدد **كيف**: إلى أي جيل تنتمي؟ أعطِ مثالين من المحاضرة.
2. بحسب تعريف Raphael، لماذا لم يعد **Pattern Recognition** يُعدّ من الذكاء الاصطناعي؟
3. *True/False:* اختبار تورنغ يقيس الذكاء الحقيقي الداخلي للحاسوب. علّل.
4. أي التشابهين يهتم به الذكاء الاصطناعي: Hardware ↔ Brain أم Software ↔ Mind؟ ولماذا؟
5. علّل: نجاح الحاسوب في الشطرنج أكبر من نجاحه في الإدراك البصري (Visual Perception).
