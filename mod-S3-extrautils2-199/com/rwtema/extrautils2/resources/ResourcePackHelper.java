// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.resources;

import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.client.resources.IResourcePack;
import java.util.List;

public class ResourcePackHelper
{
    public static List<IResourcePack> packs;
    
    public static List<IResourcePack> getiResourcePacks() {
        List<IResourcePack> packs1 = ResourcePackHelper.packs;
        if (packs1 == null) {
            packs1 = (List)ObfuscationReflectionHelper.getPrivateValue((Class)FMLClientHandler.class, (Object)FMLClientHandler.instance(), new String[] { "resourcePackList" });
        }
        return packs1;
    }
}
