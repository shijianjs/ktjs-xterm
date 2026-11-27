package io.github.shijianjs.ktjs.xterm.demo.page.playground

import io.github.shijianjs.ktjs.dom.i18n.Lang
import io.github.shijianjs.ktjs.dom.i18n.Localized

/** Every string this page shows, in one language. */
internal class PlaygroundTexts(
    override val i18nLang: Lang,
    val title: String,
    val summary: String,
    val terminalHeading: String,
    val terminalHint: String,
    val runLabel: String,
    val fitLabel: String,
    val clearLabel: String,
    val blinkLabel: String,
    val sizeLabel: String,
    val cursorLabel: String,
    val selectionLabel: String,
    val sample: String,
) : Localized
