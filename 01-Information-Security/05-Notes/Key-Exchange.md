# Key Exchange / Key Management (Chapter 9)

> **المصدر:** ملف Key Exchange Protocol (31 سلايد)

## 1) المشكلة (Key Distribution Problem)
الخوارزميات المتماثلة مثل DES و Rijndael تحتاج **مفتاحاً مشتركاً**. فكيف يبدأ Alice و Bob دون إرساله مكشوفاً؟ هذه هي **Bootstrap problem**.

**الحلول الثلاثة:**
1. **Physical Distribution**: ساعي موثوق، وكان سائداً حتى السبعينيات.
2. **Distribution Protocol**: طرف ثالث موثوق.
3. **Public Key Cryptography**: **الأكثر استخداماً**.

**الحساب** ⭐
- بدون طرف ثالث: n(n−1)/2 مفتاحاً. لعدد 10,000 طالب: **49,995,000 ≈ 50 مليون**.
- مع خادم موثوق: **n** مفاتيح فقط، أي 10,000.

## 2) نوعا المفاتيح ⭐
| | Interchange Key | Session Key |
|---|---|---|
| مرتبط بـ | **المستخدم** | **جلسة الاتصال** |
| المدة | طويل الأمد | قصير الأمد |
| أثر كشفه | **كارثي** | لا يؤثر على الأمن طويل المدى |

**فائدة Session Key:**
- يقلل حجم البيانات المشفرة بمفتاح واحد.
- يمنع هجمات معينة، مثل مثال **BUY/SELL**: Eve تشفّر الاحتمالين بمفتاح Bob العام، ثم تقارن مع الرسالة المعترضة فتعرف المحتوى.

**مبدأ:** كل الأنظمة والبروتوكولات معروفة للجميع، والسر الوحيد هو المفاتيح. وكل ما يُرسل يُفترض أن المهاجم يعرفه.

## 3) Certificates و Digital Signature
- **Certificate:** "جواز سفر إلكتروني" يثبت الهوية ضمن PKI.
- **Digital signature:** تقنية رياضية للتحقق من **authenticity و integrity** للرسالة.

## 4) Diffie-Hellman ⭐⭐⭐
| | Alice | Bob |
|---|---|---|
| السر | x_A < q | x_B < q |
| المفتاح العام | y_A = α^x_A mod q | y_B = α^x_B mod q |
| المفتاح المشترك | K = (y_B)^x_A mod q | K = (y_A)^x_B mod q |

- **q** عدد أولي، و**α** جذر أولي (primitive root) لـ q.
- المفتاح **لا يُرسل أبداً**، فقط أجزاؤه.
- الأمان قائم على صعوبة **Discrete Logarithm**.
- اقترحه Diffie و Hellman عام **1976**، وسبقهما James Ellis سراً عام 1970.
- **لا يُستخدم لإرسال رسالة**، فقط لإنشاء مفتاح مشترك.

**مثال السلايد (q = 353، α = 3، x_A = 97، x_B = 233):** تم التحقق منه ✓
- y_A = **40**
- y_B = **248**
- K = **160**

**تمرين السلايد (q = 13، α = 2):** القيم اختيارية، مثلاً x_A = 5 و x_B = 8.
- y_A = 32 mod 13 = **6**
- y_B = 256 mod 13 = **9**
- عند Alice: K = 9^5 mod 13 = **3**
- عند Bob: K = 6^8 mod 13 = **3** ✓

> **حيلة:** في الأس الكبير، اعمل بتربيع متكرر وخذ mod بعد كل خطوة.

## 5) البروتوكولات
**الرموز:**
- `{M}k`: الرسالة M مشفرة بالمفتاح k.
- `||`: دمج (concatenation).
- **Nonce**: رقم عشوائي يُستخدم مرة واحدة.
- **Timestamp**: وقت الحدث، يُضبط عبر **NTP**.

**أ) Simple Protocol (مع Cathy):**
```
1. A → C : {B}Kac
2. C → A : {Kab}Kac || {Kab}Kbc
3. A → B : {Kab}Kbc
```
**مشاكله:** Bob لا يعرف أنه يكلم Alice فعلاً، و**Replay attack** على الرسالة 3، و**إعادة استخدام session key**. مثال السلايد: "deposit $199 in my account".

**ب) Needham-Schroeder** ⭐⭐
```
1. A → C : {A || B || Na}
2. C → A : {A || B || Na || Kab || {A || Kab}Kbc}Kac
3. A → B : {A || Kab}Kbc
4. B → A : {Nb}Kab
5. A → B : {Nb − 1}Kab
```
- **المزايا:** يمنع eavesdropping و replay و modification و masquerading.
- **الثغرة:** **يفشل إذا انكشف Kab**، لأن Eve تعيد الرسائل الثلاث الأخيرة وتنتحل شخصية Alice.

**ج) Needham-Schroeder + Timestamps** (Denning و Sacco 1981): نضيف **T** في الرسالتين 2 و 3.
- يمنع إعادة مفاتيح الجلسة القديمة.
- **يحتاج تزامن الساعات**، وإلا قد يرفض رسائل صحيحة أو يقبل رسائل معادة.
- **أساس Kerberos** المستخدم في Windows ⭐

**د) التبادل بالمفتاح العام:**
- **Version 1:** `A → B : {Kab}eB`. عرضة للـ forgery و replay، لأن eB معروف للجميع.
- **Version 2:** `A → B : {{Kab}dA}eB`. الحل: Alice توقّع أولاً بمفتاحها الخاص dA.

**هـ) Merkle 1979:** A يولّد زوج مفاتيح مؤقت ويرسل المفتاح العام، فيرسل B مفتاح الجلسة مشفراً به. **المشكلة:** الخصم يعترض طرفي البروتوكول وينتحل كليهما (MITM).

**و) Public-Key Distribution of Secret Keys (مع nonces):**
```
1. A → B : E_KUb[N1 || IDA]
2. B → A : E_KUa[N1 || N2]
3. A → B : E_KUb[N2]
4. A → B : E_KUb[E_KRa[Ks]]
```

**توزيع المفاتيح العامة يتم بأربع طرق:** Public announcement، Publicly available directory، Public-key authority، Public-key certificates.
