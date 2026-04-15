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
import net.minecraft.client.renderer.OpenGlHelper;
import vazkii.botania.client.core.helper.ShaderHelper;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import vazkii.botania.common.block.tile.TileTerraPlate;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileTerraPlate extends TileEntitySpecialRenderer<TileTerraPlate>
{
    public void render(@Nonnull final TileTerraPlate plate, final double d0, final double d1, final double d2, final float f, final int digProgress, final float unused) {
        final float max = 50000.0f;
        final float alphaMod = Math.min(max, (float)plate.getCurrentMana()) / max;
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(d0, d1, d2);
        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179109_b(0.0f, 0.0f, -0.1885f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179118_c();
        final float alpha = (float)((Math.sin((ClientTickHandler.ticksInGame + f) / 8.0) + 1.0) / 5.0 + 0.6) * alphaMod;
        if (ShaderHelper.useShaders()) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, alpha);
        }
        else {
            final int light = 15728880;
            final int lightmapX = light % 65536;
            final int lightmapY = light / 65536;
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)lightmapX, (float)lightmapY);
            GlStateManager.func_179131_c(0.6f + (float)((Math.cos((ClientTickHandler.ticksInGame + f) / 6.0) + 1.0) / 5.0), 0.1f, 0.9f, alpha);
        }
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        ShaderHelper.useShader(ShaderHelper.terraPlateRune);
        this.renderIcon(0, 0, MiscellaneousIcons.INSTANCE.terraPlateOverlay, 1, 1, 240);
        ShaderHelper.releaseShader();
        GlStateManager.func_179141_d();
        GlStateManager.func_179084_k();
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
