// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import java.util.Random;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import vazkii.botania.common.block.tile.TileAnimatedTorch;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileAnimatedTorch extends TileEntitySpecialRenderer<TileAnimatedTorch>
{
    public void render(final TileAnimatedTorch te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float unused) {
        final Minecraft mc = Minecraft.func_71410_x();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        final boolean hasWorld = te != null && te.func_145831_w() != null;
        int wtime = hasWorld ? ClientTickHandler.ticksInGame : 0;
        if (wtime != 0) {
            wtime += new Random(te.func_174877_v().hashCode()).nextInt(360);
        }
        final float time = (wtime == 0) ? 0.0f : (wtime + partialTicks);
        final float xt = 0.5f + (float)Math.cos(time * 0.05f) * 0.025f;
        final float yt = 0.1f + (float)(Math.sin(time * 0.04f) + 1.0) * 0.05f;
        final float zt = 0.5f + (float)Math.sin(time * 0.05f) * 0.025f;
        GlStateManager.func_179109_b(xt, yt, zt);
        GlStateManager.func_179152_a(2.0f, 2.0f, 2.0f);
        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
        float rotation = (float)te.rotation;
        if (te.rotating) {
            rotation += (float)(te.anglePerTick * partialTicks);
        }
        GlStateManager.func_179114_b(rotation, 0.0f, 0.0f, 1.0f);
        mc.func_175599_af().func_181564_a(new ItemStack(Blocks.field_150429_aA), ItemCameraTransforms.TransformType.GROUND);
        GlStateManager.func_179121_F();
    }
}
