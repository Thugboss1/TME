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
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;

public interface ISimpleBlockBakery extends IBlockBakery
{
    @SideOnly(Side.CLIENT)
    @Nonnull
    List<BakedQuad> bakeQuads(@Nullable final EnumFacing p0, final IExtendedBlockState p1);
}
