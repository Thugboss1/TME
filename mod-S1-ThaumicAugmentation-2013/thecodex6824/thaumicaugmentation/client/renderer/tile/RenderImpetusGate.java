// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import java.util.concurrent.ThreadLocalRandom;
import thecodex6824.thaumicaugmentation.client.model.MiscModels;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.BlockModelRenderer;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusGate;
import net.minecraftforge.client.model.animation.FastTESR;

public class RenderImpetusGate extends FastTESR<TileImpetusGate>
{
    protected static BlockModelRenderer renderer;
    
    public void renderTileEntityFast(final TileImpetusGate te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float partial, final BufferBuilder buffer) {
        final BlockPos pos = te.func_174877_v();
        if (te.func_145831_w().func_175687_A(pos) > 0) {
            if (RenderImpetusGate.renderer == null) {
                RenderImpetusGate.renderer = Minecraft.func_71410_x().func_175602_ab().func_175019_b();
            }
            final double oldX = buffer.field_179004_l;
            final double oldY = buffer.field_179005_m;
            final double oldZ = buffer.field_179002_n;
            buffer.func_178969_c(x - pos.func_177958_n(), y - pos.func_177956_o(), z - pos.func_177952_p());
            RenderImpetusGate.renderer.func_187493_a((IBlockAccess)te.func_145831_w(), MiscModels.getImpetusGateShieldModel(), te.func_145831_w().func_180495_p(pos), pos, buffer, false, ThreadLocalRandom.current().nextLong());
            buffer.func_178969_c(oldX, oldY, oldZ);
        }
    }
}
