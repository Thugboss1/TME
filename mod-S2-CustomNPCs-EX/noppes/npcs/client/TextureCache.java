// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client;

import java.io.IOException;
import java.awt.Graphics;
import net.minecraft.client.resources.IResourceManager;
import noppes.npcs.LogWriter;
import java.awt.image.ImageObserver;
import java.awt.Image;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.ResourceLocation;
import java.awt.image.BufferedImage;
import net.minecraft.client.renderer.texture.SimpleTexture;

public class TextureCache extends SimpleTexture
{
    private BufferedImage bufferedImage;
    private boolean textureUploaded;
    
    public TextureCache(final ResourceLocation location) {
        super(location);
    }
    
    public int func_110552_b() {
        this.checkTextureUploaded();
        return super.func_110552_b();
    }
    
    private void checkTextureUploaded() {
        if (!this.textureUploaded && this.bufferedImage != null) {
            if (this.field_110568_b != null && this.field_110553_a != -1) {
                TextureUtil.func_147942_a(this.field_110553_a);
                this.field_110553_a = -1;
            }
            TextureUtil.func_110987_a(super.func_110552_b(), this.bufferedImage);
            this.textureUploaded = true;
        }
    }
    
    public void setImage(final ResourceLocation location) {
        try {
            final IResourceManager manager = Minecraft.func_71410_x().func_110442_L();
            final BufferedImage bufferedimage = ImageIO.read(manager.func_110536_a(location).func_110527_b());
            final int i = bufferedimage.getWidth();
            final int j = bufferedimage.getHeight();
            this.bufferedImage = new BufferedImage(i * 4, j * 2, 1);
            final Graphics g = this.bufferedImage.getGraphics();
            g.drawImage(bufferedimage, 0, 0, null);
            g.drawImage(bufferedimage, i, 0, null);
            g.drawImage(bufferedimage, i * 2, 0, null);
            g.drawImage(bufferedimage, i * 3, 0, null);
            g.drawImage(bufferedimage, 0, i, null);
            g.drawImage(bufferedimage, i, j, null);
            g.drawImage(bufferedimage, i * 2, j, null);
            g.drawImage(bufferedimage, i * 3, j, null);
            this.textureUploaded = false;
        }
        catch (final Exception e) {
            LogWriter.error("Failed caching texture: " + location, e);
        }
    }
    
    public void func_110551_a(final IResourceManager resourceManager) throws IOException {
    }
}
