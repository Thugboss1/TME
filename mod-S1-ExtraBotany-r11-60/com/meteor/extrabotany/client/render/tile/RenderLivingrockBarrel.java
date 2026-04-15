// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import vazkii.botania.client.core.proxy.ClientProxy;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import com.meteor.extrabotany.common.block.ModBlocks;
import javax.annotation.Nonnull;
import com.meteor.extrabotany.common.block.tile.TileLivingrockBarrel;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderLivingrockBarrel extends TileEntitySpecialRenderer<TileLivingrockBarrel>
{
    public void render(@Nonnull final TileLivingrockBarrel pool, final double d0, final double d1, final double d2, final float f, final int digProgress, final float unused) {
        if (pool != null && (!pool.func_145831_w().func_175668_a(pool.func_174877_v(), false) || pool.func_145831_w().func_180495_p(pool.func_174877_v()).func_177230_c() != ModBlocks.elfjar)) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179091_B();
        final float a = 1.0f;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, a);
        if (pool == null) {
            GlStateManager.func_179109_b(0.0f, 0.0f, -1.0f);
        }
        else {
            GlStateManager.func_179137_b(d0, d1, d2);
        }
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        final int color = 16777215;
        GlStateManager.func_179109_b(0.5f, 1.5f, 0.5f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, a);
        GlStateManager.func_179091_B();
        final int mana = (pool.fluidTank.getFluid() == null) ? 0 : pool.fluidTank.getFluidAmount();
        final float actual = (float)(mana - Math.floorMod(mana, 1000));
        final float cap = 16000.0f;
        final float waterLevel = mana / cap * 0.76f;
        float s = 0.0625f;
        final float v = 0.125f;
        final float w = -v * 3.5f;
        if (waterLevel > 0.0f && pool.fluidTank.getFluid() != null) {
            s = 0.0546875f;
            GlStateManager.func_179094_E();
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179118_c();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, a);
            GlStateManager.func_179109_b(w, -1.0f - (0.38f - waterLevel), w);
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179152_a(s, s, s);
            this.renderIcon(0, 0, getFluidTexture(pool.fluidTank.getFluid().getFluid()), 16, 16, 240);
            GlStateManager.func_179141_d();
            GlStateManager.func_179084_k();
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179121_F();
    }
    
    public static TextureAtlasSprite getFluidTexture(final Fluid fluid) {
        final ResourceLocation textureLocation = fluid.getStill();
        return getTextureAtlasLocation(textureLocation);
    }
    
    public static TextureAtlasSprite getTextureAtlasLocation(final ResourceLocation textureLocation) {
        return Minecraft.func_71410_x().func_147117_R().func_110572_b(textureLocation.toString());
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
