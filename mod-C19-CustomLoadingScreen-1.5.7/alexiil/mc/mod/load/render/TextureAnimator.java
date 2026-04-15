// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.render;

import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.GLAllocation;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.texture.TextureUtil;
import alexiil.mc.mod.load.baked.BakedRenderingPart;
import alexiil.mc.mod.load.CLSLog;
import java.util.Arrays;
import java.awt.image.BufferedImage;
import net.minecraft.client.Minecraft;
import java.util.HashMap;
import alexiil.mc.mod.load.baked.BakedConfig;
import com.google.common.collect.UnmodifiableIterator;
import java.io.InputStream;
import java.io.IOException;
import javax.imageio.ImageReader;
import java.util.Iterator;
import com.google.common.collect.ImmutableList;
import javax.imageio.ImageIO;
import javax.imageio.stream.MemoryCacheImageInputStream;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import java.nio.IntBuffer;

public class TextureAnimator
{
    private static final int TEXTURE_MILLI_SECONDS = 16384;
    private static final int TEXTURE_PIXEL_CAP = 39321600;
    private static final int TEXTURE_PIXEL_MIN = 204800;
    private static final int TEXTURE_UPLOAD_AHEAD = 10;
    private static final int BUFFER_SIZE = 4194304;
    private static final IntBuffer DATA_BUFFER;
    private Map<String, AnimatedTexture> animatedTextures;
    private long now;
    
    public static boolean isAnimated(final String resourceLocation) {
        final ResourceLocation location = new ResourceLocation(resourceLocation);
        try {
            final InputStream stream = TextureLoader.openResourceStream(location);
            if (stream == null) {
                return false;
            }
            try (final MemoryCacheImageInputStream imageStream = new MemoryCacheImageInputStream(stream)) {
                for (final ImageReader reader : ImmutableList.copyOf((Iterator)ImageIO.getImageReaders(imageStream))) {
                    try {
                        reader.setInput(imageStream);
                        final boolean animated = reader.getNumImages(true) > 1;
                        reader.dispose();
                        stream.close();
                        return animated;
                    }
                    catch (final IOException ex) {}
                    finally {
                        reader.dispose();
                    }
                }
            }
            stream.close();
        }
        catch (final IOException ex2) {}
        return false;
    }
    
    public TextureAnimator(final BakedConfig images) {
        this.animatedTextures = new HashMap<String, AnimatedTexture>();
        this.now = System.currentTimeMillis();
        final Minecraft mc = Minecraft.func_71410_x();
        for (final BakedRenderingPart render : images.renderingParts) {
            final String resource = render.render.getLocation();
            if (resource != null) {
                try {
                    final InputStream stream = TextureLoader.openResourceStream(new ResourceLocation(resource));
                    if (stream != null) {
                        BufferedImage[] frames = null;
                        try (final MemoryCacheImageInputStream imageStream = new MemoryCacheImageInputStream(stream)) {
                            for (final ImageReader reader : ImmutableList.copyOf((Iterator)ImageIO.getImageReaders(imageStream))) {
                                try {
                                    reader.setInput(imageStream);
                                    int size = 0;
                                    frames = new BufferedImage[reader.getNumImages(true)];
                                    if (frames.length < 2) {
                                        continue;
                                    }
                                    int read = 0;
                                    for (int i = 0; i < frames.length; ++i) {
                                        try {
                                            frames[read] = reader.read(i);
                                        }
                                        catch (final IndexOutOfBoundsException e) {
                                            continue;
                                        }
                                        size += frames[read].getHeight() * frames[read].getWidth();
                                        ++read;
                                    }
                                    if (read < frames.length) {
                                        frames = Arrays.copyOf(frames, read);
                                    }
                                    if (frames.length >= 2) {
                                        CLSLog.info("Number of Frames = " + read);
                                        this.animatedTextures.put(resource, new AnimatedTexture(frames, size));
                                        reader.dispose();
                                        break;
                                    }
                                    stream.close();
                                }
                                catch (final IOException ex) {}
                                finally {
                                    reader.dispose();
                                }
                            }
                        }
                        stream.close();
                    }
                }
                catch (final IOException ex2) {}
            }
        }
    }
    
    public void tick() {
        this.now = System.currentTimeMillis();
        for (final AnimatedTexture tex : this.animatedTextures.values()) {
            tex.tick();
        }
    }
    
    public void close() {
        for (final AnimatedTexture tex : this.animatedTextures.values()) {
            tex.delete();
        }
    }
    
    public void bindTexture(final String resource, final int frame, final boolean loop) {
        if (this.animatedTextures.containsKey(resource)) {
            this.animatedTextures.get(resource).bindFrame(frame, loop);
        }
    }
    
    public static void uploadTextureImage(final int textureId, final BufferedImage texture) {
        TextureUtil.func_110991_a(textureId, texture.getWidth(), texture.getHeight());
        final int width = texture.getWidth();
        final int height = texture.getHeight();
        final int count = 4194304 / width;
        final int[] data = new int[count * width];
        GL11.glTexParameteri(3553, 10240, 9728);
        GL11.glTexParameteri(3553, 10241, 9728);
        GL11.glTexParameteri(3553, 10242, 10497);
        GL11.glTexParameteri(3553, 10243, 10497);
        for (int i = 0; i < width * height; i += width * count) {
            final int iteration = i / width;
            final int thisHeight = Math.min(count, height - iteration);
            final int size = width * thisHeight;
            texture.getRGB(0, iteration, width, thisHeight, data, 0, width);
            TextureAnimator.DATA_BUFFER.clear();
            TextureAnimator.DATA_BUFFER.put(data, 0, size);
            TextureAnimator.DATA_BUFFER.position(0).limit(size);
            GL11.glTexSubImage2D(3553, 0, 0, iteration, width, thisHeight, 32993, 33639, TextureAnimator.DATA_BUFFER);
        }
    }
    
    static {
        DATA_BUFFER = GLAllocation.func_74527_f(4194304);
    }
    
    public class AnimatedTexture
    {
        private final int[] ids;
        private final long[] lastUsed;
        private final BufferedImage[] images;
        private final int textureMilliSeconds;
        
        public AnimatedTexture(final BufferedImage[] images, final int totalPixels) {
            this.images = images;
            this.ids = new int[images.length];
            this.lastUsed = new long[images.length];
            Arrays.fill(this.ids, -1);
            if (totalPixels <= 204800) {
                this.textureMilliSeconds = Integer.MAX_VALUE;
                for (int i = 0; i < images.length; ++i) {
                    this.bindFrame(i, false);
                }
            }
            else if (totalPixels <= 39321600) {
                this.textureMilliSeconds = 16384;
            }
            else {
                final int higherPower = MathHelper.func_151239_c(totalPixels / 39321600);
                this.textureMilliSeconds = 16384 >> higherPower;
            }
        }
        
        public void uploadFramesAhead(final int frame, final int number) {
            for (int f = frame + 1; f < frame + number; ++f) {
                final int wf = (f >= this.images.length) ? (f - this.images.length) : f;
                if (wf >= this.images.length) {
                    break;
                }
                if (this.ids[wf] == -1) {
                    TextureAnimator.uploadTextureImage(this.ids[wf] = GL11.glGenTextures(), this.images[wf]);
                }
            }
        }
        
        public void bindFrame(int frame, final boolean loop) {
            if (loop) {
                frame %= this.ids.length;
            }
            else if (frame < 0) {
                frame = 0;
            }
            else if (frame >= this.ids.length) {
                frame = this.ids.length - 1;
            }
            if (this.ids[frame] != -1) {
                GL11.glBindTexture(3553, this.ids[frame]);
            }
            else {
                TextureAnimator.uploadTextureImage(this.ids[frame] = GL11.glGenTextures(), this.images[frame]);
                GL11.glBindTexture(3553, this.ids[frame]);
            }
            this.lastUsed[frame] = TextureAnimator.this.now;
            this.uploadFramesAhead(frame, 10);
        }
        
        public void delete() {
            for (int i = 0; i < this.ids.length; ++i) {
                if (this.ids[i] != -1) {
                    this.deleteFrame(i);
                }
            }
        }
        
        private void deleteFrame(final int frame) {
            TextureUtil.func_147942_a(this.ids[frame]);
            this.ids[frame] = -1;
        }
        
        private void tick() {
            for (int i = 0; i < this.ids.length; ++i) {
                if (this.ids[i] != -1 && this.lastUsed[i] + this.textureMilliSeconds < TextureAnimator.this.now) {
                    this.deleteFrame(i);
                }
            }
        }
    }
}
