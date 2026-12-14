package app.fxaccent.patches.firefox.accent

/**
 * The texts of the settings this patch adds to Settings > Customize, for every language Firefox 162 has.
 *
 * Each entry is: title of the switch, its summary, title of the restart button, its summary.
 * Keys are the qualifiers of the `values-*` directories of Firefox.
 */
internal object SettingStrings {

    private val EN = listOf(
        "System colors (Material You)",
        "Use the colors of the system wallpaper and theme.",
        "Apply system colors",
        "Restart Firefox to use the current system colors, for example after changing the wallpaper. Private tabs close.",
    )

    private val EN_GB = listOf(
        "System colours (Material You)",
        "Use the colours of the system wallpaper and theme.",
        "Apply system colours",
        "Restart Firefox to use the current system colours, for example after changing the wallpaper. Private tabs close.",
    )

    private val RU = listOf(
        "Системные цвета (Material You)",
        "Брать цвета из обоев и темы системы.",
        "Применить системные цвета",
        "Перезапустить Firefox, чтобы взять текущие цвета системы, например после смены обоев. Приватные вкладки закроются.",
    )

    private val ES = listOf(
        "Colores del sistema (Material You)",
        "Usar los colores del fondo de pantalla y el tema del sistema.",
        "Aplicar colores del sistema",
        "Reiniciar Firefox para usar los colores actuales del sistema, por ejemplo, después de cambiar el fondo de pantalla. Se cerrarán las pestañas privadas.",
    )

    private val FR = listOf(
        "Couleurs du système (Material You)",
        "Utiliser les couleurs du fond d’écran et du thème du système.",
        "Appliquer les couleurs du système",
        "Redémarrer Firefox pour utiliser les couleurs actuelles du système, par exemple après un changement de fond d’écran. Les onglets privés seront fermés.",
    )

    private val FA = listOf(
        "رنگ‌های سامانه (Material You)",
        "استفاده از رنگ‌های تصویر زمینه و پوستهٔ سامانه.",
        "اعمال رنگ‌های سامانه",
        "راه‌اندازی دوبارهٔ Firefox برای استفاده از رنگ‌های فعلی سامانه، مثلاً پس از تغییر تصویر زمینه. زبانه‌های خصوصی بسته می‌شوند.",
    )

    private val UR = listOf(
        "سسٹم کے رنگ (Material You)",
        "سسٹم کے وال پیپر اور تھیم کے رنگ استعمال کریں۔",
        "سسٹم کے رنگ لاگو کریں",
        "سسٹم کے موجودہ رنگ استعمال کرنے کے لیے Firefox دوبارہ شروع کریں، مثلاً وال پیپر بدلنے کے بعد۔ نجی ٹیب بند ہو جائیں گے۔",
    )

    private val PA_PK = listOf(
        "سسٹم دے رنگ (Material You)",
        "سسٹم دے وال پیپر تے تھیم دے رنگ ورتو۔",
        "سسٹم دے رنگ لاگو کرو",
        "سسٹم دے موجودہ رنگ ورتن لئی Firefox مڑ شروع کرو، جیویں وال پیپر بدلن توں بعد۔ نجی ٹیباں بند ہو جان گیاں۔",
    )

    private val HI = listOf(
        "सिस्टम रंग (Material You)",
        "सिस्टम के वॉलपेपर और थीम के रंगों का उपयोग करें।",
        "सिस्टम रंग लागू करें",
        "सिस्टम के मौजूदा रंगों का उपयोग करने के लिए Firefox को फिर से शुरू करें, जैसे वॉलपेपर बदलने के बाद। निजी टैब बंद हो जाएंगे।",
    )

    private val UZ = listOf(
        "Tizim ranglari (Material You)",
        "Tizim fon rasmi va mavzusi ranglaridan foydalanish.",
        "Tizim ranglarini qoʻllash",
        "Tizimning joriy ranglaridan foydalanish uchun Firefoxni qayta ishga tushirish, masalan, fon rasmini almashtirgandan keyin. Maxfiy varaqlar yopiladi.",
    )

    private val PT_BR = listOf(
        "Cores do sistema (Material You)",
        "Usar as cores do papel de parede e do tema do sistema.",
        "Aplicar cores do sistema",
        "Reiniciar o Firefox para usar as cores atuais do sistema, por exemplo, após trocar o papel de parede. As abas privativas serão fechadas.",
    )

    val BY_QUALIFIER: Map<String, List<String>> = mapOf(
        "" to EN,
        "en-rCA" to EN_GB,
        "en-rGB" to EN_GB,
        "ru" to RU,
        "uk" to listOf(
            "Системні кольори (Material You)",
            "Брати кольори зі шпалер і теми системи.",
            "Застосувати системні кольори",
            "Перезапустити Firefox, щоб застосувати поточні кольори системи, наприклад після зміни шпалер. Приватні вкладки закриються.",
        ),
        "be" to listOf(
            "Сістэмныя колеры (Material You)",
            "Браць колеры з шпалер і тэмы сістэмы.",
            "Ужыць сістэмныя колеры",
            "Перазапусціць Firefox, каб ужыць бягучыя колеры сістэмы, напрыклад пасля змены шпалер. Прыватныя карткі закрыюцца.",
        ),
        "de" to listOf(
            "Systemfarben (Material You)",
            "Farben aus Hintergrundbild und Design des Systems verwenden.",
            "Systemfarben anwenden",
            "Firefox neu starten, um die aktuellen Systemfarben zu verwenden, z. B. nach dem Wechsel des Hintergrundbilds. Private Tabs werden geschlossen.",
        ),
        "fr" to FR,
        "es" to ES,
        "es-rAR" to ES,
        "es-rCL" to ES,
        "es-rES" to ES,
        "es-rMX" to ES,
        "it" to listOf(
            "Colori di sistema (Material You)",
            "Usa i colori dello sfondo e del tema di sistema.",
            "Applica colori di sistema",
            "Riavvia Firefox per usare i colori di sistema attuali, ad esempio dopo aver cambiato lo sfondo. Le schede anonime verranno chiuse.",
        ),
        "pt-rBR" to PT_BR,
        "pt-rPT" to listOf(
            "Cores do sistema (Material You)",
            "Utilizar as cores da imagem de fundo e do tema do sistema.",
            "Aplicar cores do sistema",
            "Reiniciar o Firefox para utilizar as cores atuais do sistema, por exemplo, depois de mudar a imagem de fundo. Os separadores privados serão fechados.",
        ),
        "pl" to listOf(
            "Kolory systemu (Material You)",
            "Używaj kolorów tapety i motywu systemu.",
            "Zastosuj kolory systemu",
            "Uruchom ponownie Firefoksa, aby użyć bieżących kolorów systemu, np. po zmianie tapety. Prywatne karty zostaną zamknięte.",
        ),
        "cs" to listOf(
            "Systémové barvy (Material You)",
            "Používat barvy tapety a motivu systému.",
            "Použít systémové barvy",
            "Restartovat Firefox a použít aktuální barvy systému, například po změně tapety. Anonymní panely se zavřou.",
        ),
        "sk" to listOf(
            "Systémové farby (Material You)",
            "Používať farby tapety a témy systému.",
            "Použiť systémové farby",
            "Reštartovať Firefox a použiť aktuálne farby systému, napríklad po zmene tapety. Súkromné karty sa zatvoria.",
        ),
        "nl" to listOf(
            "Systeemkleuren (Material You)",
            "De kleuren van de achtergrond en het thema van het systeem gebruiken.",
            "Systeemkleuren toepassen",
            "Firefox herstarten om de huidige systeemkleuren te gebruiken, bijvoorbeeld na het wijzigen van de achtergrond. Privétabbladen worden gesloten.",
        ),
        "fy-rNL" to listOf(
            "Systeemkleuren (Material You)",
            "De kleuren fan de eftergrûn en it tema fan it systeem brûke.",
            "Systeemkleuren tapasse",
            "Firefox opnij starte om de aktuele systeemkleuren te brûken, bygelyks nei it wizigjen fan de eftergrûn. Priveeljepblêden wurde sluten.",
        ),
        "sv-rSE" to listOf(
            "Systemfärger (Material You)",
            "Använd färgerna från systemets bakgrundsbild och tema.",
            "Tillämpa systemfärger",
            "Starta om Firefox för att använda systemets aktuella färger, till exempel efter byte av bakgrundsbild. Privata flikar stängs.",
        ),
        "nb-rNO" to listOf(
            "Systemfarger (Material You)",
            "Bruk fargene fra systemets bakgrunnsbilde og tema.",
            "Bruk systemfarger",
            "Start Firefox på nytt for å bruke systemets gjeldende farger, for eksempel etter å ha byttet bakgrunnsbilde. Private faner lukkes.",
        ),
        "nn-rNO" to listOf(
            "Systemfargar (Material You)",
            "Bruk fargane frå bakgrunnsbiletet og temaet til systemet.",
            "Bruk systemfargar",
            "Start Firefox på nytt for å bruke dei gjeldande fargane til systemet, til dømes etter at du har bytt bakgrunnsbilete. Private faner vert late att.",
        ),
        "da" to listOf(
            "Systemfarver (Material You)",
            "Brug farverne fra systemets baggrundsbillede og tema.",
            "Anvend systemfarver",
            "Genstart Firefox for at bruge systemets aktuelle farver, fx efter skift af baggrundsbillede. Private faneblade lukkes.",
        ),
        "fi" to listOf(
            "Järjestelmän värit (Material You)",
            "Käytä järjestelmän taustakuvan ja teeman värejä.",
            "Ota järjestelmän värit käyttöön",
            "Käynnistä Firefox uudelleen käyttääksesi järjestelmän nykyisiä värejä, esimerkiksi taustakuvan vaihtamisen jälkeen. Yksityiset välilehdet suljetaan.",
        ),
        "is" to listOf(
            "Kerfislitir (Material You)",
            "Nota liti úr bakgrunnsmynd og þema kerfisins.",
            "Nota kerfisliti",
            "Endurræsa Firefox til að nota núverandi liti kerfisins, t.d. eftir að skipt er um bakgrunnsmynd. Huliðsflipum verður lokað.",
        ),
        "et" to listOf(
            "Süsteemi värvid (Material You)",
            "Kasuta süsteemi taustapildi ja teema värve.",
            "Rakenda süsteemi värvid",
            "Taaskäivita Firefox, et kasutada süsteemi praeguseid värve, näiteks pärast taustapildi vahetamist. Privaatsed kaardid suletakse.",
        ),
        "lt" to listOf(
            "Sistemos spalvos (Material You)",
            "Naudoti sistemos ekrano fono ir temos spalvas.",
            "Taikyti sistemos spalvas",
            "Paleisti „Firefox“ iš naujo, kad būtų naudojamos dabartinės sistemos spalvos, pvz., pakeitus ekrano foną. Privačios kortelės bus užvertos.",
        ),
        "hu" to listOf(
            "Rendszerszínek (Material You)",
            "A rendszer háttérképének és témájának színeit használja.",
            "Rendszerszínek alkalmazása",
            "A Firefox újraindítása a rendszer jelenlegi színeinek használatához, például háttérképcsere után. A privát lapok bezáródnak.",
        ),
        "ro" to listOf(
            "Culorile sistemului (Material You)",
            "Folosește culorile imaginii de fundal și ale temei sistemului.",
            "Aplică culorile sistemului",
            "Repornește Firefox pentru a folosi culorile actuale ale sistemului, de exemplu după schimbarea imaginii de fundal. Filele private se vor închide.",
        ),
        "bg" to listOf(
            "Системни цветове (Material You)",
            "Използване на цветовете от тапета и темата на системата.",
            "Прилагане на системните цветове",
            "Рестартиране на Firefox, за да се използват текущите цветове на системата, например след смяна на тапета. Поверителните раздели ще бъдат затворени.",
        ),
        "sr" to listOf(
            "Системске боје (Material You)",
            "Користи боје позадине и теме система.",
            "Примени системске боје",
            "Поново покрени Firefox да би се користиле тренутне боје система, на пример након промене позадине. Приватни језичци ће бити затворени.",
        ),
        "hr" to listOf(
            "Boje sustava (Material You)",
            "Koristi boje pozadine i teme sustava.",
            "Primijeni boje sustava",
            "Ponovno pokreni Firefox za korištenje trenutnih boja sustava, npr. nakon promjene pozadine. Privatne kartice će se zatvoriti.",
        ),
        "bs" to listOf(
            "Boje sistema (Material You)",
            "Koristi boje pozadine i teme sistema.",
            "Primijeni boje sistema",
            "Ponovo pokreni Firefox za korištenje trenutnih boja sistema, npr. nakon promjene pozadine. Privatni tabovi će se zatvoriti.",
        ),
        "sl" to listOf(
            "Sistemske barve (Material You)",
            "Uporabi barve ozadja in teme sistema.",
            "Uporabi sistemske barve",
            "Znova zaženi Firefox, da uporabi trenutne barve sistema, na primer po zamenjavi ozadja. Zasebni zavihki se bodo zaprli.",
        ),
        "sq" to listOf(
            "Ngjyrat e sistemit (Material You)",
            "Përdor ngjyrat e sfondit dhe të temës së sistemit.",
            "Apliko ngjyrat e sistemit",
            "Rinis Firefox-in për të përdorur ngjyrat e tanishme të sistemit, për shembull pas ndryshimit të sfondit. Skedat private do të mbyllen.",
        ),
        "el" to listOf(
            "Χρώματα συστήματος (Material You)",
            "Χρήση των χρωμάτων της ταπετσαρίας και του θέματος του συστήματος.",
            "Εφαρμογή χρωμάτων συστήματος",
            "Επανεκκίνηση του Firefox για χρήση των τρεχόντων χρωμάτων του συστήματος, π.χ. μετά από αλλαγή ταπετσαρίας. Οι ιδιωτικές καρτέλες θα κλείσουν.",
        ),
        "tr" to listOf(
            "Sistem renkleri (Material You)",
            "Sistemin duvar kâğıdı ve temasındaki renkleri kullan.",
            "Sistem renklerini uygula",
            "Sistemin geçerli renklerini kullanmak için Firefox’u yeniden başlat, örneğin duvar kâğıdını değiştirdikten sonra. Gizli sekmeler kapanacak.",
        ),
        "az" to listOf(
            "Sistem rəngləri (Material You)",
            "Sistemin divar kağızı və mövzusunun rənglərindən istifadə et.",
            "Sistem rənglərini tətbiq et",
            "Sistemin cari rənglərindən istifadə etmək üçün Firefox-u yenidən başlat, məsələn divar kağızını dəyişdikdən sonra. Məxfi vərəqlər bağlanacaq.",
        ),
        "kk" to listOf(
            "Жүйе түстері (Material You)",
            "Жүйенің тұсқағазы мен тақырыбының түстерін қолдану.",
            "Жүйе түстерін іске асыру",
            "Жүйенің ағымдағы түстерін қолдану үшін Firefox-ты қайта іске қосу, мысалы тұсқағазды ауыстырғаннан кейін. Жекелік беттер жабылады.",
        ),
        "uz" to UZ,
        "tt" to listOf(
            "Система төсләре (Material You)",
            "Система обоясы һәм темасы төсләрен куллану.",
            "Система төсләрен кертү",
            "Системаның хәзерге төсләрен куллану өчен Firefox-ны яңадан башлау, мәсәлән, обоиларны алыштырганнан соң. Хосусый таблар ябылачак.",
        ),
        "tg" to listOf(
            "Рангҳои низом (Material You)",
            "Истифодаи рангҳои тасвири замина ва мавзӯи низом.",
            "Татбиқ кардани рангҳои низом",
            "Firefox-ро аз нав оғоз кунед, то рангҳои ҷории низом истифода шаванд, масалан, пас аз иваз кардани тасвири замина. Варақаҳои махфӣ пӯшида мешаванд.",
        ),
        "ka" to listOf(
            "სისტემის ფერები (Material You)",
            "სისტემის ფონისა და თემის ფერების გამოყენება.",
            "სისტემის ფერების მისადაგება",
            "Firefox-ის ხელახლა გაშვება სისტემის მიმდინარე ფერების გამოსაყენებლად, მაგალითად ფონის შეცვლის შემდეგ. პირადი ჩანართები დაიხურება.",
        ),
        "hy-rAM" to listOf(
            "Համակարգի գույներ (Material You)",
            "Օգտագործել համակարգի պաստառի և թեմայի գույները։",
            "Կիրառել համակարգի գույները",
            "Վերագործարկել Firefox-ը՝ համակարգի ընթացիկ գույներն օգտագործելու համար, օրինակ՝ պաստառը փոխելուց հետո։ Գաղտնի ներդիրները կփակվեն։",
        ),
        "ar" to listOf(
            "ألوان النظام (Material You)",
            "استخدام ألوان خلفية النظام وسمته.",
            "تطبيق ألوان النظام",
            "إعادة تشغيل Firefox لاستخدام ألوان النظام الحالية، مثلًا بعد تغيير الخلفية. ستُغلق الألسنة الخاصة.",
        ),
        "fa" to FA,
        "iw" to listOf(
            "צבעי המערכת (Material You)",
            "שימוש בצבעים של רקע המסך וערכת הנושא של המערכת.",
            "החלת צבעי המערכת",
            "הפעלה מחדש של Firefox כדי להשתמש בצבעי המערכת הנוכחיים, למשל לאחר החלפת רקע. הלשוניות הפרטיות ייסגרו.",
        ),
        "ur" to UR,
        "ckb" to listOf(
            "ڕەنگەکانی سیستەم (Material You)",
            "ڕەنگەکانی وێنەی باکگراوند و ڕووکاری سیستەم بەکاربهێنە.",
            "ڕەنگەکانی سیستەم جێبەجێ بکە",
            "Firefox دووبارە دەست پێبکەرەوە بۆ بەکارهێنانی ڕەنگە ئێستاکانی سیستەم، بۆ نموونە دوای گۆڕینی وێنەی باکگراوند. تابە تایبەتەکان دادەخرێن.",
        ),
        "kmr" to listOf(
            "Rengên pergalê (Material You)",
            "Rengên wêneyê paşxanê û rûkara pergalê bi kar bîne.",
            "Rengên pergalê bisepîne",
            "Firefoxê ji nû ve bide destpêkirin da ku rengên niha yên pergalê bên bikaranîn, wek mînak piştî guhertina wêneyê paşxanê. Hilpekînên taybet dê bên girtin.",
        ),
        "ug" to listOf(
            "سىستېما رەڭلىرى (Material You)",
            "سىستېمىنىڭ تام قەغىزى ۋە ئۇسلۇبىنىڭ رەڭلىرىنى ئىشلىتىدۇ.",
            "سىستېما رەڭلىرىنى قوللىنىش",
            "سىستېمىنىڭ نۆۋەتتىكى رەڭلىرىنى ئىشلىتىش ئۈچۈن Firefox نى قايتا قوزغىتىڭ، مەسىلەن تام قەغىزىنى ئالماشتۇرغاندىن كېيىن. شەخسىي بەتكۈچلەر تاقىلىدۇ.",
        ),
        "hi-rIN" to HI,
        "bn" to listOf(
            "সিস্টেমের রং (Material You)",
            "সিস্টেমের ওয়ালপেপার ও থিমের রং ব্যবহার করুন।",
            "সিস্টেমের রং প্রয়োগ করুন",
            "সিস্টেমের বর্তমান রং ব্যবহার করতে Firefox পুনরায় চালু করুন, যেমন ওয়ালপেপার বদলানোর পরে। ব্যক্তিগত ট্যাব বন্ধ হয়ে যাবে।",
        ),
        "gu-rIN" to listOf(
            "સિસ્ટમના રંગો (Material You)",
            "સિસ્ટમના વૉલપેપર અને થીમના રંગોનો ઉપયોગ કરો.",
            "સિસ્ટમના રંગો લાગુ કરો",
            "સિસ્ટમના હાલના રંગોનો ઉપયોગ કરવા માટે Firefox ફરી શરૂ કરો, જેમ કે વૉલપેપર બદલ્યા પછી. ખાનગી ટૅબ બંધ થઈ જશે.",
        ),
        "mr" to listOf(
            "प्रणालीचे रंग (Material You)",
            "प्रणालीच्या वॉलपेपर आणि थीमचे रंग वापरा.",
            "प्रणालीचे रंग लागू करा",
            "प्रणालीचे सध्याचे रंग वापरण्यासाठी Firefox पुन्हा सुरू करा, उदा. वॉलपेपर बदलल्यानंतर. खाजगी टॅब बंद होतील.",
        ),
        "pa-rIN" to listOf(
            "ਸਿਸਟਮ ਦੇ ਰੰਗ (Material You)",
            "ਸਿਸਟਮ ਦੇ ਵਾਲਪੇਪਰ ਅਤੇ ਥੀਮ ਦੇ ਰੰਗ ਵਰਤੋ।",
            "ਸਿਸਟਮ ਦੇ ਰੰਗ ਲਾਗੂ ਕਰੋ",
            "ਸਿਸਟਮ ਦੇ ਮੌਜੂਦਾ ਰੰਗ ਵਰਤਣ ਲਈ Firefox ਮੁੜ ਚਾਲੂ ਕਰੋ, ਜਿਵੇਂ ਵਾਲਪੇਪਰ ਬਦਲਣ ਤੋਂ ਬਾਅਦ। ਨਿੱਜੀ ਟੈਬਾਂ ਬੰਦ ਹੋ ਜਾਣਗੀਆਂ।",
        ),
        "pa-rPK" to PA_PK,
        "ne-rNP" to listOf(
            "प्रणालीका रङहरू (Material You)",
            "प्रणालीको वालपेपर र थिमका रङहरू प्रयोग गर्नुहोस्।",
            "प्रणालीका रङहरू लागू गर्नुहोस्",
            "प्रणालीका हालका रङहरू प्रयोग गर्न Firefox पुनः सुरु गर्नुहोस्, जस्तै वालपेपर परिवर्तन गरेपछि। निजी ट्याबहरू बन्द हुनेछन्।",
        ),
        "or" to listOf(
            "ସିଷ୍ଟମ ରଙ୍ଗ (Material You)",
            "ସିଷ୍ଟମର ୱାଲପେପର ଓ ଥିମର ରଙ୍ଗ ବ୍ୟବହାର କରନ୍ତୁ।",
            "ସିଷ୍ଟମ ରଙ୍ଗ ଲାଗୁ କରନ୍ତୁ",
            "ସିଷ୍ଟମର ବର୍ତ୍ତମାନର ରଙ୍ଗ ବ୍ୟବହାର ପାଇଁ Firefox ପୁଣି ଆରମ୍ଭ କରନ୍ତୁ, ଯେପରି ୱାଲପେପର ବଦଳାଇବା ପରେ। ବ୍ୟକ୍ତିଗତ ଟ୍ୟାବ ବନ୍ଦ ହୋଇଯିବ।",
        ),
        "ta" to listOf(
            "அமைப்பு நிறங்கள் (Material You)",
            "அமைப்பின் வால்பேப்பர் மற்றும் கருப்பொருளின் நிறங்களைப் பயன்படுத்து.",
            "அமைப்பு நிறங்களைச் செயல்படுத்து",
            "அமைப்பின் தற்போதைய நிறங்களைப் பயன்படுத்த Firefox-ஐ மீண்டும் தொடங்கு, எ.கா. வால்பேப்பரை மாற்றிய பின். தனிப்பட்ட கீற்றுகள் மூடப்படும்.",
        ),
        "te" to listOf(
            "సిస్టమ్ రంగులు (Material You)",
            "సిస్టమ్ వాల్‌పేపర్ మరియు థీమ్ రంగులను వాడు.",
            "సిస్టమ్ రంగులను వర్తింపజేయి",
            "సిస్టమ్ ప్రస్తుత రంగులను వాడటానికి Firefoxను పునఃప్రారంభించు, ఉదా. వాల్‌పేపర్ మార్చిన తర్వాత. అంతరంగిక ట్యాబులు మూసివేయబడతాయి.",
        ),
        "kn" to listOf(
            "ವ್ಯವಸ್ಥೆಯ ಬಣ್ಣಗಳು (Material You)",
            "ವ್ಯವಸ್ಥೆಯ ವಾಲ್‌ಪೇಪರ್ ಮತ್ತು ಥೀಮ್‌ನ ಬಣ್ಣಗಳನ್ನು ಬಳಸಿ.",
            "ವ್ಯವಸ್ಥೆಯ ಬಣ್ಣಗಳನ್ನು ಅನ್ವಯಿಸಿ",
            "ವ್ಯವಸ್ಥೆಯ ಪ್ರಸ್ತುತ ಬಣ್ಣಗಳನ್ನು ಬಳಸಲು Firefox ಅನ್ನು ಮರುಪ್ರಾರಂಭಿಸಿ, ಉದಾ. ವಾಲ್‌ಪೇಪರ್ ಬದಲಾಯಿಸಿದ ನಂತರ. ಖಾಸಗಿ ಟ್ಯಾಬ್‌ಗಳು ಮುಚ್ಚುತ್ತವೆ.",
        ),
        "ml" to listOf(
            "സിസ്റ്റം നിറങ്ങൾ (Material You)",
            "സിസ്റ്റത്തിന്റെ വാൾപേപ്പറിന്റെയും തീമിന്റെയും നിറങ്ങൾ ഉപയോഗിക്കുക.",
            "സിസ്റ്റം നിറങ്ങൾ പ്രയോഗിക്കുക",
            "സിസ്റ്റത്തിന്റെ നിലവിലെ നിറങ്ങൾ ഉപയോഗിക്കാൻ Firefox പുനരാരംഭിക്കുക, ഉദാ. വാൾപേപ്പർ മാറ്റിയ ശേഷം. സ്വകാര്യ ടാബുകൾ അടയ്ക്കും.",
        ),
        "si" to listOf(
            "පද්ධති වර්ණ (Material You)",
            "පද්ධතියේ බිතුපත සහ තේමාවේ වර්ණ භාවිතා කරන්න.",
            "පද්ධති වර්ණ යොදන්න",
            "පද්ධතියේ වත්මන් වර්ණ භාවිතා කිරීමට Firefox නැවත අරඹන්න, උදා. බිතුපත වෙනස් කළ පසු. පෞද්ගලික පටිති වැසේ.",
        ),
        "th" to listOf(
            "สีของระบบ (Material You)",
            "ใช้สีจากภาพพื้นหลังและธีมของระบบ",
            "นำสีของระบบไปใช้",
            "เริ่ม Firefox ใหม่เพื่อใช้สีปัจจุบันของระบบ เช่น หลังจากเปลี่ยนภาพพื้นหลัง แท็บส่วนตัวจะถูกปิด",
        ),
        "lo" to listOf(
            "ສີຂອງລະບົບ (Material You)",
            "ໃຊ້ສີຈາກຮູບພື້ນຫຼັງ ແລະ ຮູບແບບສີສັນຂອງລະບົບ.",
            "ນຳໃຊ້ສີຂອງລະບົບ",
            "ເລີ່ມ Firefox ໃໝ່ເພື່ອໃຊ້ສີປັດຈຸບັນຂອງລະບົບ, ເຊັ່ນ ຫຼັງຈາກປ່ຽນຮູບພື້ນຫຼັງ. ແທັບສ່ວນຕົວຈະຖືກປິດ.",
        ),
        "km" to listOf(
            "ពណ៌ប្រព័ន្ធ (Material You)",
            "ប្រើពណ៌ពីផ្ទាំងរូបភាព និងស្បែករបស់ប្រព័ន្ធ។",
            "អនុវត្តពណ៌ប្រព័ន្ធ",
            "ចាប់ផ្ដើម Firefox ឡើងវិញ ដើម្បីប្រើពណ៌បច្ចុប្បន្នរបស់ប្រព័ន្ធ ឧ. បន្ទាប់ពីប្ដូរផ្ទាំងរូបភាព។ ផ្ទាំងឯកជននឹងត្រូវបិទ។",
        ),
        "my" to listOf(
            "စနစ် အရောင်များ (Material You)",
            "စနစ်၏ နောက်ခံပုံနှင့် အပြင်အဆင်မှ အရောင်များကို သုံးပါ။",
            "စနစ် အရောင်များ အသုံးချပါ",
            "စနစ်၏ လက်ရှိအရောင်များကို သုံးရန် Firefox ကို ပြန်စတင်ပါ၊ ဥပမာ နောက်ခံပုံ ပြောင်းပြီးနောက်။ သီးသန့် တဘ်များ ပိတ်သွားမည်။",
        ),
        "vi" to listOf(
            "Màu hệ thống (Material You)",
            "Dùng màu từ hình nền và chủ đề của hệ thống.",
            "Áp dụng màu hệ thống",
            "Khởi động lại Firefox để dùng màu hiện tại của hệ thống, ví dụ sau khi đổi hình nền. Các thẻ riêng tư sẽ bị đóng.",
        ),
        "in" to listOf(
            "Warna sistem (Material You)",
            "Gunakan warna dari wallpaper dan tema sistem.",
            "Terapkan warna sistem",
            "Mulai ulang Firefox untuk menggunakan warna sistem saat ini, misalnya setelah mengganti wallpaper. Tab pribadi akan ditutup.",
        ),
        "su" to listOf(
            "Warna sistem (Material You)",
            "Paké warna tina wallpaper jeung téma sistem.",
            "Terapkeun warna sistem",
            "Mimitian deui Firefox pikeun maké warna sistem ayeuna, contona sanggeus ngaganti wallpaper. Tab pribadi bakal ditutup.",
        ),
        "tl" to listOf(
            "Mga kulay ng system (Material You)",
            "Gamitin ang mga kulay ng wallpaper at tema ng system.",
            "Ilapat ang mga kulay ng system",
            "I-restart ang Firefox para gamitin ang kasalukuyang mga kulay ng system, halimbawa pagkatapos palitan ang wallpaper. Isasara ang mga private tab.",
        ),
        "ja" to listOf(
            "システムカラー (Material You)",
            "システムの壁紙とテーマの色を使用します。",
            "システムカラーを適用",
            "Firefox を再起動して現在のシステムカラーを使用します (壁紙を変更した後など)。プライベートタブは閉じられます。",
        ),
        "ko" to listOf(
            "시스템 색상 (Material You)",
            "시스템 배경화면과 테마의 색상을 사용합니다.",
            "시스템 색상 적용",
            "현재 시스템 색상을 사용하도록 Firefox를 다시 시작합니다(예: 배경화면을 바꾼 후). 사생활 보호 탭이 닫힙니다.",
        ),
        "zh-rCN" to listOf(
            "系统颜色 (Material You)",
            "使用系统壁纸和主题的颜色。",
            "应用系统颜色",
            "重启 Firefox 以使用当前的系统颜色，例如更换壁纸后。隐私标签页将被关闭。",
        ),
        "zh-rTW" to listOf(
            "系統色彩 (Material You)",
            "使用系統桌布與佈景主題的色彩。",
            "套用系統色彩",
            "重新啟動 Firefox 以使用目前的系統色彩，例如更換桌布後。隱私分頁將被關閉。",
        ),
        "am" to listOf(
            "የሥርዓት ቀለሞች (Material You)",
            "የሥርዓቱን የግድግዳ ወረቀት እና ገጽታ ቀለሞች ይጠቀሙ።",
            "የሥርዓት ቀለሞችን ተግብር",
            "የሥርዓቱን የአሁኑን ቀለሞች ለመጠቀም Firefoxን እንደገና ያስጀምሩ፣ ለምሳሌ የግድግዳ ወረቀት ከቀየሩ በኋላ። የግል ትሮች ይዘጋሉ።",
        ),
        "ca" to listOf(
            "Colors del sistema (Material You)",
            "Utilitza els colors del fons de pantalla i el tema del sistema.",
            "Aplica els colors del sistema",
            "Reinicia el Firefox per utilitzar els colors actuals del sistema, per exemple després de canviar el fons de pantalla. Es tancaran les pestanyes privades.",
        ),
        "eu" to listOf(
            "Sistemaren koloreak (Material You)",
            "Erabili sistemaren horma-paperaren eta gaiaren koloreak.",
            "Aplikatu sistemaren koloreak",
            "Berrabiarazi Firefox sistemaren uneko koloreak erabiltzeko, adibidez horma-papera aldatu ondoren. Fitxa pribatuak itxiko dira.",
        ),
        "gl" to listOf(
            "Cores do sistema (Material You)",
            "Usar as cores do fondo de pantalla e do tema do sistema.",
            "Aplicar as cores do sistema",
            "Reiniciar Firefox para usar as cores actuais do sistema, por exemplo despois de cambiar o fondo de pantalla. Pecharanse as lapelas privadas.",
        ),
        "ast" to listOf(
            "Colores del sistema (Material You)",
            "Usar los colores del fondu de pantalla y del tema del sistema.",
            "Aplicar los colores del sistema",
            "Reaniciar Firefox pa usar los colores actuales del sistema, por exemplu dempués de camudar el fondu de pantalla. Les llingüetes privaes van zarrase.",
        ),
        "an" to listOf(
            "Colors d’o sistema (Material You)",
            "Usar as colors d’o fondo de pantalla y d’o tema d’o sistema.",
            "Aplicar as colors d’o sistema",
            "Reiniciar Firefox pa usar as colors actuals d’o sistema, per eixemplo dimpués de cambiar o fondo de pantalla. Se zarrarán as pestanyas privadas.",
        ),
        "oc" to listOf(
            "Colors del sistèma (Material You)",
            "Utilizar las colors del fons d’ecran e del tèma del sistèma.",
            "Aplicar las colors del sistèma",
            "Reaviar Firefox per utilizar las colors actualas del sistèma, per exemple aprèp aver cambiat lo fons d’ecran. Los onglets privats seràn tampats.",
        ),
        "co" to listOf(
            "Culori di u sistema (Material You)",
            "Impiegà i culori di u fondu di screnu è di u tema di u sistema.",
            "Appiicà i culori di u sistema",
            "Rilancià Firefox per impiegà i culori attuali di u sistema, per indettu dopu à u cambiamentu di u fondu di screnu. L’unghjette private seranu chjose.",
        ),
        "fur" to listOf(
            "Colôrs dal sisteme (Material You)",
            "Dopre i colôrs dal fonts dal schermi e dal teme dal sisteme.",
            "Apliche i colôrs dal sisteme",
            "Torne invie Firefox par doprâ i colôrs atuâi dal sisteme, par esempli dopo vê cambiât il fonts dal schermi. Lis schedis privadis a vignaran sieradis.",
        ),
        "lij" to listOf(
            "Coî do sistema (Material You)",
            "Deuvia i coî do sfondo e do tema do sistema.",
            "Applica i coî do sistema",
            "Reavvia Firefox pe deuviâ i coî atoali do sistema, presempio dòppo avei cangiou o sfondo. E schede privæ saian særæ.",
        ),
        "vec" to listOf(
            "Cołori de sistema (Material You)",
            "Dòpara i cołori del sfondo e del tema de sistema.",
            "Àplica i cołori de sistema",
            "Riavia Firefox par doparar i cołori atuałi de sistema, par esempio dopo ver canbià el sfondo. Łe schede private łe vegnarà sarae.",
        ),
        "scn" to listOf(
            "Culura dô sistema (Material You)",
            "Usa i culura dû sfunnu e dû tema dô sistema.",
            "Àpplica i culura dô sistema",
            "Arriavvia Firefox pi usari i culura attuali dô sistema, pi esempiu doppu aviri canciatu u sfunnu. I schedi privati sarannu chiusi.",
        ),
        "sc" to listOf(
            "Colores de su sistema (Material You)",
            "Imprea sos colores de s’isfundu e de su tema de su sistema.",
            "Àplica sos colores de su sistema",
            "Torra a aviare Firefox pro impreare sos colores atuales de su sistema, pro esempru a pustis de àere cambiadu s’isfundu. Sas ischedas privadas s’ant a serrare.",
        ),
        "rm" to listOf(
            "Colurs dal sistem (Material You)",
            "Utilisar las colurs dal maletg dal fund e dal tema dal sistem.",
            "Applitgar las colurs dal sistem",
            "Reaviar Firefox per utilisar las colurs actualas dal sistem, per exempel suenter avair midà il maletg dal fund. Tabs privats vegnan serrads.",
        ),
        "ia" to listOf(
            "Colores del systema (Material You)",
            "Usar le colores del fundo e del thema del systema.",
            "Applicar le colores del systema",
            "Reinitiar Firefox pro usar le colores actual del systema, per exemplo post cambiar le fundo. Le schedas private essera claudite.",
        ),
        "eo" to listOf(
            "Sistemaj koloroj (Material You)",
            "Uzi la kolorojn de la sistema ekranfono kaj etoso.",
            "Apliki sistemajn kolorojn",
            "Restartigi Firefox por uzi la nunajn sistemajn kolorojn, ekzemple post ŝanĝo de ekranfono. Privataj langetoj fermiĝos.",
        ),
        "cy" to listOf(
            "Lliwiau’r system (Material You)",
            "Defnyddio lliwiau papur wal a thema’r system.",
            "Gosod lliwiau’r system",
            "Ailgychwyn Firefox i ddefnyddio lliwiau cyfredol y system, er enghraifft ar ôl newid y papur wal. Bydd tabiau preifat yn cau.",
        ),
        "ga-rIE" to listOf(
            "Dathanna an chórais (Material You)",
            "Úsáid dathanna chúlbhrat agus théama an chórais.",
            "Cuir dathanna an chórais i bhfeidhm",
            "Atosaigh Firefox chun dathanna reatha an chórais a úsáid, mar shampla tar éis an cúlbhrat a athrú. Dúnfar na cluaisíní príobháideacha.",
        ),
        "gd" to listOf(
            "Dathan an t-siostaim (Material You)",
            "Cleachd dathan pàipear-balla is ùrlar an t-siostaim.",
            "Cuir an sàs dathan an t-siostaim",
            "Ath-thòisich Firefox gus dathan làithreach an t-siostaim a chleachdadh, can às dèidh dhut am pàipear-balla atharrachadh. Thèid na tabaichean prìobhaideach a dhùnadh.",
        ),
        "br" to listOf(
            "Livioù ar reizhiad (Material You)",
            "Implijout livioù skeudenn drekleur ha neuz ar reizhiad.",
            "Arloañ livioù ar reizhiad",
            "Adloc’hañ Firefox evit implijout livioù bremanel ar reizhiad, da skouer goude bezañ kemmet ar skeudenn drekleur. Serret e vo an ivinelloù prevez.",
        ),
        "hsb" to listOf(
            "Systemowe barby (Material You)",
            "Barby pozadkoweho wobraza a drasty systema wužiwać.",
            "Systemowe barby nałožić",
            "Firefox znowa startować, zo bychu so aktualne barby systema wužiwali, na přikład po změnje pozadkoweho wobraza. Priwatne rajtarki so začinja.",
        ),
        "dsb" to listOf(
            "Systemowe barwy (Material You)",
            "Barwy slězynowego wobraza a drastwy systema wužywaś.",
            "Systemowe barwy nałožyś",
            "Firefox znowego startowaś, aby se aktualne barwy systema wužywali, na pśikład pó změnje slězynowego wobraza. Priwatne rejtariki se zacynju.",
        ),
        "szl" to listOf(
            "Farby systymu (Material You)",
            "Używej farb tapety i motywu systymu.",
            "Użyj farb systymu",
            "Zrestartuj Firefox, coby użyć terŏźnych farb systymu, np. po zmianie tapety. Prywatne karty sie zawrōm.",
        ),

        "yo" to listOf(
            "Àwọn àwọ̀ sístẹ́mù (Material You)",
            "Lo àwọn àwọ̀ láti inú àwòrán ẹ̀yìn àti àkòrí sístẹ́mù.",
            "Lo àwọn àwọ̀ sístẹ́mù",
            "Tún Firefox bẹ̀rẹ̀ láti lo àwọn àwọ̀ sístẹ́mù tí ó wà báyìí, fún àpẹẹrẹ lẹ́yìn tí o bá yí àwòrán ẹ̀yìn padà. Àwọn táàbù àdáni yóò padé.",
        ),

        // Languages for which a reliable translation was not possible: the language their speakers
        // also read, rather than a poor translation.
        "ab" to RU,
        "kaa" to UZ,
        "azb" to FA,
        "bqi" to FA,
        "brh" to UR,
        "skr" to PA_PK,
        "sat" to HI,
        "meh" to ES,
        "trs" to ES,
        "cak" to ES,
        "gn" to ES,
        "ff" to FR,
        "kab" to FR,
    )

    /** Escapes [text] for a string resource: backslashes, quotes and apostrophes. */
    fun escape(text: String) = text.replace("\\", "\\\\").replace("'", "\\'").replace("\"", "\\\"")
}
