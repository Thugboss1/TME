// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.brew.potion;

import com.google.common.collect.Lists;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.meteor.extrabotany.common.brew.ModPotions;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import net.minecraftforge.common.MinecraftForge;

public class PotionWitchCurse extends PotionMod
{
    public PotionWitchCurse() {
        super("witchcurse", true, 0, 8);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onUpdate(final LivingHealEvent event) {
        if (event.getEntityLiving().func_70644_a(ModPotions.witchcurse)) {
            event.setAmount(event.getAmount() / event.getEntityLiving().func_70660_b(ModPotions.witchcurse).func_76458_c());
        }
    }
    
    public List<ItemStack> getCurativeItems() {
        final List<ItemStack> list = Lists.newArrayList();
        return list;
    }
}
