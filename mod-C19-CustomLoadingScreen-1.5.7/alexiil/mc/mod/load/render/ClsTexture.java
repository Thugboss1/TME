// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.render;

import java.nio.IntBuffer;
import org.lwjgl.opengl.KHRDebug;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.BufferUtils;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.client.renderer.texture.TextureUtil;
import java.io.FileNotFoundException;
import net.minecraft.client.resources.IResourceManager;
import org.lwjgl.opengl.GL11;
import net.minecraft.util.ResourceLocation;
import java.awt.image.BufferedImage;
import net.minecraft.client.renderer.texture.SimpleTexture;

public class ClsTexture extends SimpleTexture
{
    private BufferedImage image;
    private boolean blur;
    private boolean clamp;
    
    public ClsTexture(final ResourceLocation location) {
        super(location);
    }
    
    public ResourceLocation location() {
        return this.field_110568_b;
    }
    
    public int func_110552_b() {
        if (this.field_110553_a == -1) {
            this.field_110553_a = GL11.glGenTextures();
        }
        return this.field_110553_a;
    }
    
    public void func_147631_c() {
        if (this.field_110553_a != -1) {
            GL11.glDeleteTextures(this.field_110553_a);
            this.field_110553_a = -1;
        }
    }
    
    public void loadImage(final IResourceManager resourceManager) throws IOException {
        try (final InputStream is = TextureLoader.openResourceStream(this.location())) {
            if (is == null) {
                throw new FileNotFoundException(this.location().toString());
            }
            this.image = TextureUtil.func_177053_a(is);
            this.blur = false;
            this.clamp = false;
        }
    }
    
    public void func_110551_a(final IResourceManager resourceManager) throws IOException {
        this.func_147631_c();
        if (this.image == null) {
            this.loadImage(resourceManager);
        }
        final int id = this.func_110552_b();
        GL11.glBindTexture(3553, id);
        GL11.glTexParameteri(3553, 33085, 0);
        GL11.glTexParameteri(3553, 33082, 0);
        GL11.glTexParameteri(3553, 33083, 0);
        GL11.glTexParameterf(3553, 34049, 0.0f);
        GL11.glTexParameteri(3553, 10240, this.blur ? 9729 : 9728);
        GL11.glTexParameteri(3553, 10240, this.blur ? 9729 : 9728);
        GL11.glTexParameteri(3553, 10242, this.clamp ? 10496 : 10497);
        GL11.glTexParameteri(3553, 10243, this.clamp ? 10496 : 10497);
        final int width = this.image.getWidth();
        final int height = this.image.getHeight();
        final IntBuffer buffer = BufferUtils.createIntBuffer(width * height);
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                buffer.put(this.image.getRGB(x, y));
            }
        }
        buffer.flip();
        GL11.glTexImage2D(3553, 0, 6408, width, height, 0, 32993, 33639, buffer);
        if (GLContext.getCapabilities().GL_KHR_debug) {
            KHRDebug.glObjectLabel(5890, id, (CharSequence)("CLS_custom_tex_'" + this.location() + "'"));
        }
    }
}
