// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.enchantment;

import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.init.Enchantments;
import net.minecraft.item.Item;
import cofh.core.item.IEnchantableItem;
import net.minecraft.item.ItemTool;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentSmelting extends Enchantment
{
    public static boolean enable;
    
    public EnchantmentSmelting(final String id) {
        super(Enchantment.Rarity.RARE, EnumEnchantmentType.DIGGER, EntityEquipmentSlot.values());
        this.setRegistryName(id);
    }
    
    public int func_77321_a(final int level) {
        return 15;
    }
    
    public int func_77317_b(final int level) {
        return this.func_77321_a(level) + 50;
    }
    
    public int func_77325_b() {
        return 1;
    }
    
    public String func_77320_a() {
        return "enchantment.cofhcore.smelting";
    }
    
    public boolean func_92089_a(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        return EnchantmentSmelting.enable && (item instanceof ItemTool || (item instanceof IEnchantableItem && ((IEnchantableItem)item).canEnchant(stack, this)));
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack) {
        return this.func_92089_a(stack);
    }
    
    public boolean func_77326_a(final Enchantment ench) {
        return super.func_77326_a(ench) && ench != Enchantments.field_185306_r;
    }
    
    public boolean isAllowedOnBooks() {
        return EnchantmentSmelting.enable;
    }
    
    public static ItemStack getItemStack(final ItemStack stack) {
        final ItemStack result = FurnaceRecipes.func_77602_a().func_151395_a(stack);
        return result.func_190926_b() ? ItemStack.field_190927_a : ItemHelper.cloneStack(result, result.func_190916_E() * stack.func_190916_E());
    }
    
    static {
        EnchantmentSmelting.enable = true;
    }
}
