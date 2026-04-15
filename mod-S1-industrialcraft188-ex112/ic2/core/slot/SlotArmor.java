// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.slot;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.Item;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.inventory.Slot;

public class SlotArmor extends Slot
{
    private final EntityEquipmentSlot armorType;
    
    public SlotArmor(final InventoryPlayer inventory, final EntityEquipmentSlot armorType, final int x, final int y) {
        super((IInventory)inventory, 36 + armorType.func_188454_b(), x, y);
        this.armorType = armorType;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        return item != null && item.isValidArmor(stack, this.armorType, (Entity)((InventoryPlayer)this.field_75224_c).field_70458_d);
    }
    
    @SideOnly(Side.CLIENT)
    public String func_178171_c() {
        return ItemArmor.field_94603_a[this.armorType.func_188454_b()];
    }
}
