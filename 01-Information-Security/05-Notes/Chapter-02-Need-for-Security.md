# Chapter 2: The Need for Security

> **المصدر:** سلايدات Chapter 2 (70 سلايد، Principles of Information Security 4th Ed.)

## 1) الوظائف الأربع لأمن المعلومات في المؤسسة ⭐
1. Protects the organization's **ability to function**
2. Enables **safe operation of applications**
3. **Protects data** the organization collects and uses (data in motion و data at rest)
4. **Safeguards technology assets**

**المسؤولية:** تقع على **General Management و IT Management معاً**. أمن المعلومات قضية إدارية وبشرية **إضافة إلى** كونها تقنية.

## 2) Threat ≠ Vulnerability ≠ Attack ⚠️
| المصطلح | التعريف | تشبيه |
|---|---|---|
| **Threat** | object, person, or entity that represents a **constant danger** to an asset | لص موجود في الحي |
| **Vulnerability** | an identified **weakness** | باب بيتك مكسور |
| **Attack** | a **deliberate act that exploits** a vulnerability | اللص دخل فعلاً |
| **Threat agent** | من ينفّذ الهجوم | اللص نفسه |

## 3) التهديدات الـ 14 (Table 2-1) ⭐⭐
| # | التهديد | مثال |
|---|---|---|
| 1 | Compromises to intellectual property | Piracy, copyright infringement |
| 2 | Software attacks | Viruses, worms, macros, DoS |
| 3 | Deviations in quality of service | ISP, power, WAN |
| 4 | Espionage or trespass | Unauthorized access / data collection |
| 5 | Forces of nature | Fire, flood, earthquake, lightning |
| 6 | Human error or failure | Accidents, employee mistakes |
| 7 | Information extortion | Blackmail |
| 8 | Missing/inadequate **planning** | No backup/recovery plan |
| 9 | Missing/inadequate **controls** | No firewall |
| 10 | Sabotage or vandalism | Destruction |
| 11 | Theft | Illegal confiscation |
| 12 | Technical **hardware** failures | Equipment failure |
| 13 | Technical **software** failures | Bugs, unknown loopholes |
| 14 | Technological obsolescence | Outdated tech |

- **IP:** أشهر خرق له هو **software piracy**، والجهتان الرقابيتان **SIIA** و **BSA**.
- **إحصائية CSI/FBI 2009:** 64% إصابات malware، و14% اختراق من الخارج.

## 4) البرمجيات الخبيثة ⭐⭐⭐
| النوع | الصفة المميزة |
|---|---|
| **Virus** | **يلتصق ببرنامج موجود** ويحتاجه لينتشر |
| **Macro virus** | داخل ماكرو برامج Office |
| **Boot virus** | يصيب **boot sector** |
| **Worm** | **يتكاثر وحده دون برنامج مضيف**، ويستهلك الذاكرة والقرص والشبكة |
| **Trojan horse** | **يتخفّى كبرنامج مفيد** (مثل readme.exe) |
| **Back door / Trap door** | حمولة تمنح المهاجم دخولاً **بصلاحيات خاصة** |
| **Polymorphic** | **يغيّر شكله** ليهرب من الكشف بالـ signature |
| **Hoax** | **تحذير كاذب** عن فيروس ينشره أناس حسنو النية |

## 5) Power irregularities
| الحالة | قصير | مطوّل |
|---|---|---|
| زيادة الجهد | **Spike** | **Surge** |
| انخفاض الجهد | **Sag** | **Brownout** |
| انقطاع | **Fault** | **Blackout** |

## 6) المهاجمون
| المصطلح | المعنى |
|---|---|
| Expert hacker | يكتب الأدوات والـ exploits بنفسه |
| Unskilled hacker | يستخدم أدوات الآخرين، وهم **أكثر عدداً** |
| Cracker | يزيل حماية البرمجيات من النسخ |
| Phreaker | يخترق **شبكة الهاتف** |
| Shoulder surfing | النظر من فوق الكتف (ATM، المكاتب) |
| Competitive intelligence | جمع معلومات المنافسين **بطرق قانونية**، بعكس **Industrial espionage** (غير قانوني) |

**عملي:** الأمر `netstat -a` يعرض المنافذ المفتوحة، والمفتاح `HKLM\Software\Microsoft\Windows\CurrentVersion\Run` (أو RunOnce) يُفحص لاكتشاف ما يعمل مع بدء التشغيل.

## 7) أنواع الهجمات ⭐⭐⭐
| الزوج | الفرق |
|---|---|
| Brute force مقابل Dictionary | **كل** الاحتمالات، مقابل **كلمات شائعة** على حسابات محددة |
| DoS مقابل DDoS | مصدر واحد، مقابل **مصادر متعددة في الوقت نفسه** |
| Spoofing مقابل MITM | **ينتحل IP موثوقاً**، مقابل **يراقب الحزم ويعدّلها ويعيد إدخالها** |
| Phishing مقابل Pharming | **ينتحل جهة شرعية**، مقابل **يعيد توجيه حركة الويب** لموقع مزيف |
| Spam مقابل Mail bombing | إزعاج تجاري، مقابل **نوع من DoS** بإغراق البريد |

- **Password crack:** محاولة حساب كلمة المرور عكسياً.
- **Back door:** الدخول عبر آلية وصول معروفة أو مكتشفة حديثاً.
- **Hoaxes:** إرسال تحذير كاذب مع فيروس حقيقي مرفق.
- **Sniffer:** يراقب البيانات على الشبكة، ويُستخدم للأغراض المشروعة وغير المشروعة.
- **Social engineering:** "People are the weakest link" (Kevin Mitnick).
- **Timing attack:** يستكشف cache المتصفح، أو يعترض عناصر التشفير لاستنتاج المفاتيح.

**Attack Replication Vectors (Table 2-2):** IP scan and attack، Web browsing، Virus، Unprotected shares، Mass mail، SNMP.

## 8) Secure Software Development
- منهجية تطوير البرمجيات بأمان اسمها **Software Assurance (SA)**، ومرجعها **SwA CBK** المدعوم من DoD و DHS.
- **مبادئ التصميم:** keep design simple and small، القرار بالـ permission لا بالـ exclusion، فحص كل وصول لكل كائن، مفتاحان للفتح، least privilege، تقليل الآليات المشتركة، واجهة سهلة.
- **مشاكل التطوير:** Buffer overruns، Command injection، XSS، Failure to handle errors، Failure to protect network traffic / stored data، Weak random numbers، Format string، Neglecting change control، Improper file access، Improper SSL، Information leakage، Integer overflows، Race conditions، SQL injection، Trusting DNS، Unauthenticated key exchange، Magic URLs / hidden forms، Weak passwords، Poor usability.

## ⚠️ ملاحظة على السلايدات
سلايد *"Missing, Inadequate, or Incomplete"* يجمع بندين هما في الجدول **منفصلان**: (8) planning و (9) controls. **العدد الصحيح للتهديدات 14.**
