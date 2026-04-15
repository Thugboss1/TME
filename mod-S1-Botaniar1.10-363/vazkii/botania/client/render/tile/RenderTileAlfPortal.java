// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import vazkii.botania.client.core.proxy.ClientProxy;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.api.state.enums.AlfPortalState;
import vazkii.botania.common.block.ModBlocks;
import javax.annotation.Nonnull;
import vazkii.botania.common.block.tile.TileAlfPortal;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileAlfPortal extends TileEntitySpecialRenderer<TileAlfPortal>
{
    public void render(@Nonnull final TileAlfPortal portal, final double d0, final double d1, final double d2, final float f, final int digProgress, final float unused) {
        if (!portal.func_145831_w().func_175668_a(portal.func_174877_v(), false) || portal.func_145831_w().func_180495_p(portal.func_174877_v()).func_177230_c() != ModBlocks.alfPortal) {
            return;
        }
        final AlfPortalState state = (AlfPortalState)portal.func_145831_w().func_180495_p(portal.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.ALFPORTAL_STATE);
        if (state == AlfPortalState.OFF) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(d0, d1, d2);
        GlStateManager.func_179109_b(-1.0f, 1.0f, 0.25f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179118_c();
        GlStateManager.func_179089_o();
        final float alpha = (float)Math.min(1.0, (Math.sin((ClientTickHandler.ticksInGame + f) / 8.0) + 1.0) / 7.0 + 0.6) * (Math.min(60, portal.ticksOpen) / 60.0f) * 0.5f;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, alpha);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        if (state == AlfPortalState.ON_X) {
            GlStateManager.func_179109_b(1.25f, 0.0f, 1.75f);
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        }
        GlStateManager.func_179129_p();
        GlStateManager.func_179140_f();
        this.renderIcon(0, 0, MiscellaneousIcons.INSTANCE.alfPortalTex, 3, 3, 240);
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179109_b(0.0f, 0.0f, 0.5f);
        this.renderIcon(0, 0, MiscellaneousIcons.INSTANCE.alfPortalTex, 3, 3, 240);
        GlStateManager.func_179089_o();
        GlStateManager.func_179141_d();
        GlStateManager.func_179084_k();
        GlStateManager.func_179145_e();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179121_F();
    }
    
    public void renderIcon(final int par1, final int par2, final TextureAtlasSprite par3Icon, final int par4, final int par5, final int brightness) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        tessellator.func_178180_c().func_181668_a(7, ClientProxy.POSITION_TEX_LMAP);
        tessellator.func_178180_c().func_181662_b((double)(par1 + 0), (double)(par2 + par5), 0.0).func_187315_a((double)par3Icon.func_94209_e(), (double)par3Icon.func_94210_h()).func_187314_a(brightness, brightness).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(par1 + par4), (double)(par2 + par5), 0.0).func_187315_a((double)par3Icon.func_94212_f(), (double)par3Icon.func_94210_h()).func_187314_a(brightness, brightness).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(par1 + par4), (double)(par2 + 0), 0.0).func_187315_a((double)par3Icon.func_94212_f(), (double)par3Icon.func_94206_g()).func_187314_a(brightness, brightness).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(par1 + 0), (double)(par2 + 0), 0.0).func_187315_a((double)par3Icon.func_94209_e(), (double)par3Icon.func_94206_g()).func_187314_a(brightness, brightness).func_181675_d();
        tessellator.func_78381_a();
    }
}
