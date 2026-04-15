// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.models;

import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.VariantList;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import forestry.core.utils.ModelUtil;
import net.minecraftforge.client.model.IModel;
import java.util.Iterator;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResourceManager;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ICustomModelLoader;

@SideOnly(Side.CLIENT)
public enum WoodModelLoader implements ICustomModelLoader
{
    INSTANCE;
    
    public static final List<String> validFiles;
    
    public void func_110549_a(final IResourceManager resourceManager) {
    }
    
    public boolean accepts(final ResourceLocation modelLocation) {
        if (!(modelLocation instanceof ModelResourceLocation) || !modelLocation.func_110624_b().equals("forestry") || !modelLocation.func_110623_a().contains("arboriculture")) {
            return false;
        }
        final String path = modelLocation.func_110623_a();
        for (final String validFile : WoodModelLoader.validFiles) {
            if (path.endsWith(validFile)) {
                return true;
            }
        }
        return false;
    }
    
    public IModel loadModel(final ResourceLocation modelLocation) throws Exception {
        final ModelResourceLocation variant = (ModelResourceLocation)modelLocation;
        final ModelBlockDefinition definition = ModelUtil.getModelBlockDefinition((ResourceLocation)variant);
        try {
            final VariantList variants = definition.func_188004_c(variant.func_177518_c());
            return (IModel)new SimpleModel((ResourceLocation)variant, variants);
        }
        catch (final ModelBlockDefinition.MissingVariantException e) {
            if (definition.func_188002_b()) {
                return (IModel)new MultipartModel(new ResourceLocation(variant.func_110624_b(), variant.func_110623_a()), definition.func_188001_c());
            }
            throw e;
        }
    }
    
    static {
        (validFiles = new ArrayList<String>()).add("door");
        WoodModelLoader.validFiles.add("double_slab");
        WoodModelLoader.validFiles.add("fence");
        WoodModelLoader.validFiles.add("fence_gate");
        WoodModelLoader.validFiles.add("log");
        WoodModelLoader.validFiles.add("planks");
        WoodModelLoader.validFiles.add("slab");
        WoodModelLoader.validFiles.add("stairs");
    }
}
