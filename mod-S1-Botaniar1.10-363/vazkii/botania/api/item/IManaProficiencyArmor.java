// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.item;

import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import vazkii.botania.api.mana.ManaProficiencyEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;

public interface IManaProficiencyArmor
{
    @Deprecated
    default boolean shouldGiveProficiency(final ItemStack armorStack, final EntityEquipmentSlot slot, final EntityPlayer player) {
        return false;
    }
    
    default boolean shouldGiveProficiency(final ItemStack armorStack, final EntityEquipmentSlot slot, final EntityPlayer player, final ItemStack rod) {
        return this.shouldGiveProficiency(armorStack, slot, player);
    }
    
    public static final class Helper
    {
        @Deprecated
        public static boolean hasProficiency(final EntityPlayer player) {
            return hasProficiency(player, ItemStack.field_190927_a);
        }
        
        public static boolean hasProficiency(final EntityPlayer player, final ItemStack rod) {
            boolean proficient = false;
            for (final EntityEquipmentSlot e : EntityEquipmentSlot.values()) {
                if (e.func_188453_a() == EntityEquipmentSlot.Type.ARMOR) {
                    final ItemStack armor = player.func_184582_a(e);
                    if (!armor.func_190926_b()) {
                        final Item item = armor.func_77973_b();
                        if (item instanceof IManaProficiencyArmor && ((IManaProficiencyArmor)item).shouldGiveProficiency(armor, e, player, rod)) {
                            proficient = true;
                            break;
                        }
                    }
                }
            }
            final ManaProficiencyEvent event = new ManaProficiencyEvent(player, rod, proficient);
            MinecraftForge.EVENT_BUS.post((Event)event);
            return event.isProficient();
        }
    }
}
