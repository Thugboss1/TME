// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.brew.potion;

import com.google.common.collect.Lists;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import com.meteor.extrabotany.common.brew.ModPotions;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.common.MinecraftForge;

public class PotionConstantPain extends PotionMod
{
    public PotionConstantPain() {
        super("constantpain", false, 8421504, 4);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onTakenDamage(final LivingHurtEvent event) {
        if (event.getEntityLiving().func_70644_a(ModPotions.constantpain)) {
            final int level = event.getEntityLiving().func_70660_b(ModPotions.constantpain).func_76458_c();
            ExtraBotanyAPI.dealTrueDamage(event.getEntityLiving(), event.getEntityLiving(), (float)level);
        }
    }
    
    public List<ItemStack> getCurativeItems() {
        final List<ItemStack> list = Lists.newArrayList();
        return list;
    }
}
