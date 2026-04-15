// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.compat;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.hammercore.mod.ILoadModule;

public interface ITARC extends ILoadModule
{
    void init();
    
    @SideOnly(Side.CLIENT)
    void initClient();
}
