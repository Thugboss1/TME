// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap;

import net.minecraftforge.client.model.IModel;
import net.minecraft.client.renderer.color.IItemColor;
import java.util.Collection;
import java.util.Arrays;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.ItemMeshDefinition;

public interface IItemRendering
{
    @SideOnly(Side.CLIENT)
    IItemRendering meshDefinition(final ItemMeshDefinition p0);
    
    @SideOnly(Side.CLIENT)
    default IItemRendering model(final ModelResourceLocation model) {
        return this.model(0, model);
    }
    
    @SideOnly(Side.CLIENT)
    IItemRendering model(final int p0, final ModelResourceLocation p1);
    
    @SideOnly(Side.CLIENT)
    default IItemRendering variants(final ResourceLocation... resources) {
        return this.variants(Arrays.asList(resources));
    }
    
    @SideOnly(Side.CLIENT)
    IItemRendering variants(final Collection<ResourceLocation> p0);
    
    @SideOnly(Side.CLIENT)
    IItemRendering color(final IItemColor p0);
    
    @SideOnly(Side.CLIENT)
    IItemRendering builtInModel(final String p0, final IModel p1);
}
