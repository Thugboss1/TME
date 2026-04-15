// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.tesr;

import net.minecraft.tileentity.TileEntity;
import appeng.client.render.model.SkyCompassBakedModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import appeng.block.AEBaseTileBlock;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.property.IUnlistedProperty;
import appeng.block.misc.BlockSkyCompass;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraftforge.common.property.Properties;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import appeng.tile.misc.TileSkyCompass;
import net.minecraftforge.client.model.animation.FastTESR;

@SideOnly(Side.CLIENT)
public class SkyCompassTESR extends FastTESR<TileSkyCompass>
{
    private static BlockRendererDispatcher blockRenderer;
    
    public void renderTileEntityFast(final TileSkyCompass te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float var10, final BufferBuilder buffer) {
        if (!te.func_145830_o()) {
            return;
        }
        if (SkyCompassTESR.blockRenderer == null) {
            SkyCompassTESR.blockRenderer = Minecraft.func_71410_x().func_175602_ab();
        }
        final BlockPos pos = te.func_174877_v();
        final IBlockAccess world = (IBlockAccess)MinecraftForgeClient.getRegionRenderCache(te.func_145831_w(), pos);
        IBlockState state = world.func_180495_p(pos);
        if (state.func_177227_a().contains(Properties.StaticProperty)) {
            state = state.func_177226_a((IProperty)Properties.StaticProperty, (Comparable)false);
        }
        if (state instanceof IExtendedBlockState) {
            IExtendedBlockState exState = (IExtendedBlockState)state.func_177230_c().getExtendedState(state, world, pos);
            final IBakedModel model = SkyCompassTESR.blockRenderer.func_175023_a().func_178125_b(exState.getClean());
            exState = exState.withProperty((IUnlistedProperty)BlockSkyCompass.ROTATION, (Object)getRotation(te));
            final EnumFacing forward = (EnumFacing)exState.getValue((IUnlistedProperty)AEBaseTileBlock.FORWARD);
            EnumFacing up = (EnumFacing)exState.getValue((IUnlistedProperty)AEBaseTileBlock.UP);
            if (forward == EnumFacing.UP || forward == EnumFacing.DOWN) {
                up = EnumFacing.NORTH;
            }
            exState = exState.withProperty((IUnlistedProperty)AEBaseTileBlock.FORWARD, (Object)up).withProperty((IUnlistedProperty)AEBaseTileBlock.UP, (Object)forward);
            buffer.func_178969_c(x - pos.func_177958_n(), y - pos.func_177956_o(), z - pos.func_177952_p());
            SkyCompassTESR.blockRenderer.func_175019_b().func_178267_a(world, model, (IBlockState)exState, pos, buffer, false);
        }
    }
    
    private static float getRotation(final TileSkyCompass skyCompass) {
        float rotation;
        if (skyCompass.getForward() == EnumFacing.UP || skyCompass.getForward() == EnumFacing.DOWN) {
            rotation = SkyCompassBakedModel.getAnimatedRotation(skyCompass.func_174877_v(), false);
        }
        else {
            rotation = SkyCompassBakedModel.getAnimatedRotation(null, false);
        }
        if (skyCompass.getForward() == EnumFacing.DOWN) {
            rotation = flipidiy(rotation);
        }
        return rotation;
    }
    
    private static float flipidiy(final float rad) {
        final float x = (float)Math.cos(rad);
        final float y = (float)Math.sin(rad);
        return (float)Math.atan2(-y, x);
    }
}
