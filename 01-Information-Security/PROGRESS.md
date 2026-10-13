# سجل التقدم: أمن المعلومات (Fall 2026)

> هذا الملف مرجع لأي جلسة جديدة مع Claude: ما وصلنا إليه، وطريقة العمل المتفق عليها.

## طريقة العمل المتفق عليها
- **الدور:** أستاذ ومرافق أكاديمي لمادة أمن المعلومات. المرجع الأول هو **سلايدات الدكتور (Lecture notes)**، والكتب للرجوع عند الحاجة فقط.
- **في الأسئلة:** تحليل خطوة بخطوة، مع توضيح سبب صحة الإجابة وخطأ الخيارات الأخرى.
- **في الشرح:** نبدأ بالبسيط، ثم نرفع المستوى إلى الأكاديمي.
- **لكل فيديو محاضرة يرسله الطالب:**
  1. سحب الترجمة العربية التلقائية من يوتيوب وحفظها في `01-Lectures/Lecture-XX/transcript.md`.
  2. مطابقتها مع السلايدات وتصحيح المصطلحات الإنجليزية المشوّهة.
  3. استخراج ما أضافه الدكتور، وإشارات الامتحان، والتصحيحات، ثم حفظها في `01-Lectures/Lecture-XX/notes.md`.
  4. أسئلة تدريبية.
- **سحب التفريغ** (يتطلب السماح بـ youtube.com في إعدادات شبكة البيئة):
  ```bash
  pip install "yt-dlp[default,curl-cffi]"
  yt-dlp --skip-download --ignore-no-formats-error --write-auto-subs --sub-langs ar-orig \
         --sub-format json3 --impersonate chrome \
         --extractor-args "youtube:player_client=web_embedded" -o lecXX "<URL>"
  ```
  تحميل الصوت نفسه من يوتيوب محجوب على الخادم (bot check). للحصول على دقة أعلى، يرفع الطالب ملف mp3 ونفرّغه بـ Whisper.

## مواد المقرر (من صفحة المقرر)
| الملف | الحالة | الملخص |
|---|---|---|
| Chapter 1 | ✅ استُلم وحُلّل | [05-Notes/Chapter-01-Introduction.md](05-Notes/Chapter-01-Introduction.md) |
| Chapter 2 | ✅ استُلم وحُلّل | [05-Notes/Chapter-02-Need-for-Security.md](05-Notes/Chapter-02-Need-for-Security.md) |
| Cryptography | ⏳ لم يُستلم | — |
| Practical Example of DES | ✅ استُلم ودُقّق حسابياً | [05-Notes/DES-Practical-Example.md](05-Notes/DES-Practical-Example.md) |
| Access Control and Security Policy | ✅ على الأرجح ملف Database Security | [05-Notes/Database-Security.md](05-Notes/Database-Security.md) |
| Key Exchange Protocol | ✅ استُلم وحُلّل | [05-Notes/Key-Exchange.md](05-Notes/Key-Exchange.md) |

**الكتب:**
- Introduction to Cybersecurity
- Introduction to Computer Security
- Stallings, *Cryptography and Network Security* (2022)

## فيديوهات المحاضرات
| # | الفيديو | الحالة |
|---|---|---|
| 1 | [Lecture 1](https://www.youtube.com/watch?v=XZVM5NgDSVY) (31:50) | ✅ [تفريغ](01-Lectures/Lecture-01/transcript.md) و [تحليل](01-Lectures/Lecture-01/notes.md). يغطي Chapter 1 حتى CIA |
| 2 | [Information Security Lecture 2](https://www.youtube.com/watch?v=NAZGIa6CLCA) (30:54) | ⏳ يوتيوب لا يوفر له ترجمة تلقائية بعد. ننتظر توليدها، أو يرفع الطالب ملف الصوت |

## نقاط مفتوحة
- [ ] سؤال للدكتور: في DES، هل يعتمد K[0] = PC-2(C0D0) كما في السلايد، أم K1 بعد الإزاحة كما في المعيار؟
- [ ] أسئلة التدريب على Chapter 1 و 2، وعلى DES و Key Exchange و DB Security: لم يُجب عليها الطالب بعد.
