// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.widget;

import java.awt.Point;
import codechicken.nei.config.KeyBindings;
import codechicken.nei.jei.JEIIntegrationManager;
import net.minecraft.inventory.Slot;
import codechicken.nei.network.NEIClientPacketHandler;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import codechicken.nei.util.NEIServerUtils;
import codechicken.nei.NEIClientConfig;
import net.minecraft.client.renderer.RenderItem;
import codechicken.lib.gui.GuiDraw;
import codechicken.nei.util.helper.GuiHelper;
import java.util.Iterator;
import codechicken.lib.vec.Rectangle4i;
import codechicken.nei.api.INEIGuiHandler;
import codechicken.nei.api.GuiInfo;
import net.minecraft.client.gui.inventory.GuiContainer;
import codechicken.nei.util.NEIClientUtils;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;

public class ItemPanel extends Widget
{
    public static ArrayList<ItemStack> items;
    private static ArrayList<ItemStack> _items;
    public ItemStack draggedStack;
    public int mouseDownSlot;
    private int marginLeft;
    private int marginTop;
    private int rows;
    private int columns;
    private boolean[] validSlotMap;
    private int firstIndex;
    private int itemsPerPage;
    private int page;
    private int numPages;
    
    public ItemPanel() {
        this.draggedStack = ItemStack.field_190927_a;
        this.mouseDownSlot = -1;
    }
    
    public static void updateItemList(final ArrayList<ItemStack> newItems) {
        ItemPanel._items = newItems;
    }
    
    public void resize() {
        ItemPanel.items = ItemPanel._items;
        this.marginLeft = this.x + this.w % 18 / 2;
        this.marginTop = this.y + this.h % 18 / 2;
        this.columns = this.w / 18;
        this.rows = this.h / 18;
        if (this.rows < 0) {
            this.rows = 0;
        }
        if (this.columns < 0) {
            this.columns = 0;
        }
        this.calculatePage();
        this.updateValidSlots();
    }
    
    private void calculatePage() {
        if (this.itemsPerPage == 0) {
            this.numPages = 0;
        }
        else {
            this.numPages = (int)Math.ceil(ItemPanel.items.size() / (float)this.itemsPerPage);
        }
        if (this.firstIndex >= ItemPanel.items.size()) {
            this.firstIndex = 0;
        }
        if (this.numPages == 0) {
            this.page = 0;
        }
        else {
            this.page = this.firstIndex / this.itemsPerPage + 1;
        }
    }
    
    private void updateValidSlots() {
        final GuiContainer gui = NEIClientUtils.getGuiContainer();
        this.validSlotMap = new boolean[this.rows * this.columns];
        this.itemsPerPage = 0;
        for (int i = 0; i < this.validSlotMap.length; ++i) {
            if (this.slotValid(gui, i)) {
                this.validSlotMap[i] = true;
                ++this.itemsPerPage;
            }
        }
    }
    
    private boolean slotValid(final GuiContainer gui, final int i) {
        final Rectangle4i rect = this.getSlotRect(i);
        for (final INEIGuiHandler handler : GuiInfo.guiHandlers) {
            if (handler.hideItemPanelSlot(gui, rect.x, rect.y, rect.w, rect.h)) {
                return false;
            }
        }
        return true;
    }
    
    public Rectangle4i getSlotRect(final int i) {
        return this.getSlotRect(i / this.columns, i % this.columns);
    }
    
    public Rectangle4i getSlotRect(final int row, final int column) {
        return new Rectangle4i(this.marginLeft + column * 18, this.marginTop + row * 18, 18, 18);
    }
    
    @Override
    public void draw(final int mousex, final int mousey) {
        if (this.itemsPerPage == 0) {
            return;
        }
        GuiHelper.enableMatrixStackLogging();
        for (int index = this.firstIndex, i = 0; i < this.rows * this.columns && index < ItemPanel.items.size(); ++i) {
            if (this.validSlotMap[i]) {
                final Rectangle4i rect = this.getSlotRect(i);
                if (rect.contains(mousex, mousey)) {
                    GuiDraw.drawRect(rect.x, rect.y, rect.w, rect.h, -296397483);
                }
                GuiHelper.drawItem(rect.x + 1, rect.y + 1, ItemPanel.items.get(index));
                ++index;
            }
        }
        GuiHelper.disableMatrixStackLogging();
    }
    
    @Override
    public void postDraw(final int mousex, final int mousey) {
        if (!this.draggedStack.func_190926_b()) {
            final RenderItem renderItem;
            final RenderItem drawItems = renderItem = GuiHelper.getRenderItem();
            renderItem.field_77023_b += 100.0f;
            GuiHelper.drawItem(mousex - 8, mousey - 8, this.draggedStack);
            final RenderItem renderItem2 = drawItems;
            renderItem2.field_77023_b -= 100.0f;
        }
    }
    
    @Override
    public void mouseDragged(final int mousex, final int mousey, final int button, final long heldTime) {
        if (this.mouseDownSlot >= 0 && this.draggedStack.func_190926_b() && NEIClientUtils.getHeldItem().func_190926_b() && NEIClientConfig.hasSMPCounterPart() && !GuiInfo.hasCustomSlots(NEIClientUtils.getGuiContainer())) {
            final ItemPanelSlot mouseOverSlot = this.getSlotMouseOver(mousex, mousey);
            final ItemStack stack = new ItemPanelSlot(this.mouseDownSlot).item;
            if (!stack.func_190926_b() && (mouseOverSlot == null || mouseOverSlot.slotIndex != this.mouseDownSlot || heldTime > 500L)) {
                int amount = NEIClientConfig.getItemQuantity();
                if (amount == 0) {
                    amount = stack.func_77976_d();
                }
                this.draggedStack = NEIServerUtils.copyStack(stack, amount);
            }
        }
    }
    
    @Override
    public boolean handleClick(final int mousex, final int mousey, final int button) {
        if (this.handleDraggedClick(mousex, mousey, button)) {
            return true;
        }
        if (!NEIClientUtils.getHeldItem().func_190926_b()) {
            for (final INEIGuiHandler handler : GuiInfo.guiHandlers) {
                if (handler.hideItemPanelSlot(NEIClientUtils.getGuiContainer(), mousex, mousey, 1, 1)) {
                    return false;
                }
            }
            if (NEIClientConfig.canPerformAction("delete") && NEIClientConfig.canPerformAction("item")) {
                if (button == 1) {
                    NEIClientUtils.decreaseSlotStack(-999);
                }
                else {
                    NEIClientUtils.deleteHeldItem();
                }
            }
            else {
                NEIClientUtils.dropHeldItem();
            }
            return true;
        }
        final ItemPanelSlot hoverSlot = this.getSlotMouseOver(mousex, mousey);
        if (hoverSlot != null) {
            if (button == 2) {
                final ItemStack stack = hoverSlot.item;
                if (!stack.func_190926_b()) {
                    int amount = NEIClientConfig.getItemQuantity();
                    if (amount == 0) {
                        amount = stack.func_77976_d();
                    }
                    this.draggedStack = NEIServerUtils.copyStack(stack, amount);
                }
            }
            else {
                this.mouseDownSlot = hoverSlot.slotIndex;
            }
            return true;
        }
        return false;
    }
    
    private boolean handleDraggedClick(final int mousex, final int mousey, final int button) {
        if (this.draggedStack.func_190926_b()) {
            return false;
        }
        final GuiContainer gui = NEIClientUtils.getGuiContainer();
        boolean handled = false;
        for (final INEIGuiHandler handler : GuiInfo.guiHandlers) {
            if (handler.handleDragNDrop(gui, mousex, mousey, this.draggedStack, button)) {
                handled = true;
                if (this.draggedStack.func_190916_E() == 0) {
                    this.draggedStack = ItemStack.field_190927_a;
                    return true;
                }
                continue;
            }
        }
        if (handled) {
            return true;
        }
        final Slot overSlot = gui.func_146975_c(mousex, mousey);
        if (overSlot != null && overSlot.func_75214_a(this.draggedStack)) {
            if (NEIClientConfig.canCheatItem(this.draggedStack)) {
                int contents = overSlot.func_75216_d() ? overSlot.func_75211_c().func_190916_E() : 0;
                final int add = (button == 0) ? this.draggedStack.func_190916_E() : 1;
                if (overSlot.func_75216_d() && !NEIServerUtils.areStacksSameType(this.draggedStack, overSlot.func_75211_c())) {
                    contents = 0;
                }
                final int total = Math.min(contents + add, Math.min(overSlot.func_75219_a(), this.draggedStack.func_77976_d()));
                if (total > contents) {
                    int slotNumber = overSlot.field_75222_d;
                    if (gui instanceof GuiContainerCreative) {
                        slotNumber = slotNumber - gui.field_147002_h.field_75151_b.size() + 9 + 36;
                    }
                    NEIClientUtils.setSlotContents(slotNumber, NEIServerUtils.copyStack(this.draggedStack, total), true);
                    NEIClientPacketHandler.sendGiveItem(NEIServerUtils.copyStack(this.draggedStack, total), false, false);
                    this.draggedStack.func_190918_g(total - contents);
                }
                if (this.draggedStack.func_190916_E() == 0) {
                    this.draggedStack = ItemStack.field_190927_a;
                }
            }
            else {
                this.draggedStack = ItemStack.field_190927_a;
            }
        }
        else if (mousex < gui.getGuiLeft() || mousey < gui.getGuiTop() || mousex >= gui.getGuiLeft() + gui.getXSize() || mousey >= gui.getGuiTop() + gui.getYSize()) {
            this.draggedStack = ItemStack.field_190927_a;
        }
        return true;
    }
    
    @Override
    public boolean handleClickExt(final int mousex, final int mousey, final int button) {
        return this.handleDraggedClick(mousex, mousey, button);
    }
    
    @Override
    public void mouseUp(final int mousex, final int mousey, final int button) {
        final ItemPanelSlot hoverSlot = this.getSlotMouseOver(mousex, mousey);
        if (hoverSlot != null && hoverSlot.slotIndex == this.mouseDownSlot && this.draggedStack.func_190926_b()) {
            final ItemStack item = hoverSlot.item;
            if (!NEIClientConfig.canCheatItem(item)) {
                if (button == 0) {
                    JEIIntegrationManager.openRecipeGui(item);
                }
                else if (button == 1) {
                    JEIIntegrationManager.openUsageGui(item);
                }
                this.draggedStack = ItemStack.field_190927_a;
                this.mouseDownSlot = -1;
                return;
            }
            NEIClientUtils.cheatItem(item, button, -1);
        }
        this.mouseDownSlot = -1;
    }
    
    @Override
    public boolean onMouseWheel(final int i, final int mousex, final int mousey) {
        if (!this.contains(mousex, mousey)) {
            return false;
        }
        this.scroll(-i);
        return true;
    }
    
    @Override
    public boolean handleKeyPress(final int keyID, final char keyChar) {
        if (KeyBindings.get("nei.options.keys.gui.next").isActiveAndMatches(keyID)) {
            this.scroll(1);
            return true;
        }
        if (KeyBindings.get("nei.options.keys.gui.prev").isActiveAndMatches(keyID)) {
            this.scroll(-1);
            return true;
        }
        final Point mouse = GuiDraw.getMousePosition();
        final ItemPanelSlot hoverSlot = this.getSlotMouseOver(mouse.x, mouse.y);
        if (hoverSlot != null && this.draggedStack.func_190926_b()) {
            final ItemStack item = hoverSlot.item;
            if (KeyBindings.get("nei.options.keys.gui.recipe").isActiveAndMatches(keyID)) {
                JEIIntegrationManager.openRecipeGui(item);
                return true;
            }
            if (KeyBindings.get("nei.options.keys.gui.usage").isActiveAndMatches(keyID)) {
                JEIIntegrationManager.openUsageGui(item);
                return true;
            }
        }
        return false;
    }
    
    @Override
    public ItemStack getStackMouseOver(final int mousex, final int mousey) {
        final ItemPanelSlot slot = this.getSlotMouseOver(mousex, mousey);
        return (slot == null) ? ItemStack.field_190927_a : slot.item;
    }
    
    public ItemPanelSlot getSlotMouseOver(final int mousex, final int mousey) {
        for (int index = this.firstIndex, i = 0; i < this.rows * this.columns && index < ItemPanel.items.size(); ++i) {
            if (this.validSlotMap[i]) {
                if (this.getSlotRect(i).contains(mousex, mousey)) {
                    return new ItemPanelSlot(index);
                }
                ++index;
            }
        }
        return null;
    }
    
    public void scroll(final int i) {
        if (this.itemsPerPage != 0) {
            final int oldIndex = this.firstIndex;
            this.firstIndex += i * this.itemsPerPage;
            if (this.firstIndex >= ItemPanel.items.size()) {
                this.firstIndex = 0;
            }
            if (this.firstIndex < 0) {
                if (oldIndex > 0) {
                    this.firstIndex = 0;
                }
                else {
                    this.firstIndex = (ItemPanel.items.size() - 1) / this.itemsPerPage * this.itemsPerPage;
                }
            }
            this.calculatePage();
        }
    }
    
    public int getPage() {
        return this.page;
    }
    
    public int getNumPages() {
        return this.numPages;
    }
    
    @Override
    public boolean contains(final int px, final int py) {
        final GuiContainer gui = NEIClientUtils.getGuiContainer();
        final Rectangle4i rect = new Rectangle4i(px, py, 1, 1);
        for (final INEIGuiHandler handler : GuiInfo.guiHandlers) {
            if (handler.hideItemPanelSlot(gui, rect.x, rect.y, rect.w, rect.h)) {
                return false;
            }
        }
        return super.contains(px, py);
    }
    
    static {
        ItemPanel.items = new ArrayList<ItemStack>();
        ItemPanel._items = ItemPanel.items;
    }
    
    public class ItemPanelSlot
    {
        public ItemStack item;
        public int slotIndex;
        
        public ItemPanelSlot(final int index) {
            this.item = ItemPanel.items.get(index);
            this.slotIndex = index;
        }
    }
}
