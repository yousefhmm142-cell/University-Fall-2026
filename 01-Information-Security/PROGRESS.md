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
| Access Control and Security Policy | ⏳ لم يُستلم (ملف مستقل عن Database Security) | — |
| Key Exchange Protocol | ✅ استُلم وحُلّل | [05-Notes/Key-Exchange.md](05-Notes/Key-Exchange.md) |
| Database Security | ✅ استُلم وحُلّل | [05-Notes/Database-Security.md](05-Notes/Database-Security.md) |

**الكتب:**
- Introduction to Cybersecurity
- Introduction to Computer Security
- Stallings, *Cryptography and Network Security* (2022)

## فيديوهات المحاضرات
| # | الموضوع | الفيديو | الحالة |
|---|---|---|---|
| 1 | Chapter 1, Part 1 | [Lecture 1](https://youtu.be/XZVM5NgDSVY) (31:50) | ✅ [تفريغ](01-Lectures/Lecture-01/transcript.md) و [تحليل](01-Lectures/Lecture-01/notes.md). يغطي حتى CIA |
| 2 | Chapter 1, Part 2 | [Lecture 2](https://youtu.be/NAZGIa6CLCA) (30:54) | ⏳ لا توجد ترجمة تلقائية، نحتاج ملف الصوت |
| 3 | Chapter 1, Part 3 | [Lecture 3](https://youtu.be/DvuTj3r3IQw) (23:45) | ⏳ لا توجد ترجمة تلقائية، نحتاج ملف الصوت |
| 4 | Chapter 2, Part 1 | [Lecture 4](https://youtu.be/MDI82oEeRlA) (32:11) | ⏳ لا توجد ترجمة تلقائية، نحتاج ملف الصوت |
| 5 | Chapter 2, Part 2 | [Lecture 5](https://youtu.be/nYBYgVOxTWo) (49:49) | ⏳ لا توجد ترجمة تلقائية، نحتاج ملف الصوت |
| 6 | Chapter 2, Part 3 | [Lecture 6](https://youtu.be/FKhWCbGSsC8) (41:20) | ⏳ لا توجد ترجمة تلقائية، نحتاج ملف الصوت |
| 7 | Cryptography, Part 1 | [Lecture 7](https://youtu.be/RsD4yzAeo80) | ⏳ لا توجد ترجمة تلقائية، نحتاج ملف الصوت |
| 8 | Cryptography, Part 2 | [Lecture 8](https://youtu.be/5-JnxZE39ww) | ⏳ لا توجد ترجمة تلقائية، نحتاج ملف الصوت |
| 9 | Cryptography, Part 3 | [Lecture 9](https://youtu.be/oSF-b2Z6PyE) | ⏳ لا توجد ترجمة تلقائية، نحتاج ملف الصوت |
| 10 | Cryptography, Part 4 | [Lecture 10](https://youtu.be/fiOrHsVnkuQ) | ⏳ لا توجد ترجمة تلقائية، نحتاج ملف الصوت |
| 11 | Cryptography, Part 5 | [Lecture 11](https://youtu.be/Pz6TU4M2M5o) | ⏳ لا توجد ترجمة تلقائية، نحتاج ملف الصوت |
| 12 | Cryptography, Part 6 | [Lecture 12](https://youtu.be/zX1Q1rmAmyM) | ✅ [تفريغ Whisper](01-Lectures/Lecture-12/transcript.md) و [تحليل](01-Lectures/Lecture-12/notes.md): One-Time Pad، العشوائية، DES |
| 13 | Cryptography, Part 7 | [Lecture 13](https://youtu.be/WBXYtSnRJe4) | ⏳ نحتاج ملف الصوت |
| 14 | Cryptography, Part 8 | [Lecture 14](https://youtu.be/Gav1xVsIYeQ) | ⏳ نحتاج ملف الصوت |
| 15 | Cryptography, Part 9 | [Lecture 15](https://youtu.be/Q1rPHPMw6Ak) | ⏳ نحتاج ملف الصوت |
| 16 | Cryptography, Part 10 | [Lecture 16](https://youtu.be/wELAF2s6U24) | ⏳ نحتاج ملف الصوت |
| 17 | Cryptography Key Management, Part 1 | [Lecture 17](https://youtu.be/BewQseJ-f5Q) | ⏳ نحتاج ملف الصوت |
| 18 | Cryptography Key Management, Part 2 | [Lecture 18](https://youtu.be/yOY7qvXVW3c) | ⏳ نحتاج ملف الصوت |
| 19 | Security Policy, Part 1 | [Lecture 19](https://youtu.be/TLTmcidmuYU) | ⏳ نحتاج ملف الصوت |
| 20 | Security Policy, Part 2 | [Lecture 20](https://youtu.be/U2TAEoluTDw) | ⏳ نحتاج ملف الصوت |
| 21 | Security Policy, Part 3 | [Lecture 21](https://youtu.be/gaYDzuuKv9M) | ⏳ نحتاج ملف الصوت |

> تحققنا بتاريخ 2026-10-18: المحاضرة 1 فقط لها ترجمة تلقائية (ar-orig). المحاضرات 2–6 بلا ترجمة، والمحاضرة 2 مرفوعة منذ 5 أيام على الأقل، فالترجمة غالباً لن تُولَّد. **الحل:** يرفع الطالب ملفات الصوت (mp3) وتُفرَّغ بـ faster-whisper (large-v3-turbo).
>
> **تحديث 2026-12-22:** صوت المحاضرات 1–12 موجود في Drive، في مجلد `محاضرات امن الملعومات/InfoSec-Lectures`، والمحاضرة 09 ملف `.part` غير مكتمل. أداة Drive تحمّل حتى 10 ميغا فقط، فلم ينزل إلا 12. باقي الملفات تحتاج مشاركة المجلد بالرابط، أو صوتاً بجودة أقل (24kbps).

## التقييمات
| التقييم | الموعد | التفاصيل | التحضير |
|---|---|---|---|
| النشاط الأول | السبت 07/11/2026، من 10 صباحاً حتى 4 مساءً | 25 سؤال في 30 دقيقة، والمادة Chapter 1 و Chapter 2 كاملين | [اختبار تدريبي](04-Exams/Activity-1-Practice.html) ([نسخة منشورة](https://claude.ai/artifact/4zYtVgcMjMWj2ZqQxVXeCJ))، و[بنك أسئلة النشاط مع الحل](04-Exams/Activity-1-Question-Bank.md) (50 سؤالاً) |

## نقاط مفتوحة
- [ ] سؤال للدكتور: في DES، هل يعتمد K[0] = PC-2(C0D0) كما في السلايد، أم K1 بعد الإزاحة كما في المعيار؟
- [ ] أسئلة التدريب على Chapter 1 و 2، وعلى DES و Key Exchange و DB Security: لم يُجب عليها الطالب بعد.
