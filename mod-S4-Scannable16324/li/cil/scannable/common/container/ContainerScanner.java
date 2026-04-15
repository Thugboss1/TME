// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.container;

import net.minecraft.item.ItemStack;
import li.cil.scannable.common.init.Items;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraftforge.items.SlotItemHandler;
import li.cil.scannable.common.inventory.ItemHandlerScanner;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;

public final class ContainerScanner extends Container
{
    private final EntityPlayer player;
    private final EnumHand hand;
    
    public ContainerScanner(final EntityPlayer player, final EnumHand hand) {
        this.player = player;
        this.hand = hand;
        final IItemHandlerModifiable itemHandler = (IItemHandlerModifiable)player.func_184586_b(hand).getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        assert itemHandler instanceof ItemHandlerScanner;
        final IItemHandler activeModules = ((ItemHandlerScanner)itemHandler).getActiveModules();
        for (int slot = 0; slot < activeModules.getSlots(); ++slot) {
            this.func_75146_a((Slot)new SlotItemHandler(activeModules, slot, 62 + slot * 18, 20));
        }
        final IItemHandler storedModules = ((ItemHandlerScanner)itemHandler).getInactiveModules();
        for (int slot2 = 0; slot2 < storedModules.getSlots(); ++slot2) {
            this.func_75146_a((Slot)new SlotItemHandler(storedModules, slot2, 62 + slot2 * 18, 46));
        }
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, col + row * 9 + 9, 8 + col * 18, row * 18 + 77));
            }
        }
        for (int slot2 = 0; slot2 < 9; ++slot2) {
            this.func_75146_a(new Slot((IInventory)player.field_71071_by, slot2, 8 + slot2 * 18, 135));
        }
    }
    
    public EntityPlayer getPlayer() {
        return this.player;
    }
    
    public EnumHand getHand() {
        return this.hand;
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return player == this.player && Items.isScanner(player.func_184586_b(this.hand));
    }
    
    public ItemStack func_82846_b(final EntityPlayer player, final int index) {
        final Slot from = this.field_75151_b.get(index);
        if (from == null) {
            return ItemStack.field_190927_a;
        }
        final ItemStack stack = from.func_75211_c().func_77946_l();
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final boolean intoPlayerInventory = from.field_75224_c != player.field_71071_by;
        final ItemStack fromStack = from.func_75211_c();
        int step;
        int begin;
        if (intoPlayerInventory) {
            step = -1;
            begin = this.field_75151_b.size() - 1;
        }
        else {
            step = 1;
            begin = 0;
        }
        if (fromStack.func_77976_d() > 1) {
            for (int i = begin; i >= 0 && i < this.field_75151_b.size(); i += step) {
                final Slot into = this.field_75151_b.get(i);
                if (into.field_75224_c != from.field_75224_c) {
                    final ItemStack intoStack = into.func_75211_c();
                    if (!intoStack.func_190926_b()) {
                        final boolean itemsAreEqual = fromStack.func_77969_a(intoStack) && ItemStack.func_77970_a(fromStack, intoStack);
                        if (itemsAreEqual) {
                            final int maxSizeInSlot = Math.min(fromStack.func_77976_d(), into.func_178170_b(stack));
                            final int spaceInSlot = maxSizeInSlot - intoStack.func_190916_E();
                            if (spaceInSlot > 0) {
                                final int itemsMoved = Math.min(spaceInSlot, fromStack.func_190916_E());
                                if (itemsMoved > 0) {
                                    intoStack.func_190917_f(from.func_75209_a(itemsMoved).func_190916_E());
                                    into.func_75218_e();
                                    if (from.func_75211_c().func_190926_b()) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        for (int i = begin; i >= 0 && i < this.field_75151_b.size() && !from.func_75211_c().func_190926_b(); i += step) {
            final Slot into = this.field_75151_b.get(i);
            if (into.field_75224_c != from.field_75224_c) {
                if (!into.func_75216_d()) {
                    if (into.func_75214_a(fromStack)) {
                        final int maxSizeInSlot2 = Math.min(fromStack.func_77976_d(), into.func_178170_b(fromStack));
                        final int itemsMoved2 = Math.min(maxSizeInSlot2, fromStack.func_190916_E());
                        into.func_75215_d(from.func_75209_a(itemsMoved2));
                    }
                }
            }
        }
        return (from.func_75211_c().func_190916_E() < stack.func_190916_E()) ? from.func_75211_c() : ItemStack.field_190927_a;
    }
}
