// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.enchants;

import com.rwtema.extrautils2.compatibility.CompatHelper112;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import com.google.common.collect.Sets;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.enchantment.EnumEnchantmentType;
import java.util.HashSet;
import net.minecraft.enchantment.Enchantment;

public abstract class XUEnchantment extends Enchantment
{
    public final String stripText;
    public final HashSet<Enchantment> blackList;
    private final int maxLevel;
    private int minEnchantLevel;
    
    public XUEnchantment(final String name, final int maxLevel, final Enchantment.Rarity rarityIn, final EnumEnchantmentType typeIn, final EntityEquipmentSlot... slots) {
        super(rarityIn, typeIn, slots);
        this.blackList = new HashSet<Enchantment>();
        this.minEnchantLevel = 1;
        this.maxLevel = maxLevel;
        this.stripText = "xu." + Lang.stripText(name);
        Lang.translate("enchantment." + this.stripText, name);
        this.func_77322_b(this.stripText);
    }
    
    public static EnumEnchantmentType getOrRegisterEnchantmentType(final String name) {
        for (final EnumEnchantmentType type : EnumEnchantmentType.values()) {
            if (name.equalsIgnoreCase(type.name())) {
                return type;
            }
        }
        return CompatHelper.addEnchantmentType(name);
    }
    
    public static void makeMutuallyExclusive(final XUEnchantment... enchantments) {
        final HashSet<XUEnchantment> set = Sets.newHashSet((Object[])enchantments);
        for (final XUEnchantment enchantment : enchantments) {
            enchantment.blackList.addAll((Collection<?>)set);
        }
    }
    
    public static ItemStack addEnchantment(final ItemStack itemStack, final Enchantment enchantment, final int level) {
        itemStack.func_77966_a(enchantment, level);
        return itemStack;
    }
    
    public void register() {
        this.setRegistryName(new ResourceLocation("extrautils2", this.stripText));
        CompatHelper112.register(this);
    }
    
    public XUEnchantment setMinEnchantLevel(final int minEnchantLevel) {
        this.minEnchantLevel = minEnchantLevel;
        return this;
    }
    
    public abstract boolean canApplyAtEnchantingTable(final ItemStack p0);
    
    public int func_77325_b() {
        return this.maxLevel;
    }
    
    public int func_77321_a(final int enchantmentLevel) {
        return this.minEnchantLevel + enchantmentLevel * (30 - this.minEnchantLevel) / this.maxLevel;
    }
    
    public int func_77317_b(final int enchantmentLevel) {
        return this.func_77321_a(enchantmentLevel + 1) + 1;
    }
    
    public boolean func_77326_a(final Enchantment enchantment) {
        return this != enchantment && !this.blackList.contains(enchantment);
    }
}
