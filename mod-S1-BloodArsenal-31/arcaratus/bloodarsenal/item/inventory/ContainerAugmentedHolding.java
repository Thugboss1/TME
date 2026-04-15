// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.inventory;

import net.minecraftforge.fml.common.FMLCommonHandler;
import arcaratus.bloodarsenal.item.sigil.ItemSigilAugmentedHolding;
import WayofTime.bloodmagic.item.sigil.ItemSigilHolding;
import WayofTime.bloodmagic.iface.ISigil;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;

public class ContainerAugmentedHolding extends Container
{
    private final EntityPlayer player;
    private final ItemStack sigil;
    public final InventoryAugmentedHolding inventoryHolding;
    
    public ContainerAugmentedHolding(final EntityPlayer player, final InventoryAugmentedHolding inventoryHolding, final ItemStack sigil) {
        this.player = player;
        this.sigil = sigil;
        this.inventoryHolding = inventoryHolding;
        final int currentSlotHeldIn = player.field_71071_by.field_70461_c;
        for (int columnIndex = 0; columnIndex < 9; ++columnIndex) {
            this.func_75146_a((Slot)new SlotHolding(this, (IInventory)inventoryHolding, player, columnIndex, 8 + columnIndex * 18, 17));
        }
        for (int rowIndex = 0; rowIndex < 3; ++rowIndex) {
            for (int columnIndex2 = 0; columnIndex2 < 9; ++columnIndex2) {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, columnIndex2 + rowIndex * 9 + 9, 8 + columnIndex2 * 18, 41 + rowIndex * 18));
            }
        }
        for (int actionBarIndex = 0; actionBarIndex < 9; ++actionBarIndex) {
            if (actionBarIndex == currentSlotHeldIn) {
                this.func_75146_a((Slot)new SlotDisabled((IInventory)player.field_71071_by, actionBarIndex, 8 + actionBarIndex * 18, 99));
            }
            else {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, actionBarIndex, 8 + actionBarIndex * 18, 99));
            }
        }
    }
    
    public boolean func_75145_c(final EntityPlayer entityPlayer) {
        final ItemStack main = entityPlayer.func_184614_ca();
        return !main.func_190926_b() && main == this.sigil;
    }
    
    public void func_75134_a(final EntityPlayer entityPlayer) {
        super.func_75134_a(entityPlayer);
        if (!entityPlayer.func_130014_f_().field_72995_K) {
            this.saveInventory(entityPlayer);
        }
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        if (!this.player.func_130014_f_().field_72995_K) {
            this.saveInventory(this.player);
        }
    }
    
    public ItemStack func_82846_b(final EntityPlayer entityPlayer, final int slotIndex) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot slotObject = this.field_75151_b.get(slotIndex);
        final int slots = this.field_75151_b.size();
        if (slotObject != null && slotObject.func_75216_d()) {
            final ItemStack stackInSlot = slotObject.func_75211_c();
            stack = stackInSlot.func_77946_l();
            if (stack.func_77973_b() instanceof ISigil) {
                if (slotIndex < 5) {
                    if (!this.func_75135_a(stackInSlot, 5, slots, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(stackInSlot, 0, 5, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (stack.func_77973_b() instanceof ItemSigilHolding || stack.func_77973_b() instanceof ItemSigilAugmentedHolding) {
                if (slotIndex < 32) {
                    if (!this.func_75135_a(stackInSlot, 32, this.field_75151_b.size(), false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(stackInSlot, 5, 32, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            if (stackInSlot.func_190916_E() == 0) {
                slotObject.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slotObject.func_75218_e();
            }
            if (stackInSlot.func_190916_E() == stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slotObject.func_190901_a(this.player, stackInSlot);
        }
        return stack;
    }
    
    public void saveInventory(final EntityPlayer entityPlayer) {
        this.inventoryHolding.onGuiSaved(entityPlayer);
    }
    
    private class SlotHolding extends Slot
    {
        private final EntityPlayer player;
        private ContainerAugmentedHolding containerHolding;
        
        public SlotHolding(final ContainerAugmentedHolding containerHolding, final IInventory inventory, final EntityPlayer player, final int slotIndex, final int x, final int y) {
            super(inventory, slotIndex, x, y);
            this.player = player;
            this.containerHolding = containerHolding;
        }
        
        public void func_75218_e() {
            super.func_75218_e();
            if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
                this.containerHolding.saveInventory(this.player);
            }
        }
        
        public boolean func_75214_a(final ItemStack itemStack) {
            return itemStack.func_77973_b() instanceof ISigil && !(itemStack.func_77973_b() instanceof ItemSigilHolding) && !(itemStack.func_77973_b() instanceof ItemSigilAugmentedHolding);
        }
    }
    
    private class SlotDisabled extends Slot
    {
        public SlotDisabled(final IInventory inventory, final int slotIndex, final int x, final int y) {
            super(inventory, slotIndex, x, y);
        }
        
        public boolean func_75214_a(final ItemStack itemStack) {
            return false;
        }
        
        public boolean func_82869_a(final EntityPlayer player) {
            return false;
        }
    }
}
