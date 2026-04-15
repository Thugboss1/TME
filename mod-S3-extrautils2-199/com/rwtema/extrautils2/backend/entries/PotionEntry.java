// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.entries;

import java.util.List;
import java.util.Iterator;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.potion.PotionUtils;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionType;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.potion.PotionsHelper;
import com.rwtema.extrautils2.potion.XUPotion;

public abstract class PotionEntry<T extends XUPotion> extends Entry<T>
{
    final String tooltip;
    
    public PotionEntry(final String name, final String tooltip) {
        super(name);
        this.tooltip = tooltip;
    }
    
    @Override
    public void postInit() {
        PotionsHelper.registerPotion(this.value, this.tooltip);
        this.registerTypesAndRecipes();
    }
    
    public abstract void registerTypesAndRecipes();
    
    @Override
    public ItemStack newStack(final int amount, final int meta) {
        for (final PotionType potionType : PotionType.field_185176_a) {
            final List<PotionEffect> effects = potionType.func_185170_a();
            if (effects.size() == 1 && effects.get(0).func_188419_a() == this.value) {
                return PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), potionType);
            }
        }
        return StackHelper.empty();
    }
}
