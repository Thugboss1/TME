// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import thecodex6824.thaumicaugmentation.common.util.IShaderRenderingCallback;
import thecodex6824.thaumicaugmentation.client.event.RenderEventHandler;
import thecodex6824.thaumicaugmentation.common.util.ShaderType;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.client.renderer.BufferBuilder;
import thecodex6824.thaumicaugmentation.common.tile.TileObelisk;
import net.minecraftforge.client.model.animation.FastTESR;

public class RenderObelisk extends FastTESR<TileObelisk>
{
    public void renderTileEntityFast(final TileObelisk te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float partial, final BufferBuilder buffer) {
        final BlockPos pos = te.func_174877_v();
        final IBlockAccess world = (IBlockAccess)MinecraftForgeClient.getRegionRenderCache(te.func_145831_w(), pos);
        IBlockState state = world.func_180495_p(pos).func_185899_b(world, pos);
        final IBakedModel blockModel = Minecraft.func_71410_x().func_175602_ab().func_184389_a(state);
        state = state.func_177230_c().getExtendedState(state, world, pos);
        final double oldX = buffer.field_179004_l;
        final double oldY = buffer.field_179005_m;
        final double oldZ = buffer.field_179002_n;
        final double offset = (Minecraft.func_71410_x().func_147113_T() && Minecraft.func_71410_x().func_71356_B()) ? 0.0 : partialTicks;
        buffer.func_178969_c(x - pos.func_177958_n(), y - pos.func_177956_o() + Math.sin((Minecraft.func_71410_x().field_71439_g.field_70173_aa + offset) / 20.0) / 4.0, z - pos.func_177952_p());
        Minecraft.func_71410_x().func_175602_ab().func_175019_b().func_178267_a(world, blockModel, state, pos, buffer, true);
        buffer.func_178969_c(oldX, oldY, oldZ);
        RenderEventHandler.onRenderShaderTile(ShaderType.RIFT, te);
    }
}
