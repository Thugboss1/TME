// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.common.block.ModBlocks;
import javax.annotation.Nullable;
import vazkii.botania.client.model.ModelBellows;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.block.tile.mana.TileBellows;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileBellows extends TileEntitySpecialRenderer<TileBellows>
{
    private static final float[] ROTATIONS;
    private static final ResourceLocation texture;
    private static final ModelBellows model;
    
    public void render(@Nullable final TileBellows bellows, final double d0, final double d1, final double d2, final float f, final int digProgress, final float unused) {
        if (bellows != null && (!bellows.func_145831_w().func_175668_a(bellows.func_174877_v(), false) || bellows.func_145831_w().func_180495_p(bellows.func_174877_v()).func_177230_c() != ModBlocks.bellows)) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179137_b(d0, d1, d2);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(RenderTileBellows.texture);
        final int meta = (bellows != null && bellows.func_145831_w() != null) ? bellows.func_145832_p() : 0;
        GlStateManager.func_179109_b(0.5f, 1.5f, 0.5f);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179114_b(RenderTileBellows.ROTATIONS[Math.max(Math.min(RenderTileBellows.ROTATIONS.length, meta - 2), 0)], 0.0f, 1.0f, 0.0f);
        RenderTileBellows.model.render(Math.max(0.1f, 1.0f - ((bellows == null) ? 0.0f : (bellows.movePos + bellows.moving * f + 0.1f))));
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179091_B();
        GlStateManager.func_179121_F();
    }
    
    static {
        ROTATIONS = new float[] { 180.0f, 0.0f, 90.0f, 270.0f };
        texture = new ResourceLocation("botania:textures/model/bellows.png");
        model = new ModelBellows();
    }
}
