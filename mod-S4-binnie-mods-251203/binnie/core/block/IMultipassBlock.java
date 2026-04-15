// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.block;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.util.math.AxisAlignedBB;

public interface IMultipassBlock<K>
{
    default AxisAlignedBB getItemBoundingBox() {
        return Block.field_185505_j;
    }
    
    @SideOnly(Side.CLIENT)
    int getRenderPasses();
    
    @SideOnly(Side.CLIENT)
    K getInventoryKey(final ItemStack p0);
    
    @SideOnly(Side.CLIENT)
    K getWorldKey(final IBlockState p0);
    
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite getSprite(final K p0, @Nullable final EnumFacing p1, final int p2);
}
