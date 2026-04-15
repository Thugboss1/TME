// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.utils;

import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicate;

public class FilterUtils
{
    public static final Predicate<Entity> IS_PLAYER;
    
    static {
        IS_PLAYER = (Predicate)new Predicate<Entity>() {
            public boolean apply(@Nullable final Entity entity) {
                return entity instanceof EntityPlayer && entity.func_70089_S();
            }
        };
    }
}
