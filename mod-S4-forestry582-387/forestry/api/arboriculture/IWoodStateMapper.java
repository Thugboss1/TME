// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.IStateMapper;

@SideOnly(Side.CLIENT)
public interface IWoodStateMapper extends IStateMapper
{
    ModelResourceLocation getModelLocation(final IBlockState p0);
    
    ModelResourceLocation getDefaultModelResourceLocation(final IBlockState p0);
}
