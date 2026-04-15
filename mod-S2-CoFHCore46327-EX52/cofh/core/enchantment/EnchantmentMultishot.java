// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.enchantment;

import net.minecraft.item.Item;
import cofh.core.item.IEnchantableItem;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentMultishot extends Enchantment
{
    public static boolean enable;
    
    public EnchantmentMultishot(final String id) {
        super(Enchantment.Rarity.UNCOMMON, EnumEnchantmentType.BOW, new EntityEquipmentSlot[] { EntityEquipmentSlot.MAINHAND });
        this.setRegistryName(id);
    }
    
    public int func_77321_a(final int level) {
        return 1 + (level - 1) * 10;
    }
    
    public int func_77317_b(final int level) {
        return this.func_77321_a(level) + 50;
    }
    
    public int func_77325_b() {
        return 4;
    }
    
    public String func_77320_a() {
        return "enchantment.cofhcore.multishot";
    }
    
    public boolean func_92089_a(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        return EnchantmentMultishot.enable && (item == Items.field_151031_f || (item instanceof IEnchantableItem && ((IEnchantableItem)item).canEnchant(stack, this)));
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack) {
        return this.func_92089_a(stack);
    }
    
    public boolean isAllowedOnBooks() {
        return EnchantmentMultishot.enable;
    }
    
    static {
        EnchantmentMultishot.enable = true;
    }
}
