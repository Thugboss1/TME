// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core;

import java.util.ArrayList;
import java.util.List;
import ic2.core.block.comp.TileEntityComponent;
import ic2.core.block.TileEntityBlock;
import ic2.core.network.NetworkManager;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.tileentity.TileEntity;
import ic2.core.slot.SlotInvSlot;
import ic2.core.slot.SlotInvSlotReadOnly;
import java.util.ListIterator;
import java.util.Iterator;
import ic2.core.util.StackUtil;
import ic2.core.slot.SlotHologramSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;

public abstract class ContainerBase<T extends IInventory> extends Container
{
    protected static final int windowBorder = 8;
    protected static final int slotSize = 16;
    protected static final int slotDistance = 2;
    protected static final int slotSeparator = 4;
    protected static final int hotbarYOffset = -24;
    protected static final int inventoryYOffset = -82;
    public final T base;
    
    public ContainerBase(final T base1) {
        this.base = base1;
    }
    
    protected void addPlayerInventorySlots(final EntityPlayer player, final int height) {
        this.addPlayerInventorySlots(player, 178, height);
    }
    
    protected void addPlayerInventorySlots(final EntityPlayer player, final int width, final int height) {
        final int xStart = (width - 162) / 2;
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, col + row * 9 + 9, xStart + col * 18, height - 82 + row * 18));
            }
        }
        for (int col2 = 0; col2 < 9; ++col2) {
            this.func_75146_a(new Slot((IInventory)player.field_71071_by, col2, xStart + col2 * 18, height - 24));
        }
    }
    
    public ItemStack func_184996_a(final int slotId, final int dragType, final ClickType clickType, final EntityPlayer player) {
        final Slot slot;
        if (slotId >= 0 && slotId < this.field_75151_b.size() && (slot = this.field_75151_b.get(slotId)) instanceof SlotHologramSlot) {
            return ((SlotHologramSlot)slot).slotClick(dragType, clickType, player);
        }
        return super.func_184996_a(slotId, dragType, clickType, player);
    }
    
    public final ItemStack func_82846_b(final EntityPlayer player, final int sourceSlotIndex) {
        final Slot sourceSlot = this.field_75151_b.get(sourceSlotIndex);
        if (sourceSlot != null && sourceSlot.func_75216_d()) {
            final ItemStack sourceItemStack = sourceSlot.func_75211_c();
            final int oldSourceItemStackSize = StackUtil.getSize(sourceItemStack);
            ItemStack resultStack;
            if (sourceSlot.field_75224_c == player.field_71071_by) {
                resultStack = this.handlePlayerSlotShiftClick(player, sourceItemStack);
            }
            else {
                resultStack = this.handleGUISlotShiftClick(player, sourceItemStack);
            }
            if (StackUtil.isEmpty(resultStack) || StackUtil.getSize(resultStack) != oldSourceItemStackSize) {
                sourceSlot.func_75215_d(resultStack);
                sourceSlot.func_190901_a(player, sourceItemStack);
                if (!player.func_130014_f_().field_72995_K) {
                    this.func_75142_b();
                }
            }
        }
        return StackUtil.emptyStack;
    }
    
    protected ItemStack handlePlayerSlotShiftClick(final EntityPlayer player, ItemStack sourceItemStack) {
        for (int run = 0; run < 4 && !StackUtil.isEmpty(sourceItemStack); ++run) {
            for (final Slot targetSlot : this.field_75151_b) {
                if (targetSlot.field_75224_c != player.field_71071_by && isValidTargetSlot(targetSlot, sourceItemStack, run % 2 == 1, run < 2)) {
                    sourceItemStack = this.transfer(sourceItemStack, targetSlot);
                    if (StackUtil.isEmpty(sourceItemStack)) {
                        break;
                    }
                    continue;
                }
            }
        }
        return sourceItemStack;
    }
    
    protected ItemStack handleGUISlotShiftClick(final EntityPlayer player, ItemStack sourceItemStack) {
        for (int run = 0; run < 2 && !StackUtil.isEmpty(sourceItemStack); ++run) {
            final ListIterator<Slot> it = this.field_75151_b.listIterator(this.field_75151_b.size());
            while (it.hasPrevious()) {
                final Slot targetSlot = it.previous();
                if (targetSlot.field_75224_c == player.field_71071_by && isValidTargetSlot(targetSlot, sourceItemStack, run == 1, false)) {
                    sourceItemStack = this.transfer(sourceItemStack, targetSlot);
                    if (StackUtil.isEmpty(sourceItemStack)) {
                        break;
                    }
                    continue;
                }
            }
        }
        return sourceItemStack;
    }
    
    protected static final boolean isValidTargetSlot(final Slot slot, final ItemStack stack, final boolean allowEmpty, final boolean requireInputOnly) {
        return !(slot instanceof SlotInvSlotReadOnly) && !(slot instanceof SlotHologramSlot) && slot.func_75214_a(stack) && (allowEmpty || slot.func_75216_d()) && (!requireInputOnly || (slot instanceof SlotInvSlot && ((SlotInvSlot)slot).invSlot.canInput()));
    }
    
    public boolean func_75145_c(final EntityPlayer entityplayer) {
        return this.base.func_70300_a(entityplayer);
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        if (this.base instanceof TileEntity) {
            for (final String name : this.getNetworkedFields()) {
                for (final IContainerListener crafter : this.field_75149_d) {
                    if (crafter instanceof EntityPlayerMP) {
                        IC2.network.get(true).updateTileEntityFieldTo((TileEntity)this.base, name, (EntityPlayerMP)crafter);
                    }
                }
            }
            if (this.base instanceof TileEntityBlock) {
                for (final TileEntityComponent component : ((TileEntityBlock)this.base).getComponents()) {
                    for (final IContainerListener crafter : this.field_75149_d) {
                        if (crafter instanceof EntityPlayerMP) {
                            component.onContainerUpdate((EntityPlayerMP)crafter);
                        }
                    }
                }
            }
        }
    }
    
    public List<String> getNetworkedFields() {
        return new ArrayList<String>();
    }
    
    public List<IContainerListener> getListeners() {
        return this.field_75149_d;
    }
    
    public void onContainerEvent(final String event) {
    }
    
    protected final ItemStack transfer(ItemStack stack, final Slot dst) {
        final int amount = this.getTransferAmount(stack, dst);
        if (amount <= 0) {
            return stack;
        }
        final ItemStack dstStack = dst.func_75211_c();
        if (StackUtil.isEmpty(dstStack)) {
            dst.func_75215_d(StackUtil.copyWithSize(stack, amount));
        }
        else {
            dst.func_75215_d(StackUtil.incSize(dstStack, amount));
        }
        stack = StackUtil.decSize(stack, amount);
        return stack;
    }
    
    private int getTransferAmount(final ItemStack stack, final Slot dst) {
        int amount = Math.min(dst.field_75224_c.func_70297_j_(), dst.func_75219_a());
        amount = Math.min(amount, stack.func_77985_e() ? stack.func_77976_d() : 1);
        final ItemStack dstStack = dst.func_75211_c();
        if (!StackUtil.isEmpty(dstStack)) {
            if (!StackUtil.checkItemEqualityStrict(stack, dstStack)) {
                return 0;
            }
            amount -= StackUtil.getSize(dstStack);
        }
        amount = Math.min(amount, StackUtil.getSize(stack));
        return amount;
    }
}
