# النشاط الأول: بنك الأسئلة مع الحل

- **المادة:** Chapter 1 و Chapter 2، وأُضيف التشفير الأساسي (Symmetric، DES، RC4).
- **الشكل:** 25 سؤالاً في 30 دقيقة، والأسئلة تُسحب عشوائياً من بنك مشترك، فترتيب الخيارات يختلف بين الطلاب.
- **المجموعتان:** محاولتان لطالبين مختلفين، وفيهما **6 أسئلة مشتركة**.
- **الحل:** تحليل بعد انتهاء النشاط، مأخوذ من السلايدات وشرح الدكتور (المحاضرة 1). ⚠️ تعني أن الإجابة غير محسومة 100%.

> قارن بنص الإجابة لا بالحرف، لأن ترتيب الخيارات يختلف من محاولة لأخرى.

## المجموعة 1

### 1. In symmetric key cryptography, the key is known by

- a. sender
- b. None of these
- c. all the connected devices to the network
- d. receiver
- e. sender and receiver  ✅

**الإجابة: e. sender and receiver**. نفس المفتاح للتشفير وفك التشفير، فهو مشترك. سلايد Key Exchange: *"DES, Rijndael requires a **shared** key"*.

### 2. What is a significant factor in the evolution of information security?

- a. Increase in interconnected networks  ✅
- b. Simplification of software
- c. Reduction in data storage needs
- d. Decrease in cyber threats
- e. None of these

**الإجابة: a. Increase in interconnected networks**. Ch1: *"need to interconnect networks"* (1990s)، و*"security… influenced by every computer to which it is connected"* (2000+).

### 3. What is a "logic bomb"?

- a. None of these
- b. Malicious code triggered by a specific event  ✅
- c. An encryption algorithm
- d. A type of virus
- e. A harmless program

**الإجابة: b. Malicious code triggered by a specific event**. مذكورة في Ch2 ضمن malware بنداً مستقلاً عن Viruses. والتعريف من الكتاب: كود ينفجر عند تحقق **شرط أو حدث**.

### 4. Cryptanalysis is used

- a. to increase the speed
- b. to encrypt the data
- c. to find some insecurity in a cryptographic scheme  ✅
- d. None of these

**الإجابة: c. to find some insecurity in a cryptographic scheme**. شجرة Cryptology: Cryptography لبناء التشفير، و Cryptanalysis لكسره. والدكتور [14:17]: "وين الثغرات".

### 5. What is one of the most main challenges in balancing security and accessibility?

- a. Cost of security solutions
- b. Over-protecting data
- c. User convenience  ✅
- d. None of these
- e. Speed of data transfer

**الإجابة: c. User convenience**. Ch1: *"balance between protection and availability… must allow **reasonable access**"*. الطرف الآخر من الميزان هو راحة المستخدم. ⚠️ غير محسوم 100%، والاحتمال الآخر b.

### 6. Which approach to information security implementation is initiated by upper management?

- a. Technical Approach
- b. Top-Down Approach  ✅
- c. Grassroots Approach
- d. Bottom-Up Approach
- e. None of these

**الإجابة: b. Top-Down Approach**. Ch1 حرفياً: *"Top-Down: Initiated by upper management"*. و Grassroots هو وصف Bottom-Up.

### 7. ______ to protect information assets

- a. None of these
- b. Personal Security
- c. Information Security  ✅
- d. Physical Security

**الإجابة: c. Information Security**. Ch1 Security Types حرفياً: *"Information Security: To protect information assets"*.

### 8. What does a security policy outline?

- a. Software requirements
- b. None of these
- c. Cost analysis for security measures
- d. Guidelines for protecting information  ✅
- e. Technical specifications

**الإجابة: d. Guidelines for protecting information**. الدكتور [24:52]: "إيش الممنوع والمسموح… مين المسموح له يطّلع على المعلومة".

### 9. Which of the following is NOT a component of an information system?

- a. People
- b. None of these
- c. Markets  ✅
- d. Procedures
- e. Data

**الإجابة: c. Markets**. المكونات الستة: Software, Hardware, Data, People, Procedures, Networks.

### 10. Who stated, "Information security is a well-informed sense of assurance that the information risks and controls are in balance"?

- a. None of these
- b. The Chief Information Officer
- c. Lawrence Roberts
- d. Jim Anderson  ✅
- e. The National Security Agency

**الإجابة: d. Jim Anderson**. Ch1: *"— Jim Anderson, Inovant (2002)"*. أما Lawrence Roberts فصاحب ARPANET.

### 11. Which of the following malicious program do not replicate automatically?

- a. None of these
- b. Trojan Horse  ✅
- c. Worm
- d. Virus
- e. Zombie

**الإجابة: b. Trojan Horse**. الـ Trojan يخدع ولا يتكاثر. أما Virus و Worm فيتكاثران.

### 12. ______ attacker monitors network packets, modifies them, and inserts them back into network

- a. None of these
- b. Man-in-the-middle  ✅
- c. Phishing
- d. Spam
- e. Spoofing

**الإجابة: b. Man-in-the-middle**. Ch2 حرفياً. أما Spoofing فينتحل IP موثوقاً.

### 13. What security type protects networking components?

- a. Communication Security
- b. Network Security  ✅
- c. None of these
- d. Physical Security
- e. Operational Security

**الإجابة: b. Network Security**. *"Network Security: networking components, connections and contents"*. أما Communication فهي media, technology and content.

### 14. What is the primary goal of security awareness training?

- a. None of these
- b. To develop new software
- c. To eliminate all risks
- d. To inform users of security policies and best practices  ✅
- e. To reduce costs

**الإجابة: d. To inform users of security policies and best practices**. أدوات Ch1: policy, awareness, training. و"eliminate all" مستحيل: *"Impossible to obtain perfect security"*.

### 15. When the data is known by the very high authority persons only. Lose of this data may cause critical damage to the company

- a. None of these
- b. secret  ✅
- c. top secret
- d. Confidential

**الإجابة: b. secret**. Ch1 Data Types حرفياً: **Secret**. و Top Secret غير موجود في هذا السلايد.

### 16. Which security type is focused on protecting the individual?

- a. Physical Security
- b. Network Security
- c. None of these
- d. Operational Security
- e. Personal Security  ✅

**الإجابة: e. Personal Security**. *"Personal Security: To protect the individual or group of individuals who are authorized"*.

### 17. What type of malicious software is designed to damage or destroy systems?

- a. Firewall
- b. Malware  ✅
- c. Antivirus
- d. Adware
- e. None of these

**الإجابة: b. Malware**. Ch2: *"Malicious software (malware) designed to damage, destroy, or deny service"*.

### 18. What is a "Trojan horse" in cybersecurity?

- a. Software that hides its true nature  ✅
- b. A program that replicates itself
- c. None of these
- d. A type of virus
- e. A harmless software

**الإجابة: a. Software that hides its true nature**. Ch2 حرفياً: *"hide their true nature"*.

### 19. Which characteristic is NOT included in the CIA triangle?

- a. Authenticity  ✅
- b. Availability
- c. None of these
- d. Integrity
- e. Confidentiality

**الإجابة: a. Authenticity**. Authenticity من القائمة السباعية، وليست من المثلث.

### 20. Which of the following is NOT a type of denial-of-service attack?

- a. Flood attack
- b. None of these
- c. DDoS
- d. Spoofing  ✅
- e. DoS

**الإجابة: d. Spoofing**. Spoofing هدفه *"gain unauthorized access"* بانتحال IP، لا تعطيل الخدمة.

### 21. What is the purpose of a firewall?

- a. To enhance internet speed
- b. To eliminate all viruses
- c. To monitor and control network traffic  ✅
- d. None of these
- e. To backup data

**الإجابة: c. To monitor and control network traffic**. Table 2-1: *"no firewall security controls"*، أي أنه أداة تحكم بالحركة.

### 22. ______ Software programs that hide their true nature and reveal their designed behavior only when activated.

- a. None of these
- b. Zombie
- c. Trojan Horse  ✅
- d. Virus

**الإجابة: c. Trojan Horse**. Ch2 حرفياً.

### 23. In computer security, ______ means that computer system assets can be modified only by authorized parties

- a. Authenticity
- b. Confidentiality
- c. Availability
- d. None of these
- e. Integrity  ✅

**الإجابة: e. Integrity**. *"changed only in a specified and authorized manner"*. والدكتور قال: "حط تحتها 100 خط أحمر".

### 24. An attempt to make a computer resource unavailable to its intended users is called

- a. None of these
- b. botnet process
- c. worms attack
- d. denial-of-service attack  ✅
- e. virus attack

**الإجابة: d. denial-of-service attack**. DoS يضرب Availability: *"service is not denied to authorized users"*.

### 25. ______ programs can be used to accomplish functions indirectly that an unauthorized user could not accomplish directly.

- a. Worm
- b. Zombie
- c. Logic Bomb
- d. None of these  ✅

**الإجابة: d. None of these**. هذا تعريف **Trojan Horse** في Stallings، وهو غير موجود بين الخيارات.

## المجموعة 2

### 1. Which type of attack involves modifying network packets?

- a. Man-in-the-middle  ✅
- b. Spoofing
- c. None of these
- d. Malware
- e. Phishing

**الإجابة: a. Man-in-the-middle**. monitors, modifies, inserts back.

### 2. When the data is used by limited number of private user, and should not be known to the majority of workers, we call it as

- a. None of these
- b. Secret
- c. top secret
- d. Confidential  ✅

**الإجابة: d. Confidential**. Ch1 Data Types حرفياً.

### 3. ______ attack tries every possible combination of options of a password/key

- a. Statistical
- b. Plaintext Cipher text
- c. Cipher text only
- d. Brute force  ✅
- e. None of these

**الإجابة: d. Brute force**. Ch2: *"Brute force: trying every possible combination"*.

### 4. Cryptographic algorithms means

- a. encrypt messages
- b. All the mentioned answers  ✅
- c. "Hide" messages
- d. used to achieve CIA
- e. sign messages

**الإجابة: b. All the mentioned answers**. سلايد How to achieve CIA: *"Crypto algorithms: 'Hide' messages, sign messages…"*.

### 5. Which of the following malicious program do not replicate automatically?

- a. Virus
- b. Worm
- c. None of these
- d. Trojan Horse  ✅
- e. Zombie

**الإجابة: d. Trojan Horse**. مكرر من المجموعة 1، السؤال 11.

### 6. In symmetric key cryptography, the key is known by

- a. all the connected devices to the network
- b. receiver
- c. sender
- d. None of these
- e. sender and receiver  ✅

**الإجابة: e. sender and receiver**. مكرر من المجموعة 1، السؤال 1.

### 7. Which of the following is NOT a function of information security?

- a. Protects the ability to function
- b. Eliminates all data risks  ✅
- c. Protects data collected and used
- d. None of these
- e. Safeguards technology assets

**الإجابة: b. Eliminates all data risks**. الوظائف الأربع في Ch2 ليس منها إلغاء كل المخاطر، وهو مستحيل أصلاً.

### 8. Which type of attack involves overwhelming a target with requests?

- a. Eavesdropping
- b. None of these
- c. Spoofing
- d. Denial-of-Service (DoS)  ✅
- e. Phishing

**الإجابة: d. Denial-of-Service (DoS)**. *"sends large number of connection or information requests"*.

### 9. In what decade did ARPANET grow in popularity?

- a. 1970s  ✅
- b. 1980s
- c. None of these
- d. 1990s
- e. 1960s

**الإجابة: a. 1970s**. سلايد "The 1970s and 80s". ARPANET بدأ 1968، والكتاب يقول: *"During the next decade, ARPANET became popular"*. ⚠️ عنوان السلايد يجمع العقدين.

### 10. What does the term 'threat agent' refer to?

- a. None of these
- b. A person with access to data
- c. A method of securing data
- d. An authorized user
- e. A potential cause of an incident  ✅

**الإجابة: e. A potential cause of an incident**. Ch2: *"Accomplished by threat agent that damages or steals"*، أي مُسبِّب الحادث. ⚠️ لا تعريف صريح في السلايد.

### 11. Data Encryption Standard (DES) is considered as an example of

- a. None of these
- b. Stream ciphers
- c. Protocol
- d. Symmetric ciphers  ✅
- e. Asymmetric ciphers

**الإجابة: d. Symmetric ciphers**. DES هو Symmetric Block، والـ Block غير موجود بين الخيارات.

### 12. A ______ is a program that can infect other programs by modifying them, the modification includes a copy of the virus program, which can go on to infect other programs.

- a. None of these
- b. Trap doors
- c. Virus  ✅
- d. Worm

**الإجابة: c. Virus**. *"attaches itself to the existing program"*. أما Worm فلا يحتاج برنامجاً مضيفاً.

### 13. Which role is responsible for advising senior executives on strategic planning?

- a. None of these
- b. Systems Administrator
- c. Chief Information Officer (CIO)  ✅
- d. Security Analyst
- e. Chief Information Security Officer (CISO)

**الإجابة: c. Chief Information Officer (CIO)**. Ch1 حرفياً. أما CISO فدوره التنفيذ.

### 14. Acts or actions that exploits vulnerability (i.e., an identified weakness) in controlled system

- a. Threat
- b. Attack  ✅
- c. Theft
- d. Intercept
- e. None of these

**الإجابة: b. Attack**. Ch2 حرفياً. أما Threat فهو *"constant danger"*.

### 15. What is one of the main objectives of information security?

- a. To ensure the confidentiality, integrity, and availability of data  ✅
- b. To simplify user access
- c. To reduce hardware costs
- d. To increase software complexity
- e. None of these

**الإجابة: a. To ensure the confidentiality, integrity, and availability of data**. *"CIA triangle… primary goals of IS"*.

### 16. What does the term "vulnerability" refer to in information security?

- a. A weakness that can be exploited  ✅
- b. None of these
- c. A method of data encryption
- d. A feature that protects data
- e. A type of security software

**الإجابة: a. A weakness that can be exploited**. *"vulnerability (i.e., an identified weakness)"*.

### 17. What security type protects networking components?

- a. Operational Security
- b. Communication Security
- c. Network Security  ✅
- d. Physical Security
- e. None of these

**الإجابة: c. Network Security**. مكرر من المجموعة 1، السؤال 13.

### 18. What is a significant factor in the evolution of information security?

- a. Reduction in data storage needs
- b. Decrease in cyber threats
- c. None of these
- d. Simplification of software
- e. Increase in interconnected networks  ✅

**الإجابة: e. Increase in interconnected networks**. مكرر من المجموعة 1، السؤال 2.

### 19. RC4 is an example of

- a. None of these
- b. Protocol
- c. Stream ciphers  ✅
- d. Symmetric ciphers
- e. Asymmetric ciphers
- f. Hash function

**الإجابة: c. Stream ciphers**. الدكتور [12:12]: "كستريم سيفرز عندي الـ RC4"، وميّزه عن RC5 و RC6 الـ Block. ⚠️ Symmetric صحيحة علمياً أيضاً.

### 20. What does the term "asset" refer to in information security?

- a. Any data that can be exploited
- b. A user with access rights
- c. Any item of value requiring protection  ✅
- d. A method of securing data
- e. None of these

**الإجابة: c. Any item of value requiring protection**. *"Threat… constant danger to an **asset**"*، أي الشيء الثمين الذي نحميه.

### 21. What is the primary mission of information security?

- a. To increase profitability
- b. None of these
- c. To manage data storage
- d. To ensure systems and contents remain unchanged  ✅
- e. To enhance user experience

**الإجابة: d. To ensure systems and contents remain unchanged**. Ch2 حرفياً: *"Primary mission… ensure systems and contents stay the same"*.

### 22. Which of the following is a critical aspect of protecting data?

- a. Data sharing
- b. None of these
- c. Data encryption  ✅
- d. Data transfer
- e. Data deletion

**الإجابة: c. Data encryption**. الدكتور [23:58]: أقوى حماية للبيانات أثناء النقل هي الـ Encryption.

### 23. In computer security, ______ means that computer system assets can be modified only by authorized parties

- a. Availability
- b. Integrity  ✅
- c. None of these
- d. Authenticity
- e. Confidentiality

**الإجابة: b. Integrity**. مكرر من المجموعة 1، السؤال 23.

### 24. What does the term "security artisan" imply?

- a. Security is based on rigid rules
- b. Security is easy to implement
- c. Security is only about technology
- d. Security implementation is a blend of art and science  ✅
- e. None of these

**الإجابة: d. Security implementation is a blend of art and science**. Ch1: *"combination of art and science… 'Security artesan' idea"*.

### 25. What approach to information security is often less successful due to lack of support?

- a. None of these
- b. Risk Assessment
- c. Policy Development
- d. Bottom-Up Approach  ✅
- e. Top-Down Approach

**الإجابة: d. Bottom-Up Approach**. Ch1: *"Seldom works… lacks participant support"*.
