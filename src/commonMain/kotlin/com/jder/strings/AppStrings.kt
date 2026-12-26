package com.jder.strings

object AppStrings {
    val FONT_LOAD_FAILED by
        text("Impossibile caricare il font dei simboli", "Unable to load the symbol font")
    val READ_ONLY_FILE by text("il file è di sola lettura", "the file is read-only")
    val IMAGE_ENCODING_FAILED by
        text("Impossibile codificare l'immagine", "Unable to encode the image")
    val UPDATE_AVAILABLE by text("Aggiornamento disponibile", "Update available")
    val UPDATE_AVAILABLE_MESSAGE by
        text(
            "È disponibile una nuova versione di JDER. Aggiornando, JDER si chiude e si riapre.",
            "A new version of JDER is available. Updating closes and reopens JDER.",
        )
    val UPDATE by text("Aggiorna", "Update")
    val UPDATE_FAILED by text("Aggiornamento non riuscito", "Update failed")
    val CORRUPTED_DOWNLOAD by
        text("il file scaricato è danneggiato", "the downloaded file is corrupted")
    val LATER by text("Più tardi", "Later")
    val ABOUT_TEXT by
        text(
            "Editor di diagrammi Entità-Relazione, schemi logici, diagrammi delle " +
                "Classi, dei Casi d'Uso, di Sequenza, Logici e macchine a stati finiti " +
                "di Mealy e di Moore.\n\n" +
                "Riscrittura completa in Kotlin e Compose del software originale creato da " +
                "Alessandro Ballini e successivamente mantenuto da Gianvito Pio.\n\n" +
                "Licenza MIT",
            "Editor of Entity-Relationship diagrams, relational schemas, Class, Use Case, " +
                "Sequence and Logic diagrams, and Mealy and Moore finite state machines.\n\n" +
                "Complete rewrite in Kotlin and Compose of the original software created by " +
                "Alessandro Ballini and later maintained by Gianvito Pio.\n\n" +
                "MIT License",
        )

    fun gitHubStatus(code: Int) =
        localized("GitHub ha risposto con il codice $code", "GitHub responded with code $code")
}
