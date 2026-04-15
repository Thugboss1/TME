// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.texture;

import java.io.IOException;
import java.awt.Graphics2D;
import net.minecraft.client.resources.IResource;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.client.MinecraftForgeClient;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.image.BufferedImage;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.item.EnumDyeColor;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.AbstractTexture;

public class VanillaBannerToElytraTexture extends AbstractTexture
{
    protected static final ResourceLocation ELYTRA_TEXTURE;
    protected ResourceLocation texture;
    protected List<ResourceLocation> patterns;
    protected List<EnumDyeColor> colors;
    
    public VanillaBannerToElytraTexture(final ResourceLocation id, final List<ResourceLocation> bannerPatterns, final List<EnumDyeColor> bannerColors) {
        this.texture = id;
        this.patterns = bannerPatterns;
        this.colors = bannerColors;
    }
    
    public void func_110551_a(final IResourceManager resourceManager) throws IOException {
        this.func_147631_c();
        try (final IResource resource = resourceManager.func_110536_a(this.texture)) {
            BufferedImage banner = TextureUtil.func_177053_a(resource.func_110527_b());
            int type = banner.getType();
            if (type == 0) {
                type = 6;
            }
            final BufferedImage temp = new BufferedImage(banner.getWidth(), banner.getHeight(), type);
            Graphics2D g2d = temp.createGraphics();
            g2d.drawImage(banner, 0, 0, null);
            for (int i = 0; i < Math.min(this.patterns.size(), this.colors.size()); ++i) {
                final ResourceLocation currentTexture = this.patterns.get(i);
                final int currentColor = this.colors.get(i).func_193350_e();
                if (currentTexture != null) {
                    final BufferedImage layer = MinecraftForgeClient.getImageLayer(currentTexture, resourceManager);
                    if (layer.getWidth() == temp.getWidth() && temp.getHeight() == banner.getHeight() && layer.getType() == 6) {
                        for (int y = 0; y < layer.getHeight(); ++y) {
                            for (int x = 0; x < layer.getWidth(); ++x) {
                                final int color = layer.getRGB(x, y);
                                if ((color & 0xFF000000) != 0x0) {
                                    final int c = (color & 0xFF0000) << 8 & 0xFF000000;
                                    final int orig = banner.getRGB(x, y);
                                    final int nC = MathHelper.func_180188_d(orig, currentColor) & 0xFFFFFF;
                                    layer.setRGB(x, y, c | nC);
                                }
                            }
                        }
                        g2d.drawImage(layer, 0, 0, null);
                    }
                }
            }
            g2d.dispose();
            banner = new BufferedImage(temp.getWidth(), temp.getHeight(), type);
            g2d = banner.createGraphics();
            g2d.scale(-1.0, 1.0);
            g2d.translate(-temp.getWidth(), 0);
            g2d.drawImage(temp, 0, 0, null);
            g2d.dispose();
            try (final IResource elytraResource = resourceManager.func_110536_a(VanillaBannerToElytraTexture.ELYTRA_TEXTURE)) {
                final BufferedImage elytra = TextureUtil.func_177053_a(elytraResource.func_110527_b());
                final BufferedImage cutout = new BufferedImage(banner.getWidth(), banner.getHeight(), banner.getType());
                Graphics2D cg2d = cutout.createGraphics();
                cg2d.scale(1.85, 1.85);
                cg2d.drawImage(elytra, -12, 0, null);
                cg2d.dispose();
                final BufferedImage img = new BufferedImage(banner.getWidth(), banner.getHeight(), banner.getType());
                int lowestX = cutout.getWidth();
                int lowestY = cutout.getHeight();
                for (int y2 = 0; y2 < Math.min(img.getHeight(), cutout.getHeight()); ++y2) {
                    for (int x2 = 0; x2 < Math.min(img.getWidth(), cutout.getWidth()); ++x2) {
                        if ((cutout.getRGB(x2, y2) & 0xFF000000) != 0x0) {
                            if (x2 < lowestX) {
                                lowestX = x2;
                            }
                            if (y2 < lowestY) {
                                lowestY = y2;
                            }
                        }
                    }
                }
                for (int y2 = lowestY; y2 < cutout.getHeight(); ++y2) {
                    for (int x2 = lowestX; x2 < cutout.getWidth(); ++x2) {
                        if ((cutout.getRGB(x2, y2) & 0xFF000000) != 0x0) {
                            img.setRGB(x2 - lowestX, y2 - lowestY, banner.getRGB(x2, y2));
                        }
                    }
                }
                final int newWidth = (int)(elytra.getWidth() * 0.65625);
                for (int y3 = 0; y3 < img.getHeight(); ++y3) {
                    if ((img.getRGB(0, y3) & 0xFF000000) != 0x0) {
                        img.setRGB(0, y3, img.getRGB(newWidth - 1, y3));
                    }
                }
                for (int x2 = 0; x2 < img.getWidth(); ++x2) {
                    img.setRGB(x2, 1, 0);
                    img.setRGB(x2, 2, 0);
                    img.setRGB(x2, 3, 0);
                }
                final BufferedImage complete = new BufferedImage(newWidth, (int)(elytra.getHeight() * 1.5), img.getType());
                cg2d = complete.createGraphics();
                cg2d.drawImage(img, 0, 0, null);
                cg2d.dispose();
                TextureUtil.func_110987_a(this.func_110552_b(), complete);
            }
        }
    }
    
    static {
        ELYTRA_TEXTURE = new ResourceLocation("minecraft", "textures/entity/elytra.png");
    }
}
