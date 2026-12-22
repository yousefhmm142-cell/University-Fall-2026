# المحاضرة 12: Cryptography, Part 6 (One-Time Pad، العشوائية، Block Ciphers، DES)

- **الفيديو:** [Lecture 12](https://youtu.be/zX1Q1rmAmyM)
- **المرجع الذي يشرح منه الدكتور:** Chapter 8 من كتاب **Introduction to Computer Security** [00:01]
- **التفريغ الكامل:** [transcript.md](transcript.md)
- ⚠️ سلايدات Cryptography لم تصلني بعد، فهذا التحليل من كلام الدكتور وحده، مع تصحيح المصطلحات.

---

## 1) تقييم One-Time Pad [00:24–03:05]

**المزايا:**
- المفتاح **يُستخدم مرة واحدة فقط** (*used only once*).
- المفتاح **عشوائي**، و**طوله بطول النص الأصلي**.
- التشفير بعملية **XOR**.
- *"Information theoretically secure"*: كل النصوص الأصلية المحتملة **متساوية الاحتمال**، فلا يمكن كسره.

**العيوب (Disadvantages):** ⭐
1. **Key is as long as the plaintext:**
   - صعوبة **إرسال المفتاح** للمستقبل (*how does sender get key to receiver securely*).
   - **حِمل على الشبكة (bandwidth):** ملف حجمه 1 GB يحتاج مفتاحاً حجمه 1 GB.
2. **توليد المفتاح:** أمانه يعتمد على *"keys generated using **truly random** sources"*، وهذا صعب.

**البديل:** **Stream cipher** يستخدم **Pseudo-Random Number Generator (PRNG)** لتوليد المفتاح [03:05].

## 2) العشوائية (Randomness) [03:13–08:15]

- *"Randomness closely related to **unpredictability**"*.
- **Pseudo-random:** الترجمة الحرفية "أرقام عشوائية كاذبة"، لأنه **يمكن إعادة توليدها**. وهي *"sequences appear random to a **computationally bounded adversary**"*.
- **أشهر PRNG في التشفير: RC4**، ويُستخدم على نطاق واسع في بروتوكولات الإنترنت وفي Windows [03:46]. ⭐ (وهذا يؤكد أن RC4 **Stream cipher**، كما في سؤال النشاط)

**أين تحتاج أنظمة التشفير أرقاماً عشوائية غير متوقعة؟**
- مفاتيح **One-time pad**.
- **المفاتيح السرية** لـ DES و AES (أمثلة Symmetric).
- الأعداد الأولية **p و q** في **RSA** (Rivest–Shamir–Adleman).
- المفاتيح الخاصة في **Elliptic Curve Cryptography**.
- خوارزميات المصادقة (authentication).

**True Random Number Generation (مصادر فيزيائية):**
- **Hardware-based:** ظواهر فيزيائية، مثل الوقت بين انبعاثات **التحلل الإشعاعي**، و**thermal noise** في semiconductor diode أو resistor، و**free-running oscillator**، وشحن **capacitor**. ومن أمثلة الدكتور: درجات الحرارة، سرعة الرياح، شدة التيار.
- **Software-based:** system clock، **الوقت بين ضغطات المفاتيح أو حركات الماوس** (مثاله: "مستحيل أحرك الماوس بنفس الإحداثيات")، محتوى input/output buffers، مدخلات المستخدم، قيم النظام مثل system load و network statistics.
- **المشكلة:** *"individually these sources are very **weak**"*، وكلها قابلة للمراقبة والتلاعب.
- **الحل الجزئي:** دمج المخرجات بـ **complex mixing function**، مثل **hashing** لدمج البتات. لكن الدكتور قال [08:04]: **"حتى بعملية الدمج… مش secure بالشكل المطلوب"**.

## 3) Block Cipher [08:15–09:25]

- **التعريف:** دالة تحوّل **n-bit plaintext block** إلى **n-bit ciphertext block**. والـ **n** اسمه **block length**.
- *"May be viewed as a simple **substitution** cipher with a large character size"*.
- الدالة **parameterized by a key**، وفك التشفير يستخدم نفس المفتاح.
- **الأمثلة التي ذكرها:** DES، AES، Blowfish، RC5، RC6.

## 4) DES: التاريخ والخصائص [09:25–14:40] ⭐⭐

| البند | التفاصيل |
|---|---|
| الأصل | **IBM** طورت **Lucifer cipher** أواخر الستينيات وأوائل السبعينيات، وهو **Feistel cipher** |
| 1973 | NBS (أصبحت لاحقاً **NIST**) طلبت مقترحات لمعيار تشفير وطني، فقدمت IBM نسخة معدلة من Lucifer صارت **DES** |
| الاعتماد | الدكتور ذكر **1975** و **1977**. المعيار نُشر رسمياً عام **1977**، و**free license** |
| الاستخدام | البنوك والصناعة منذ 1977، و*"most used block cipher in the world"* |
| الغرض | تشفير البيانات **unclassified (غير المصنفة)** |
| حجم الكتلة | **64 bits** |
| المفتاح | **64 bits** يصبح **56 bits** فعلياً بعد حذف بتات parity |
| الجولات | **16 rounds**، ولكل جولة **subkey** طوله **48 bits** مولّد من المفتاح الأصلي |
| الوحدة الأساسية | **bit**، والعمليات **substitution** و **transposition (permutation)** على البتات |
| النوع | **Product cipher** |
| نهايته | حوالي عام 2000 تقرر استبداله بخوارزمية أخرى، وهي **AES** |

## 5) نقاط ضعف DES [14:40–18:47] ⭐⭐

1. **المفتاح قصير جداً (56 bit):** مع تطور العتاد يمكن كسره بـ **Brute force / exhaustive key search** في **أيام** بدل سنوات. "2 أس 56 مش رقم كبير كتير اليوم".
2. **قرارات التصميم لم تُنشر:** لذلك كان هناك شك أن الـ **S-boxes** فيها **backdoors**.
3. **مفاتيح ضعيفة:**
   - **4 weak keys:** المفتاح هو معكوس نفسه (Encrypt مرتين يرجع النص الأصلي).
   - **12 semi-weak keys:** كل مفتاح له مفتاح آخر semi-weak هو معكوسه.
4. **Complementation property:** خاصية التكامل في DES.
5. **S-boxes:** لها خصائص منتظمة، مثل توزيع **غير عشوائي** للأعداد الفردية والزوجية، ومخرجات صندوق تعتمد على مدخلات صندوق آخر.
6. **بعد 5 جولات** يصبح كل بت مخرج معتمداً على كل بت مفتاح وكل بت مدخل.

**Differential Cryptanalysis** (**Biham و Shamir، 1990**) [17:35]: هجوم على DES يحتاج عدداً كبيراً جداً من أزواج plaintext/ciphertext المختارة. وجعل مفاتيح الجولات مستقلة **لا يمنع** الهجوم.
> ⚠️ الرقم الذي قاله الدكتور مشوّه في التفريغ ("2 to 43"؟). المعروف علمياً: Differential يحتاج **2⁴⁷ chosen plaintexts**، و Linear cryptanalysis (Matsui) يحتاج **2⁴³ known plaintexts**. سأطابقه مع السلايد عندما يصلني.

## 🎯 إشارات للامتحان
- **عيوب One-Time Pad** (طول المفتاح، وتوزيعه، وتوليده عشوائياً): سؤال "disadvantage" محتمل جداً.
- **RC4 = PRNG / Stream cipher**، مستخدم في الإنترنت و Windows.
- **أرقام DES:** 64 block، و56 key، و16 rounds، و48 subkey، و1977، و IBM Lucifer.
- **لماذا استُبدل DES؟** المفتاح قصير، فهو عرضة لـ Brute force.
- **4 weak و 12 semi-weak keys.**
