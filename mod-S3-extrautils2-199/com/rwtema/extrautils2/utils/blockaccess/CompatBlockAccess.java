// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.blockaccess;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.IBlockAccess;

public abstract class CompatBlockAccess implements IBlockAccess
{
    @SideOnly(Side.CLIENT)
    public boolean extendedLevelsInChunkCache() {
        return false;
    }
}
