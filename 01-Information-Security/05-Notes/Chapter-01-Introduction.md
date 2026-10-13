# Chapter 1: Introduction to Information Security

> **المصدر:** سلايدات Chapter 1 (39 سلايد، Principles of Information Security 4th Ed.)
> **شرح الدكتور:** [المحاضرة 1](../01-Lectures/Lecture-01/notes.md)

## 1) التعريف
> *"The protection of information and its critical elements, including systems and hardware that use, store, and transmit that information."*

- **أدوات تحقيقه:** policy, awareness, training, education, technology
- **تعريف Jim Anderson (2002):** *"a well-informed sense of assurance that the information risks and controls are in balance"*

## 2) التطور التاريخي
| المرحلة | أهم ما حدث |
|---|---|
| **WWII** | بداية التهديدات. أول الحواسيب الكبيرة (Mainframes) صُنعت لكسر الشيفرات، مثل **Enigma** |
| **1970s–80s** | **ARPANET** ومشاكله: لا إجراءات أمان لاتصالات dial-up، ولا تعريف أو تفويض للمستخدمين |
| | أواخر السبعينيات: ظهور **Microprocessor** فزادت القدرات وزادت التهديدات |
| | **Rand Report R-609**: **الورقة التي بدأت دراسة أمن الحاسوب** ⭐ |
| **1990s** | انتشار الشبكات وظهور الإنترنت، وكان الأمن **أولوية منخفضة** |
| **2000–الآن** | أمن جهازك يتأثر بأمن **كل جهاز متصل به** |

بعد R-609 اتسع نطاق الأمن من **الأمن المادي فقط** إلى: أمان البيانات، والحد من الوصول غير المصرح به، وإشراك أشخاص من مستويات متعددة في المؤسسة.

## 3) مثلث CIA ⭐⭐⭐
| الهدف | المعنى البسيط | مثال السلايد |
|---|---|---|
| **Confidentiality** | من لا يحق له لا يرى المعلومة | Bad guys cannot **see** messages |
| **Integrity** | المعلومة لم تُعدَّل عن أصلها | Bad guys cannot **change** messages |
| **Availability** | المعلومة متاحة عند الحاجة | The system is **operational** |

- **Confidentiality:**
  - **Data confidentiality**: لا تُكشف المعلومات لغير المصرح لهم.
  - **Privacy**: الفرد يتحكم بما يُجمع عنه، ومن يطّلع عليه.
- **Integrity:**
  - **Data integrity**: تتغير البيانات والبرامج فقط بطريقة محددة ومصرح بها.
  - **System integrity**: النظام يؤدي وظيفته دون تلاعب، متعمداً أو غير متعمد.
- **Availability**: الأنظمة تعمل بسرعة، والخدمة لا تُمنع عن المصرح لهم.
- **كيف نحقق CIA؟** Crypto algorithms، Secure systems، Software defenses.

## 4) قوائم بعددها 🔢
| القائمة | العدد | العناصر |
|---|---|---|
| Critical Characteristics of Information | **7** | Availability, Accuracy, Authenticity, Confidentiality, Integrity, Utility, Possession |
| Components of an IS | **6** | Software, Hardware, Data, People, Procedures, Networks |
| Data Types | **4** | Public → Private/internal (مثل PIN) → Confidential → Secret |
| Security Types | **6** | Physical, Personal, Operation, Communication, Network, Information |
| SecSDLC Phases | **6** | Investigation → Analysis → Logical Design → Physical Design → Implementation → Maintenance & change |

**Key concepts (السلايد 20):** Access, Asset, Attack, Control/Safeguard/Countermeasure, Exploit, Exposure, Loss, Protection Profile, Risk, Subjects and Objects, Threat, Threat Agent, Vulnerability.

## 5) McCumber Cube (CNSS Security Model) ⭐
- **الأبعاد الثلاثة:**
  - Confidentiality / Integrity / Availability
  - Storage / Processing / Transmission
  - Policy / Education / Technology
- 3 × 3 × 3 = **27 خلية**، كل خلية مجال يجب تأمينه.

## 6) Top-Down مقابل Bottom-Up ⭐
| | Bottom-Up | Top-Down |
|---|---|---|
| من يبدأ؟ | مديرو الأنظمة (Grassroots) | **الإدارة العليا** |
| الميزة | الخبرة التقنية للأفراد | سياسات وأهداف ومسؤوليات واضحة |
| النجاح | **نادراً**، لأنه يفتقد دعم المشاركين واستمرارية المؤسسة | **الأنجح**، خصوصاً مع SDLC |

## 7) الأدوار
- **CIO**: كبير مسؤولي التقنية، ويقدم المشورة في **التخطيط الاستراتيجي**.
- **CISO**: مسؤول عن تقييم أمن المعلومات وإدارته وتطبيقه، و**يتبع عادة الـ CIO** ⭐
- **فريق المشروع:** Champion, Team leader, Security policy developers, Risk assessment specialists, Security professionals, Systems administrators, End users

## 8) أفكار عامة
- **الأمن المطلق مستحيل**، فهو عملية مستمرة. ويجب **الموازنة بين الحماية والوصول**.
- **Security as Art:** لا قواعد ثابتة ولا دليل كامل.
- **Security as Science:** كل خلل له سبب تقني محدد، ولو توفر الوقت لأمكن إصلاحه.

## 9) تصنيف Cryptology (السلايد 5)
```
Cryptology
├── Cryptography
│   ├── Symmetric Ciphers → Block Ciphers / Stream Ciphers
│   ├── Asymmetric Ciphers
│   └── Protocols
└── Cryptanalysis
```

## ⚠️ ملاحظة على السلايدات
سلايد **Primary Goals** يقول: *"Making sure that those who should not see information"*. الجملة ناقصة، وصحتها *"…cannot see it"*.
