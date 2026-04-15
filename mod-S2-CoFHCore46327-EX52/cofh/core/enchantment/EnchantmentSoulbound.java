// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.enchantment;

import net.minecraft.init.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentSoulbound extends Enchantment
{
    public static boolean enable;
    public static boolean permanent;
    
    public EnchantmentSoulbound(final String id) {
        super(Enchantment.Rarity.UNCOMMON, EnumEnchantmentType.ALL, EntityEquipmentSlot.values());
        this.setRegistryName(id);
    }
    
    public int func_77321_a(final int level) {
        return 1 + (level - 1) * 10;
    }
    
    public int func_77317_b(final int level) {
        return this.func_77321_a(level) + 50;
    }
    
    public int func_77325_b() {
        return EnchantmentSoulbound.permanent ? 1 : 3;
    }
    
    public String func_77320_a() {
        return "enchantment.cofhcore.soulbound";
    }
    
    public boolean func_92089_a(final ItemStack stack) {
        return EnchantmentSoulbound.enable && super.func_92089_a(stack);
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack) {
        return EnchantmentSoulbound.enable && super.canApplyAtEnchantingTable(stack);
    }
    
    public boolean func_77326_a(final Enchantment ench) {
        return super.func_77326_a(ench) && ench != Enchantments.field_190940_C;
    }
    
    public boolean isAllowedOnBooks() {
        return EnchantmentSoulbound.enable;
    }
    
    static {
        EnchantmentSoulbound.enable = true;
        EnchantmentSoulbound.permanent = false;
    }
}
