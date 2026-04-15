// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.container.slot;

import javax.annotation.Nullable;
import net.minecraft.item.ItemArmor;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.entity.player.EntityPlayer;

public class SlotArmor extends ThESlot
{
    private EntityPlayer player;
    
    public SlotArmor(final EntityPlayer player, final IItemHandler handler, final int index, final int xPosition, final int yPosition) {
        this(player, handler, index, xPosition, yPosition, true);
    }
    
    public SlotArmor(final EntityPlayer player, final IItemHandler handler, final int index, final int xPosition, final int yPosition, final boolean affectedBySlotCount) {
        super(handler, index, xPosition, yPosition, affectedBySlotCount);
        this.player = player;
    }
    
    @Override
    public int func_75219_a() {
        return 1;
    }
    
    @Override
    public boolean func_75214_a(final ItemStack stack) {
        EntityEquipmentSlot slot = null;
        switch (this.getSlotIndex()) {
            case 0: {
                slot = EntityEquipmentSlot.FEET;
                break;
            }
            case 1: {
                slot = EntityEquipmentSlot.LEGS;
                break;
            }
            case 2: {
                slot = EntityEquipmentSlot.CHEST;
                break;
            }
            case 3: {
                slot = EntityEquipmentSlot.HEAD;
                break;
            }
            default: {
                slot = null;
                break;
            }
        }
        return stack.func_77973_b().isValidArmor(stack, slot, (Entity)this.player);
    }
    
    @Override
    public boolean func_82869_a(final EntityPlayer player) {
        return (this.func_75211_c().func_190926_b() || player.func_184812_l_() || !EnchantmentHelper.func_190938_b(this.func_75211_c())) && super.func_82869_a(player);
    }
    
    @Nullable
    public String func_178171_c() {
        return ItemArmor.field_94603_a[this.getSlotIndex()];
    }
}
