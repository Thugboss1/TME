// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.MoverType;
import com.rwtema.extrautils2.entity.EntityBoomerang;

public class EntityCompat
{
    public static void move(final EntityBoomerang entityBoomerang, final double motionX, final double motionY, final double motionZ) {
        entityBoomerang.func_70091_d(MoverType.SELF, motionX, motionY, motionZ);
    }
    
    public static ResourceLocation getKey(final EntityLivingBase entity) {
        return EntityList.func_191301_a((Entity)entity);
    }
    
    public static String getKey(final Class<? extends Entity> clazz) {
        return EntityList.func_191306_a((Class)clazz).toString();
    }
}
