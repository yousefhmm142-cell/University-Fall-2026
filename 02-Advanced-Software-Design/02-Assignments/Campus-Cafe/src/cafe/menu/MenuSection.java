package cafe.menu;

import cafe.decorator.MenuItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** One level of the catalogue. A section holds items and smaller sections. */
public class MenuSection {
    private final String name;
    private final List<MenuSection> subsections = new ArrayList<>();
    private final List<MenuItem> items = new ArrayList<>();

    public MenuSection(String name) { this.name = name; }

    /** Creates the subsection here because it has no meaning outside its parent. */
    public MenuSection addSubsection(String subsectionName) {
        MenuSection section = new MenuSection(subsectionName);
        subsections.add(section);
        return section;
    }

    public MenuSection addItem(MenuItem item) {
        items.add(item);
        return this;
    }

    public String getName() { return name; }

    public List<MenuSection> getSubsections() { return Collections.unmodifiableList(subsections); }

    public List<MenuItem> getItems() { return Collections.unmodifiableList(items); }

    /** All items below this section, in the order they are printed. */
    public List<MenuItem> allItems() {
        List<MenuItem> all = new ArrayList<>(items);
        for (MenuSection section : subsections) {
            all.addAll(section.allItems());
        }
        return all;
    }
}
