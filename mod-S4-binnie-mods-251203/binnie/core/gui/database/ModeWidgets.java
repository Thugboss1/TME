// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.database;

import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.geometry.CraftGUIUtil;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.tab.ControlTabBar;
import binnie.core.gui.controls.page.ControlPages;
import binnie.core.gui.controls.listbox.ControlListBox;
import binnie.core.gui.controls.page.ControlPage;

public final class ModeWidgets
{
    private final ControlPage<IDatabaseMode> modePage;
    private final ControlListBox listBox;
    private final ControlPages<DatabaseTab> infoPages;
    private ControlTabBar<DatabaseTab> infoTabs;
    
    public ControlPage<IDatabaseMode> getModePage() {
        return this.modePage;
    }
    
    public ControlListBox getListBox() {
        return this.listBox;
    }
    
    public ModeWidgets(final IDatabaseMode mode, final WindowAbstractDatabase database, final IListBoxCreator listBoxCreator) {
        this.modePage = new ControlPage<IDatabaseMode>(database.getModePages(), 0, 0, database.getSize().xPos(), database.getSize().yPos(), mode);
        final IArea listBoxArea = database.getPanelSearch().getArea().inset(2);
        CraftGUIUtil.alignToWidget(this.listBox = listBoxCreator.createListBox(listBoxArea, this.modePage), database.getPanelSearch());
        CraftGUIUtil.moveWidget(this.listBox, new Point(2, 2));
        CraftGUIUtil.alignToWidget(this.infoPages = new ControlPages<DatabaseTab>(this.modePage, 0, 0, 144, 176), database.getPanelInformation());
    }
    
    public ControlPages<DatabaseTab> getInfoPages() {
        return this.infoPages;
    }
    
    public ControlTabBar<DatabaseTab> getInfoTabs() {
        return this.infoTabs;
    }
    
    public void setInfoTabs(final ControlTabBar<DatabaseTab> infoTabs) {
        this.infoTabs = infoTabs;
    }
    
    @FunctionalInterface
    public interface IListBoxCreator
    {
        ControlListBox createListBox(final IArea p0, final ControlPage<IDatabaseMode> p1);
    }
}
