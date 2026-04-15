// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity;

import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.entity.item.EntityItem;

public class EntityItemUnbreakable extends EntityItem
{
    public EntityItemUnbreakable(final World worldIn) {
        super(worldIn);
    }
    
    public EntityItemUnbreakable(final World worldIn, final double x, final double y, final double z, final ItemStack stack) {
        super(worldIn, x, y, z, stack);
        this.field_70178_ae = true;
        this.func_174873_u();
    }
    
    public boolean func_180427_aV() {
        return true;
    }
}
