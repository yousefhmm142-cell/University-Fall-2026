# سجل المحادثة — إدارة البرمجيات

> هذا الملف يحفظ **ما شرحه Claude ليوسف في المحادثة** وما اتُّفق عليه، لأن المحادثة نفسها لا تبقى.
> الملخصات المفصّلة والمرجعية في `Notes-ChXX.md`. هذا الملف فيه الشرح المختصر كما قيل في المحادثة، والاتفاقات، وحالة العمل.

---

## الاتفاقات والحالة (يُحدَّث باستمرار)

### طريقة العمل المتفق عليها
- **الدور:** أستاذ أكاديمي متخصص في إدارة البرمجيات، يخاطب يوسف بـ"يا مهندس يوسف".
- **المرجع:** سلايدات Adolfo Villafiorita (*Introduction to Software Project Management*، ©2014)، ثم فيديوهات الدكتور عند وصولها، ثم الكتاب.
- **الدقة أولاً:** التعريفات بنص السلايد الحرفي مع رقم الشريحة، والحسابات محسوبة ومتحقق منها.
- **لا تصيّد لأخطاء السلايدات** (بطلب يوسف). يُذكر الفرق في سطر واحد فقط إذا كان مثال محلول يعطي رقماً مختلفاً عند الحساب.
- **الشرح في المحادثة مختصر:** أهم النقاط والفخاخ. التفصيل الكامل في الملخص.
- **بلا أسئلة "اختبر نفسك".**
- **كل شيء يُحفظ في المستودع ويُدمج في `main`.**

### ما وصل واكتمل
| المادة | الحالة | الملف |
|---|---|---|
| سلايدات الفصل 1 (C01.00، C01.01) | ✅ ملخصة | `Notes-Ch01.md` |
| سلايدات الفصل 2 (C02.00، C02.00b) | ✅ ملخصة | `Notes-Ch02.md` |
| سلايدات الفصل 3 (C03.01–C03.04، C03.04a، C03.04c) | ✅ ملخصة | `Notes-Ch03.md` |
| سلايدات الفصل 3 (C03.04b، C03.05–C03.10) | ✅ ملخصة | `Notes-Ch03-Part2.md` |
| سلايدات الفصل 4 (C04.01–C04.03) | ✅ ملخصة | `Notes-Ch04.md` |

**المجموع:** 20 ملف سلايدات، 498 شريحة.

### أمور معلّقة
- **فيديوهات الدكتور (21 محاضرة):** لم تُفرَّغ. المحاضرات **1–17 مرفوعة** في Drive (مجلد `SPM-Lectures`)، لكن مشاركته مغلقة. **المطلوب:** جعل المشاركة "أي شخص لديه الرابط". والمحاضرات 18–21 لم تُرفع بعد. وأحجام الملفات تدل على أنها **صوت فقط**، بلا صورة.
  - المحاضرات 1–9: الفصل 3 من الكتاب (Sections 3.1، 3.2، 3.3، 3.5، PERT، 3.6، 3.10).
  - المحاضرات 18–21: **Chapter 5: Managing People** (4 أجزاء)، بلا سلايدات عندنا أيضاً.
  - المحاضرات 10–17: **Chapter 6 (Pricing)** و**Use Case Points** و**SLOC Standard**. هذه موضوعات **ليس عندنا سلايدات لها**، فالفيديو أو الكتاب هما المصدر الوحيد.
- **الكتاب:** ✅ حُفظ في `06-Resources/` (2026-12-22). لُخّص منه الفصلان 5 و6 في `Notes-Ch05.md` و`Notes-Ch06.md`.
- **السلايدات الأصلية (PDF):** غير محفوظة في المستودع، لأنها وصلت والمستودع ما زال عاماً، ثم حُذفت من بيئة العمل. إذا أراد يوسف حفظها، يعيد إرسالها.
- **Human Resource Management:** أحد مجالات الإدارة الثمانية ([P&S س 27])، ولم يصل له ملف سلايدات. يغطيه الفصل 5 من الكتاب (المحاضرات 18–21).

---

## 2026-10-13 — الاتفاق على الدور
طلب يوسف أن يكون Claude أستاذاً متخصصاً في إدارة البرمجيات، يلتزم بالمحاضرات والسلايدات مرجعاً، ويحلل الأسئلة خطوة بخطوة، ويصحح كممتحن، ويتدرج في الشرح.

## 2026-10-14 — الفصل 1: مقدمة المقرر + المشاريع وأصحاب المصلحة
شُرح بالتفصيل، والملخص الكامل في `Notes-Ch01.md`. أهم النقاط:
- **تعريف المشروع (PMBOK):** *A project is a temporary endeavor undertaken to create a unique product, service, or result.* **خصائصه الأربع:** Temporary، وUnique، وProgressive elaboration، وResource constrained. والنتيجة ليست بالضرورة مؤقتة.
- **Project** (obtain goals and terminate) مقابل **Operational work** (sustain the business).
- **Program** (مشاريع مترابطة) مقابل **Portfolio** (مشاريع غير مترابطة، وأهداف استراتيجية).
- **أصحاب المصلحة:** Internal / In between / External. والـ **Sponsor** هو من يموّل. **مدير المشروع والفريق من أصحاب المصلحة.**
- **أسباب صعوبة إدارة البرمجيات الست:** intangible، وflexible product، وone-off، وflexible process، وexponential complexity، وsafety critical.

## 2026-10-14 — اتفاق: شرح مختصر وحفظ دقيق
طلب يوسف ألا يُطال الشرح، وأن تكون الأولوية للحفظ الدقيق لحل الامتحانات، ثم قال إن الشرح المختصر لا بأس به. وأُدمجت الملفات في `main` بطلبه.

## 2026-10-14 — الفصل 2: أنشطة تطوير البرمجيات
الملخص في `Notes-Ch02.md`. الفخاخ التي ذُكرت في المحادثة:
- **Validation** = are we building the right system? و**Verification** = did we build the system right? وTesting هي الطريقة الرئيسية **لا الوحيدة** للـ V&V.
- **List of Requirements** ميزته **versioning**. والـ **Use Cases** والـ **User Stories** عيبهما المشترك صعوبة المتطلبات غير الوظيفية. والـ **User Stories** وحدها compact وpartial وتستخدمها Agile.
- **Focus الأنماط المعمارية:** Pipe & filter = I/O، وLayered = control flow، وData-centric = data model، وClient-server = protocol.
- **Mars Climate Orbiter** مثال على Integration testing. **Piloting** = جزء من المستخدمين، و**Phased** = جزء من الوظائف.
- **الصيانة:** Corrective (حدثت)، وPreventive (لم تحدث)، وAdaptive (تغيّر خارجي)، وPerfective (تحسين).

## 2026-10-14 — الفصل 3 (الجزء 1): الجدوى، الأهداف، WBS، التقدير
الملخص في `Notes-Ch03.md`. الفخاخ:
- **Payback:** يُختار الأقل. **ROI:** يُختار الأعلى (في المثال B بنسبة 75%). **NPV** في المثال = 1,513.90.
- **SWOT:** S/W داخلية، وO/T خارجية. و**SMART:** A = Agreed-to. و**MoSCoW.**
- **WBS لا يُظهر dependencies ولا durations.** والـ Milestone والـ Deliverable مدة كل منهما صفر.
- **D = E/M.** و**PERT:** t_e = (a + 4m + b)/6، وσ = (b − a)/6.
- **FP = UFP × (0.65 + 0.01ΣCi)** ومداها [0.65, 1.35]. **Object Points:** الأوزان 1/2/3 و2/5/7 و10.

## 2026-10-14 — اتفاق: لا تصيّد للأخطاء
قال يوسف إنه لا يريد البحث عن أخطاء السلايدات وتصحيحها، بل قراءة المادة وفهمها ومصادرها بدقة. فحُذفت أقسام الأخطاء من الملخصات، وسُجّل ذلك في `CLAUDE.md`.

## 2026-10-14 — الفصل 3 (الجزء 2): COCOMO، الجدولة، التحسين، الميزانية، EVA، Agile، الإغلاق
الملخص في `Notes-Ch03-Part2.md`. أبرز النقاط:
- **COCOMO Basic:** A_PM = 2.4/3/3.6، وB = 1.05/1.12/1.2، وA_TDEV = 2.5، و**Team = PM/TDEV**. مثال 50 KDSI organic: 146 PM، و16.6 شهراً، و8.8 أشخاص.
- **CPM:** Slack = LS − ES، والمسار الحرج = كل أنشطته slack = 0.
- **Crashing** = موارد أكثر، أي تكلفة أعلى. **Fast Tracking** = تداخل الأنشطة، أي خطر. **CCM** = σ السلسلة < مجموع σ الأنشطة.
- **EVA:** SV = EV − PV، وCV = EV − AC، وCPI = EV/AC، وSPI = EV/PV.

## 2026-10-15 — الفصل 4: التغيير، المخاطر، الجودة
الملخص في `Notes-Ch04.md`. الفخاخ:
- **QA** (المشروع يتّبع المعايير؛ الأداة audits، والمخرج findings) مقابل **QC** (المنتجات تحقق المعايير؛ الأدوات Inspections وAnalyses وTesting، والمخرج non-conformance reports).
- **استراتيجيات المخاطر:** Avoid وTransfer وMitigate للتهديد، وExploit وShare وEnhance للفرصة، وAccept مشتركة. **Transfer لا يزيل الخطر.**
- **مصفوفة المخاطر:** R1 أخضر رغم أن احتماله Very High، لأن أثره Negligible.
- **الأخطاء النفسية:** Risk homeostasis، وAnchors & frames، وSunk costs، وCognitive dissonance.

## 2026-10-18 → 2026-10-28 — فيديوهات YouTube
- أرسل يوسف روابط 9 محاضرات للدكتور (الفصل 3).
- جُهّزت أداة التفريغ (Whisper large-v3)، لكن YouTube رفض التحميل من الخادم في كل المحاولات ("تأكيد أنك لست روبوتاً" وخطأ 403)، ولا توجد للفيديوهات ترجمة تلقائية.
- **الاتفاق:** يرفع يوسف الفيديوهات (لرؤية خطوط الدكتور وعلاماته) أو الصوت إلى Google Drive بمشاركة مفتوحة بالرابط.

## 2026-10-28 — مراجعة الحالة
السلايدات كلها (20 ملفاً، 498 شريحة) ملخصة ومحفوظة في `main` (PR #10). أما فيديوهات الدكتور فلم يصل منها شيء ولم تُفرَّغ، والكتاب في Drive ومشاركته مغلقة.

## 2026-11-15 — 8 محاضرات جديدة (10–17)
- أرسل يوسف روابط 8 محاضرات جديدة: **Chapter 6: Software Project Pricing** (4 أجزاء)، و**Use Case Points** (جزءان)، و**SLOC Standard** (جزءان).
- سُجّلت كلها مع المحاضرات 1–9 في `01-Lectures/README.md`.
- ما زال التحميل من YouTube غير متاح من هذا الخادم، فالمطلوب نفسه: رفع الملفات إلى Google Drive.
- **ملاحظة:** هذه الموضوعات الثلاثة لا سلايدات لها عندنا. لذلك الكتاب (Chapter 6) والفيديوهات هي المصدر الوحيد لها، وفتح مشاركة الكتاب مهم.

## 2026-11-15 — ملف تحميل للويندوز (.bat)
- طلب يوسف ملف `.bat` يحمّل المحاضرات غير المحمّلة.
- أُنشئ `06-Resources/download-lectures.bat`، وفيه المحاضرات الـ 17 كلها:
  - ينزّل `yt-dlp.exe` و`deno.exe` تلقائياً إذا لم يكونا موجودين.
  - يحمّل كل محاضرة بجودة 360p MP4 (صوت وصورة في ملف واحد، فلا يحتاج ffmpeg)، وإن لم تتوفر يحمّل الصوت فقط.
  - يتخطى ما حُمّل من قبل.
- **طريقة الاستخدام:** يوضع الملف في مجلد فارغ ويُشغَّل بالنقر المزدوج، ثم يُرفع مجلد `SPM-Lectures` إلى Google Drive بمشاركة "أي شخص لديه الرابط".

## 2026-11-22 — ملف `.bat` لا يفتح عند يوسف
- قال يوسف إن ملف `.bat` لا يفتح عنده. ملفات `.bat` تعمل على ويندوز فقط.
- أُنشئت صفحة بديلة `06-Resources/download-lectures.html` تعمل على الجوال والكمبيوتر، فيها لكل محاضرة من الـ 17 ثلاثة أزرار:
  - **«تحميل»:** يفتح موقع cobalt.tools والرابط جاهز فيه.
  - **«نسخ الرابط»:** للصقه في أي تطبيق تحميل.
  - **«فتح في YouTube».**
- الخطوة التالية كما هي: رفع الملفات إلى مجلد في Google Drive بمشاركة "أي شخص لديه الرابط".
- يوسف على ويندوز. فحُدّث ملف `.bat` ليكون أوضح عند الأخطاء:
  - يتحقق من وجود `curl`.
  - ينبّه إذا لم ينزل `yt-dlp.exe` أو حذفه Windows Defender.
  - تبقى النافذة مفتوحة في كل الحالات.
- **التوصية:** يوضع الملف في مجلد بمسار إنجليزي قصير مثل `C:\SPM`.

## 2026-11-27 — نقل السياق إلى وكيل آخر (Codex)
- سأل يوسف: هل يعطي Codex رابط المستودع ليفهم كل المواد وما دار في المحادثات؟
- **الجواب:** نعم، فالمستودع هو الذاكرة. الشرطان: ربط Codex بحساب GitHub بصلاحية على المستودع (لأنه خاص)، ووجود ملف `AGENTS.md` (Codex لا يقرأ `CLAUDE.md`). أُنشئ `AGENTS.md` في الجذر ويحيل إلى `CLAUDE.md`.
- **حالة المواد في المستودع:** 3 مواد على `main` (أمن المعلومات، والذكاء الاصطناعي، وإدارة البرمجيات). الذكاء الاصطناعي مكتملة. إدارة البرمجيات ينقصها فيديوهات الدكتور والكتاب والسلايدات الأصلية. أمن المعلومات عملها على فرع `claude/stoic-cori-2lv0vs` غير مدموج.
- توجد فروع أخرى (`claude/admiring-newton-krefod` لمادة Advanced Software Design، و`claude/gracious-hamilton-5ppvij`) لم أفحصها. لم أدمج فرع أي جلسة أخرى، لأنه عمل جلسات مستقلة قد تكون جارية.

## 2026-12-01 — سؤال اختيار من متعدد: أنواع الـ buffers الثلاثة في CCM
- **السؤال:** Which three types of buffers does CCM use? الخيارات: (a) Contingency buffers, management reserves, and slack · (b) Activity buffers, chain buffers, and phase buffers · (c) Time buffers, cost buffers, and scope buffers · (d) Project buffers, feeding buffers, and resource buffers.
- **الإجابة: (d).**
- **المصدر:** سلايدات [C03.06 س 17–25] تشرح CCM لكن **لا تذكر الأنواع الثلاثة بأسمائها**: تقول إن الاحتياط (contingency buffer) يُجعل **ظاهراً** ويُدار على مستوى **السلسلة (chain)** لا النشاط. فالإجابة من التعريف المعروف لـ CCM (Goldratt)، وهي خارج السلايدات. إن كان عند الدكتور تعريف مختلف في الفيديو (المحاضرتان 7–8) فيُعتمد.
- **تفكيك الخيارات:** (a) management reserves وslack من مفاهيم إدارة المخاطر وCPM، لا أنواع buffers في CCM. (b) وc ليسا أنواعاً معروفة في CCM. الصحيح: **Project buffer** (في نهاية السلسلة الحرجة، يحمي تاريخ التسليم)، و**Feeding buffer** (عند التقاء مسار غير حرج بالسلسلة الحرجة)، و**Resource buffer** (تنبيه/احتياط لتوفر الموارد قبل نشاط على السلسلة الحرجة).

## 2026-12-01 — سؤال اختيار من متعدد: معنى "padding" في CCM
- **السؤال:** In Critical Chain Management (CCM), what does the term "padding" refer to? الخيارات: (a) Reduced budget to accelerate project completion · (b) Extra time added to task durations to accommodate uncertainty · (c) Redundant project tasks that duplicate efforts · (d) Extra resources assigned to tasks.
- **الإجابة: (b).**
- **المصدر:** [C03.06 س 18]: *"To manage contingencies (and contrast their optimism), project managers pad their estimations, moving the estimations to the 'pessimistic' side. However, only some of the buffers will actually be needed."* و[C03.04 س 15] Implicit padding: *"Each activity includes some extra duration/effort to take into account delays."*
- **تفكيك الخيارات:** (a) تقليل الميزانية عكس الفكرة. (c) لا علاقة له بتكرار المهام. (d) زيادة الموارد اسمها **Project Crashing** [C03.06 س 5، 7]، لا padding.

## 2026-12-01 — سؤال اختيار من متعدد: "Won't have" في MoSCoW
- **السؤال:** In the MoSCoW classification, what does "won't have" refer to? الخيارات: (a) Features that will not be included in the product · (b) Features that should be delivered soon · (c) Features that are essential · (d) Features that are important but not critical.
- **الإجابة: (a).**
- **المصدر:** [C03.02 س 7]: *W: Won't Have – we will not do them (next iteration)*. وM = Must Have (essential)، وS = Should Have (important, but we can do without)، وC = Could Have (desirable).
- **تفكيك الخيارات:** (c) essential = **Must**. (d) important but not critical = **Should**. (b) ليس تصنيفاً في MoSCoW. ملاحظة: السلايد يضيف "(next iteration)"، أي أنها لا تُنفَّذ في هذا الإصدار، وقد تأتي لاحقاً.

## 2026-12-01 — مسألة CPM: Earliest Start لـ Task H
- **المعطيات:** A(8, none) · B(6, A) · C(4, A) · D(3, B) · E(5, C) · F(7, B) · G(2, E) · H(4, F) · I(3, D,G,H).
- **القاعدة [C03.05 س 25]:** Forward pass: ES = أكبر EF بين السوابق، وEF = ES + Duration.
- **الحل:** A: 0→8 · B: 8→14 · F: 14→21 · **H: ES = 21** (EF = 25). (تحقق بالكود ✅)
- **للاكتمال:** C 8→12 · E 12→17 · G 17→19 · D 14→17 · I: ES = max(17, 19, 25) = 25، EF = 28. المسار الحرج A→B→F→H→I، ومدة المشروع 28.
- **الإجابة: 21.**

## 2026-12-01 — سؤال 4 (CPM): ماذا يُكتب في المربع
- سأل يوسف ماذا يكتب في خانة الإجابة لسؤال Earliest Start لـ H: **21** (الرقم فقط).

## 2026-12-01 — سؤال اختيار من متعدد: "work package" في WBS
- **السؤال:** Which of the following best describes the concept of "work package" in WBS? الخيارات: (a) A group of tasks assigned to external contractors · (b) A collection of tasks that can be estimated and tracked for completion · (c) A report summarizing project milestones · (d) A detailed description of the project's objectives.
- **الإجابة: (b).**
- **المصدر:** [C03.03 س 9]: نتوقف عن التجزئة *"at the work-package level (which could be composed of more elementary activities, which you do not want to trace)"*. و[س 8] (ESA): *"Cost: bottom level work packages should require between one man-week and one man-month of effort"*. و[س 7]: الـ WBS أساس *"for defining, assigning, and monitoring work and costs"*. و[س 16]: قاموس WBS يُكتب للأوراق، أي الـ work-packages.
- **تفكيك الخيارات:** (a) التعاقد الخارجي هو CWBS أو outsourcing، لا تعريف الـ work package. (c) تقرير المعالم ليس جزءاً من WBS (الـ WBS لا يُظهر مدداً ولا جدولاً). (d) وصف الأهداف هو Project Scope Document [C03.02 س 4].

## 2026-12-01 — سؤال اختيار من متعدد: نتيجة كثرة الموارد على المشروع
- **السؤال:** What is a potential consequence of having too many resources assigned to a project? الخيارات: (a) The duration of the project decreases proportionally · (b) The coordination costs and overhead may outweigh the benefits · (c) The project may finish earlier than expected · (d) Resource allocation becomes easier.
- **الإجابة: (b).**
- **المصدر:** [C03.04 س 11]: *"The equation [D = E/M] is a simplification... The hypothesis of 'take any two variables' is not always reflected in practice (e.g. the variables are not completely independent)"*. و[C03.04 س 6]: الجهد يشمل أنشطة غير مباشرة *"email, communication, reports, meetings"*، وهذه تزيد مع كبر الفريق. و[Intro س 16]: كتاب *The Mythical Man-Month*، وقانون Brooks (💡 من خارج السلايدات): *"Adding manpower to a late software project makes it later"*.
- **تفكيك الخيارات:** (a) خاطئ لأن D = E/M تبسيط، والمدة لا تقل بالتناسب. (c) ليس نتيجة مضمونة، والسؤال عن نتيجة سلبية محتملة. (d) العكس، فكثرة الموارد تصعّب التخصيص والتنسيق.

## 2026-12-01 — سؤال اختيار من متعدد: "market research" في تقييم المشروع
- **السؤال:** What does the term "market research" focus on during project evaluation? الخيارات: (a) Estimating the cost of resources · (b) Understanding customer needs and preferences · (c) The political climate · (d) The environmental impact of the project.
- **الإجابة: (b).**
- **المصدر:** السلايدات التي عندنا **لا تعرّف "market research" صراحة**. أقرب ما فيها: [C03.01 س 3] المشروع يبدأ *"driven by a need (market, social, legal, technological advance, ...)"*، و[C03.01 س 35] في SWOT: *"Market and Industry trends"*. فالإجابة من المعنى المعروف للمصطلح. وغالباً جاء السؤال من الفصل 6 (Pricing) في الكتاب أو الفيديو، ولم يصلنا أي منهما بعد.
- **تفكيك الخيارات:** (a) تقدير تكلفة الموارد هو Costing/Estimating. (c) المناخ السياسي من العوامل الخارجية (PESTLE). (d) الأثر البيئي جزء من Direct and Indirect Value [C03.01 س 8]، وليس بحث سوق.

## 2026-12-01 — مسألة CPM: Earliest Finish لـ Task B
- **نفس جدول السؤال السابق:** A(8, none) · B(6, A) · ...
- **الحل:** A: ES 0 → EF 8. B يعتمد على A: ES = 8، و**EF = 8 + 6 = 14**.
- **الإجابة: 14** (تُكتب في المربع الرقم فقط).

## 2026-12-01 — السؤالان 9 و10
- **How does renegotiating project goals help optimize a plan?** الإجابة: **(c)** Selecting with the client the most important goals reduces the work, moving delivery to an earlier date. المصدر [C03.06 س 5]: *Reduce scope (it makes some activities shorter or useless)*. الخيار (b) خاطئ لأن fast tracking فيه خطر rework، و(d) خاطئ لأن crashing يزيد التكلفة.
- **In an Agile project, velocity is often used to:** الإجابة: **(d)** Measure how quickly the team is progressing with work. المصدر [C03.09 س 4]: *measuring the speed at which features are delivered*.

## 2026-12-22 — 4 محاضرات جديدة (18–21): Chapter 5: Managing People
- سُجّلت في `01-Lectures/README.md`، وأضيفت إلى `download-lectures.bat` و`download-lectures.html` (المجموع 21 محاضرة).
- لم تُفرَّغ، لأن التحميل من YouTube غير متاح من خادم Claude. المطلوب رفعها إلى Google Drive بمشاركة مفتوحة بالرابط.
- **وُجد مجلد `SPM-Lectures` في Drive** وفيه المحاضرات 1–17 (رُفعت 2026-11-22)، لكن المشاركة مغلقة، والتنزيل عبر ربط Drive محدود بـ 10 ميغا.
- **الكتاب صار متاحاً:** حُفظ في المستودع، ولُخّص منه الفصل 5 (Managing People) والفصل 6 (Pricing).
- **تأكيد السؤال 10 (velocity) من الكتاب، الفصل 7:** *"the team velocity, namely, the number of story points that the team can develop during a sprint"*. فالإجابة (d) صحيحة.
