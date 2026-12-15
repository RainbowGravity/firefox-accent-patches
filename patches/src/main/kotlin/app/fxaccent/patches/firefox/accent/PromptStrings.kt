package app.fxaccent.patches.firefox.accent

/**
 * The texts of the popup shown when the system colors change while Firefox runs, for every language
 * Firefox 162 has (the same languages as [SettingStrings]).
 *
 * Each entry is: the message, the label of its restart button.
 * Keys are the qualifiers of the `values-*` directories of Firefox.
 */
internal object PromptStrings {

    private val EN = listOf("System colors changed", "Restart")
    private val EN_GB = listOf("System colours changed", "Restart")
    private val RU = listOf("Системные цвета изменились", "Перезапустить")
    private val ES = listOf("Los colores del sistema cambiaron", "Reiniciar")
    private val FR = listOf("Les couleurs du système ont changé", "Redémarrer")
    private val FA = listOf("رنگ‌های سامانه تغییر کرد", "راه‌اندازی دوباره")
    private val UR = listOf("سسٹم کے رنگ بدل گئے", "دوبارہ شروع کریں")
    private val PA_PK = listOf("سسٹم دے رنگ بدل گئے", "مڑ چالو کرو")
    private val HI = listOf("सिस्टम रंग बदल गए", "रीस्टार्ट करें")
    private val UZ = listOf("Tizim ranglari oʻzgardi", "Qayta ishga tushirish")
    private val PT = listOf("As cores do sistema mudaram", "Reiniciar")

    val BY_QUALIFIER: Map<String, List<String>> = mapOf(
        "" to EN,
        "en-rCA" to EN_GB,
        "en-rGB" to EN_GB,
        "ru" to RU,
        "uk" to listOf("Системні кольори змінилися", "Перезапустити"),
        "be" to listOf("Сістэмныя колеры змяніліся", "Перазапусціць"),
        "de" to listOf("Systemfarben wurden geändert", "Neu starten"),
        "fr" to FR,
        "es" to ES,
        "es-rAR" to ES,
        "es-rCL" to ES,
        "es-rES" to ES,
        "es-rMX" to ES,
        "it" to listOf("I colori di sistema sono cambiati", "Riavvia"),
        "pt-rBR" to PT,
        "pt-rPT" to PT,
        "pl" to listOf("Kolory systemu zmieniły się", "Uruchom ponownie"),
        "cs" to listOf("Systémové barvy se změnily", "Restartovat"),
        "sk" to listOf("Systémové farby sa zmenili", "Reštartovať"),
        "nl" to listOf("Systeemkleuren zijn gewijzigd", "Herstarten"),
        "fy-rNL" to listOf("Systeemkleuren binne wizige", "Opnij starte"),
        "sv-rSE" to listOf("Systemfärgerna har ändrats", "Starta om"),
        "nb-rNO" to listOf("Systemfargene er endret", "Start på nytt"),
        "nn-rNO" to listOf("Systemfargane er endra", "Start på nytt"),
        "da" to listOf("Systemfarverne er ændret", "Genstart"),
        "fi" to listOf("Järjestelmän värit muuttuivat", "Käynnistä uudelleen"),
        "is" to listOf("Kerfislitir breyttust", "Endurræsa"),
        "et" to listOf("Süsteemi värvid muutusid", "Taaskäivita"),
        "lt" to listOf("Sistemos spalvos pasikeitė", "Paleisti iš naujo"),
        "hu" to listOf("A rendszerszínek megváltoztak", "Újraindítás"),
        "ro" to listOf("Culorile sistemului s-au schimbat", "Repornește"),
        "bg" to listOf("Системните цветове се промениха", "Рестартиране"),
        "sr" to listOf("Системске боје су промењене", "Поново покрени"),
        "hr" to listOf("Boje sustava su promijenjene", "Ponovo pokreni"),
        "bs" to listOf("Boje sistema su promijenjene", "Ponovo pokreni"),
        "sl" to listOf("Sistemske barve so se spremenile", "Znova zaženi"),
        "sq" to listOf("Ngjyrat e sistemit ndryshuan", "Rinis"),
        "el" to listOf("Τα χρώματα συστήματος άλλαξαν", "Επανεκκίνηση"),
        "tr" to listOf("Sistem renkleri değişti", "Yeniden başlat"),
        "az" to listOf("Sistem rəngləri dəyişdi", "Yenidən başlat"),
        "kk" to listOf("Жүйе түстері өзгерді", "Қайта іске қосу"),
        "uz" to UZ,
        "tt" to listOf("Система төсләре үзгәрде", "Яңадан җибәрү"),
        "tg" to listOf("Рангҳои низом тағйир ёфтанд", "Аз нав оғоз кардан"),
        "ka" to listOf("სისტემის ფერები შეიცვალა", "გადატვირთვა"),
        "hy-rAM" to listOf("Համակարգի գույները փոխվել են", "Վերագործարկել"),
        "ar" to listOf("تغيّرت ألوان النظام", "إعادة التشغيل"),
        "fa" to FA,
        "iw" to listOf("צבעי המערכת השתנו", "הפעלה מחדש"),
        "ur" to UR,
        "ckb" to listOf("ڕەنگەکانی سیستەم گۆڕان", "دەستپێکردنەوە"),
        "kmr" to listOf("Rengên pergalê hatin guhertin", "Ji nû ve bide destpêkirin"),
        "ug" to listOf("سىستېما رەڭلىرى ئۆزگەردى", "قايتا قوزغىتىش"),
        "hi-rIN" to HI,
        "bn" to listOf("সিস্টেমের রং বদলেছে", "রিস্টার্ট করুন"),
        "gu-rIN" to listOf("સિસ્ટમના રંગો બદલાયા", "ફરી શરૂ કરો"),
        "mr" to listOf("प्रणालीचे रंग बदलले", "पुन्हा सुरू करा"),
        "pa-rIN" to listOf("ਸਿਸਟਮ ਦੇ ਰੰਗ ਬਦਲ ਗਏ", "ਮੁੜ ਚਾਲੂ ਕਰੋ"),
        "pa-rPK" to PA_PK,
        "ne-rNP" to listOf("प्रणालीका रङहरू परिवर्तन भए", "पुनः सुरु गर्नुहोस्"),
        "or" to listOf("ସିଷ୍ଟମ ରଙ୍ଗ ବଦଳିଗଲା", "ପୁନଃ ଆରମ୍ଭ କରନ୍ତୁ"),
        "ta" to listOf("அமைப்பு நிறங்கள் மாறின", "மறுதொடக்கு"),
        "te" to listOf("సిస్టమ్ రంగులు మారాయి", "పునఃప్రారంభించు"),
        "kn" to listOf("ವ್ಯವಸ್ಥೆಯ ಬಣ್ಣಗಳು ಬದಲಾಗಿವೆ", "ಮರುಪ್ರಾರಂಭಿಸಿ"),
        "ml" to listOf("സിസ്റ്റം നിറങ്ങൾ മാറി", "പുനരാരംഭിക്കുക"),
        "si" to listOf("පද්ධති වර්ණ වෙනස් විය", "යළි අරඹන්න"),
        "th" to listOf("สีของระบบเปลี่ยนแล้ว", "เริ่มใหม่"),
        "lo" to listOf("ສີຂອງລະບົບປ່ຽນແລ້ວ", "ເລີ່ມໃໝ່"),
        "km" to listOf("ពណ៌ប្រព័ន្ធបានផ្លាស់ប្ដូរ", "ចាប់ផ្ដើមឡើងវិញ"),
        "my" to listOf("စနစ် အရောင်များ ပြောင်းသွားပြီ", "ပြန်စတင်ရန်"),
        "vi" to listOf("Màu hệ thống đã thay đổi", "Khởi động lại"),
        "in" to listOf("Warna sistem berubah", "Mulai ulang"),
        "su" to listOf("Warna sistem robah", "Mimitian deui"),
        "tl" to listOf("Nagbago ang mga kulay ng system", "I-restart"),
        "ja" to listOf("システムカラーが変更されました", "再起動"),
        "ko" to listOf("시스템 색상이 변경됨", "다시 시작"),
        "zh-rCN" to listOf("系统颜色已更改", "重新启动"),
        "zh-rTW" to listOf("系統色彩已變更", "重新啟動"),
        "am" to listOf("የሥርዓት ቀለሞች ተቀይረዋል", "እንደገና አስጀምር"),
        "ca" to listOf("Els colors del sistema han canviat", "Reinicia"),
        "eu" to listOf("Sistemaren koloreak aldatu dira", "Berrabiarazi"),
        "gl" to listOf("As cores do sistema cambiaron", "Reiniciar"),
        "ast" to listOf("Los colores del sistema camudaron", "Reaniciar"),
        "an" to listOf("As colors d’o sistema han cambiau", "Reiniciar"),
        "oc" to listOf("Las colors del sistèma an cambiat", "Reaviar"),
        "co" to listOf("I culori di u sistema anu cambiatu", "Rilancià"),
        "fur" to listOf("I colôrs dal sisteme a son cambiâts", "Torne invie"),
        "lij" to listOf("I coî do sistema son cangiæ", "Arvia"),
        "vec" to listOf("I cołori de sistema i ze cambiài", "Rinvia"),
        "scn" to listOf("I culura dô sistema canciaru", "Arriavvia"),
        "sc" to listOf("Sos colores de su sistema sunt cambiados", "Torra a aviare"),
        "rm" to listOf("Las colurs dal sistem èn sa midadas", "Reaviar"),
        "ia" to listOf("Le colores del systema ha cambiate", "Reinitiar"),
        "eo" to listOf("Sistemaj koloroj ŝanĝiĝis", "Restartigi"),
        "cy" to listOf("Mae lliwiau’r system wedi newid", "Ailgychwyn"),
        "ga-rIE" to listOf("Athraíodh dathanna an chórais", "Atosaigh"),
        "gd" to listOf("Dh’atharraich dathan an t-siostaim", "Ath-thòisich"),
        "br" to listOf("Cheñchet eo livioù ar reizhiad", "Adloc’hañ"),
        "hsb" to listOf("Systemowe barby su so změnili", "Znowa startować"),
        "dsb" to listOf("Systemowe barwy su se změnili", "Znowego startowaś"),
        "szl" to listOf("Farby systymu sie zmiyniyły", "Zrestartuj"),
        "yo" to listOf("Àwọn àwọ̀ sístẹ́mù ti yí padà", "Tún bẹ̀rẹ̀"),

        // The same fallbacks as SettingStrings: the language their speakers also read.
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
}
