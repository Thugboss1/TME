// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database.gui;

import net.minecraft.inventory.IInventory;
import net.minecraft.client.renderer.GlStateManager;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import forestry.database.gui.buttons.GuiDatabaseButton;
import forestry.database.gui.buttons.DatabaseButton;
import java.util.List;
import forestry.database.DatabaseHelper;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import forestry.core.gui.widgets.Widget;
import forestry.core.inventory.watchers.ISlotChangeWatcher;
import forestry.core.gui.slots.SlotFilteredInventory;
import net.minecraft.inventory.Slot;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.gui.widgets.WidgetScrollBar;
import javax.annotation.Nullable;
import net.minecraft.client.gui.GuiTextField;
import forestry.database.DatabaseItem;
import forestry.database.gui.widgets.WidgetDatabaseSlot;
import java.util.ArrayList;
import forestry.database.tiles.TileDatabase;
import forestry.core.gui.Drawable;
import net.minecraft.util.ResourceLocation;
import forestry.core.gui.widgets.IScrollable;
import forestry.core.gui.GuiAnalyzerProvider;

public class GuiDatabase extends GuiAnalyzerProvider<ContainerDatabase> implements IScrollable
{
    private static final ResourceLocation CREATIVE_TABS;
    private static final Drawable SCROLLBAR_SLIDER;
    public final TileDatabase tile;
    private final ArrayList<WidgetDatabaseSlot> slots;
    private final ArrayList<DatabaseItem> sorted;
    @Nullable
    private GuiTextField searchField;
    private WidgetScrollBar scrollBar;
    private boolean markedForSorting;
    @Nullable
    private DatabaseItem selectedItem;
    
    public GuiDatabase(final TileDatabase tile, final EntityPlayer player) {
        super("textures/gui/database_inventory.png", new ContainerDatabase(tile, player.field_71071_by), tile, 7, 140, 20, true, tile.getInternalInventory().func_70302_i_(), 0);
        this.sorted = new ArrayList<DatabaseItem>();
        this.tile = tile;
        this.slots = new ArrayList<WidgetDatabaseSlot>();
        this.field_146999_f = 218;
        this.field_147000_g = 202;
        final Iterator<Slot> slotIterator = ((ContainerDatabase)this.container).field_75151_b.listIterator(36);
        while (slotIterator.hasNext()) {
            final Slot slot = slotIterator.next();
            if (slot instanceof SlotFilteredInventory) {
                final SlotFilteredInventory slotDatabase = (SlotFilteredInventory)slot;
                slotDatabase.setChangeWatcher(this);
            }
        }
        for (int i = 0; i < 24; ++i) {
            final WidgetDatabaseSlot slot2 = new WidgetDatabaseSlot(this.widgetManager);
            this.slots.add(slot2);
            this.widgetManager.add(slot2);
        }
        this.widgetManager.add(this.scrollBar = new WidgetScrollBar(this.widgetManager, 196, 19, 12, 90, GuiDatabase.SCROLLBAR_SLIDER));
        this.scrollBar.setParameters(this, 0, tile.func_70302_i_() / 4 - 6, 1);
        this.analyzer.init();
        this.analyzer.setSelectedSlot(-1);
    }
    
    @Nullable
    public DatabaseItem getSelectedItem() {
        return this.selectedItem;
    }
    
    public int getSize() {
        return this.sorted.size() - 1;
    }
    
    public int getRealSize() {
        return this.sorted.size();
    }
    
    public ItemStack getSelectedItemStack() {
        if (this.selectedItem == null) {
            return ItemStack.field_190927_a;
        }
        return this.selectedItem.itemStack;
    }
    
    public void markForSorting() {
        this.markedForSorting = true;
    }
    
    private void updateItems(final String searchText) {
        if (this.markedForSorting) {
            this.sorted.clear();
            final List<DatabaseItem> items = new ArrayList<DatabaseItem>();
            boolean firstEmpty = false;
            for (int invIndex = 0; invIndex < this.tile.func_70302_i_(); ++invIndex) {
                final ItemStack stack = this.tile.func_70301_a(invIndex).func_77946_l();
                if (!stack.func_190926_b()) {
                    items.add(new DatabaseItem(stack, invIndex));
                }
                else if (!firstEmpty) {
                    firstEmpty = true;
                    items.add(new DatabaseItem(stack, invIndex));
                }
            }
            DatabaseHelper.update(searchText, items, this.sorted);
            this.analyzer.updateSelected();
            this.updateViewedItems();
            this.markedForSorting = false;
        }
    }
    
    @Nullable
    public DatabaseItem getItem(final int index) {
        if (this.sorted.isEmpty() || this.sorted.size() <= index || index < 0) {
            return null;
        }
        return this.sorted.get(index);
    }
    
    private void updateViewedItems() {
        int currentRow = this.scrollBar.getValue();
        if (currentRow < 0) {
            currentRow = 0;
        }
        final int slotStart = currentRow * 4;
        int slotEnd = (currentRow + 6) * 4;
        if (slotEnd > this.tile.func_70302_i_()) {
            slotEnd = this.tile.func_70302_i_();
        }
        final byte startRow = (byte)(currentRow % 2);
        final int emptySlot = this.sorted.size() - 1;
        for (int invIndex = 0; invIndex < this.tile.func_70302_i_(); ++invIndex) {
            if (invIndex >= slotStart && invIndex < slotEnd) {
                final int x = invIndex % 4;
                int y = invIndex / 4 - currentRow;
                int yOffset;
                int xOffset;
                if (startRow == 0) {
                    yOffset = 25;
                    xOffset = 17;
                    if (y % 2 == 1) {
                        xOffset = 38;
                        yOffset = 38;
                        --y;
                    }
                }
                else {
                    yOffset = 25;
                    xOffset = 38;
                    if (y % 2 == 1) {
                        yOffset = 38;
                        xOffset = 17;
                        --y;
                    }
                }
                final int xPos = xOffset + x * 42;
                final int yPos = yOffset + y / 2 * 25;
                int index = invIndex;
                if (this.sorted.size() <= index || this.sorted.isEmpty()) {
                    index = emptySlot;
                }
                final WidgetDatabaseSlot slot = this.slots.get(invIndex - slotStart);
                slot.update(xPos, yPos, index, index != emptySlot);
            }
        }
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        (this.searchField = new GuiTextField(0, this.field_146289_q, this.field_147003_i + 101, this.field_147009_r + 6, 80, this.field_146289_q.field_78288_b)).func_146203_f(50);
        this.searchField.func_146185_a(false);
        this.searchField.func_146193_g(16777215);
        this.func_189646_b((GuiButton)new GuiDatabaseButton<Object>(0, this.field_147003_i - 18, this.field_147009_r, (Object)DatabaseHelper.ascending, this, DatabaseButton.SORT_DIRECTION_BUTTON));
        this.updateViewedItems();
    }
    
    @Override
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        final String searchText = (this.searchField != null) ? this.searchField.func_146179_b() : "";
        this.updateItems(searchText);
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
    
    @Override
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (this.searchField != null && this.searchField.func_146201_a(typedChar, keyCode)) {
            this.scrollBar.setValue(0);
            this.markForSorting();
        }
        else {
            super.func_73869_a(typedChar, keyCode);
        }
    }
    
    @Override
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        final Slot slot = this.func_146975_c(mouseX, mouseY);
        if (slot != null && slot.getSlotIndex() == -1) {
            return;
        }
        super.func_73864_a(mouseX, mouseY, mouseButton);
        if (this.searchField != null) {
            this.searchField.func_146192_a(mouseX, mouseY, mouseButton);
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton button) throws IOException {
        super.func_146284_a(button);
        if (button instanceof GuiDatabaseButton) {
            final GuiDatabaseButton databaseButton = (GuiDatabaseButton)button;
            databaseButton.onPressed();
        }
    }
    
    @Override
    protected void func_146976_a(final float f, final int mouseX, final int mouseY) {
        super.func_146976_a(f, mouseX, mouseY);
        if (this.searchField != null) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179140_f();
            this.searchField.func_146194_f();
        }
    }
    
    @Override
    protected void drawBackground() {
        this.bindTexture(this.textureFile);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    @Override
    protected void addLedgers() {
    }
    
    @Override
    protected boolean centeredTitle() {
        return false;
    }
    
    @Override
    protected void drawSelectedSlot(final int selectedSlot) {
    }
    
    @Override
    public ItemStack getSpecimen(final int index) {
        final DatabaseItem item = this.getSelectedItem();
        if (item == null) {
            return ItemStack.field_190927_a;
        }
        return item.itemStack;
    }
    
    @Override
    public boolean onUpdateSelected() {
        final int index = (this.selectedItem == null) ? -1 : this.sorted.indexOf(this.selectedItem);
        if (index >= 0) {
            this.analyzer.setSelectedSlot(index);
            return true;
        }
        return false;
    }
    
    @Override
    public void onSelection(final int index, final boolean changed) {
        if (index < 0) {
            this.selectedItem = null;
        }
        else {
            this.selectedItem = ((this.sorted != null && index >= this.sorted.size()) ? null : this.sorted.get(index));
        }
    }
    
    @Override
    public int getSelectedSlot(final int index) {
        final DatabaseItem item = this.getItem(index);
        if (item == null) {
            return -1;
        }
        return 1 + item.invIndex;
    }
    
    @Override
    public void onScroll(final int value) {
        this.updateViewedItems();
    }
    
    @Override
    public boolean isFocused(final int mouseX, final int mouseY) {
        return this.func_146978_c(0, 0, this.field_146999_f, this.field_147000_g, mouseX + this.field_147003_i, mouseY + this.field_147009_r);
    }
    
    @Override
    public void onSlotChanged(final IInventory inventory, final int slot) {
        super.onSlotChanged(inventory, slot);
        this.markForSorting();
    }
    
    static {
        CREATIVE_TABS = new ResourceLocation("textures/gui/container/creative_inventory/tabs.png");
        SCROLLBAR_SLIDER = new Drawable(GuiDatabase.CREATIVE_TABS, 232, 0, 12, 15);
    }
}
