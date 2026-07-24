package com.example.data.sigil

object CodexDataRepository {

    val FOLIOS = listOf(
        CodexFolio(
            id = "1r",
            title = "Folio 1r — Regalia & Dynasty Seals",
            contentsSummary = "Crown Seal of St. Wenceslas + Bohemian Lion Seal with cipher marginalia",
            elements = listOf("Přemyslid Dynasty Crown", "Bohemian Lion Seal", "Alchemical Cipher Notes", "Golden Bull Seals"),
            LatinInscription = "SIGILLUM REGNI BOHEMIAE • IN NOMINE SANCTI WENCESLAI MARTYRIS",
            ArabicTextSnippet = "ختم المملكة البوهيمية المباركة"
        ),
        CodexFolio(
            id = "1v",
            title = "Folio 1v — Picatrix & Chaldean Heptagram",
            contentsSummary = "Arabic Picatrix text (Ghāyat al-Ḥakīm, Córdoba c.1050) & 7-Planet Chaldean Heptagram",
            elements = listOf("Chaldean Heptagram", "Arabic Celestial Spheres", "Alfonso X Translation (1256)", "7 Planetary Order Labels"),
            LatinInscription = "SAPIENTIA ET SCIENTIA STELLARUM IN QUO UTITUR ARS MAGICA",
            ArabicTextSnippet = "غاية الحكيم وحقائق الأجرام السماوية السبعة"
        ),
        CodexFolio(
            id = "2r",
            title = "Folio 2r — Saturn Kamea & Anatreon",
            contentsSummary = "Saturn 3×3 Magic Square (Σ=15, Total=45), Anatreon Aries Angel, Cassiel & Zaphkiel Sigils",
            elements = listOf("Saturn 3x3 Kamea", "Anatreon Sigil", "Cassiel Archangel Seal", "Zaphkiel Intelligence Glyph"),
            LatinInscription = "SAPIENTIAE CASSIEL SATURNUS • MAGNUS ANGELUS ANATREON",
            ArabicTextSnippet = "زحل العظيم ومربع الخاتم المثلث"
        ),
        CodexFolio(
            id = "2v",
            title = "Folio 2v — Mercury Kamea & Uriel Turtle",
            contentsSummary = "Mercury 8×8 Magic Square (Σ=260, Total=2080), Michael Sun Archangel, Spiritus Uriel & Schemhamphoras notes",
            elements = listOf("Mercury 8x8 Kamea", "Uriel Turtle (Spiritus Uriel - Mercurius Duplex)", "Archangel Michael Hours", "72 Names Schemhamphoras Note"),
            LatinInscription = "SPIRITUS URIEL MERCURIUS DUPLEX • MICHAEL ARCHANGELUS SOLIS",
            ArabicTextSnippet = "عطارد وروح اورييل ومجموع الأسماء الإلهية"
        )
    )

    val SHEM_NAMES = listOf(
        ShemName(1, "והו", "Vehuiah", "Ps 3:3", "Mars"),
        ShemName(2, "ילי", "Jeliel", "Ps 22:19", "Jupiter"),
        ShemName(3, "סיט", "Sitael", "Ps 91:2", "Sun"),
        ShemName(4, "עלם", "Elemiah", "Ps 6:4", "Venus"),
        ShemName(5, "מהש", "Mahasiah", "Ps 34:4", "Mercury"),
        ShemName(6, "ללה", "Lelahel", "Ps 9:11", "Moon"),
        ShemName(7, "אכא", "Achaiah", "Ps 103:8", "Saturn"),
        ShemName(8, "כהת", "Cahetel", "Ps 95:6", "Jupiter"),
        ShemName(9, "הזי", "Haziel", "Ps 25:6", "Mars"),
        ShemName(10, "אלד", "Aladiah", "Ps 33:22", "Sun"),
        ShemName(11, "לאו", "Lauviah", "Ps 18:46", "Venus"),
        ShemName(12, "ההע", "Hahaiah", "Ps 10:1", "Mercury"),
        ShemName(13, "יזל", "Iezalel", "Ps 98:4", "Moon"),
        ShemName(14, "מבה", "Mebahel", "Ps 9:9", "Saturn")
    )
}
