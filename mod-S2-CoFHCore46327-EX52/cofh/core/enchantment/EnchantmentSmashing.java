// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.enchantment;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import cofh.core.util.helpers.StringHelper;
import net.minecraftforge.oredict.OreDictionary;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.item.Item;
import cofh.core.item.IEnchantableItem;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.enchantment.EnumEnchantmentType;
import java.util.Map;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentSmashing extends Enchantment
{
    public static boolean enable;
    public static final int ORE_MULTIPLIER = 2;
    public static final int ORE_MULTIPLIER_SPECIAL = 3;
    public static Map<String, SmashConversion> smashList;
    
    public EnchantmentSmashing(final String id) {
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
        return "enchantment.cofhcore.smashing";
    }
    
    public boolean func_92089_a(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        return EnchantmentSmashing.enable && (item.getToolClasses(stack).contains("pickaxe") || (item instanceof IEnchantableItem && ((IEnchantableItem)item).canEnchant(stack, this)));
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack) {
        return this.func_92089_a(stack);
    }
    
    public boolean func_77326_a(final Enchantment ench) {
        return super.func_77326_a(ench) && ench != Enchantments.field_185306_r;
    }
    
    public boolean isAllowedOnBooks() {
        return EnchantmentSmashing.enable;
    }
    
    public static ItemStack getItemStack(final ItemStack stack) {
        final SmashConversion result = EnchantmentSmashing.smashList.get(ItemHelper.getOreName(stack));
        if (result == null) {
            return ItemStack.field_190927_a;
        }
        final ItemStack ret = result.toItemStack();
        return ret.func_190926_b() ? ItemStack.field_190927_a : ItemHelper.cloneStack(ret, ret.func_190916_E() * stack.func_190916_E());
    }
    
    public static void initialize() {
        for (final String oreName : OreDictionary.getOreNames()) {
            if (oreName.startsWith("ore") || oreName.startsWith("gem")) {
                final String oreType = oreName.substring(3, oreName.length());
                addConversions(oreType);
            }
            else if (oreName.startsWith("dust")) {
                final String oreType = oreName.substring(4, oreName.length());
                addConversions(oreType);
            }
        }
    }
    
    private static void addConversions(final String oreType) {
        if (oreType == null || oreType.isEmpty()) {
            return;
        }
        final String suffix = StringHelper.titleCase(oreType);
        final String oreName = "ore" + suffix;
        final String gemName = "gem" + suffix;
        final String dustName = "dust" + suffix;
        final String oreNetherName = "oreNether" + suffix;
        final String oreEndName = "oreEnd" + suffix;
        if (ItemHelper.oreNameExists(gemName)) {
            addConversion(oreName, gemName, 2);
            addConversion(oreNetherName, gemName, 3);
            addConversion(oreEndName, gemName, 3);
        }
        else if (ItemHelper.oreNameExists(dustName)) {
            addConversion(oreName, dustName, 2);
            addConversion(oreNetherName, dustName, 3);
            addConversion(oreEndName, dustName, 3);
        }
    }
    
    private static boolean addConversion(final String oreName, final String resultName, final int count) {
        if (oreName.isEmpty() || resultName.isEmpty() || count <= 0 || EnchantmentSmashing.smashList.containsKey(oreName)) {
            return false;
        }
        EnchantmentSmashing.smashList.put(oreName, new SmashConversion(resultName, count));
        return true;
    }
    
    static {
        EnchantmentSmashing.enable = true;
        EnchantmentSmashing.smashList = (Map<String, SmashConversion>)new Object2ObjectOpenHashMap();
    }
    
    public static class SmashConversion
    {
        final String ore;
        final int count;
        
        SmashConversion(final String ore, final int count) {
            this.ore = ore;
            this.count = count;
        }
        
        ItemStack toItemStack() {
            return ItemHelper.getOre(this.ore, this.count);
        }
    }
}
