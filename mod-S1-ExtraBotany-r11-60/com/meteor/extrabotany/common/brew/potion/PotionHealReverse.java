// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.brew.potion;

import com.google.common.collect.Lists;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import com.meteor.extrabotany.common.brew.ModPotions;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import net.minecraftforge.common.MinecraftForge;

public class PotionHealReverse extends PotionMod
{
    public PotionHealReverse() {
        super("healreverse", true, 4915330, 10);
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.func_188413_j();
    }
    
    @SubscribeEvent
    public void onUpdate(final LivingHealEvent event) {
        if (event.getEntityLiving().func_70644_a(ModPotions.healreverse)) {
            event.getEntityLiving().func_70097_a(DamageSource.func_76354_b((Entity)event.getEntityLiving(), (Entity)event.getEntityLiving()), event.getAmount());
            event.setAmount(0.0f);
        }
    }
    
    public List<ItemStack> getCurativeItems() {
        final List<ItemStack> list = Lists.newArrayList();
        return list;
    }
}
