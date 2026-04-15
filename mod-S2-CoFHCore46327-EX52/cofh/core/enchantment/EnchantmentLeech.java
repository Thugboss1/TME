// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.enchantment;

import net.minecraft.item.Item;
import cofh.core.item.IEnchantableItem;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentLeech extends Enchantment
{
    public static boolean enable;
    
    public EnchantmentLeech(final String id) {
        super(Enchantment.Rarity.UNCOMMON, EnumEnchantmentType.WEAPON, new EntityEquipmentSlot[] { EntityEquipmentSlot.MAINHAND });
        this.setRegistryName(id);
    }
    
    public int func_77321_a(final int level) {
        return 5 + (level - 1) * 10;
    }
    
    public int func_77317_b(final int level) {
        return this.func_77321_a(level) + 50;
    }
    
    public int func_77325_b() {
        return 4;
    }
    
    public String func_77320_a() {
        return "enchantment.cofhcore.leech";
    }
    
    public boolean func_92089_a(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        return EnchantmentLeech.enable && (item instanceof ItemSword || item instanceof ItemAxe || (item instanceof IEnchantableItem && ((IEnchantableItem)item).canEnchant(stack, this)));
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack) {
        return this.func_92089_a(stack);
    }
    
    public boolean isAllowedOnBooks() {
        return EnchantmentLeech.enable;
    }
    
    static {
        EnchantmentLeech.enable = true;
    }
}
