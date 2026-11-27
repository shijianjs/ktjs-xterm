package io.github.shijianjs.ktjs.xterm.demo

import io.github.shijianjs.ktjs.demo.i18n.SiteTexts as Copy
import io.github.shijianjs.ktjs.dom.i18n.Langs
import io.github.shijianjs.ktjs.dom.i18n.Translations

object SiteTexts {

    /**
     * The strings the frame shows — navbar buttons, menu entries and the names of groups and pages.
     *
     * One object per language, declared once in [translations]. Body copy of a page is not here: every page
     * owns its own text class the same way, so a page can be edited without touching the frame.
     */
    private val englishSite: Copy = Copy(
        i18nLang = Langs.EN,
        siteTitle = "ktjs-xterm",
        langLabel = "English",
        languageLabel = "Language",
        themeLabel = "Theme",
        docsLabel = "Docs",
        siteDocsLabel = "Documentation",
        apiLabel = "API reference",
        sourceLabel = "GitHub",
        lightLabel = "Light",
        darkLabel = "Dark",
        systemLabel = "Follow browser",
        groupTitles = mapOf(
            SiteMenu.Groups.START to "Getting started",
            SiteMenu.Groups.CONSOLE to "The terminal",
            SiteMenu.Groups.REFERENCE to "Reference",
        ),
        pageTitles = mapOf(
            SiteMenu.Pages.OVERVIEW to "Overview",
            SiteMenu.Pages.PLAYGROUND to "Live terminal",
            SiteMenu.Pages.API to "What the wrapper maps",
            SiteMenu.Pages.CONVENTIONS to "Conventions",
        ),
    )

    private val chineseSite: Copy = Copy(
        i18nLang = Langs.ZH_HANS,
        siteTitle = "ktjs-xterm",
        langLabel = "中文",
        languageLabel = "语言",
        themeLabel = "外观",
        docsLabel = "文档",
        siteDocsLabel = "使用文档",
        apiLabel = "API 文档",
        sourceLabel = "GitHub 仓库",
        lightLabel = "亮色",
        darkLabel = "暗色",
        systemLabel = "跟随浏览器",
        groupTitles = mapOf(
            SiteMenu.Groups.START to "开始",
            SiteMenu.Groups.CONSOLE to "终端",
            SiteMenu.Groups.REFERENCE to "参考",
        ),
        pageTitles = mapOf(
            SiteMenu.Pages.OVERVIEW to "概览",
            SiteMenu.Pages.PLAYGROUND to "实时终端",
            SiteMenu.Pages.API to "封装层映射了什么",
            SiteMenu.Pages.CONVENTIONS to "约定",
        ),
    )

    /** The layout's strings, one entry per registered language. */
    internal val translations: Translations<Copy> = Translations(englishSite, chineseSite)
}
