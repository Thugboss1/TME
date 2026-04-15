// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.enchantment;

import net.minecraft.init.Enchantments;
import net.minecraft.item.Item;
import cofh.core.item.IEnchantableItem;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemTool;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentInsight extends Enchantment
{
    public static boolean enable;
    
    public EnchantmentInsight(final String id) {
        super(Enchantment.Rarity.UNCOMMON, EnumEnchantmentType.DIGGER, new EntityEquipmentSlot[] { EntityEquipmentSlot.MAINHAND });
        this.setRegistryName(id);
    }
    
    public int func_77321_a(final int level) {
        return 10 + (level - 1) * 9;
    }
    
    public int func_77317_b(final int level) {
        return this.func_77321_a(level) + 50;
    }
    
    public int func_77325_b() {
        return 3;
    }
    
    public String func_77320_a() {
        return "enchantment.cofhcore.insight";
    }
    
    public boolean func_92089_a(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        return EnchantmentInsight.enable && (item instanceof ItemSword || item instanceof ItemTool || item instanceof ItemBow || (item instanceof IEnchantableItem && ((IEnchantableItem)item).canEnchant(stack, this)));
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack) {
        return this.func_92089_a(stack);
    }
    
    public boolean func_77326_a(final Enchantment ench) {
        return super.func_77326_a(ench) && ench != Enchantments.field_185306_r;
    }
    
    public boolean isAllowedOnBooks() {
        return EnchantmentInsight.enable;
    }
    
    static {
        EnchantmentInsight.enable = true;
    }
}
