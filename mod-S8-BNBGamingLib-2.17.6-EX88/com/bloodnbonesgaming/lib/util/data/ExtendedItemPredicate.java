// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util.data;

import net.minecraft.enchantment.Enchantment;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import net.minecraft.potion.PotionUtils;
import java.util.Map;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import net.minecraft.advancements.critereon.NBTPredicate;
import net.minecraft.potion.PotionType;
import net.minecraft.advancements.critereon.EnchantmentPredicate;
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.advancements.critereon.ItemPredicate;

public class ExtendedItemPredicate extends ItemPredicate
{
    private final String oreDict;
    private final MinMaxBounds metaBounds;
    
    public ExtendedItemPredicate() {
        this.oreDict = null;
        this.metaBounds = MinMaxBounds.field_192516_a;
    }
    
    public ExtendedItemPredicate(@Nullable final Item item, final MinMaxBounds meta, final MinMaxBounds count, final MinMaxBounds durability, final EnchantmentPredicate[] enchantments, @Nullable final PotionType potion, final NBTPredicate nbt, @Nullable final String oreDict) {
        super(item, (meta.field_192517_b != null) ? Integer.valueOf(meta.field_192517_b.intValue()) : null, count, durability, enchantments, potion, nbt);
        this.oreDict = oreDict;
        this.metaBounds = meta;
    }
    
    public boolean func_192493_a(final ItemStack item) {
        if (this.field_192496_b != null && item.func_77973_b() != this.field_192496_b) {
            return false;
        }
        if (!this.metaBounds.func_192514_a((float)item.func_77960_j())) {
            return false;
        }
        if (!this.field_192498_d.func_192514_a((float)item.func_190916_E())) {
            return false;
        }
        if (this.field_193444_e != MinMaxBounds.field_192516_a && !item.func_77984_f()) {
            return false;
        }
        if (!this.field_193444_e.func_192514_a((float)(item.func_77958_k() - item.func_77952_i()))) {
            return false;
        }
        if (!this.field_193445_h.func_193478_a(item)) {
            return false;
        }
        if (this.oreDict != null) {
            boolean foundOreDict = false;
            final NonNullList<ItemStack> ores = (NonNullList<ItemStack>)OreDictionary.getOres(this.oreDict, false);
            if (!ores.isEmpty()) {
                for (final ItemStack stack : ores) {
                    if (OreDictionary.itemMatches(stack, item, false)) {
                        foundOreDict = true;
                        break;
                    }
                }
            }
            if (!foundOreDict) {
                return false;
            }
        }
        final Map<Enchantment, Integer> map = EnchantmentHelper.func_82781_a(item);
        for (int i = 0; i < this.field_192499_e.length; ++i) {
            if (!this.field_192499_e[i].func_192463_a((Map)map)) {
                return false;
            }
        }
        final PotionType potiontype = PotionUtils.func_185191_c(item);
        return this.field_192500_f == null || this.field_192500_f == potiontype;
    }
}
