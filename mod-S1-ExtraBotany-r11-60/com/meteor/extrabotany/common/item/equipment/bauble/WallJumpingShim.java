// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.bauble;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

public abstract class WallJumpingShim extends ItemBauble
{
    public WallJumpingShim(final String name) {
        super(name);
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        super.onWornTick(stack, player);
        this.clientWornTick(stack, player);
    }
    
    public void clientWornTick(final ItemStack stack, final EntityLivingBase player) {
    }
    
    public int getMaxAllowedJumps() {
        return 5;
    }
}
