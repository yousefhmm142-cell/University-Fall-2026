# Database Security and Authorization (Chapter 23)

> **المصدر:** ملف Database Security (73 سلايد، Elmasri & Navathe). يبدو أنه يقابل "Access Control and Security Policy" في صفحة المقرر.

## 1) التهديدات والإجراءات المضادة
- **التهديدات:** فقدان Integrity، أو Availability، أو Confidentiality.
- **الإجراءات المضادة الأربعة:**
  - Access control
  - **Inference control** (لقواعد البيانات الإحصائية)
  - **Flow control**
  - Encryption
- **نوعا الآليات:** Discretionary و Mandatory.

## 2) صلاحيات الـ DBA الأربع ⭐
| الصلاحية | نوعها |
|---|---|
| 1. Account creation | **Access control** |
| 2. Privilege granting | **Discretionary** |
| 3. Privilege revocation | **Discretionary** |
| 4. Security level assignment | **Mandatory** |

- **Audit trail:** سجل يُستخدم أساساً لأغراض الأمن.
- **Database audit:** مراجعة السجل عند الشك بتلاعب.

## 3) DAC
- **مستويان:**
  - Account level: CREATE SCHEMA/TABLE، CREATE VIEW، ALTER، DROP، MODIFY، SELECT.
  - Relation level.
- **Access Matrix:** الصفوف = **Subjects**، والأعمدة = **Objects**، والخلية M(i,j) = الصلاحيات.
- **Owner** الجدول هو من أنشأه، وله كل الصلاحيات عليه.
- **صلاحيات SQL على الجدول:** SELECT، MODIFY (UPDATE/DELETE/INSERT)، REFERENCES.
- **فقط UPDATE و INSERT** (وكذلك REFERENCES) يمكن تحديدها بأعمدة معينة. أما SELECT و DELETE فلا ⭐
- لإنشاء VIEW تحتاج **SELECT على كل الجداول** الداخلة في تعريفه.
- **Views** آلية تفويض بحد ذاتها، لتحديد أعمدة أو صفوف معينة.

**مثال A1 ← A2، A3، A4:**
```sql
GRANT CREATETAB TO A1;   -- أو: CREATE SCHEMA EXAMPLE AUTHORIZATION A1;
GRANT INSERT, DELETE ON EMPLOYEE, DEPARTMENT TO A2;              -- بلا تمرير
GRANT SELECT ON EMPLOYEE, DEPARTMENT TO A3 WITH GRANT OPTION;
GRANT SELECT ON EMPLOYEE TO A4;          -- A4 لا يستطيع التمرير
REVOKE SELECT ON EMPLOYEE FROM A3;       -- يُسحب تلقائياً من A4 أيضاً
CREATE VIEW A3EMPLOYEE AS SELECT NAME, BDATE, ADDRESS FROM EMPLOYEE WHERE DNO = 5;
GRANT SELECT ON A3EMPLOYEE TO A3 WITH GRANT OPTION;
GRANT UPDATE ON EMPLOYEE (SALARY) TO A4;
```

**حدود التمرير** (غير موجودة في SQL):
- **Horizontal = i**: يمنح لـ i حسابات كحد أقصى.
- **Vertical**: يحد **عمق** سلسلة المنح.

## 4) MAC و Bell-LaPadula ⭐⭐⭐
**الترتيب:** TS > S > C > U. التصنيف للـ subject اسمه **clearance**، وللـ object اسمه **classification**.

| الخاصية | الشرط | الشعار |
|---|---|---|
| **Simple security property** | القراءة فقط إذا class(S) **≥** class(O) | **No read up** |
| **\* property** | الكتابة فقط إذا class(S) **≤** class(O) | **No write down** |
| **Strong \* property** | الكتابة فقط إذا class(S) **=** class(O) | نفس المستوى |

**العلاقة متعددة المستويات:** R(A1, C1, A2, C2, …, An, Cn, **TC**)
- **TC** = **أعلى** تصنيف داخل الصف.
- **Apparent key:** المفتاح الأساسي لو كانت العلاقة أحادية المستوى.
- **Filtering:** اشتقاق الصفوف الأدنى من صف أعلى.
- **Polyinstantiation:** عدة صفوف بنفس apparent key وقيم مختلفة حسب المستوى، مثل "Ahmed" في Table 2.1.
- **Entity integrity:** صفات apparent key غير null وبنفس التصنيف، وباقي الصفات تصنيفها ≥ تصنيفه.
- **Null integrity و Interinstance integrity:** إذا أمكن اشتقاق صف من صف أعلى، يكفي تخزين الأعلى.

## 5) DAC و MAC و RBAC ⭐
| | DAC | MAC | RBAC |
|---|---|---|---|
| الميزة | **مرونة عالية** | **حماية عالية**، يمنع أي تدفق غير قانوني | الصلاحيات مرتبطة **بالأدوار** |
| العيب | **عرضة لـ Trojan horses** | **صارم جداً**، وبيئات محدودة | — |
| ملاحظة | يُفضّل عملياً (أفضل توازن) | يُدمج عادة مع DAC | ظهر في التسعينيات، مع CREATE / DESTROY ROLE، و role hierarchy، و temporal constraints، ومناسب للويب |

**E-Commerce:** حماية المعرفة والخبرة أيضاً، و content-based access control، و**credentials** (خصائص المستخدم كالعمر والمنصب). ويُعتقد أن XML يلعب دوراً رئيسياً.

## 6) Statistical DB، و Flow control، و Covert channels
- **Statistical DB:** يُسمح فقط بالدوال الإجمالية (COUNT، SUM، MIN، MAX، AVG، STD). الخطر هو **الاستنتاج** حين تكون الفئة صغيرة.
- **Flow control:** أبسط سياسة بفئتين C و N، تسمح بكل تدفق **إلا من C إلى N**.
- **Covert channel:** ينقل المعلومات من مستوى أعلى إلى أدنى بطرق غير مشروعة، وهو نوعان:
  - **Storage channels:** لا تحتاج تزامناً زمنياً.
  - **Timing channels:** تعتمد على توقيت الأحداث.

## 7) التشفير
- **DES:** كتلة 64 بت، و16 دورة، و substitution + permutation.
- **AES:** من NIST، وكتلة **128 بت**.
- **Public key** (Diffie و Hellman 1976): مكوناته **الستة** هي Plaintext، Encryption algorithm، Public key، Private key، Ciphertext، Decryption algorithm.
  - المرسل يشفّر بمفتاح **المستقبل العام**، والمستقبل يفك بمفتاحه **الخاص**.
- **RSA** (1978، MIT: Rivest و Shamir و Adleman):
  - n = a × b، حيث a و b عددان أوليان.
  - e أولي نسبياً مع (a−1)(b−1).
  - d × e ≡ 1 mod (a−1)(b−1).
  - التشفير C = P^e mod n، وفك التشفير (P^e)^d mod n = P.
  - e و d **قابلان للتبديل**.
- **Digital signature:** يجب أن **يختلف في كل استخدام**، ويتحقق ذلك بجعله دالة في **الرسالة + timestamp**.
