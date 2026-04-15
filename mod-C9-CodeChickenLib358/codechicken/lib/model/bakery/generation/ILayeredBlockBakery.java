// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakery.generation;

import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.BlockRenderLayer;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;

public interface ILayeredBlockBakery extends IBlockBakery
{
    @SideOnly(Side.CLIENT)
    @Nonnull
    List<BakedQuad> bakeLayerFace(@Nullable final EnumFacing p0, final BlockRenderLayer p1, final IExtendedBlockState p2);
}
