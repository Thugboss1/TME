// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientProxy extends CommonProxy
{
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
    }
    
    @Override
    public void init(final FMLInitializationEvent event) {
        try {
            x.a(cA.class);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        a.a();
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register((Object)new t());
        MinecraftForge.EVENT_BUS.register((Object)new u());
        MinecraftForge.EVENT_BUS.register((Object)new v());
        MinecraftForge.EVENT_BUS.register((Object)new s());
    }
}
