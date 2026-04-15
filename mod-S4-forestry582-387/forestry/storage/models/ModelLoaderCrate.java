// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage.models;

import net.minecraftforge.client.resource.VanillaResourceType;
import net.minecraftforge.client.resource.IResourceType;
import java.util.function.Predicate;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import forestry.storage.items.ItemCrated;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.IModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ICustomModelLoader;

@SideOnly(Side.CLIENT)
public enum ModelLoaderCrate implements ICustomModelLoader
{
    INSTANCE;
    
    public boolean accepts(final ResourceLocation modelLocation) {
        if (!(modelLocation instanceof ModelResourceLocation)) {
            return false;
        }
        final ModelResourceLocation location = (ModelResourceLocation)modelLocation;
        return location.func_110624_b().equals("forestry") && location.func_110623_a().equals("crate-filled") && !location.func_177518_c().equals("inventory");
    }
    
    public IModel loadModel(final ResourceLocation modelLocation) {
        final ModelResourceLocation location = (ModelResourceLocation)modelLocation;
        final ResourceLocation registryName = new ResourceLocation("forestry", location.func_177518_c());
        final Item item = (Item)ForgeRegistries.ITEMS.getValue(registryName);
        if (!(item instanceof ItemCrated)) {
            return ModelLoaderRegistry.getModelOrMissing((ResourceLocation)new ModelResourceLocation(modelLocation, "inventory"));
        }
        final ItemCrated crated = (ItemCrated)item;
        return (IModel)new ModelCrate(crated);
    }
    
    public void func_110549_a(final IResourceManager resourceManager) {
        ModelCrate.clearCachedQuads();
    }
    
    public void onResourceManagerReload(final IResourceManager resourceManager, final Predicate<IResourceType> resourcePredicate) {
        if (resourcePredicate.test((IResourceType)VanillaResourceType.TEXTURES)) {
            this.func_110549_a(resourceManager);
        }
    }
}
