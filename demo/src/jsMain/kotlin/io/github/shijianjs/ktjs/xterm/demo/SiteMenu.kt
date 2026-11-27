package io.github.shijianjs.ktjs.xterm.demo

import io.github.shijianjs.ktjs.demo.nav.DemoMenu
import io.github.shijianjs.ktjs.demo.nav.Entry
import io.github.shijianjs.ktjs.demo.nav.Group
import io.github.shijianjs.ktjs.xterm.demo.page.api.ApiPage
import io.github.shijianjs.ktjs.xterm.demo.page.playground.PlaygroundPage
import io.github.shijianjs.ktjs.xterm.demo.page.conventions.ConventionsPage
import io.github.shijianjs.ktjs.xterm.demo.page.overview.OverviewPage
import io.github.shijianjs.ktjs.dom.element.invoke

object SiteMenu {

    /** The Kotlin version this module builds with; the navbar shows it next to the title. */
    const val VERSION: String = "Kotlin/JS 2.4.21"

    /** The documentation site of this wrapper. */
    const val DOCS_URL: String = "https://shijianjs.github.io/ktjs-xterm/"

    /** Dokka reference assembled by pagesSite next to the demo. */
    const val API_URL: String = "https://shijianjs.github.io/ktjs-xterm/api/"

    /** Source repository, linked from the navbar's link menu. */
    const val SOURCE_URL: String = "https://github.com/shijianjs/ktjs-xterm"

    /** Group ids; `SiteTexts.groupTitles` is keyed by these. */
    object Groups {
        const val CONSOLE: String = "console"
        const val REFERENCE: String = "reference"
        const val START: String = "start"
    }

    /** Page ids; the router keys pages by them, `SiteTexts.pageTitles` is keyed by these. */
    object Pages {
        const val API: String = "api"
        const val CONVENTIONS: String = "conventions"
        const val OVERVIEW: String = "overview"
        const val PLAYGROUND: String = "playground"
    }

    /**
     * Groups are the drawer's sections; [icon] is an Iconify name drawn before the group title.
     *
     * A group with a single page is lifted to the top level by the layout, so `START` keeps its mark without
     * becoming a row that only exists to be opened again.
     */
    private val start: Group = Group(Groups.START, "lucide:sparkles")

    private val console: Group = Group(Groups.CONSOLE, "lucide:terminal")

    private val reference: Group = Group(Groups.REFERENCE, "lucide:book-open")

    /**
     * The site: one entry per page. Adding a page means one entry here and its titles in
     * [SiteTexts]; the sidebar, the breadcrumb and the router all derive from this list.
     */
    val menu: DemoMenu = DemoMenu(
        listOf(
            Entry(Pages.OVERVIEW, start) { OverviewPage.NAME() },
            Entry(Pages.PLAYGROUND, console) { PlaygroundPage.NAME() },
            Entry(Pages.API, reference) { ApiPage.NAME() },
            Entry(Pages.CONVENTIONS, reference) { ConventionsPage.NAME() },
        ),
    )
}
