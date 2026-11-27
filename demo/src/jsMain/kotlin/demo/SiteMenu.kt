package demo

import demo.Catalog
import demo.examples.overview.OverviewPage
import io.github.shijianjs.ktjs.demo.nav.DemoMenu
import io.github.shijianjs.ktjs.demo.nav.Entry
import io.github.shijianjs.ktjs.demo.nav.Group
import io.github.shijianjs.ktjs.dom.element.invoke

/** The site's navigation, derived from [Catalog.ENTRIES]. */
object SiteMenu {

    /**
     * The site: one entry per page, and one page per ported example.
     *
     * Both the drawer and the router are derived from [Catalog.ENTRIES], so adding an example means adding
     * its entry to its family's group object — the navigation, the breadcrumbs and the index page follow
     * without a second declaration to keep in sync.
     *
     * The groups are built in the initializer, from the catalog, because the drawer compares groups by
     * identity (`entriesOf` filters with `==`): every entry of a group has to point at the *same* instance.
     */
    val menu: DemoMenu = run {
        val groups: Map<String, Group> = Catalog.GROUPS.associate { group -> group.id to Group(group.id, group.icon) }
        DemoMenu(
            Catalog.ENTRIES.map { entry ->
                Entry(entry.id, groups.getValue(entry.group.id)) {
                    // The overview draws its own index; every other route is the shared example frame.
                    if (entry.body == ExampleBody.Custom) OverviewPage.NAME() else ExamplePage.NAME { show(entry) }
                }
            },
        )
    }
}
