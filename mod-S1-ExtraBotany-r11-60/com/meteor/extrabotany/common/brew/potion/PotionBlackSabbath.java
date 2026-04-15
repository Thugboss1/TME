// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.brew.potion;

import com.google.common.collect.Lists;
import net.minecraft.item.ItemStack;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;

public class PotionBlackSabbath extends PotionMod
{
    public PotionBlackSabbath() {
        super("blacksabbath", false, 0, 3);
        this.func_188413_j();
    }
    
    public boolean func_76397_a(final int duration, final int amplifier) {
        return duration < 5;
    }
    
    public void func_76394_a(@Nonnull final EntityLivingBase living, final int amplified) {
        living.func_174812_G();
    }
    
    public List<ItemStack> getCurativeItems() {
        final List<ItemStack> list = Lists.newArrayList();
        return list;
    }
}
