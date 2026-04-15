// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.item.ItemBlock;

public interface IBOPBlock
{
    Class<? extends ItemBlock> getItemClass();
    
    IProperty[] getPresetProperties();
    
    IProperty[] getNonRenderingProperties();
    
    String getStateName(final IBlockState p0);
    
    @SideOnly(Side.CLIENT)
    IBlockColor getBlockColor();
    
    @SideOnly(Side.CLIENT)
    IItemColor getItemColor();
}
