// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import java.util.function.IntFunction;
import net.minecraft.client.resources.IResource;
import java.io.IOException;
import blusunrize.immersiveengineering.common.util.IELogger;
import java.io.Closeable;
import org.apache.commons.io.IOUtils;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.image.BufferedImage;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import blusunrize.immersiveengineering.api.shader.ShaderCase;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.AbstractTexture;

@SideOnly(Side.CLIENT)
public class IEShaderLayerCompositeTexture extends AbstractTexture
{
    private final ResourceLocation canvasTexture;
    private final ShaderCase.ShaderLayer[] layers;
    
    public IEShaderLayerCompositeTexture(final ResourceLocation canvasTexture, final ShaderCase.ShaderLayer[] layers) {
        this.canvasTexture = canvasTexture;
        this.layers = layers;
    }
    
    public void func_110551_a(final IResourceManager resourceManager) {
        this.func_147631_c();
        IResource iresource = null;
        BufferedImage bufferedimage = null;
        Label_0956: {
            try {
                iresource = resourceManager.func_110536_a(this.canvasTexture);
                final BufferedImage canvasImage = TextureUtil.func_177053_a(iresource.func_110527_b());
                int imageType = canvasImage.getType();
                if (imageType == 0) {
                    imageType = 6;
                }
                final int canvasWidth = canvasImage.getWidth();
                final int canvasHeight = canvasImage.getHeight();
                bufferedimage = new BufferedImage(canvasWidth, canvasHeight, imageType);
                for (int layer = 0; layer < 17 && layer < this.layers.length; ++layer) {
                    IResource iresource2 = null;
                    try {
                        String texPath = this.layers[layer].getTexture().func_110623_a();
                        if (!texPath.startsWith("textures/")) {
                            texPath = "textures/" + texPath;
                        }
                        if (!texPath.endsWith(".png")) {
                            texPath += ".png";
                        }
                        final String texture = this.layers[layer].getTexture().func_110624_b() + ":" + texPath;
                        final int colour = this.layers[layer].getColour();
                        iresource2 = resourceManager.func_110536_a(new ResourceLocation(texture));
                        final BufferedImage texureImage = TextureUtil.func_177053_a(iresource2.func_110527_b());
                        final BufferedImage scaledImage = new BufferedImage(canvasWidth, canvasHeight, imageType);
                        final float[] mod = { (colour >> 16 & 0xFF) / 255.0f, (colour >> 8 & 0xFF) / 255.0f, (colour & 0xFF) / 255.0f, (colour >> 24 & 0xFF) / 255.0f };
                        IntFunction<Integer> uInterpolate = uIn -> uIn;
                        IntFunction<Integer> vInterpolate = vIn -> vIn;
                        final int bufImg2Size = Math.min(texureImage.getWidth(), texureImage.getHeight());
                        int uMin = 0;
                        int vMin = 0;
                        int uMax = canvasWidth;
                        int vMax = canvasHeight;
                        final double[] texBounds = this.layers[layer].getTextureBounds();
                        if (texBounds != null) {
                            final double uOffset = texBounds[0] * canvasWidth;
                            final double vOffset = texBounds[1] * canvasHeight;
                            final double uScale = bufImg2Size / ((texBounds[2] - texBounds[0]) * canvasWidth);
                            final double vScale = bufImg2Size / ((texBounds[3] - texBounds[1]) * canvasHeight);
                            uInterpolate = (uIn -> Integer.valueOf((int)Math.round((uIn - uOffset) * uScale)));
                            vInterpolate = (vIn -> Integer.valueOf((int)Math.round((vIn - vOffset) * vScale)));
                            uMin = (int)uOffset;
                            vMin = (int)vOffset;
                            uMax = (int)(texBounds[2] * canvasWidth);
                            vMax = (int)(texBounds[3] * canvasHeight);
                        }
                        try {
                            for (int v = vMin; v < vMax; ++v) {
                                for (int u = uMin; u < uMax; ++u) {
                                    final int interU = uInterpolate.apply(u) % bufImg2Size;
                                    final int interV = vInterpolate.apply(v) % bufImg2Size;
                                    final int iRGB = texureImage.getRGB(interU, interV);
                                    final float[] rgb = { (iRGB >> 16 & 0xFF) / 255.0f, (iRGB >> 8 & 0xFF) / 255.0f, (iRGB & 0xFF) / 255.0f, (iRGB >> 24 & 0xFF) / 255.0f };
                                    if ((iRGB & 0xFF000000) != 0x0) {
                                        final int iNoise = canvasImage.getRGB(u, v);
                                        final float[] noise = { (iNoise >> 16 & 0xFF) / 255.0f, (iNoise >> 8 & 0xFF) / 255.0f, (iNoise & 0xFF) / 255.0f, (iNoise >> 24 & 0xFF) / 255.0f };
                                        for (int m = 0; m < 4; ++m) {
                                            rgb[m] = rgb[m] * mod[m] * noise[m];
                                        }
                                        final int[] irgb = { (int)(rgb[0] * 255.0f), (int)(rgb[1] * 255.0f), (int)(rgb[2] * 255.0f), (int)(rgb[3] * 255.0f) };
                                        final int i2 = (irgb[0] << 16) + (irgb[1] << 8) + irgb[2] + (irgb[3] << 24);
                                        scaledImage.setRGB(u, v, i2);
                                    }
                                }
                            }
                        }
                        catch (final Exception e) {
                            e.printStackTrace();
                        }
                        bufferedimage.getGraphics().drawImage(scaledImage, 0, 0, null);
                    }
                    finally {
                        IOUtils.closeQuietly((Closeable)iresource2);
                    }
                }
                break Label_0956;
            }
            catch (final IOException ioexception) {
                IELogger.error("Couldn't load layered image", ioexception);
            }
            finally {
                IOUtils.closeQuietly((Closeable)iresource);
            }
            return;
        }
        TextureUtil.func_110987_a(this.func_110552_b(), bufferedimage);
    }
}
