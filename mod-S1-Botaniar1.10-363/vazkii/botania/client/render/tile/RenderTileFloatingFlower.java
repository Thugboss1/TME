// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.texture.TextureMap;
import java.util.Random;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import vazkii.botania.common.core.handler.ConfigHandler;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileFloatingFlower extends TileEntitySpecialRenderer
{
    public void func_192841_a(@Nonnull final TileEntity tile, final double d0, final double d1, final double d2, final float t, final int digProgress, final float unused) {
        if (ConfigHandler.staticFloaters) {
            return;
        }
        if (tile != null && !tile.func_145831_w().func_175668_a(tile.func_174877_v(), false)) {
            return;
        }
        final BlockRendererDispatcher brd = Minecraft.func_71410_x().func_175602_ab();
        GlStateManager.func_179094_E();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179137_b(d0, d1, d2);
        double worldTime = ClientTickHandler.ticksInGame + t;
        if (tile.func_145831_w() != null) {
            worldTime += new Random(tile.func_174877_v().hashCode()).nextInt(1000);
        }
        GlStateManager.func_179109_b(0.5f, 0.0f, 0.5f);
        GlStateManager.func_179114_b(-((float)worldTime * 0.5f), 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179137_b(-0.5, (double)((float)Math.sin(worldTime * 0.05000000074505806) * 0.1f), 0.5);
        GlStateManager.func_179114_b(4.0f * (float)Math.sin(worldTime * 0.03999999910593033), 1.0f, 0.0f, 0.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        IBlockState state = tile.func_145831_w().func_180495_p(tile.func_174877_v());
        state = state.func_177230_c().getExtendedState(state, (IBlockAccess)tile.func_145831_w(), tile.func_174877_v());
        final IBakedModel model = brd.func_175023_a().func_178126_b().func_174953_a(new ModelResourceLocation("botania:floatingSpecialFlower", "inventory"));
        brd.func_175019_b().func_178266_a(model, state, 1.0f, true);
        GlStateManager.func_179121_F();
    }
}
