// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import vazkii.botania.client.core.helper.RenderHelper;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nullable;
import net.minecraft.client.model.ModelEnderCrystal;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.block.tile.corporea.TileCorporeaIndex;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileCorporeaIndex extends TileEntitySpecialRenderer<TileCorporeaIndex>
{
    private static final ResourceLocation texture;
    final ModelEnderCrystal crystal;
    public static boolean move;
    
    public RenderTileCorporeaIndex() {
        this.crystal = new ModelEnderCrystal(0.0f, false);
    }
    
    public void render(@Nullable final TileCorporeaIndex index, final double x, final double y, final double z, final float partticks, final int digProgress, final float unused) {
        RenderTileCorporeaIndex.move = (index != null);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y, z + 0.5);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(RenderTileCorporeaIndex.texture);
        final float translation = RenderTileCorporeaIndex.move ? ((float)((Math.cos((index.ticksWithCloseby + (index.hasCloseby ? partticks : 0.0f)) / 10.0f) * 0.5 + 0.5) * 0.25)) : 0.0f;
        final float rotation = RenderTileCorporeaIndex.move ? (index.ticks * 2 + partticks) : 0.0f;
        final float scale = 0.6f;
        GlStateManager.func_179152_a(scale, scale, scale);
        this.crystal.func_78088_a((Entity)null, 0.0f, rotation, translation, 0.0f, 0.0f, 0.0625f);
        GlStateManager.func_179152_a(1.0f / scale, 1.0f / scale, 1.0f / scale);
        if (index != null && index.closeby > 0.0f) {
            final float starScale = 0.02f;
            final float starRadius = 2.5f * index.closeby + ((index.closeby == 1.0f) ? 0.0f : (index.hasCloseby ? partticks : (-partticks))) * 0.2f;
            double rads = (index.ticksWithCloseby + partticks) * 2.0f * 3.141592653589793 / 180.0;
            double starX = Math.cos(rads) * starRadius;
            double starZ = Math.sin(rads) * starRadius;
            final int color = 16711935;
            final int seed = index.func_174877_v().func_177958_n() ^ index.func_174877_v().func_177956_o() ^ index.func_174877_v().func_177952_p();
            GlStateManager.func_179137_b(starX, 0.3, starZ);
            RenderHelper.renderStar(color, starScale, starScale, starScale, seed);
            GlStateManager.func_179137_b(-starX * 2.0, 0.0, -starZ * 2.0);
            RenderHelper.renderStar(color, starScale, starScale, starScale, seed);
            GlStateManager.func_179137_b(starX, 0.0, starZ);
            rads = -rads;
            starX = Math.cos(rads) * starRadius;
            starZ = Math.sin(rads) * starRadius;
            GlStateManager.func_179137_b(starX, 0.0, starZ);
            RenderHelper.renderStar(color, starScale, starScale, starScale, seed);
            GlStateManager.func_179137_b(-starX * 2.0, 0.0, -starZ * 2.0);
            RenderHelper.renderStar(color, starScale, starScale, starScale, seed);
            GlStateManager.func_179137_b(starX, 0.0, starZ);
        }
        GlStateManager.func_179121_F();
    }
    
    static {
        texture = new ResourceLocation("botania:textures/model/corporea_index.png");
        RenderTileCorporeaIndex.move = true;
    }
}
