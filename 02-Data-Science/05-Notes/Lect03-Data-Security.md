# المحاضرة 3 — Data Security Issues (+ Python Operators)

> **المصدر:** سلايدات `Data science-Bachelor 27-10-2026.pptx` (14 سلايد).
> ⏳ **تسجيل المحاضرة (28-10، OneDrive) لم أستطع تحميله**، فهذا الملخص مبني على **السلايدات فقط**، بدون كلام الدكتور. سيُضاف شرحه عند وصول التسجيل.
>
> هذا هو آخر موضوع في **الوحدة الأولى (Unit I)** حسب السيلابس.

---

## 1) ما هو أمن البيانات؟ — What is Data Security?

### الفكرة ببساطة
أمن البيانات هو حماية بيانات المؤسسة من ثلاثة أشياء:
- أن **يصل إليها** شخص غير مصرّح له،
- أن **تُدمَّر أو تُشفَّر** (مثل Ransomware)،
- أن **تُعدَّل أو تُفسَد**.

وفي نفس الوقت يجب أن تبقى البيانات **متاحة** لكل من له صلاحية في المؤسسة.

### التعريف (Slide 2)
> Data security is the process of **protecting corporate data** and **preventing data loss through unauthorized access**. This includes protecting your data from attacks that can **encrypt or destroy** data, such as **ransomware**, as well as attacks that can **modify or corrupt** your data. Data security also ensures data is **available** to anyone in the organization who has access to it.

- بعض الصناعات تحتاج مستوى أمان عالياً لتلتزم بـ **data protection regulations**:
  - من يعالج **بيانات بطاقات الدفع (payment card)** يجب أن يخزنها بأمان.
  - مؤسسات الرعاية الصحية في أمريكا يجب أن تحمي **PHI (Private Health Information)** وفق معيار **HIPAA**.

---

## 2) Data Security vs Data Privacy (Slide 3) ⭐

**Data Privacy** هي التمييز بين نوعين من البيانات:
- بيانات **يمكن مشاركتها** مع طرف ثالث: **non-private data**.
- بيانات **لا يمكن مشاركتها**: **private data**.

**الجانبان الأساسيان لتطبيق الخصوصية:**
| الجانب | المعنى |
|---|---|
| **Access control** | كل من يحاول الوصول يجب أن يكون **authenticated** (التحقق من هويته) و **authorized** (يصل فقط لما يُسمح له به) |
| **Data protection** | حتى لو وصل شخص غير مصرّح له، **لا يستطيع رؤيتها أو إتلافها**، عن طريق **encryption** (لا تُقرأ بدون private key) و **data loss prevention** (يمنع نقل البيانات الحساسة خارج المؤسسة) |

### 🎯 الفرق الجوهري (حفظ حرفي)
> The primary difference is that **data privacy** mainly focuses on **keeping data confidential**, while **data security** mainly focuses on **protecting from malicious activity**.

| | Data Privacy | Data Security |
|---|---|---|
| التركيز | **السرية (confidential)** | **الحماية من النشاط الخبيث (malicious activity)** |
| العلاقة | بينهما **تداخل كبير**: نفس آليات الخصوصية جزء من استراتيجية الأمن | |

---

## 3) مخاطر أمن البيانات — Data Security Risks (6 مخاطر)

| # | الخطر | التعريف المختصر | الكلمة المفتاحية |
|---|---|---|---|
| 1 | **Accidental Exposure** | نسبة كبيرة من الاختراقات **ليست هجوماً خبيثاً**، بل **إهمال أو خطأ** من الموظفين: مشاركة البيانات، أو منح صلاحية، أو فقدانها، أو سوء التعامل معها، لعدم معرفتهم بسياسات الأمن | **negligent / accidental** |
| 2 | **Phishing & Social Engineering** | **التلاعب بالأشخاص وخداعهم** ليعطوا معلومات خاصة أو صلاحيات. **Phishing** = رسائل تبدو من **مصدر موثوق** لكنها من مهاجم | **manipulating / tricking** |
| 3 | **Insider Threats** | موظفون يهددون أمن البيانات **عن غير قصد أو عن قصد** (3 أنواع، في الجدول التالي) | **employees** |
| 4 | **Ransomware** | **malware** يصيب الأجهزة و**يشفّر البيانات**، ثم تظهر رسالة **فدية** مقابل مفتاح فك التشفير، وكثيراً **حتى الدفع لا يفيد** وتضيع البيانات | **encrypts + ransom** |
| 5 | **Data Loss in the Cloud** | عند نقل البيانات للـ Cloud يصعب التحكم بها: الوصول من **أجهزة شخصية** و**شبكات غير آمنة**، وسهولة مشاركة ملف مع غير المصرّح لهم | **personal devices / unsecured networks** |
| 6 | **Injection (SQLi)** | **SQL injection**: إضافة **كود خبيث** إلى **استعلام قاعدة بيانات يبدو بريئاً**، لسرقة البيانات أو تنفيذ عمليات غير مرغوبة | **malicious code in a query** |

### أنواع Insider Threats الثلاثة ⭐
| النوع | الوصف |
|---|---|
| **Non-malicious insider** | يسبب الضرر **بالخطأ**، أو بالإهمال، أو لعدم معرفته بإجراءات الأمن |
| **Malicious insider** | يحاول **عمداً** سرقة البيانات أو إيذاء المؤسسة **لمصلحة شخصية** |
| **Compromised insider** | **لا يعلم** أن حسابه أو بياناته **سُرقت من مهاجم خارجي**، فالمهاجم يتصرف كأنه مستخدم شرعي |

> 🎯 **فخ:** موظف سُرقت كلمة مروره دون علمه هو **Compromised**، وليس Malicious ولا Non-malicious.

---

## 4) حلول وتقنيات أمن البيانات — Common Solutions (5 حلول)

| # | الحل | الفكرة |
|---|---|---|
| 1 | **Data Discovery and Classification** | لتحمي بياناتك يجب أن تعرف **نوعها، ومكانها، وفيمَ تُستخدم**. **Data detection** أساس معرفة ما لديك، و**Data classification** تحدد **أي البيانات حساسة** وتحتاج حماية، فتبني حلولاً **scalable** |
| 2 | **Data Masking** | إنشاء **نسخة اصطناعية (synthetic)** من بيانات المؤسسة لاستخدامها في **software testing** والتدريب وغيرها مما لا يحتاج البيانات الحقيقية. الهدف: حماية البيانات مع توفير **بديل يعمل** |
| 3 | **Data Encryption** | تحويل البيانات من **plaintext** (مقروء) إلى **ciphertext** (غير مقروء)، ولا تُقرأ إلا بعد فك التشفير بـ **decryption key**. وفي **public-key cryptography** **لا حاجة لمشاركة مفتاح فك التشفير**، فلكل من المرسل والمستقبل مفتاحه، وهذا **أكثر أماناً** |
| 4 | **Password Hygiene** | من أبسط الممارسات: كلمات مرور **فريدة وقوية**. بدون إدارة مركزية يستخدم الناس كلمات سهلة أو نفس الكلمة لعدة خدمات، فتنجح **password spraying** و**brute force attacks** |
| 5 | **Authentication and Authorization** | طرق تحقق قوية مثل **OAuth** للأنظمة على الويب، ويُنصح بشدة بفرض **multi-factor authentication (MFA)** عند طلب بيانات حساسة أو شخصية |

### ⚠️ فخاخ متوقعة
- **Data Masking ≠ Encryption**: الـ Masking **بيانات بديلة اصطناعية** للاختبار، أما الـ Encryption فهي **نفس البيانات مشفّرة** وتُستعاد بالمفتاح.
- **Authentication** = من أنت؟ (التحقق من الهوية). **Authorization** = ماذا يُسمح لك؟ (الصلاحيات).
- **Ransomware يشفّر** البيانات، أما **SQL Injection** فيحقن كوداً في **استعلام**.

---

## 5) Python: العمليات الحسابية والمنطقية (Slides 12–13)

> عنوان السلايدات بقي "Data security issues"، لكن محتواها **بداية العملي بـ Python**.

### Arithmetic operations
```python
x = 10
y = 3
print(x / y)    # 3.3333333333333335  ← قسمة عادية (float)
print(x // y)   # 3                   ← floor division: الجزء الصحيح فقط
print(x % y)    # 1                   ← modulus: باقي القسمة
print(x ** y)   # 1000                ← أُس: 10³
```

### Logical operations
```python
a = True
b = False
print(a and b)  # False  ← and: صحيح فقط إذا كان الاثنان صحيحين
print(a or b)   # True   ← or: صحيح إذا كان أحدهما صحيحاً
print(not a)    # False  ← not: يعكس القيمة
```

| العامل | الاسم | مثال | الناتج |
|---|---|---|---|
| `/` | Division | `10 / 3` | `3.333…` |
| `//` | Floor division | `10 // 3` | `3` |
| `%` | Modulus | `10 % 3` | `1` |
| `**` | Exponent | `10 ** 3` | `1000` |

> 🎯 **سؤال كلاسيكي:** ما ناتج `print(2 // 10)` و `print(2 % 10)`؟ الجواب **0** و **2**. هذا موجود في ملف Lect#1 الذي شرحه الدكتور.

---

## 6) أسئلة مراجعة ذاتية

**MCQ**
1. The primary focus of data privacy is:
   (a) protecting from malicious activity (b) keeping data confidential (c) encrypting all data (d) backing up data
2. An employee whose credentials were stolen by an external attacker without their knowledge is a:
   (a) Malicious insider (b) Non-malicious insider (c) Compromised insider (d) Phisher
3. Creating a synthetic version of data for software testing is called:
   (a) Data Encryption (b) Data Masking (c) Data Discovery (d) Data Classification
4. Malware that encrypts corporate data and demands payment for the key is:
   (a) Phishing (b) SQL injection (c) Ransomware (d) Password spraying
5. Healthcare organizations in the USA must secure PHI in line with:
   (a) GDPR (b) HIPAA (c) OAuth (d) ISO
6. What is the output of `print(10 // 3)`?
   (a) 3.33 (b) 3 (c) 1 (d) 1000

**True / False**
7. Most data breaches are the result of malicious attacks.
8. In public-key cryptography, the decryption key must be shared between the sender and recipient.
9. Access control requires users to be both authenticated and authorized.

<details>
<summary>الإجابات</summary>

1. **(b)**. أما (a) فهي تعريف Data Security.
2. **(c) Compromised insider**.
3. **(b) Data Masking**.
4. **(c) Ransomware**.
5. **(b) HIPAA**.
6. **(b) 3**.
7. **False**: السلايد يقول "A large percentage of data breaches are **not** the result of a malicious attack" (Accidental Exposure).
8. **False**: "there is **no need** to share the decryption key".
9. **True**.
</details>
