// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import com.meteor.extrabotany.common.block.tile.TileCocoonDesire;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderCocoonDesire extends TileEntitySpecialRenderer<TileCocoonDesire>
{
    public void render(@Nonnull final TileCocoonDesire cocoon, final double x, final double y, final double z, final float f, final int digProgress, final float unused) {
        float rot = 0.0f;
        final float modval = 60.0f - cocoon.timeExisted / 1200.0f * 30.0f;
        if (cocoon.timeExisted % modval < 10.0f) {
            final float mod = (cocoon.timeExisted + f) % modval;
            final float v = mod / 5.0f * 3.1415927f * 2.0f;
            rot = (float)Math.sin(v) * (float)Math.log(cocoon.timeExisted + f);
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179137_b(x, y, z + 1.0);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179109_b(0.5f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(rot, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179109_b(-0.5f, 0.0f, 0.0f);
        final IBlockState state = cocoon.func_145831_w().func_180495_p(cocoon.func_174877_v());
        final IBakedModel model = Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178125_b(state);
        Minecraft.func_71410_x().func_175602_ab().func_175019_b().func_178266_a(model, state, 1.0f, false);
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        GlStateManager.func_179091_B();
        GlStateManager.func_179121_F();
    }
}
