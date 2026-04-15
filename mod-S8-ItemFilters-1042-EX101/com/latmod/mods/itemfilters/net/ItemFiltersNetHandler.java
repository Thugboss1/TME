// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.net;

import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class ItemFiltersNetHandler
{
    public static SimpleNetworkWrapper NET;
    
    public static void init() {
        (ItemFiltersNetHandler.NET = new SimpleNetworkWrapper("itemfilters")).registerMessage((IMessageHandler)new MessageUpdateItem.Handler(), (Class)MessageUpdateItem.class, 1, Side.SERVER);
    }
}
