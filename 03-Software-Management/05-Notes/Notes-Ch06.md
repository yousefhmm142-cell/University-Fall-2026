# Chapter 6 – Software Project Pricing

> المصدر: كتاب Adolfo Villafiorita، *Introduction to Software Project Management* (2014)، الفصل 6، ص 187–204. الإحالة: **[Book ص N]** بالرقم المطبوع في الكتاب.
> يقابل محاضرات الدكتور **10–13** (Software Project Pricing، الأجزاء 1–4). **لم يُسمع صوت الدكتور بعد**، فكل ما هنا من الكتاب. ✍️ = حساب مني.

---

## 1. من التكلفة إلى السعر ⭐⭐⭐ [Book ص 187–189]
- **Project pricing** is **how much we charge the client** for a project.
- ⭐ *There is **no simple relationship between cost and pricing***، لأن اعتبارات organizational, contractual, political, and business تؤثر في السعر (Sommerville).

**دورة حياة المنتج (4 مراحل، وكلها مصدر تكلفة):**

| المرحلة | المعنى |
|---|---|
| **Inception (feasibility)** | تحليل الفرص والمخاطر واعتماد التطوير |
| **Development** | التطوير الفعلي |
| **Operation and maintenance** | الاستخدام والتحديث |
| **Divestment** | إحالة النظام للتقاعد. في البرمجيات تكلفته أساساً **migrating the data** |

- **منتج يُباع للمستخدمين:** Inception وDevelopment **استثمار** بلا إيراد، ثم يأتي المال في Operations.
- **نظام one-off لعميل:** عند المقاول (contractor) العكس: Inception وDevelopment **مصدر ربح**.
- البرمجيات **extremely cheap to reproduce**: أغلب التكلفة في **النسخة الأولى (first copy)**.

## 2. نماذج تسعير البرمجيات ⭐⭐⭐ [Book ص 189–190]

| النموذج | الأساس | ملاحظة |
|---|---|---|
| **Cost-based** | التكاليف | يجب أن يغطي **operating costs** على الأقل. تكاليف الإنتاج **sunk costs** (Davidson) |
| **Value-based** | **how much the customer is willing to pay** (perceived value) | أكثر مرونة. ترفع القيمة المدركة: reputation، وbetter service، وcommunity |
| **Competition-based** | **how much the competition is charging** | |

## 3. البيع والترخيص ⭐⭐⭐ [Book ص 190]

| الطريقة | المعنى |
|---|---|
| **Licensing** | منح **حق الاستخدام** مع **retaining the ownership**. الأشيع: selling by the copy. وشراء بالجملة: **by user / by seat / by instance** |
| **Leasing** | حق الاستخدام **for a limited period** مع تجديد. شائع في **web applications**. للعميل **lower entry cost**، وللبائع **steady revenues** |
| **Selling** | نقل **الملكية**. نادر في off-the-shelf، وممكن في **one-offs** |

- **By user** = الأشخاص. **By seat** = الأجهزة. **By instance** = أقصى عدد نسخ تعمل معاً.

## 4. البرمجيات مفتوحة المصدر ⭐⭐ [Book ص 190–192]
- الجذور: **1983**، Richard Stallman، ومشروع **GNU**.
- **GNU GPL:** المشتقات (derivative work) يجب أن تبقى **بنفس الترخيص**. **MIT:** متساهل جداً، يسمح بإعادة الاستخدام والترخيص كما تشاء.
- **نماذج الربح الأربعة:** Donation and gadgets (Mozilla) · **Service providing** (RedHat) · Advertisement · **Market segmentation and freemium** (Github).

---

## 5. استراتيجيات تسعير المشروع ⭐⭐⭐ [Book ص 193]

```
Price = profit + costs        (6.1)
```

| الاستراتيجية | ما نثبّته | المخاطر / الملاحظات |
|---|---|---|
| **Pricing to win** | **السعر** (ما يقبل العميل دفعه) | قد لا يوجد ربح أو خسارة. وتتضرر الجودة أو التسليم |
| **Target costing** | **السعر والربح** معاً | التكلفة تُضبط لتناسبهما. منشؤها **اليابان**، وشائعة في aerospace وautomotive |
| **Fixed profit** | **الربح** (نسبة من التكلفة الفعلية) | خطر على العميل: costs spiral out of control، ولا حافز للكفاءة |

- قد تختار المؤسسة **عدم الربح** لهدف استراتيجي: سوق جديد، أو عميل مهم، أو الحد من المنافسة.

## 6. أنواع العقود (Contractual Agreements) ⭐⭐⭐ [Book ص 193–195]

| العقد | المعنى | متى يناسب؟ |
|---|---|---|
| **Fixed price** | السعر ثابت من البداية لخدمات محددة | **requirements are very clear**. يحتاج تقديراً دقيقاً وهامشاً كافياً |
| **Time and materials** | الفوترة حسب **actual costs incurred** | **high uncertainty or volatility** of requirements. يقابل fixed profit، ويوزع المخاطر |
| **Retainer** | سعر ثابت مقابل **كمية وقت ثابتة** (renting manpower) | المتطلبات غير واضحة وكثيرة التغير |
| **Cost plus** | يدفع المشتري المصاريف المسموحة **up to a set limit** + دفعة إضافية للربح بشروط | مشاريع حكومية كبيرة |

**أنواع Cost-plus:**
- **Award-fee:** الإضافة مربوطة بـ **quality**.
- **Incentive-fee:** مربوطة بتحقيق الأداء أو تجاوزه، وتكافئ **efficiency**.
- **Fixed-fee:** تُعدَّل إذا تغير العمل المطلوب، وتعطي **minimum incentive to control costs**.

> ⚠️ **الربط:** متطلبات **واضحة** ← Fixed price. متطلبات **متقلبة** ← Time & materials أو Retainer. **من يتحمل الخطر؟** Fixed price = **المورّد (supplier)**.

## 7. الدفعات والتدفق النقدي ⭐⭐⭐ [Book ص 195–197]
- العميل يريد الدفع **متأخراً**، والمورد يريده **مبكراً**.
- **القاعدة:** عند القرار بالاستمرار تُحسب **التكاليف والأرباح المستقبلية فقط**، لأن الماضي **sunk cost**. نستمر إذا كان المال المتبقي عند الإكمال **أكبر** من تكلفة الإكمال.

**نوعان من اتفاقات الدفع:**
1. **Payments based on deliverables:** نسبة من السعر عند كل milestone. مع **advance payment** غالباً **20%–30%** في البرمجيات. مثال: 20% مقدماً، ثم 70% عند التسليم، ثم 10% عند الإكمال.
2. **Time billing / reimbursement:** دفعات دورية حسب الوقت (والمصاريف) الفعلية.

**أثر كل هيكل على التدفق النقدي (Figure 6.2):**

| الهيكل | الأثر |
|---|---|
| **Retainer** | المشروع **self-financed** |
| **Time billing** | يحتاج **continuous investment** من المورد، ومخاطره أقل بالدفعات المنتظمة |
| **Milestone مع advance payment** | **largely self-financed** |
| **Milestone بلا advance payment** | يحتاج استثماراً من المورد |

---

## 8. المشتريات والتعهيد (Procurement and Outsourcing) ⭐⭐⭐ [Book ص 197–201]

**Procurement management:** the set of activities to effectively **manage vendors and contracts with vendors**.

**الأنشطة الأربعة:** 1. **Identify needs** (make or buy) · 2. **Identify vendors**: solicitation, selection, award · 3. **Manage contract execution** · 4. **Accept final product**.

- عند التعهيد نبدأ (sub)project نأخذ فيه **دور العميل**.
- **Invitation to tender** تتضمن على الأقل: مواصفات المنتج أو الخدمة، وإجراءات التقديم، و**selection criteria**.

| نوع المناقصة | من يشارك؟ |
|---|---|
| **Open** | أي جهة. **المعتاد للإدارات العامة** |
| **Restricted** | الموردون الذين يدعوهم المشتري فقط |
| **Direct call / negotiated procedure** | **مورد واحد** |

- التقييم غالباً بـ **score matrices**، والمعايير تُحدَّد **قبل** التقييم. وخطر Restricted وNegotiated: استخدام المال العام لمحاباة مقاولين.
- ⭐ *Procurement is best **scheduled backward***: من تاريخ الحاجة رجوعاً. مثال الكتاب: 5 + 15 + 2 + 1 + 20 = **43 يوم عمل**.

## 9. مثال الكتاب: Theater 3001 ✅ [Book ص 201–202]

| الحدث | النسبة | المبلغ | التراكمي | تكلفة العمل |
|---|---|---|---|---|
| Kick-off | 10% | €4,100 | €4,100 | — |
| M1 Specifications | 10% | €4,100 | €8,200 | €8,500 |
| M2 Environment and system | 60% | €24,600 | €32,800 | €31,000 |
| End (M3) | 20% | €8,200 | **€41,000** | €1,500 |

- المقدمة + M1 ≈ قيمة عمل M1، فهي عادلة للطرفين.
- دفعة M2 **أقل** من قيمة عملها، لأن المقدمة أُخذت منها.
- الدفعة **الأخيرة أعلى** من قيمة عملها، **to keep the commitment of the supplier**.

> ✍️ **نقطة التعادل (سؤال الكتاب 2، ص 203):** بترخيص €3,000: ‏41,000 / 3,000 = 13.67، أي **14 رخصة**. وللتعادل عند 500 رخصة: 41,000 / 500 = **€82** للرخصة (على اعتبار التكلفة = €41,000، بلا تكاليف تشغيل).

---

## 🎯 خلاصة للامتحان
1. **لا علاقة بسيطة** بين التكلفة والسعر. و**Price = profit + costs**.
2. مراحل المنتج: Inception، وDevelopment، وOperation & maintenance، وDivestment.
3. تسعير البرمجيات: **Cost، وValue، وCompetition**.
4. **Licensing** (حق استخدام) مقابل **Leasing** (مدة محدودة) مقابل **Selling** (ملكية).
5. **GPL** (نفس الترخيص للمشتقات) مقابل **MIT** (متساهل). ونماذج ربح open source الأربعة.
6. **Pricing to win** (نثبّت السعر)، و**Target costing** (السعر والربح)، و**Fixed profit**.
7. العقود: **Fixed price** (متطلبات واضحة)، و**T&M** و**Retainer** (متطلبات متقلبة)، و**Cost plus** (Award = quality، وIncentive = efficiency، وFixed-fee).
8. **Sunk costs** لا تدخل في قرار الاستمرار. والمقدمة عادة **20–30%**.
9. Procurement: 4 أنشطة، و**Open / Restricted / Negotiated**، ويُجدوَل **backward**.
