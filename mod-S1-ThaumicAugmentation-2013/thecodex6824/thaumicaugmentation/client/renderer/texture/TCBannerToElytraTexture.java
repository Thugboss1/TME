// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.texture;

import java.io.IOException;
import java.awt.Graphics2D;
import net.minecraft.client.resources.IResource;
import java.awt.geom.AffineTransform;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.image.BufferedImage;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import javax.annotation.Nullable;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.AbstractTexture;

public class TCBannerToElytraTexture extends AbstractTexture
{
    protected static final ResourceLocation ELYTRA_TEXTURE;
    protected ResourceLocation texture;
    protected Aspect aspect;
    protected int color;
    
    public TCBannerToElytraTexture(final ResourceLocation tex) {
        this(tex, null, 0);
    }
    
    public TCBannerToElytraTexture(final ResourceLocation tex, @Nullable final Aspect symbol, final int baseColor) {
        this.texture = tex;
        this.aspect = symbol;
        this.color = baseColor;
    }
    
    public void func_110551_a(final IResourceManager resourceManager) throws IOException {
        this.func_147631_c();
        try (final IResource resource = resourceManager.func_110536_a(this.texture)) {
            final BufferedImage banner = TextureUtil.func_177053_a(resource.func_110527_b());
            if ((this.color & 0x11FFFFFF) > 0) {
                for (int y = 0; y < banner.getHeight(); ++y) {
                    for (int x = 0; x < banner.getWidth(); ++x) {
                        final int c = (this.color & 0xFF0000) << 8 & 0xFF000000;
                        final int orig = banner.getRGB(x, y);
                        final int nC = MathHelper.func_180188_d(orig, this.color) & 0xFFFFFF;
                        banner.setRGB(x, y, c | nC | (orig & 0xFF000000));
                    }
                }
            }
            if (this.aspect != null) {
                try (final IResource a = resourceManager.func_110536_a(this.aspect.getImage())) {
                    final BufferedImage as = TextureUtil.func_177053_a(a.func_110527_b());
                    final BufferedImage temp = new BufferedImage(16, 16, 2);
                    final Graphics2D t2d = temp.createGraphics();
                    t2d.drawImage(as, 0, 0, 16, 16, null);
                    t2d.dispose();
                    for (int y2 = 0; y2 < temp.getHeight(); ++y2) {
                        for (int x2 = 0; x2 < temp.getWidth(); ++x2) {
                            temp.setRGB(x2, y2, this.aspect.getColor() | (temp.getRGB(x2, y2) & 0xFF000000));
                        }
                    }
                    final Graphics2D g2d = banner.createGraphics();
                    g2d.drawImage(temp, 38, 16, null);
                    g2d.dispose();
                }
            }
            try (final IResource elytraResource = resourceManager.func_110536_a(TCBannerToElytraTexture.ELYTRA_TEXTURE)) {
                final BufferedImage elytra = TextureUtil.func_177053_a(elytraResource.func_110527_b());
                final BufferedImage cutout = new BufferedImage(banner.getWidth(), banner.getHeight(), banner.getType());
                final Graphics2D cg2d = cutout.createGraphics();
                cg2d.setTransform(AffineTransform.getScaleInstance(2.0, 2.0));
                cg2d.drawImage(elytra, -18, 0, null);
                cg2d.dispose();
                final BufferedImage img = new BufferedImage(banner.getWidth(), banner.getHeight(), banner.getType());
                int lowestX = cutout.getWidth();
                int lowestY = cutout.getHeight();
                for (int y3 = 0; y3 < Math.min(img.getHeight(), cutout.getHeight()); ++y3) {
                    for (int x3 = 0; x3 < Math.min(img.getWidth(), cutout.getWidth()); ++x3) {
                        if ((cutout.getRGB(x3, y3) & 0xFF000000) != 0x0) {
                            if (x3 < lowestX) {
                                lowestX = x3;
                            }
                            if (y3 < lowestY) {
                                lowestY = y3;
                            }
                        }
                    }
                }
                for (int y3 = 0; y3 < Math.min(img.getHeight(), cutout.getHeight()); ++y3) {
                    for (int x3 = 0; x3 < Math.min(img.getWidth(), cutout.getWidth()); ++x3) {
                        if ((cutout.getRGB(x3, y3) & 0xFF000000) != 0x0) {
                            img.setRGB(x3 - lowestX, y3 - lowestY, banner.getRGB(x3, y3));
                        }
                    }
                }
                if (this.aspect == null) {
                    final Graphics2D g2d2 = img.createGraphics();
                    g2d2.drawImage(img, 0, 21, 2, 44, 26, 4, 28, 26, null);
                    g2d2.dispose();
                }
                final BufferedImage complete = new BufferedImage((int)(elytra.getWidth() * 0.75), (int)(elytra.getHeight() * 1.5), img.getType());
                complete.createGraphics().drawImage(img, 0, 0, null);
                TextureUtil.func_110987_a(this.func_110552_b(), complete);
            }
        }
    }
    
    static {
        ELYTRA_TEXTURE = new ResourceLocation("minecraft", "textures/entity/elytra.png");
    }
}
