// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemArmor;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.inventory.Slot;

class SlotNPCArmor extends Slot
{
    final EntityEquipmentSlot armorType;
    
    SlotNPCArmor(final IInventory iinventory, final int i, final int j, final int k, final EntityEquipmentSlot l) {
        super(iinventory, i, j, k);
        this.armorType = l;
    }
    
    public int func_75219_a() {
        return 1;
    }
    
    @SideOnly(Side.CLIENT)
    public String func_178171_c() {
        return ItemArmor.field_94603_a[this.armorType.func_188454_b()];
    }
    
    public boolean func_75214_a(final ItemStack itemstack) {
        if (itemstack.func_77973_b() instanceof ItemArmor) {
            return ((ItemArmor)itemstack.func_77973_b()).field_77881_a == this.armorType;
        }
        return itemstack.func_77973_b() instanceof ItemBlock && this.armorType == EntityEquipmentSlot.HEAD;
    }
}
