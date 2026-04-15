// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.rendering.model;

import net.minecraftforge.client.model.IModel;
import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.model.ICustomModelLoader;

public class CreativeCustomModelLoader implements ICustomModelLoader
{
    public void func_110549_a(final IResourceManager resourceManager) {
    }
    
    public boolean accepts(final ResourceLocation modelLocation) {
        for (final ResourceLocation location : CreativeBlockRenderHelper.items.keySet()) {
            if (location.func_110624_b().equals(modelLocation.func_110624_b()) && location.func_110623_a().equals(modelLocation.func_110623_a())) {
                return true;
            }
        }
        for (final ResourceLocation location : CreativeBlockRenderHelper.blocks.keySet()) {
            if (location.func_110624_b().equals(modelLocation.func_110624_b()) && location.func_110623_a().equals(modelLocation.func_110623_a())) {
                return true;
            }
        }
        return false;
    }
    
    public IModel loadModel(final ResourceLocation modelLocation) throws Exception {
        return (IModel)CreativeModel.instance;
    }
}
