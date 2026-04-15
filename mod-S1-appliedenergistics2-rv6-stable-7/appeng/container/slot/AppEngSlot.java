// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

import net.minecraft.inventory.InventoryBasic;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import appeng.util.helpers.ItemHandlerUtil;
import net.minecraft.item.ItemStack;
import appeng.container.AEBaseContainer;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class AppEngSlot extends Slot
{
    private static IInventory emptyInventory;
    private final IItemHandler itemHandler;
    private final int index;
    private final int defX;
    private final int defY;
    private boolean isDraggable;
    private boolean isPlayerSide;
    private AEBaseContainer myContainer;
    private int IIcon;
    private hasCalculatedValidness isValid;
    private boolean isDisplay;
    
    public AppEngSlot(final IItemHandler inv, final int idx, final int x, final int y) {
        super(AppEngSlot.emptyInventory, idx, x, y);
        this.isDraggable = true;
        this.isPlayerSide = false;
        this.myContainer = null;
        this.IIcon = -1;
        this.isDisplay = false;
        this.itemHandler = inv;
        this.index = idx;
        this.defX = x;
        this.defY = y;
        this.setIsValid(hasCalculatedValidness.NotAvailable);
    }
    
    public Slot setNotDraggable() {
        this.setDraggable(false);
        return this;
    }
    
    public Slot setPlayerSide() {
        this.isPlayerSide = true;
        return this;
    }
    
    public String getTooltip() {
        return null;
    }
    
    public void clearStack() {
        ItemHandlerUtil.setStackInSlot(this.itemHandler, this.index, ItemStack.field_190927_a);
    }
    
    public boolean func_75214_a(@Nonnull final ItemStack par1ItemStack) {
        return this.isSlotEnabled() && this.itemHandler.isItemValid(this.index, par1ItemStack);
    }
    
    @Nonnull
    public ItemStack func_75211_c() {
        if (!this.isSlotEnabled()) {
            return ItemStack.field_190927_a;
        }
        if (this.itemHandler.getSlots() <= this.getSlotIndex()) {
            return ItemStack.field_190927_a;
        }
        if (this.isDisplay()) {
            this.setDisplay(false);
            return this.getDisplayStack();
        }
        return this.itemHandler.getStackInSlot(this.index);
    }
    
    public void func_75215_d(final ItemStack stack) {
        if (this.isSlotEnabled()) {
            ItemHandlerUtil.setStackInSlot(this.itemHandler, this.index, stack);
            if (this.getContainer() != null) {
                this.getContainer().onSlotChange(this);
            }
        }
    }
    
    public IItemHandler getItemHandler() {
        return this.itemHandler;
    }
    
    public void func_75218_e() {
        this.setIsValid(hasCalculatedValidness.NotAvailable);
    }
    
    public int func_75219_a() {
        return this.itemHandler.getSlotLimit(this.index);
    }
    
    public int func_178170_b(@Nonnull final ItemStack stack) {
        return Math.min(this.func_75219_a(), stack.func_77976_d());
    }
    
    public boolean func_82869_a(final EntityPlayer par1EntityPlayer) {
        return this.isSlotEnabled() && !this.itemHandler.extractItem(this.index, 1, true).func_190926_b();
    }
    
    @Nonnull
    public ItemStack func_75209_a(final int amount) {
        return this.itemHandler.extractItem(this.index, amount, false);
    }
    
    public boolean isSameInventory(final Slot other) {
        return other instanceof AppEngSlot && ((AppEngSlot)other).itemHandler == this.itemHandler;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_111238_b() {
        return this.isSlotEnabled();
    }
    
    public boolean isSlotEnabled() {
        return true;
    }
    
    public ItemStack getDisplayStack() {
        return this.itemHandler.getStackInSlot(this.index);
    }
    
    public float getOpacityOfIcon() {
        return 0.4f;
    }
    
    public boolean renderIconWithItem() {
        return false;
    }
    
    public int getIcon() {
        return this.getIIcon();
    }
    
    public boolean isPlayerSide() {
        return this.isPlayerSide;
    }
    
    public boolean shouldDisplay() {
        return this.isSlotEnabled();
    }
    
    public int getX() {
        return this.defX;
    }
    
    public int getY() {
        return this.defY;
    }
    
    private int getIIcon() {
        return this.IIcon;
    }
    
    public void setIIcon(final int iIcon) {
        this.IIcon = iIcon;
    }
    
    private boolean isDisplay() {
        return this.isDisplay;
    }
    
    public void setDisplay(final boolean isDisplay) {
        this.isDisplay = isDisplay;
    }
    
    public boolean isDraggable() {
        return this.isDraggable;
    }
    
    private void setDraggable(final boolean isDraggable) {
        this.isDraggable = isDraggable;
    }
    
    void setPlayerSide(final boolean isPlayerSide) {
        this.isPlayerSide = isPlayerSide;
    }
    
    public hasCalculatedValidness getIsValid() {
        return this.isValid;
    }
    
    public void setIsValid(final hasCalculatedValidness isValid) {
        this.isValid = isValid;
    }
    
    protected AEBaseContainer getContainer() {
        return this.myContainer;
    }
    
    public void setContainer(final AEBaseContainer myContainer) {
        this.myContainer = myContainer;
    }
    
    static {
        AppEngSlot.emptyInventory = (IInventory)new InventoryBasic("[Null]", true, 0);
    }
    
    public enum hasCalculatedValidness
    {
        NotAvailable, 
        Valid, 
        Invalid;
    }
}
