// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import java.util.Random;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nullable;
import vazkii.botania.client.model.ModelHourglass;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.block.tile.TileHourglass;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileHourglass extends TileEntitySpecialRenderer<TileHourglass>
{
    final ResourceLocation texture;
    final ModelHourglass model;
    
    public RenderTileHourglass() {
        this.texture = new ResourceLocation("botania:textures/model/hourglass.png");
        this.model = new ModelHourglass();
    }
    
    public void render(@Nullable final TileHourglass hourglass, final double d0, final double d1, final double d2, final float ticks, final int digProgress, final float unused) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179137_b(d0, d1, d2);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.texture);
        final boolean hasWorld = hourglass != null && hourglass.func_145831_w() != null;
        int wtime = hasWorld ? ClientTickHandler.ticksInGame : 0;
        if (wtime != 0) {
            wtime += new Random(hourglass.func_174877_v().hashCode()).nextInt(360);
        }
        final float time = (wtime == 0) ? 0.0f : (wtime + ticks);
        final float x = 0.5f + (float)Math.cos(time * 0.05f) * 0.025f;
        final float y = 0.55f + (float)(Math.sin(time * 0.04f) + 1.0) * 0.05f;
        final float z = 0.5f + (float)Math.sin(time * 0.05f) * 0.025f;
        final ItemStack stack = hasWorld ? hourglass.getItemHandler().getStackInSlot(0) : ItemStack.field_190927_a;
        final float activeFraction = stack.func_190926_b() ? 0.0f : (hourglass.lastFraction + (hourglass.timeFraction - hourglass.lastFraction) * ticks);
        final float fract1 = stack.func_190926_b() ? 0.0f : activeFraction;
        final float fract2 = stack.func_190926_b() ? 0.0f : (1.0f - activeFraction);
        GlStateManager.func_179109_b(x, y, z);
        float rot = (hasWorld && hourglass.flip) ? 180.0f : 1.0f;
        if (hasWorld && hourglass.flipTicks > 0) {
            rot += (hourglass.flipTicks - ticks) * 45.0f;
        }
        GlStateManager.func_179114_b(rot, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        this.model.render(fract1, fract2, hasWorld && hourglass.flip, hasWorld ? hourglass.getColor() : 0);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179121_F();
    }
}
