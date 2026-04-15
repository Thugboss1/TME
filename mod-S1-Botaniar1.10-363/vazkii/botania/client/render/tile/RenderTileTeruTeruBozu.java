// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import java.util.Random;
import vazkii.botania.common.Botania;
import vazkii.botania.client.core.proxy.ClientProxy;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nullable;
import vazkii.botania.client.model.ModelTeruTeruBozu;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.block.tile.TileTeruTeruBozu;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileTeruTeruBozu extends TileEntitySpecialRenderer<TileTeruTeruBozu>
{
    private static final ResourceLocation texture;
    private static final ResourceLocation textureHalloween;
    final ModelTeruTeruBozu model;
    
    public RenderTileTeruTeruBozu() {
        this.model = new ModelTeruTeruBozu();
    }
    
    public void render(@Nullable final TileTeruTeruBozu tileentity, final double d0, final double d1, final double d2, final float f, final int digProgress, final float unused) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179137_b(d0, d1, d2);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(ClientProxy.dootDoot ? RenderTileTeruTeruBozu.textureHalloween : RenderTileTeruTeruBozu.texture);
        GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
        double time = Botania.proxy.getWorldElapsedTicks() + f;
        final boolean hasWorld = tileentity != null && tileentity.func_145831_w() != null;
        if (hasWorld) {
            time += new Random(tileentity.func_174877_v().hashCode()).nextInt(1000);
        }
        GlStateManager.func_179109_b(0.5f, -1.25f + (hasWorld ? ((float)Math.sin(time * 0.009999999776482582) * 0.05f) : 0.0f), -0.5f);
        if (hasWorld) {
            GlStateManager.func_179114_b((float)(time * 0.3), 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(4.0f * (float)Math.sin(time * 0.05000000074505806), 0.0f, 0.0f, 1.0f);
            final float s = 0.75f;
            GlStateManager.func_179152_a(s, s, s);
        }
        this.model.render();
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        GlStateManager.func_179091_B();
        GlStateManager.func_179089_o();
        GlStateManager.func_179121_F();
    }
    
    static {
        texture = new ResourceLocation("botania:textures/model/teruTeruBozu.png");
        textureHalloween = new ResourceLocation("botania:textures/model/teruTeruBozu_halloween.png");
    }
}
