// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.storage;

import binnie.core.api.gui.ITexture;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.gui.CraftGUI;
import binnie.core.gui.minecraft.control.ControlTabIcon;
import binnie.core.gui.controls.tab.ControlTab;
import binnie.core.machines.transfer.TransferRequest;
import binnie.core.BinnieCore;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.controls.button.ControlButton;
import binnie.core.machines.MachinePackage;
import binnie.core.machines.IMachine;
import binnie.core.gui.minecraft.EnumColor;
import binnie.core.gui.events.EventMouse;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import binnie.core.gui.events.EventTextEdit;
import binnie.core.gui.controls.ControlText;
import binnie.core.gui.minecraft.MinecraftGUI;
import binnie.core.gui.minecraft.control.ControlSlide;
import binnie.core.gui.minecraft.control.ControlPlayerInventory;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.minecraft.control.ControlSlotArray;
import binnie.core.gui.controls.core.IControlValue;
import binnie.core.gui.geometry.CraftGUIUtil;
import binnie.core.gui.controls.page.ControlPage;
import binnie.core.gui.controls.page.ControlPages;
import binnie.core.api.gui.events.Event;
import binnie.core.gui.minecraft.Window;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.api.gui.events.EventHandlerOrigin;
import binnie.core.gui.events.EventValueChanged;
import java.util.Collection;
import binnie.core.gui.controls.tab.ControlTabBar;
import java.util.Arrays;
import binnie.core.api.gui.Alignment;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.core.Control;
import binnie.core.machines.Machine;
import java.util.HashMap;
import net.minecraftforge.fml.relauncher.Side;
import javax.annotation.Nullable;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.minecraft.control.ControlItemDisplay;
import binnie.core.gui.controls.ControlTextEdit;
import binnie.core.gui.window.Panel;
import java.util.Map;
import binnie.core.gui.minecraft.IWindowAffectsShiftClick;
import binnie.core.gui.window.WindowMachine;

public class WindowCompartment extends WindowMachine implements IWindowAffectsShiftClick
{
    private final Map<Panel, Integer> panels;
    private ControlTextEdit tabName;
    private ControlItemDisplay tabIcon;
    private ControlColourSelector tabColour;
    private int currentTab;
    
    public WindowCompartment(final EntityPlayer player, @Nullable final IInventory inventory, final Side side) {
        super(320, 226, player, inventory, side);
        this.panels = new HashMap<Panel, Integer>();
        this.currentTab = 0;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initialiseClient() {
        final IInventory inventory = this.getInventory();
        final IMachine machine = Machine.getMachine(inventory);
        final MachinePackage machinePackage = machine.getPackage();
        this.setTitle(machinePackage.getDisplayName());
        int x = 16;
        final int y = 32;
        final ComponentCompartmentInventory inv = machine.getInterface(ComponentCompartmentInventory.class);
        Integer[] tabs1 = new Integer[0];
        Integer[] tabs2 = new Integer[0];
        if (inv.getTabCount() == 4) {
            tabs1 = new Integer[] { 0, 1 };
            tabs2 = new Integer[] { 2, 3 };
        }
        if (inv.getTabCount() == 6) {
            tabs1 = new Integer[] { 0, 1, 2 };
            tabs2 = new Integer[] { 3, 4, 5 };
        }
        if (inv.getTabCount() == 8) {
            tabs1 = new Integer[] { 0, 1, 2, 3 };
            tabs2 = new Integer[] { 4, 5, 6, 7 };
        }
        final boolean doubleTabbed = tabs2.length > 0;
        final int compartmentPageWidth = 16 + 18 * inv.getPageSize() / 5;
        final int compartmentPageHeight = 106;
        final int compartmentWidth = compartmentPageWidth + (doubleTabbed ? 48 : 24);
        final int compartmentHeight = 106;
        final Control controlCompartment = new Control(this, x, 32, compartmentWidth, 106);
        final ControlTabBar<Integer> tab = new ControlTabBar<Integer>(controlCompartment, 0, 0, 24, 106, Alignment.LEFT, Arrays.asList(tabs1), (x1, y1, w, h, value) -> new CompartmentTabIcon(this, x1, y1, w, h, value));
        final String[] tabHelp = { "Compartment Tab", "Tabs that divide the inventory into sections. Each one can be labelled seperately." };
        tab.addHelp(tabHelp);
        tab.addEventHandler((Class<? super Event>)EventValueChanged.class, EventHandlerOrigin.DIRECT_CHILD, tab, event -> {
            if (event.getValue() == null) {
                return;
            }
            else {
                final NBTTagCompound nbt = new NBTTagCompound();
                final int j = event.getValue();
                nbt.func_74774_a("i", (byte)j);
                Window.get(tab).sendClientAction("tab-change", nbt);
                this.currentTab = j;
                return;
            }
        });
        x += 24;
        final ControlPages<Integer> compartmentPages = new ControlPages<Integer>(controlCompartment, 24, 0, compartmentPageWidth, 106);
        final ControlPage[] page = new ControlPage[inv.getTabCount()];
        for (int p = 0; p < inv.getTabCount(); ++p) {
            page[p] = new ControlPage(compartmentPages, (T)p);
        }
        CraftGUIUtil.linkWidgets(tab, compartmentPages);
        int i = 0;
        for (int p2 = 0; p2 < inv.getTabCount(); ++p2) {
            final ControlPage thisPage = page[p2];
            final Panel panel = new CompartmentCenterPanel(this, thisPage);
            this.panels.put(panel, p2);
            final int[] slotsIDs = new int[inv.getPageSize()];
            for (int k = 0; k < inv.getPageSize(); ++k) {
                slotsIDs[k] = i++;
            }
            new ControlSlotArray.Builder(thisPage, 8, 8, inv.getPageSize() / 5, 5).create(slotsIDs);
        }
        x += compartmentPageWidth;
        if (tabs2.length > 0) {
            final ControlTabBar<Integer> tab2 = new ControlTabBar<Integer>(controlCompartment, 24 + compartmentPageWidth, 0, 24, 106, Alignment.RIGHT, Arrays.asList(tabs2), (x1, y1, w, h, value) -> new CompartmentTabIcon(this, x1, y1, w, h, value));
            tab2.setValue(tabs1[0]);
            tab2.addHelp(tabHelp);
            tab2.addEventHandler((Class<? super Event>)EventValueChanged.class, EventHandlerOrigin.DIRECT_CHILD, tab2, event -> {
                if (event.getValue() == null) {
                    return;
                }
                else {
                    final NBTTagCompound nbt2 = new NBTTagCompound();
                    final int iVal = event.getValue();
                    nbt2.func_74774_a("i", (byte)iVal);
                    Window.get(tab).sendClientAction("tab-change", nbt2);
                    this.currentTab = iVal;
                    return;
                }
            });
            CraftGUIUtil.linkWidgets(tab2, compartmentPages);
            x += 24;
        }
        x += 16;
        this.setSize(new Point(Math.max(32 + compartmentWidth, 252), this.getHeight()));
        controlCompartment.setPosition(new Point((this.getWidth() - controlCompartment.getWidth()) / 2, controlCompartment.getYPos()));
        final ControlPlayerInventory invent = new ControlPlayerInventory(this, true);
        final ControlSlide slide = new ControlSlide(this, 0, 134, 136, 92, Alignment.LEFT);
        slide.setLabel("Tab Properties");
        slide.setSlide(false);
        slide.addHelp("Tab Properties");
        slide.addHelp("The label, colour and icon of the Tab can be altered here. Clicking on the icon with a held item will change it.");
        final Panel tabPropertyPanel = new Panel(slide, 16, 8, 112, 76, MinecraftGUI.PanelType.GRAY);
        int y2 = 4;
        new ControlText(tabPropertyPanel, new Point(4, y2), "Tab Name:");
        final Panel parent = tabPropertyPanel;
        final int x2 = 4;
        y2 += 12;
        (this.tabName = new ControlTextEdit(parent, 4, y2, 104, 12)).addEventHandler(EventTextEdit.class, EventHandlerOrigin.SELF, this.tabName, event -> {
            final CompartmentTab currentTab = this.getCurrentTab();
            currentTab.setName(event.getValue());
            final NBTTagCompound nbt3 = new NBTTagCompound();
            currentTab.writeToNBT(nbt3);
            this.sendClientAction("comp-change-tab", nbt3);
            return;
        });
        y2 += 20;
        new ControlText(tabPropertyPanel, new Point(4, y2), "Tab Icon: ");
        (this.tabIcon = new ControlItemDisplay(tabPropertyPanel, 58, y2 - 4)).setItemStack(new ItemStack(Items.field_151121_aF));
        this.tabIcon.addAttribute(Attribute.MOUSE_OVER);
        this.tabIcon.addSelfEventHandler(EventMouse.Down.class, event -> {
            if (this.getHeldItemStack().func_190926_b()) {
                return;
            }
            else {
                final CompartmentTab currentTab2 = this.getCurrentTab();
                final ItemStack stack = this.getHeldItemStack().func_77946_l();
                stack.func_190920_e(1);
                currentTab2.setIcon(stack);
                final NBTTagCompound nbt4 = new NBTTagCompound();
                currentTab2.writeToNBT(nbt4);
                this.sendClientAction("comp-change-tab", nbt4);
                return;
            }
        });
        this.tabColour = new ControlColourSelector(tabPropertyPanel, 82, y2 - 4, 16, 16, EnumColor.WHITE);
        this.tabIcon.addHelp("Icon for Current Tab");
        this.tabIcon.addHelp("Click here with an item to change");
        y2 += 20;
        new ControlText(tabPropertyPanel, new Point(4, y2), "Colour: ");
        final int cw = 8;
        final Panel panelColour = new Panel(tabPropertyPanel, 40, y2 - 4, 66, 17, MinecraftGUI.PanelType.GRAY);
        for (int cc = 0; cc < 16; ++cc) {
            final ControlColourSelector color = new ControlColourSelector(panelColour, 1 + 8 * (cc % 8), 1 + 8 * (cc / 8), 8, 8, EnumColor.values()[cc]);
            color.addSelfEventHandler((Class<? super Event>)EventMouse.Down.class, event -> {
                final CompartmentTab currentTab3 = this.getCurrentTab();
                currentTab3.setColor(color.getValue());
                final NBTTagCompound nbt5 = new NBTTagCompound();
                currentTab3.writeToNBT(nbt5);
                this.sendClientAction("comp-change-tab", nbt5);
                return;
            });
            color.addHelp("Colour Selector");
            color.addHelp("Select a colour to highlight the current tab");
        }
        y2 += 20;
        final ControlButton searchButton = new SearchButton(this, controlCompartment, compartmentWidth, 106);
        searchButton.addHelp("Search Button");
        searchButton.addHelp("Clicking this will open the Search dialog. This allows you to search the inventory for specific items.");
    }
    
    @SideOnly(Side.CLIENT)
    public void createSearchDialog() {
        new SearchDialog(this);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onUpdateClient() {
        super.onUpdateClient();
        this.updateTabs();
    }
    
    @SideOnly(Side.CLIENT)
    public void updateTabs() {
        final CompartmentTab currentTab = this.getCurrentTab();
        this.tabName.setValue(currentTab.getName());
        this.tabIcon.setItemStack(currentTab.getIcon());
        this.tabColour.setValue(currentTab.getColor());
    }
    
    @Override
    public void receiveGuiNBTOnServer(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
        super.receiveGuiNBTOnServer(player, name, nbt);
        if (name.equals("tab-change")) {
            this.currentTab = nbt.func_74771_c("i");
        }
    }
    
    @Override
    public String getTitle() {
        return "Compartment";
    }
    
    @Override
    protected String getModId() {
        return BinnieCore.getInstance().getModId();
    }
    
    @Override
    protected String getBackgroundTextureName() {
        return "compartment";
    }
    
    @Override
    public void alterRequest(final TransferRequest request) {
        if (request.getDestination() == this.getInventory()) {
            final ComponentCompartmentInventory inv = Machine.getMachine(this.getInventory()).getInterface(ComponentCompartmentInventory.class);
            request.setTargetSlots(inv.getSlotsForTab(this.currentTab));
        }
    }
    
    public CompartmentTab getTab(final int i) {
        return Machine.getInterface(ComponentCompartmentInventory.class, this.getInventory()).getTab(i);
    }
    
    public CompartmentTab getCurrentTab() {
        return this.getTab(this.currentTab);
    }
    
    private static class CompartmentTabIcon extends ControlTabIcon<Integer>
    {
        private final WindowCompartment windowCompartment;
        
        public CompartmentTabIcon(final WindowCompartment windowCompartment, final int x, final int y, final int w, final int h, final Integer value) {
            super(x, y, w, h, value);
            this.windowCompartment = windowCompartment;
        }
        
        @Override
        public ItemStack getItemStack() {
            final CompartmentTab tab = this.windowCompartment.getTab((int)this.value);
            return tab.getIcon();
        }
        
        @Override
        public String getName() {
            return this.windowCompartment.getTab((int)this.value).getName();
        }
        
        @Override
        public int getOutlineColour() {
            return this.windowCompartment.getTab((int)this.value).getColor().getColor();
        }
        
        @Override
        public boolean hasOutline() {
            return true;
        }
    }
    
    private static class CompartmentCenterPanel extends Panel
    {
        private final WindowCompartment windowCompartment;
        
        public CompartmentCenterPanel(final WindowCompartment windowCompartment, final ControlPage thisPage) {
            super(thisPage, 0, 0, thisPage.getWidth(), thisPage.getHeight(), MinecraftGUI.PanelType.BLACK);
            this.windowCompartment = windowCompartment;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void onRenderForeground(final int guiWidth, final int guiHeight) {
            final ITexture iTexture = CraftGUI.RENDER.getTexture(CraftGUITexture.TAB_OUTLINE);
            final CompartmentTab tab = this.windowCompartment.getTab(this.windowCompartment.panels.get(this));
            RenderUtil.setColour(tab.getColor().getColor());
            CraftGUI.RENDER.texture(iTexture, this.getArea().inset(3));
        }
    }
    
    private static class SearchButton extends ControlButton
    {
        private final WindowCompartment windowCompartment;
        
        public SearchButton(final WindowCompartment windowCompartment, final Control controlCompartment, final int compartmentWidth, final int compartmentPageHeight) {
            super(controlCompartment, compartmentWidth - 24 - 64 - 8, compartmentPageHeight, 64, 16, "Search");
            this.windowCompartment = windowCompartment;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        protected void onMouseClick(final EventMouse.Down event) {
            this.windowCompartment.createSearchDialog();
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void onRenderBackground(final int guiWidth, final int guiHeight) {
            final Object texture = this.isMouseOver() ? CraftGUITexture.TAB_HIGHLIGHTED : CraftGUITexture.TAB;
            CraftGUI.RENDER.texture(CraftGUI.RENDER.getTexture(texture).crop(Alignment.BOTTOM, 8), this.getArea());
        }
    }
}
