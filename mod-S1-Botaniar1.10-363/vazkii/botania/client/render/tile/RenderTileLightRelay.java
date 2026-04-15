// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import java.util.HashMap;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.client.core.proxy.ClientProxy;
import vazkii.botania.client.core.helper.ShaderHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.Tessellator;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import net.minecraft.client.Minecraft;
import vazkii.botania.common.block.ModBlocks;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import vazkii.botania.api.state.enums.LuminizerVariant;
import java.util.Map;
import vazkii.botania.common.block.tile.TileLightRelay;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileLightRelay extends TileEntitySpecialRenderer<TileLightRelay>
{
    private static Map<LuminizerVariant, TextureAtlasSprite> sprites;
    
    public void render(@Nonnull final TileLightRelay tile, final double x, final double y, final double z, final float pticks, final int digProgress, final float unused) {
        if (!tile.func_145831_w().func_175668_a(tile.func_174877_v(), false) || tile.func_145831_w().func_180495_p(tile.func_174877_v()).func_177230_c() != ModBlocks.lightRelay) {
            return;
        }
        final Minecraft mc = Minecraft.func_71410_x();
        if (RenderTileLightRelay.sprites.isEmpty()) {
            RenderTileLightRelay.sprites.put(LuminizerVariant.DEFAULT, MiscellaneousIcons.INSTANCE.lightRelayWorldIcon);
            RenderTileLightRelay.sprites.put(LuminizerVariant.DETECTOR, MiscellaneousIcons.INSTANCE.lightRelayWorldIconRed);
            RenderTileLightRelay.sprites.put(LuminizerVariant.FORK, MiscellaneousIcons.INSTANCE.lightRelayWorldIconGreen);
            RenderTileLightRelay.sprites.put(LuminizerVariant.TOGGLE, MiscellaneousIcons.INSTANCE.lightRelayWorldIconPurple);
        }
        final TextureAtlasSprite iicon = RenderTileLightRelay.sprites.get(tile.func_145831_w().func_180495_p(tile.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.LUMINIZER_VARIANT));
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.3, z + 0.5);
        GlStateManager.func_179091_B();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179092_a(516, 0.05f);
        final double time = ClientTickHandler.ticksInGame + pticks;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final float scale = 0.75f;
        GlStateManager.func_179152_a(scale, scale, scale);
        final Tessellator tessellator = Tessellator.func_178181_a();
        GlStateManager.func_179094_E();
        final float r = 180.0f - mc.func_175598_ae().field_78735_i;
        GlStateManager.func_179114_b(r, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-mc.func_175598_ae().field_78732_j, 1.0f, 0.0f, 0.0f);
        final float off = 0.25f;
        GlStateManager.func_179109_b(0.0f, off, 0.0f);
        GlStateManager.func_179114_b((float)time, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179109_b(0.0f, -off, 0.0f);
        mc.field_71446_o.func_110577_a(TextureMap.field_110575_b);
        ShaderHelper.useShader(ShaderHelper.halo);
        this.renderIcon(tessellator, iicon);
        ShaderHelper.releaseShader();
        GlStateManager.func_179121_F();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179084_k();
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
    }
    
    private void renderIcon(final Tessellator tess, final TextureAtlasSprite icon) {
        float f = icon.func_94209_e();
        float f2 = icon.func_94212_f();
        float f3 = icon.func_94206_g();
        float f4 = icon.func_94210_h();
        final float size = f2 - f;
        final float pad = size / 8.0f;
        f += pad;
        f2 -= pad;
        f3 += pad;
        f4 -= pad;
        final float f5 = 1.0f;
        final float f6 = 0.5f;
        final float f7 = 0.25f;
        tess.func_178180_c().func_181668_a(7, ClientProxy.POSITION_TEX_LMAP_NORMAL);
        tess.func_178180_c().func_181662_b((double)(0.0f - f6), (double)(0.0f - f7), 0.0).func_187315_a((double)f, (double)f4).func_187314_a(240, 240).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        tess.func_178180_c().func_181662_b((double)(f5 - f6), (double)(0.0f - f7), 0.0).func_187315_a((double)f2, (double)f4).func_187314_a(240, 240).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        tess.func_178180_c().func_181662_b((double)(f5 - f6), (double)(f5 - f7), 0.0).func_187315_a((double)f2, (double)f3).func_187314_a(240, 240).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        tess.func_178180_c().func_181662_b((double)(0.0f - f6), (double)(f5 - f7), 0.0).func_187315_a((double)f, (double)f3).func_187314_a(240, 240).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
        tess.func_78381_a();
    }
    
    static {
        RenderTileLightRelay.sprites = new HashMap<LuminizerVariant, TextureAtlasSprite>();
    }
}
