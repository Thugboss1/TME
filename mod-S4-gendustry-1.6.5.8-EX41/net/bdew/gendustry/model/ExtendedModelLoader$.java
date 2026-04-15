// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.model;

import net.minecraft.client.resources.IResourceManager;
import net.bdew.lib.covers.CoverModelEnhancer$;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.client.model.IModel;
import net.bdew.lib.render.models.ModelEnhancer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ICustomModelLoader;

public final class ExtendedModelLoader$ implements ICustomModelLoader
{
    public static final ExtendedModelLoader$ MODULE$;
    
    static {
        new ExtendedModelLoader$();
    }
    
    public boolean accepts(final ResourceLocation modelLocation) {
        return modelLocation.func_110624_b().equals("gendustry") && modelLocation.func_110623_a().endsWith(".extended");
    }
    
    public IModel wrap(final String model, final ModelEnhancer enhancer) {
        return enhancer.wrap(ModelLoaderRegistry.getModel(new ResourceLocation(model)));
    }
    
    public IModel loadModel(final ResourceLocation modelLocation) {
        IModel wrap;
        if ("models/block/sided_covers.extended".equals(modelLocation.func_110623_a())) {
            wrap = this.wrap("minecraft:block/cube_bottom_top", (ModelEnhancer)CoverModelEnhancer$.MODULE$);
        }
        else {
            wrap = null;
        }
        return wrap;
    }
    
    public void func_110549_a(final IResourceManager resourceManager) {
    }
    
    private ExtendedModelLoader$() {
        MODULE$ = this;
    }
}
