// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.networking;

import net.minecraftforge.common.property.IUnlistedProperty;
import appeng.client.render.cablebus.CableBusRenderState;
import net.minecraftforge.common.property.IExtendedBlockState;
import appeng.api.util.AEColor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;

@SideOnly(Side.CLIENT)
public class CableBusColor implements IBlockColor
{
    public int func_186720_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos, final int color) {
        AEColor busColor = AEColor.TRANSPARENT;
        if (state instanceof IExtendedBlockState) {
            final CableBusRenderState renderState = (CableBusRenderState)((IExtendedBlockState)state).getValue((IUnlistedProperty)BlockCableBus.RENDER_STATE_PROPERTY);
            if (renderState != null) {
                busColor = renderState.getCableColor();
            }
        }
        return busColor.getVariantByTintIndex(color);
    }
}
