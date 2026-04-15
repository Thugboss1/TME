// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.util.EnumParticleTypes;

public class ParticleHelper
{
    public static EnumParticleTypes newParticleType(final String name, final String particleNameIn, final boolean shouldIgnoreRangeIn, final int argumentCountIn) {
        final Class<?>[] classes = { String.class, Integer.TYPE, Boolean.TYPE, Integer.TYPE };
        final int id = nextParticleID();
        final EnumParticleTypes p = (EnumParticleTypes)EnumHelper.addEnum((Class)EnumParticleTypes.class, name, (Class[])classes, new Object[] { particleNameIn, id, shouldIgnoreRangeIn, argumentCountIn });
        EnumParticleTypes.field_186837_Z.put(particleNameIn, p);
        EnumParticleTypes.field_179365_U.put(id, p);
        return p;
    }
    
    private static int nextParticleID() {
        int i = 0;
        while (EnumParticleTypes.func_179342_a(i++) != null) {}
        return i;
    }
}
