// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.renderer;

import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.IImageBuffer;
import noppes.npcs.client.ImageDownloadAlt;
import java.util.Map;
import java.io.File;
import java.security.MessageDigest;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.entity.EntityCustomNpc;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.gui.FontRenderer;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import noppes.npcs.entity.EntityNPCInterface;

public class RenderNPCInterface<T extends EntityNPCInterface> extends RenderLiving<T>
{
    public static int LastTextureTick;
    
    public RenderNPCInterface(final ModelBase model, final float f) {
        super(Minecraft.func_71410_x().func_175598_ae(), model, f);
    }
    
    public void renderName(final T npc, final double d, final double d1, final double d2) {
        if (npc == null || !this.func_177070_b((EntityLiving)npc) || this.field_76990_c.field_78734_h == null) {
            return;
        }
        final double d3 = npc.func_70068_e(this.field_76990_c.field_78734_h);
        if (d3 > 512.0) {
            return;
        }
        if (npc.messages != null) {
            final float height = npc.baseHeight / 5.0f * npc.display.getSize();
            final float offset = npc.field_70131_O * (1.2f + (npc.display.showName() ? (npc.display.getTitle().isEmpty() ? 0.15f : 0.25f) : 0.0f));
            npc.messages.renderMessages(d, d1 + offset, d2, 0.666667f * height, npc.isInRange(this.field_76990_c.field_78734_h, 4.0));
        }
        final float scale = npc.baseHeight / 5.0f * npc.display.getSize();
        if (npc.display.showName()) {
            this.renderLivingLabel(npc, (float)d, (float)d1 + npc.field_70131_O - 0.06f * scale, (float)d2, 64, npc.func_70005_c_(), npc.display.getTitle());
        }
    }
    
    public void func_76979_b(final Entity par1Entity, final double par2, final double par4, final double par6, final float par8, final float par9) {
        final EntityNPCInterface npc = (EntityNPCInterface)par1Entity;
        this.field_76989_e = npc.field_70130_N;
        if (!npc.isKilled()) {
            super.func_76979_b(par1Entity, par2, par4, par6, par8, par9);
        }
    }
    
    protected void renderLivingLabel(final EntityNPCInterface npc, final float d, final float d1, final float d2, final int i, final String name, String title) {
        final FontRenderer fontrenderer = this.func_76983_a();
        final float f1 = npc.baseHeight / 5.0f * npc.display.getSize();
        final float f2 = 0.01666667f * f1;
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(d, d1, d2);
        GL11.glNormal3f(0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-this.field_76990_c.field_78735_i, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(this.field_76990_c.field_78732_j, 1.0f, 0.0f, 0.0f);
        final float height = f1 / 6.5f * 2.0f;
        final int color = npc.getFaction().color;
        GlStateManager.func_179140_f();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179109_b(0.0f, height, 0.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        if (!title.isEmpty()) {
            title = "<" + title + ">";
            final float f3 = 0.01666667f * f1 * 0.6f;
            GlStateManager.func_179109_b(0.0f, -f1 / 6.5f * 0.4f, 0.0f);
            GlStateManager.func_179152_a(-f3, -f3, f3);
            fontrenderer.func_78276_b(title, -fontrenderer.func_78256_a(title) / 2, 0, color);
            GlStateManager.func_179152_a(1.0f / -f3, 1.0f / -f3, 1.0f / f3);
            GlStateManager.func_179109_b(0.0f, f1 / 6.5f * 0.85f, 0.0f);
        }
        GlStateManager.func_179152_a(-f2, -f2, f2);
        if (npc.isInRange(this.field_76990_c.field_78734_h, 4.0)) {
            GlStateManager.func_179097_i();
            fontrenderer.func_78276_b(name, -fontrenderer.func_78256_a(name) / 2, 0, color + 1426063360);
            GlStateManager.func_179126_j();
        }
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        fontrenderer.func_78276_b(name, -fontrenderer.func_78256_a(name) / 2, 0, color);
        GlStateManager.func_179145_e();
        GlStateManager.func_179084_k();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179121_F();
    }
    
    protected void renderColor(final EntityNPCInterface npc) {
        if (npc.field_70737_aN <= 0 && npc.field_70725_aQ <= 0) {
            final float red = (npc.display.getTint() >> 16 & 0xFF) / 255.0f;
            final float green = (npc.display.getTint() >> 8 & 0xFF) / 255.0f;
            final float blue = (npc.display.getTint() & 0xFF) / 255.0f;
            GlStateManager.func_179131_c(red, green, blue, 1.0f);
        }
    }
    
    private void renderLiving(final T npc, final double d, final double d1, final double d2, final float xoffset, final float yoffset, final float zoffset) {
    }
    
    protected void applyRotations(final T npc, final float f, final float f1, final float f2) {
        if (npc.func_70089_S() && npc.func_70608_bn()) {
            GlStateManager.func_179114_b((float)npc.ais.orientation, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(this.func_77037_a((EntityLivingBase)npc), 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179114_b(270.0f, 0.0f, 1.0f, 0.0f);
        }
        else if (npc.func_70089_S() && npc.currentAnimation == 7) {
            GlStateManager.func_179114_b(270.0f - f1, 0.0f, 1.0f, 0.0f);
            final float scale = ((EntityCustomNpc)npc).display.getSize() / 5.0f;
            GlStateManager.func_179109_b(-scale + ((EntityCustomNpc)npc).modelData.getLegsY() * scale, 0.14f, 0.0f);
            GlStateManager.func_179114_b(270.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179114_b(270.0f, 0.0f, 1.0f, 0.0f);
        }
        else {
            super.func_77043_a((EntityLivingBase)npc, f, f1, f2);
        }
    }
    
    protected void preRenderCallback(final T npc, final float f) {
        this.renderColor(npc);
        final int size = npc.display.getSize();
        GlStateManager.func_179152_a(npc.scaleX / 5.0f * size, npc.scaleY / 5.0f * size, npc.scaleZ / 5.0f * size);
    }
    
    public void doRender(final T npc, final double d, final double d1, final double d2, final float f, final float f1) {
        if (npc.isKilled() && npc.stats.hideKilledBody && npc.field_70725_aQ > 20) {
            return;
        }
        if ((npc.display.getBossbar() != 1 && (npc.display.getBossbar() != 2 || !npc.isAttacking())) || npc.isKilled() || npc.field_70725_aQ > 20 || npc.canSee((Entity)Minecraft.func_71410_x().field_71439_g)) {}
        if (npc.ais.getStandingType() == 3 && !npc.isWalking() && !npc.isInteracting()) {
            final float n = (float)npc.ais.orientation;
            npc.field_70761_aq = n;
            npc.field_70760_ar = n;
        }
        super.func_76986_a((EntityLiving)npc, d, d1, d2, f, f1);
    }
    
    protected void renderModel(final T npc, final float par2, final float par3, final float par4, final float par5, final float par6, final float par7) {
        super.func_77036_a((EntityLivingBase)npc, par2, par3, par4, par5, par6, par7);
        if (!npc.display.getOverlayTexture().isEmpty()) {
            GlStateManager.func_179143_c(515);
            if (npc.textureGlowLocation == null) {
                npc.textureGlowLocation = new ResourceLocation(npc.display.getOverlayTexture());
            }
            this.func_110776_a(npc.textureGlowLocation);
            final float f1 = 1.0f;
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(1, 1);
            GlStateManager.func_179140_f();
            if (npc.func_82150_aj()) {
                GlStateManager.func_179132_a(false);
            }
            else {
                GlStateManager.func_179132_a(true);
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(1.001f, 1.001f, 1.001f);
            this.field_77045_g.func_78088_a((Entity)npc, par2, par3, par4, par5, par6, par7);
            GlStateManager.func_179121_F();
            GlStateManager.func_179145_e();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, f1);
            GlStateManager.func_179143_c(515);
            GlStateManager.func_179084_k();
        }
    }
    
    protected float handleRotationFloat(final T npc, final float par2) {
        if (npc.isKilled() || !npc.display.getHasLivingAnimation()) {
            return 0.0f;
        }
        return super.func_77044_a((EntityLivingBase)npc, par2);
    }
    
    protected void renderLivingAt(final T npc, final double d, final double d1, final double d2) {
        this.field_76989_e = npc.display.getSize() / 10.0f;
        float xOffset = 0.0f;
        float yOffset = (npc.currentAnimation == 0) ? (npc.ais.bodyOffsetY / 10.0f - 0.5f) : 0.0f;
        float zOffset = 0.0f;
        if (npc.func_70089_S()) {
            if (npc.func_70608_bn()) {
                xOffset = (float)(-Math.cos(Math.toRadians(180 - npc.ais.orientation)));
                zOffset = (float)(-Math.sin(Math.toRadians(npc.ais.orientation)));
                yOffset += 0.14f;
            }
            else if (npc.currentAnimation == 1 || npc.func_184218_aH()) {
                yOffset -= 0.5f - ((EntityCustomNpc)npc).modelData.getLegsY() * 0.8f;
            }
        }
        xOffset = xOffset / 5.0f * npc.display.getSize();
        yOffset = yOffset / 5.0f * npc.display.getSize();
        zOffset = zOffset / 5.0f * npc.display.getSize();
        super.func_77039_a((EntityLivingBase)npc, d + xOffset, d1 + yOffset, d2 + zOffset);
    }
    
    public ResourceLocation getEntityTexture(final T npc) {
        if (npc.textureLocation == null) {
            if (npc.display.skinType == 0) {
                npc.textureLocation = new ResourceLocation(npc.display.getSkinTexture());
            }
            else {
                if (RenderNPCInterface.LastTextureTick < 5) {
                    return DefaultPlayerSkin.func_177335_a();
                }
                if (npc.display.skinType == 1 && npc.display.playerProfile != null) {
                    final Minecraft minecraft = Minecraft.func_71410_x();
                    final Map map = minecraft.func_152342_ad().func_152788_a(npc.display.playerProfile);
                    if (map.containsKey(MinecraftProfileTexture.Type.SKIN)) {
                        npc.textureLocation = minecraft.func_152342_ad().func_152792_a((MinecraftProfileTexture)map.get(MinecraftProfileTexture.Type.SKIN), MinecraftProfileTexture.Type.SKIN);
                    }
                }
                else if (npc.display.skinType == 2) {
                    try {
                        final MessageDigest digest = MessageDigest.getInstance("MD5");
                        final byte[] hash = digest.digest(npc.display.getSkinUrl().getBytes("UTF-8"));
                        final StringBuilder sb = new StringBuilder(2 * hash.length);
                        for (final byte b : hash) {
                            sb.append(String.format("%02x", b & 0xFF));
                        }
                        this.loadSkin(null, npc.textureLocation = new ResourceLocation("skins/" + sb.toString()), npc.display.getSkinUrl());
                    }
                    catch (final Exception ex) {}
                }
            }
        }
        if (npc.textureLocation == null) {
            return DefaultPlayerSkin.func_177335_a();
        }
        return npc.textureLocation;
    }
    
    private void loadSkin(final File file, final ResourceLocation resource, final String par1Str) {
        final TextureManager texturemanager = Minecraft.func_71410_x().func_110434_K();
        if (texturemanager.func_110581_b(resource) != null) {
            return;
        }
        final ITextureObject object = (ITextureObject)new ImageDownloadAlt(file, par1Str, DefaultPlayerSkin.func_177335_a(), (IImageBuffer)new ImageBufferDownloadAlt());
        texturemanager.func_110579_a(resource, object);
    }
}
