// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.brew.potion;

import com.google.common.collect.Lists;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;

public class PotionDivineJustice extends PotionMod
{
    public PotionDivineJustice() {
        super("divinejustice", false, 16744272, 5);
        this.func_111184_a(SharedMonsterAttributes.field_111267_a, "FB353E1C-4180-4865-B01B-BCCE9785ACA3", -0.05000000074505806, 1);
    }
    
    public boolean func_76397_a(final int duration, final int amplifier) {
        return duration == 5;
    }
    
    public void func_76394_a(@Nonnull final EntityLivingBase living, final int amplified) {
        ExtraBotanyAPI.dealTrueDamage(living, living, (float)(amplified * 2));
    }
    
    public List<ItemStack> getCurativeItems() {
        final List<ItemStack> list = Lists.newArrayList();
        return list;
    }
}
