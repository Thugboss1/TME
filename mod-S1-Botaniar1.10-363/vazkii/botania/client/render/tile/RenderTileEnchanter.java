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
import net.minecraft.client.renderer.OpenGlHelper;
import vazkii.botania.client.core.helper.ShaderHelper;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.client.core.handler.ClientTickHandler;
import javax.annotation.Nonnull;
import net.minecraft.entity.item.EntityItem;
import vazkii.botania.common.block.tile.TileEnchanter;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileEnchanter extends TileEntitySpecialRenderer<TileEnchanter>
{
    private EntityItem item;
    
    public void render(@Nonnull final TileEnchanter enchanter, final double d0, final double d1, final double d2, final float f, final int digProgress, final float unused) {
        float alphaMod = 0.0f;
        if (enchanter.stage == TileEnchanter.State.GATHER_MANA) {
            alphaMod = Math.min(20, enchanter.stageTicks) / 20.0f;
        }
        else if (enchanter.stage == TileEnchanter.State.RESET) {
            alphaMod = (20 - enchanter.stageTicks) / 20.0f;
        }
        else if (enchanter.stage == TileEnchanter.State.DO_ENCHANT) {
            alphaMod = 1.0f;
        }
        if (!enchanter.itemToEnchant.func_190926_b()) {
            if (this.item == null) {
                this.item = new EntityItem(enchanter.func_145831_w(), (double)enchanter.func_174877_v().func_177958_n(), (double)(enchanter.func_174877_v().func_177956_o() + 1), (double)enchanter.func_174877_v().func_177952_p(), enchanter.itemToEnchant);
            }
            this.item.field_70292_b = ClientTickHandler.ticksInGame;
            this.item.func_92058_a(enchanter.itemToEnchant);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179109_b(0.5f, 1.25f, 0.5f);
            Minecraft.func_71410_x().func_175598_ae().field_78729_o.get(EntityItem.class).func_76986_a((Entity)this.item, d0, d1, d2, 1.0f, f);
            GlStateManager.func_179109_b(-0.5f, -1.25f, -0.5f);
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(d0, d1, d2);
        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179109_b(-2.0f, -2.0f, -0.001f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179118_c();
        final float alpha = (float)((Math.sin((ClientTickHandler.ticksInGame + f) / 8.0) + 1.0) / 5.0 + 0.4) * alphaMod;
        if (alpha > 0.0f) {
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
            if (enchanter.stage == TileEnchanter.State.DO_ENCHANT || enchanter.stage == TileEnchanter.State.RESET) {
                final int ticks = enchanter.stageTicks + enchanter.stage3EndTicks;
                final int angle = ticks * 2;
                final float yTranslation = Math.min(20, ticks) / 20.0f * 1.15f;
                final float scale = (ticks < 10) ? 1.0f : (1.0f - Math.min(20, ticks - 10) / 20.0f * 0.75f);
                GlStateManager.func_179109_b(2.5f, 2.5f, -yTranslation);
                GlStateManager.func_179152_a(scale, scale, 1.0f);
                GlStateManager.func_179114_b((float)angle, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(-2.5f, -2.5f, 0.0f);
            }
            ShaderHelper.useShader(ShaderHelper.enchanterRune);
            this.renderIcon(0, 0, MiscellaneousIcons.INSTANCE.enchanterOverlay, 5, 5, 240);
            ShaderHelper.releaseShader();
        }
        GlStateManager.func_179141_d();
        GlStateManager.func_179084_k();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179121_F();
    }
    
    private void renderIcon(final int par1, final int par2, final TextureAtlasSprite par3Icon, final int par4, final int par5, final int brightness) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        tessellator.func_178180_c().func_181668_a(7, ClientProxy.POSITION_TEX_LMAP);
        tessellator.func_178180_c().func_181662_b((double)(par1 + 0), (double)(par2 + par5), 0.0).func_187315_a((double)par3Icon.func_94209_e(), (double)par3Icon.func_94210_h()).func_187314_a(brightness, brightness).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(par1 + par4), (double)(par2 + par5), 0.0).func_187315_a((double)par3Icon.func_94212_f(), (double)par3Icon.func_94210_h()).func_187314_a(brightness, brightness).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(par1 + par4), (double)(par2 + 0), 0.0).func_187315_a((double)par3Icon.func_94212_f(), (double)par3Icon.func_94206_g()).func_187314_a(brightness, brightness).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(par1 + 0), (double)(par2 + 0), 0.0).func_187315_a((double)par3Icon.func_94209_e(), (double)par3Icon.func_94206_g()).func_187314_a(brightness, brightness).func_181675_d();
        tessellator.func_78381_a();
    }
}
