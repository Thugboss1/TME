// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap;

import net.minecraftforge.client.model.IModel;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.function.BiFunction;

public interface IBlockRendering
{
    @SideOnly(Side.CLIENT)
    IBlockRendering modelCustomizer(final BiFunction<ModelResourceLocation, IBakedModel, IBakedModel> p0);
    
    @SideOnly(Side.CLIENT)
    IBlockRendering blockColor(final IBlockColor p0);
    
    @SideOnly(Side.CLIENT)
    IBlockRendering stateMapper(final IStateMapper p0);
    
    @SideOnly(Side.CLIENT)
    IBlockRendering tesr(final TileEntitySpecialRenderer<?> p0);
    
    @SideOnly(Side.CLIENT)
    IBlockRendering builtInModel(final String p0, final IModel p1);
}
