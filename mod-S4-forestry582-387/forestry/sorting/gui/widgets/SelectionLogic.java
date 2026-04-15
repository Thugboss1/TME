// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.gui.widgets;

import javax.annotation.Nullable;
import forestry.core.gui.tooltips.ToolTip;
import forestry.core.gui.GuiForestry;
import java.util.Iterator;
import java.util.regex.Pattern;
import java.util.Locale;
import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import forestry.sorting.gui.ISelectableProvider;
import forestry.core.gui.widgets.IScrollable;

public class SelectionLogic<S> implements IScrollable
{
    private static final int SELECTABLE_PER_ROW = 11;
    private final ISelectableProvider<S> provider;
    private final Comparator<S> comparator;
    private final SelectionWidget widget;
    private final Collection<S> entries;
    private ArrayList<S> sorted;
    private Set<SelectableWidget> visible;
    
    public SelectionLogic(final SelectionWidget widget, final ISelectableProvider<S> provider) {
        this.sorted = new ArrayList<S>();
        this.visible = new HashSet<SelectableWidget>();
        this.widget = widget;
        this.provider = provider;
        this.entries = provider.getEntries();
        this.comparator = ((f, s) -> provider.getName(f).compareToIgnoreCase(provider.getName(s)));
    }
    
    public boolean isSame(final ISelectableProvider provider) {
        return this.provider == provider;
    }
    
    @Override
    public void onScroll(final int value) {
        this.visible.clear();
        final int startIndex = value * 11;
    Label_0127:
        for (int y = 0; y < 4; ++y) {
            for (int x = 0; x < 11; ++x) {
                final int index = startIndex + y * 11 + x;
                if (index >= this.sorted.size()) {
                    break Label_0127;
                }
                this.visible.add(new SelectableWidget(this.sorted.get(index), this.widget.getX() + 12 + x * 16, this.widget.getY() + 16 + y * 16));
            }
        }
    }
    
    public Set<SelectableWidget> getVisible() {
        return this.visible;
    }
    
    public void filterEntries(final String searchText) {
        this.sorted.clear();
        this.sorted.ensureCapacity(this.entries.size());
        Pattern pattern;
        try {
            pattern = Pattern.compile(searchText.toLowerCase(Locale.ENGLISH), 2);
        }
        catch (final Throwable ignore) {
            try {
                pattern = Pattern.compile(Pattern.quote(searchText.toLowerCase(Locale.ENGLISH)), 2);
            }
            catch (final Throwable e) {
                return;
            }
        }
        for (final S entry : this.entries) {
            final String name = this.provider.getName(entry);
            if (pattern.matcher(name.toLowerCase(Locale.ENGLISH)).find()) {
                this.sorted.add(entry);
            }
        }
        this.sorted.sort(this.comparator);
        final int elements = this.sorted.size() / 11 - 4;
        if (elements > 0) {
            this.widget.scrollBar.setParameters(this, 0, elements, 1);
        }
        else {
            this.onScroll(0);
        }
        this.widget.scrollBar.setVisible(elements > 0);
    }
    
    @Override
    public boolean isFocused(final int mouseX, final int mouseY) {
        return this.widget.isMouseOver(mouseX, mouseY);
    }
    
    public void draw() {
        for (final SelectableWidget selectable : this.visible) {
            selectable.draw(this.widget.gui);
        }
    }
    
    @Nullable
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        for (final SelectableWidget selectable : this.visible) {
            if (selectable.isMouseOver(mouseX, mouseY)) {
                return selectable.getToolTip();
            }
        }
        return null;
    }
    
    public void select(int mouseX, int mouseY) {
        mouseX -= this.widget.gui.getGuiLeft();
        mouseY -= this.widget.gui.getGuiTop();
        for (final SelectableWidget selectable : this.visible) {
            if (selectable.isMouseOver(mouseX, mouseY)) {
                this.provider.onSelect(selectable.selectable);
                break;
            }
        }
    }
    
    private class SelectableWidget
    {
        private final S selectable;
        private final int xPos;
        private final int yPos;
        
        public SelectableWidget(final S entry, final int xPos, final int yPos) {
            this.selectable = entry;
            this.xPos = xPos;
            this.yPos = yPos;
        }
        
        public void draw(final GuiForestry gui) {
            SelectionLogic.this.provider.draw(gui, this.selectable, this.xPos, this.yPos);
        }
        
        public boolean isMouseOver(final int mouseX, final int mouseY) {
            return mouseX >= this.xPos && mouseX <= this.xPos + 16 && mouseY >= this.yPos && mouseY <= this.yPos + 16;
        }
        
        public ToolTip getToolTip() {
            final ToolTip toolTip = new ToolTip();
            toolTip.add(SelectionLogic.this.provider.getName(this.selectable));
            return toolTip;
        }
    }
}
