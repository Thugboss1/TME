// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.database;

import binnie.core.gui.controls.tab.ControlTab;
import binnie.core.util.I18N;
import binnie.core.api.gui.IArea;
import forestry.api.genetics.IBreedingTracker;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.genetics.IClassification;
import java.util.Collection;
import com.mojang.authlib.GameProfile;
import java.util.Iterator;
import binnie.core.gui.controls.core.IControlValue;
import binnie.core.gui.geometry.CraftGUIUtil;
import binnie.core.gui.controls.tab.ControlTabBar;
import binnie.core.api.gui.Alignment;
import binnie.core.gui.controls.listbox.ControlListBox;
import binnie.core.gui.controls.ControlTextEdit;
import binnie.core.gui.minecraft.MinecraftGUI;
import binnie.core.gui.minecraft.control.ControlHelp;
import binnie.core.gui.controls.listbox.ControlTextOption;
import java.util.Objects;
import binnie.core.api.gui.events.EventHandlerOrigin;
import binnie.core.gui.events.EventTextEdit;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.page.ControlPage;
import binnie.core.gui.events.EventValueChanged;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import java.util.HashMap;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.genetics.IAlleleSpecies;
import binnie.core.gui.controls.page.ControlPages;
import javax.annotation.Nullable;
import binnie.core.gui.window.Panel;
import binnie.core.api.genetics.IBreedingSystem;
import java.util.Map;
import binnie.core.gui.minecraft.Window;

public abstract class WindowAbstractDatabase extends Window
{
    private final boolean master;
    private int selectionBoxWidth;
    private final Map<IDatabaseMode, ModeWidgets> modes;
    private final IBreedingSystem system;
    @Nullable
    private Panel panelInformation;
    @Nullable
    private Panel panelSearch;
    @Nullable
    private ControlPages<IDatabaseMode> modePages;
    @Nullable
    private IAlleleSpecies gotoSpecies;
    
    public WindowAbstractDatabase(final EntityPlayer player, final Side side, final boolean master, final IBreedingSystem system, final int wid) {
        super(100, 192, player, null, side);
        this.selectionBoxWidth = 95;
        this.modes = new HashMap<IDatabaseMode, ModeWidgets>();
        this.panelInformation = null;
        this.panelSearch = null;
        this.modePages = null;
        this.gotoSpecies = null;
        this.master = master;
        this.system = system;
        this.selectionBoxWidth = wid;
    }
    
    public void changeMode(final IDatabaseMode mode) {
        this.modePages.setValue(mode);
    }
    
    public ControlPages<DatabaseTab> getInfoPages(final IDatabaseMode mode) {
        final ModeWidgets modeWidgets = this.modes.get(mode);
        return modeWidgets.getInfoPages();
    }
    
    @Nullable
    public ControlPages<IDatabaseMode> getModePages() {
        return this.modePages;
    }
    
    @Nullable
    public Panel getPanelSearch() {
        return this.panelSearch;
    }
    
    @Nullable
    public Panel getPanelInformation() {
        return this.panelInformation;
    }
    
    public boolean isMaster() {
        return this.master;
    }
    
    public IBreedingSystem getBreedingSystem() {
        return this.system;
    }
    
    protected ModeWidgets createMode(final IDatabaseMode mode, final ModeWidgets widgets) {
        this.modes.put(mode, widgets);
        return widgets;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initialiseClient() {
        this.setSize(new Point(176 + this.selectionBoxWidth + 22 + 8, 208));
        this.addEventHandler(EventValueChanged.class, event -> {
            final Object value = event.getValue();
            final IWidget eventOriginParent = event.getOrigin().getParent();
            if (eventOriginParent instanceof ControlPage && !(value instanceof DatabaseTab)) {
                final ControlPage parent = (ControlPage)eventOriginParent;
                if (parent.getValue() instanceof IDatabaseMode) {
                    parent.getChildren().iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final IWidget child = iterator2.next();
                        if (child instanceof ControlPages) {
                            if (value == null) {
                                child.hide();
                            }
                            else {
                                child.show();
                                child.getChildren().iterator();
                                final Iterator iterator3;
                                while (iterator3.hasNext()) {
                                    final IWidget widget = iterator3.next();
                                    if (widget instanceof PageAbstract) {
                                        final PageAbstract pageAbstract = (PageAbstract)widget;
                                        pageAbstract.onValueChanged(value);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return;
        });
        this.addEventHandler(EventTextEdit.class, EventHandlerOrigin.DIRECT_CHILD, this, event -> {
            this.modes.values().iterator();
            final Iterator iterator4;
            while (iterator4.hasNext()) {
                final ModeWidgets widgets = iterator4.next();
                widgets.getListBox().setValidator(object -> {
                    if (Objects.equals(((EventValueChanged<Object>)event).getValue(), "")) {
                        return true;
                    }
                    else {
                        final ControlTextOption controlTextOption = (ControlTextOption)object;
                        return controlTextOption.getText().toLowerCase().contains(event.getValue().toLowerCase());
                    }
                });
            }
            return;
        });
        new ControlHelp(this, 4, 4);
        (this.panelInformation = new Panel(this, 24, 24, 144, 176, MinecraftGUI.PanelType.BLACK)).setColor(860416);
        (this.panelSearch = new Panel(this, 176, 24, this.selectionBoxWidth, 160, MinecraftGUI.PanelType.BLACK)).setColor(860416);
        this.modePages = new ControlPages<IDatabaseMode>(this, 0, 0, this.getSize().xPos(), this.getSize().yPos());
        new ControlTextEdit(this, 176, 184, this.selectionBoxWidth, 16);
        this.createMode(Mode.SPECIES, new ModeWidgets(Mode.SPECIES, this, (area, modePage) -> {
            final GameProfile playerName = this.getUsername();
            final Collection<IAlleleSpecies> speciesList = this.master ? this.system.getAllSpecies() : this.system.getDiscoveredSpecies(this.getWorld(), playerName);
            final ControlSpeciesBox controlSpeciesBox = new ControlSpeciesBox(modePage, area.xPos(), area.yPos(), area.width(), area.height());
            controlSpeciesBox.setOptions(speciesList);
            return controlSpeciesBox;
        }));
        this.createMode(Mode.BRANCHES, new ModeWidgets(Mode.BRANCHES, this, (area, modePage) -> {
            final EntityPlayer player = this.getPlayer();
            final GameProfile playerName2 = player.func_146103_bH();
            final Collection<IClassification> speciesList2 = this.master ? this.system.getAllBranches() : this.system.getDiscoveredBranches(this.getWorld(), playerName2);
            final ControlBranchBox controlBranchBox = new ControlBranchBox(modePage, area.xPos(), area.yPos(), area.width(), area.height());
            controlBranchBox.setOptions(speciesList2);
            return controlBranchBox;
        }));
        this.createMode(Mode.BREEDER, new ModeWidgets(Mode.BREEDER, this, (area, modePage) -> new ControlListBox(modePage, area.xPos(), area.yPos(), area.width(), area.height(), 12)));
        this.addTabs();
        final ControlTabBar<IDatabaseMode> tab = new ControlTabBar<IDatabaseMode>(this, 176 + this.selectionBoxWidth, 24, 22, 176, Alignment.RIGHT, this.modePages.getValues(), DatabaseControlTab::new);
        CraftGUIUtil.linkWidgets(tab, this.modePages);
        this.changeMode(Mode.SPECIES);
        for (final IDatabaseMode mode : this.modes.keySet()) {
            final ModeWidgets modeWidgets = this.modes.get(mode);
            modeWidgets.setInfoTabs(new ControlTabBar<DatabaseTab>(modeWidgets.getModePage(), 8, 24, 16, 176, Alignment.LEFT, modeWidgets.getInfoPages().getValues()));
            CraftGUIUtil.linkWidgets(modeWidgets.getInfoTabs(), modeWidgets.getInfoPages());
        }
    }
    
    @Override
    public void initialiseServer() {
        final IBreedingTracker tracker = this.system.getSpeciesRoot().getBreedingTracker(this.getWorld(), this.getUsername());
        if (tracker != null) {
            tracker.synchToPlayer(this.getPlayer());
        }
    }
    
    @SideOnly(Side.CLIENT)
    protected void addTabs() {
    }
    
    public void gotoSpecies(final IAlleleSpecies value) {
        if (value != null) {
            this.modePages.setValue(Mode.SPECIES);
            this.changeMode(Mode.SPECIES);
            this.modes.get(this.modePages.getValue()).getListBox().setValue(value);
        }
    }
    
    public void gotoSpeciesDelayed(final IAlleleSpecies species) {
        this.gotoSpecies = species;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onUpdateClient() {
        super.onUpdateClient();
        if (this.gotoSpecies != null) {
            ((WindowAbstractDatabase)this.getTopParent()).gotoSpecies(this.gotoSpecies);
            this.gotoSpecies = null;
        }
    }
    
    public enum Mode implements IDatabaseMode
    {
        SPECIES, 
        BRANCHES, 
        BREEDER;
        
        @Override
        public String getName() {
            return I18N.localise("binniecore.gui.database.mode." + this.name().toLowerCase());
        }
    }
    
    private static class DatabaseControlTab extends ControlTab<IDatabaseMode>
    {
        public DatabaseControlTab(final int x, final int y, final int w, final int h, final IDatabaseMode value) {
            super(x, y, w, h, value);
        }
        
        @Override
        public String getName() {
            return ((IDatabaseMode)this.value).getName();
        }
    }
}
