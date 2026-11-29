# ASD_Lecture 7 — تفريغ نصي

| البند | التفاصيل |
|---|---|
| المحاضر | د. غسان أبو سمهدانة |
| الرابط | https://youtu.be/NxFSEUMaNPM |
| المدة | 26:20 |
| الموضوع | مراجعة Strategy، ومقدمة Observer Pattern (WeatherStation) |

> تفريغ آلي من الصوت (Whisper large-v3-turbo). الملخص المنقّح في `05-Notes/ASD-Lecture-07-Summary.md`.
> ⚠️ **أخطاء متكررة في التفريغ يجب الانتباه لها:** كلمة **"Disability"** تعني **display** (طريقة العرض)، وكلمة **"Better / Button"** تعني **Pattern**، و**"Burisher / Berthar / Brush"** تعني **pressure**، و**"Rotoba"** تعني humidity، و**"Observer Better"** تعني Observer Pattern. وفي بعض الأسطر (مثل ~14:52 و16:27–16:43) نص مشوّش بلا معنى. دمجتُ الأسطر القصيرة جداً في فقرات.

---

[00:02] السلام عليكم ورحمة الله وبركاته. يعطيكم العافية. كنا قد تحدثنا المحاضرة الماضية عن أول Design Pattern معنا. كان اسمه Strategy Pattern. تعريف كان Defines a family of algorithms. encapsulate each one and makes them interchangeable.
[00:23] طيب كان في معانا في المثال تبعنا في أكثر من Algorithm. زي مثلاً Reflying طرق الطيران كانت مختلفة. كذلك الأمر الكواكينغ مثلاً إصدار الصوت كانت مجموعة عبارة عن مجموعة من Algorithm.
[00:41] شفنا كيف شفنا والله طبقنا أول Design Principle. إنه شفنا شو الأشياء الثابتة. وإيش الأشياء الثابتة في النظام التابعي. وإيش الأشياء المتغيرة.
[00:54] وروحنا عزلنا الأشياء المتغيرة عن الأشياء الثابتة. بحيث إنه أي تغيرة سيكون في الأشياء المتغيرة. ما يؤثر على الأشياء الثابتة.
[01:04] وكعانا معانا في المثال تبعنا الأشياء الثابتة اللي هي الـ Duck Class وطريقة الطيران وطريقة إصدار الصوت. كانت هي الـ Algorithm اللي والله متغيرة. وشفنا كيف عملنا لهم Encapsulation. وكيف حطينا كإنستانس variable في الـ Duck Class كل نوع من أنواع اللي هو الـ Interface الخاص بهذا الـ Behavior. كان معانا Flyable و Quackable.
[01:31] وكيف إنه تم التغيير في Run Time في المين. كيف غيرنا طريقة الفلاينغ من طريقة إلى طريقة. وكيف مررنا أصلا إلى الـ Sub Class من الـ Duck. كيف مررنا لهم إيش والله الفلاينغ المناسب إلى هذا النوع من أنواع.
[01:48] وكيف إنه مررنا لهم كذلك الأمر بالنسبة إلى الـ Quaking. طبعا أنت بدك تستفيد من هذا الموضوع فإنك أنت تشوف لما يكون عندك في نظامك في أشياء والله ثابتة وفي أشياء متغيرة. وفي أشياء قد تحتاج إنك أنت تغيرها بشكل Dynamic خلينا نحكي.
[02:08] معانا الكلام إنه أنت هناك هتبدأ تفكر وإذا لقيت إنه والله في مثلا خلينا نحكي مثل معينة.
[02:16] هذه المثل هي موجودة في السوبر كلاس لكن كل الساب بيعملوا لها تغيير وبيعمل عليها عملية modification أو عملية override. خلينا نحكي.
[02:27] معانا الكلام إنك أنت لازم تفكر في إنه أنت والله هذه الأشياء تكون موجودة في إنترفيس لحالة وكيف أنا أعمل connecting ما بينه.
[02:38] strategy let the algorithm vary independently from client that use it. في النهاية strategy pattern بيخلي الـ algorithm هدول يتغيره بطريقة مستقلة عن client. طريقة الطيران طريقة الـ Quaking كانوا يبال عن algorithm تغيرت بشكل مستقل.
[02:56] عن الـ Client اللي هو الدك. لو ظهرت في المستقبل خلينا نحكي طريقة الطيران جديدة هل رح يتأثر والله إلى الدك كلاس مثلا؟ لا بالطبع. ليه؟ لأنه أساسا هي كل اللي حتعمله
[03:14] حتعمل إنه والله في عندي آآ كلاس جديد طريقة الطيران جديدة حتعمل extend إلى class اللي اسمه كواكب المثلا.
[03:25] مثلا هؤلاء الـ Interface اللي اسمها F-Lyrel. فالتغيير حيكون بشكل مستقل. فشفنا إنه
[03:39] الـ Design Principle إنه Identify the Aspects of your application that vary and separate them from what stay the same. إنه شفنا إش
[03:49] شفنا إش الأشياء الثابتة وعزلناها. وعرفنا إش المقصود بـ Program to an Interface not an implementation. وإش
[03:57] شفنا إش الفوائد اللي حصلنا عليها من عملية الـ Programming لـ Interface. مش على implementation معين.
[04:05] وكيف إنه الـ Inheritance ما كانت هي الحل المثالي دائما. ولقينا إنه والله إحنا من favor
[04:13] composition في بعض الأحيان أو في كثير من الأحيان favor إلى composition على حساب الـ Inheritance. لما كان له من سلبيات الـ Inheritance معانا
[04:25] شفنا إشترك في المثال. وكيف إنه كانت واضحة في المثال الصابق. طيب فاليوم راح نحكي عن أول Design Button أو ثاني Design Button معانا. اللي هو الـ Observer Button.
[04:40] Keeping your objects in the know. خلي تحافظ على الأبجكت الموجودين عندك على إنهم يكونوا على دراية باللي بسير. طيب هذا الكلام بقولك إنه
[04:54] We have got a button that keeps your object in the know when something they care about happens.
[05:01] في أحيانا عندي الأبجكت الخاص بي أنا. يكون معني في معلومات وبعني في مجموعة من البيانات بتأتي خلينا نحكي من object أخرى. طالما إنه هذه الأبجكت أو الأبجكت الأخرى صار عليها تعديل
[05:16] أو حصلت على بيانات جديدة. أنا بهمني في الأبجكت تبقي أعرف شو هي هذه البيانات اللي صار عليها تعديل.
[05:23] هذا الـ Design Better اللي هو الاسمه Observer Better. طبعا يعتبر من أكثر الـ Design Better الاكثر استخداما.
[05:31] وهو مستخدم يعني في حياتنا العملية بشكل كبير. ولما نتعرف عليه حتعرف أنه آه والله ياضف عليهم نعتمد عليه بشكل كبير.
[05:40] لكن في النهاية هو بيعكس طبيعة relationship اسمه One to many relationship
[05:46] and lose coupling. وعرفنا احنا أنه إيش المقصود باللوز كابلين. والـ High Cohesion في المحاضرات السابقة.
[05:56] طيب هي عندي أنا هان نظام. هذا النظام الموجود هو عبارة عن weather station. تمام؟ فيه station خاصة بالـ weather.
[06:08] بيه المناخ. بتقيس عندها مجموعة من السنسر. واحد بدي يقيس الـ Humidity.
[06:15] الـ Rotoba. واحد بدي يقيس الـ Temperature. واحد بدي يقيس الـ Brush.
[06:20] وبعدك هذا الـ Weather Station هذا الـ Object مسؤول عن أنه هو يعمل Collect إلى هذه الـ Devices.
[06:28] بعدين فيه Weather Data Object. من الـ Weather عندي أنا Weather Data Object.
[06:34] هذا الـ Weather Data Object بده يعمل عملية Pulls للـ Data. بده يعمل عملية سحب إلى مجموعة الـ Data الموجودة عند الـ Weather Station.
[06:44] وبعدين يعمل عملية Discibly عملية عرض لهذه عملية عرض إلى هذه الـ Data.
[06:55] الآن الـ Disability Device فيه طريقة إحدى الطرق الموجودة لطرق العرض. خلينا نحكي عنهم.
[07:01] اللي هي Current Condition. فهو زي ما انت شايف حطط لك Temperature 72 لـ Humidity 60 لـ Burisher مثلاً نازل.
[07:12] فهذه إحدى طرق العرض. إذا أصبح عندي أنا Weather Data Object بيصحب أو بحصل على مجموعة من الـ Beyanات المتعلقة بالـ Humidity والTemperature والBerthar.
[07:24] طبيعي أنه Humidity والTemperature والBerthar. لما أنت الآن Current Condition معناته Up to date مع مين؟ مع الـ Weather Station.
[07:33] ما هي آخر الـ Beyanات اللي حصلت عليها الـ Weather Station مفترض هي لتكون موجودة هنا عندك.
[07:39] طيب.
[07:42] نحن نحتاج إلى تحديد الـ Weather Data Object.
[07:45] لكي أنها تعرف كيف تحديد الـ Disability.
[07:47] تحديد الـ Update الـ Disability.
[07:48] نحن مهمتنا في هذا الـ Design Better إنه نريد أن نرى كيف الـ Weather Data Object
[07:54] اللي هو الموجود هنا.
[07:55] كيف نريد أن نعمل له عملية Adaptation.
[07:59] بحيث انه والله
[08:01] يكون على معرفة وعلى دراية
[08:04] انه كيف يمل update الى طريقة الديسيبلي طبعا احنا
[08:12] remember we are responsible for implementing
[08:15] three different احنا فعليا في عندنا ثلاثة طرق من طرق العرض
[08:21] واحدة اسمها current conditions
[08:24] واحدة اسمها
[08:25] اللي هي weather statistics
[08:27] واحدة اسمها simple forecast so our object
[08:33] if we choose to accept it
[08:35] is to create an application
[08:37] الان احنا ايش اللي بدنا نعمله
[08:39] ان احنا بدنا نعمل application
[08:42] that uses the weather data object
[08:44] بدو استخدم ال weather data object
[08:47] to update three display for current condition weather statistics and for request يعني احنا بنعمل تطبيق او خذين نحكتي بننا نكتب code لل weather data object
[08:59] نشوف كيف ال weather data object
[09:02] بدو يعمل عمل عملية update
[09:04] لثلاثة disability devices
[09:07] واحدة اسمها current conditions
[09:09] والتانية اسمها weather statistics
[09:11] والتالتة اسمها 40 cost طب الان برجوع او خلينا نطلع على ال weather data class
[09:24] قال لك ال weather data class
[09:26] فيه ثلاثة مثل فيه مثل اسمه get temperature الان بغض النظر احنا كيف ال weather station وكيف السنسور بتقرأ مش موضوعنا احنا موضوعنا بدنا نركز
[09:36] على ال weather data object
[09:38] وهذا ال weather data object
[09:39] بدو يعمل فيه ثلاثة مثل عنده واحدة اسمها get temperature واحدة اسمها get humidity واحدة اسمها get temperature هدولة التالتة بدو يحصلوا على ال data
[09:49] وبعدك بدو يعملوا update لمين لا ال disabilities الموجودين عنده زي ما انت شايف انه ال weather data فيها ثلاثة
[09:59] مثل فيها مثل مثل رابع اسمه measurements changed الآن بقول لك انه the three methods retain the most recent weather measurements هدولة التالتة
[10:09] برجعولك اخر قراءات من temperature والhumidity والبرشار طب not that whether weather data has updated values the measurement
[10:20] change method is called whenever عفون طالما انه صار فيه تعديل لمجرد انه temperature او humidity او
[10:29] برجع يصير عليهم تعديل معنى الكلام measurement changed method هدولة تم عملية calling الها
[10:37] فزي ما انت شايف انه الشغل تبعنا الكود تبعنا بقول لك بدو يكون في الجزئية هذه is to alter the measurement change method
[10:50] so that it update the three display for current condition weather statistic and forecast فحنا هان الشغل
[10:56] تبعنا بدو يتم في measurement change وانه كيف نخلي measurement change الموجودة في
[11:03] weather data تعمل عملية updating الى الثلاثة disability for current condition weather statistic
[11:09] and forecast طيب تمام هلها نفس الكلام اللي احنا حقينها فزي ما انت شايف انه عندك ثلاث طرق من طرق disability
[11:27] disability one disability two current condition وان weather statistic وان forecast هدول
[11:36] طرق مختلفة بالنسبة لمن ومع ذلك انه دولة التلات طرق المختلفة من disability محتمل انهم
[11:45] في the future يكون انهم طريقة جديدة من طرق disability اقول لك اذا كان الوذر
[11:53] station ناجح اذا كان الوذر ناجح سيكون عندك اكثر من طريقة من طرق العرض في المستقبل
[12:04] اذا لماذا تجعل مركز place for additional disability كيف احنا بننضيف additional disability
[12:12] وهذا بصراحة بيرجا فينا الى القاعدة اللي بتحكي انه الثابت الوحيد في اي
[12:19] software هو التغيير وكان معنا في المثال او قلنا سابقا اللي هو expand ability
[12:27] قال لك other developers may want to create new custom disability ممكن يكون عندهم طريقة جديدة من طرق
[12:33] العرض why not allow user طب ممكن الوزر يعمل add لطريقة عرض جديدة او
[12:40] يعمل remove لطريقة عرض موجودة اصلا as many display elements as they want to the application
[12:47] currently we know that the initial display types current conditions statistics and forecast
[12:53] but we expect a vibrant marketplace for a new display يعني اصلا نحن نتوقع ان
[13:00] يكون عندنا ضرق جديدة طب طلع على الكود الان تبع مين على
[13:10] weather data فانت الان لو طلعت على weather data حتلاقي في instance
[13:17] variable declaration لكن شوف انت في طبعا نحن عرفنا انه فيه ثلاثة مثل مثل get temperature وget humidity وget pressure طيب الآن قال لك انه
[13:29] public void measurement changed
[13:32] اول شغلة عمل ثلاثة متغيرات temp وhumidity وpressure وقال لتemp
[13:40] get temperature رجعت له temperature
[13:42] الحالي
[13:43] والhumidity رجعت له get humidity
[13:45] والpressure get pressure ويك احنا حصلنا على اخر قراءات لمين لا temperature ولا humidity ولا pressure طيب اجا هو احنا قلنا عندنا ثلاث طرق من طرق العرض
[14:02] واحدة منهم اسمه current condition disability
[14:05] واحدة اسمهم statistic disability
[14:07] واحدة اسمهم forecast disability
[14:10] معنى الكلام انه عمل ثلاثة classes
[14:12] ودولة ثلاثة classes فيهم مثل اسمه update
[14:18] والupdate مثل هذه بتاخد temperature والهوميدي والبرشure
[14:22] اصبح في عندي ثلاثة classes
[14:24] وكل class منها دول الكلاس
[14:27] موجود فيه مثل اسمها update
[14:30] والupdate مثل بتاخد ثلاثة متغيرات
[14:34] temperature والهوميدي والبرشure
[14:36] اذا الwithdata الان هان عشان هو يعمل update لدول التلاتة راح عمل خلين نحكي عنهم
[14:45] لو استدعى كل object من هدول الموجودين عندهم
[14:49] واستدعى المثل اللي اسمه update
[14:52] نحكي عنه او موجودة نحكي عنه او موجودة او موجودة او موجودة بسيطة موجودة نحكي عنه او موجودة وموجودة او موجودة او موجودة او موجودة الان اللي بدي ايا منك او خليلنا احرف
[15:06] what's wrong with our implementation anyway
[15:09] think in particular
[15:11] about the effect of change on this code
[15:13] اللي بدي ايا منك انك انك انت توقف التسجيل
[15:17] وتطلع على هذا الكود اللي انا لسه مالي عليه
[15:20] او اللي هو لسه قدامك كمان
[15:23] وتشوف ايش المشاكل و ايش العيوب اللي في هذا الكود
[15:28] هذا الكود تمام شغال
[15:30] وهي اللي انا بحكي لك اياه انه مش معنى design better
[15:33] انه احنا ما بنقدر نكتب كود بدون استخدام design better
[15:37] لا بنقدر نكتب كود بدون استخدام design better
[15:41] لكن الكود هذا الكواليته مش هتكون عالي
[15:45] كذلك الامر اي تغيير واي تعديل
[15:48] والتعامل مع requirement في المستقبل
[15:51] هتكون صعبة بالنسبة الى هذا الكود
[15:54] اذا انت ما اعتمدت على design better المناسب اللي بحل مشكلتك
[15:59] طبعا اول شغل اللي بقولك انه اول شي انه انه انت حطيت current condition disability
[16:09] وستatistic disability وforecast disability
[16:13] وهذا coding to concrete implementation
[16:16] ونحن لسه المحاضر الماضي قلنا لك program to an interface not to a concrete implementation
[16:23] وعرفنا ايش عيوب انه يكون عندي انا concrete implementation
[16:27] بقولك بيقولك بيقولك بيقولك بيقولك بيقولك
[16:31] لما انت فعليا قاعد تتعامل مع
[16:35] concrete implementation
[16:37] انت ما عندك اي طريقة انك تعمل عملية
[16:40] وانت ما عندك اي طريقة الى طريقة الى طريقة الى طريقة الى جديدة
[16:43] او خلينا نحكي removing لى disability element
[16:47] بدون ما نرجى على هذا الكلاس
[16:49] ونعدل ونغير فيه ونحن قدر الى امكان بنقول انه احنا close for modification open for extension close for modification
[17:01] هذا احدى design principle
[17:03] اللي احنا بنحاول نطبقه على الكود اللي احنا بنكتبه
[17:07] ان الكود تبع يكون قابل انه يتم توسعته
[17:10] وغير قابل انه يتم تعديل او تغيير عليه
[17:13] بمعنى انه مش انا كل ما بدي اغير جزئية معينة في السيستم
[17:18] الاقييني انه انا بدي اروح على اكثر من class
[17:21] واعدل في اكثر من class طيب
[17:26] at least we seem to be using a common interface
[17:29] to talk to the disability element
[17:31] they all have an update وقعنا كذلك الامر ان كلهم انه كلهم انهم مثل اسمه update
[17:38] معنى الكلام انه انا ممكن يكون فيه انترفيس عندي
[17:41] وهذه الانترفيس فيها مثل اسمه update
[17:44] ودولا التلاتة يكونوا عاملين من عاملين implement الى الانترفيس اللي اسمها اللي هو
[17:56] الانترفيس اللي هي فيها المثل الاسمه update
[18:01] they all have update method
[18:03] that takes the temp humidity and pressure value
[18:07] طيب ماذا لو انا بدي اضيف value جديدة
[18:11] او بدي اضيف
[18:12] خلينا نحكي disability at runtime
[18:14] في runtime انا بدي اقرر انه انا بدي اغير طريقة العرض
[18:18] من مثلا current condition
[18:20] لا statistic disability مثلا
[18:23] هل هذا الكود بسمح لي بهذا الكلام
[18:25] this looks hard coded هذا يعتبر hard code
[18:30] طيب الان خلينا بس نحكي عن
[18:37] ايش فكرة الobserver better قال لك الobserver better you may know how
[18:45] a newspaper or magazine subscriptions work
[18:47] الان قديما كانت الجرائد خلينا نحكي عنها الجريدة طبعت الاخبار هذه بجراجل اللي بوزع الجرائد تمام
[18:58] انت صاحب محل موجود في مكان معين
[19:00] ممرك من قدامك الزنمه بتنادى عليه انت بتقول له ايش
[19:05] بتقول له خلاص انا بدي اشترك معاك انت
[19:08] كل يوم تجيب جريدة جديدة
[19:11] بتحط لي اياها هان وانحنا بنتحاسب في اخر الشعر تمام
[19:15] هذه هي فكرة الobserver better
[19:17] انه اولا هو ايش اللي خليه يجيب لك المعلومات
[19:21] او ايش اللي خليه يجيب لك الجريدة
[19:23] انه انت اشتركت عنده اول شيء
[19:25] ثاني شيء انه هو حصل على جريدة نسخة جديدة
[19:29] اكيد مش هيجيب لك النسخة اليوم
[19:31] وتاني يوم اذا ما في نسخة هيجيب لك النسخة القديمة
[19:33] طيب فبقولك فبقولك انت في النهاية بيبدأ هو يعرض الخدمات تبعته هو الـ يعني حلين نحكي عنه بيشتري مجموعة جراد وبعدين بيبدأ يشتري تمام
[19:51] انت كصاحب محل او كصاحب بسطة معينة
[19:53] بتيجي بتعمل سبسكرايب عند هذا الشخص
[19:57] وكل مرة بيكون في نسخة جديدة من هذه الجريدة
[20:05] بيجيب لك اياه هو
[20:09] طالما انك لازلت سبسكرايبر
[20:11] انت كل يوم هتاخد نسخة جديدة
[20:13] طب انت فجأة قررت انك بطلت
[20:15] بدك تسمع اخبار بتقوله خلاص
[20:19] ما تجيبليش بعديك ايش اي نسخة جديدة
[20:21] فتاني يوم انت
[20:23] ما رح تتلقى النسخة الجديدة
[20:25] ليه؟ لانك انت اعملت انسبسكرايب واذا بابلشر رمينز ان بزنس بيبل هوتل ايرولاينر ان اثر بزنس كونستانتلي سبسكرايب ان انسبسكرايب
[20:44] طالما انه هو لسه هذا الشخص شغال
[20:46] فانت وغيرك واصحاب الفنادق
[20:48] واصحاب خلين نحكي الشركات ممكن يعملوا سبسكرايب وياخدوا النسخة الجديدة وياخدوا النسخة الجديدة فزي ما انت شايف انه فيها سبجكت اوبجكت
[21:03] هذا السبجكت اوبجكت مسؤول عن مجموعة من الديتا
[21:05] تمام؟ وهدول هدول الوبجكت نعملوا سبسكرايب عند سبجكت اوبجكت هذا عمل سبسكرايب عند
[21:17] سبجكت اوبجكت فصار ضمن مين؟
[21:19] ضمن الوبزيرفر اوبجكت
[21:21] طيب لمجرد انه هذا حصل على
[21:23] ديتا جديدة بيعمل اوبديت لمين؟
[21:25] لكل الموجودين بالديتا اللي سارت عنده الان لو الدك اوبجكت مثلا موجودة او عفوا الدك اوبجكت ارر انه والله هو مش من ضمن طبعا مين؟ ايش المفروض يعمل؟ المفروض انه هو بدي يعمل الدك اوبجكت بدي يعمل سبسكرايب بدي يعمل عملية
[21:55] السبجكت اوبجكت عشان يضيفه امين على هدول
[21:59] فهو زي ما انت شايف هان انه ضافه بعد ما يوعمل طلب register او subscribe me عند الobject فهو صار هان
[22:08] الان هان لمجرد اجد data جديدة كانت اثنين صارت تمانية
[22:12] راح بعت لكل observer الموجودين عنده فصار ال dog object والcat object كلهم حصلوا على هذه ال data
[22:21] طيب قرر والله الماوس object قرر انه خلص انا ما بدي استقبل معلومات من subject object
[22:28] فبيلسل له message او من خلال method calling الى method اسمها remove او unsubscribe me
[22:34] فوشانه الان الماوس صار بطل طيب اجد data جديدة هيبعت فقط لمن للموجودين ضمن ال observer عندها
[22:44] طيب فزي ما انت شايف هان بقولك انه the observer button defined
[22:51] the observer button defines a one to many dependency between objects so that when one object change state all of its dependents are notified and updated automatically
[23:11] بمعنى انه ال observer ميمثل لك علاقة one to many dependency relationship ما بين ال object
[23:19] في object هو اللي بيعمل عملية management الى data معينة وفي مجموعة object بحاجة الى هذه ال data
[23:26] فبدي يكون بدي يتم تطبيق ال observer button على هذا السيناريو
[23:31] فالشخص اللي هو subject اللي هو بدي يعمل عملية management لل data
[23:37] هو بدي يكون عنده اللي خلينا حكي مجموعة من ال observer
[23:43] اللي هو many observers
[23:45] و بدي يبعت لهم ال data الجديدة اللي وصلته
[23:50] the observer button defines a one to many relationship between a set of objects
[23:56] when the state of one object change all of its dependents are notified
[24:03] بمعنى انه لما بيصير تعديل وتغير على state of one object
[24:12] ال object اللي هو one to many كل ال dependents are notified
[24:17] زي ما انت شايف حان في object that holds state
[24:21] object بتعامل مع مجموعة من ال data
[24:23] هدول dependent objects العلاقة هان one to many relationship
[24:28] انه مجرد انه حصل على data جديدة بدي يتم عملية update الى كل مين
[24:34] الى كل ال dependents objects
[24:37] زي ما انت شايف انه هذا ال class diagram
[24:49] typical class diagram
[24:51] في عندك ال subject اللي هو موجود هان
[24:54] هادا ال subject فيه method اسمه register
[24:57] فيه method اسمه remove
[24:59] وفيه method اسمه notify observer
[25:01] طيب ال observer اللي قبل شوية حكينا عنهم
[25:04] current condition disability
[25:05] والforecast والstatistic وفيه method اسمه وفيه method اسمه
[25:10] وفيه method اسمه update تمام
[25:13] الان من خلال update بتم عملية الهم update هما مين
[25:18] بس كل observer هان بعمل عملية ايش؟ register ك observer عنده
[25:28] او remove ك observer
[25:31] وال subject الموجود هان فيه منه concrete subject
[25:35] register observer بعمل عملية implementation الها
[25:38] وremove ون notify observer الموجودة هان
[25:42] هادا typical class diagram
[25:45] نتعرف المحاضرة اللاحقة عن كيف انه والله الابزيرفار بيتل
[25:50] حيحللنا المشكلة اللي احنا واقعين فيها
[25:53] ان احنا عندنا وذر ديتا اوبجيكت وهذا الوذر ديتا اوبجيكت تجي مجموعة من البيانات متعلقة بالوذر زي الهوميدتي رطوبة والحرارة وكيف بديو عمل اوب ديت الى اكثر من طريقة من طرق الديسيبلي وحنتوقفها
[26:11] نعطيكم العافية والسلام عليكم
[26:13] ورحمة الله وبركاته اشتركوا في القناة
