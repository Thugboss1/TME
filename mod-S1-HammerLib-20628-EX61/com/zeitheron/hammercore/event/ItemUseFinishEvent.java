// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.event;

import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingEvent;

public class ItemUseFinishEvent extends LivingEvent
{
    public final ItemStack stack;
    private final ItemStack copy;
    
    public ItemUseFinishEvent(final EntityLivingBase living, final ItemStack stack) {
        super(living);
        this.copy = stack.func_77946_l();
        this.stack = stack;
    }
    
    public ItemStack getOriginStack() {
        return this.copy.func_77946_l();
    }
    
    public boolean isPlayer() {
        return this.getEntityLiving() instanceof EntityPlayer;
    }
    
    public EntityPlayer getEntityPlayer() {
        return WorldUtil.cast(this.getEntityLiving(), EntityPlayer.class);
    }
}
