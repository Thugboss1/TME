// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget.loader;

import java.nio.ByteBuffer;
import net.minecraft.client.resources.IResource;
import java.awt.image.BufferedImage;
import java.nio.file.Path;
import org.lwjgl.opengl.GL30;
import java.nio.Buffer;
import xaero.common.misc.BufferCompatibilityFix;
import org.lwjgl.BufferUtils;
import org.apache.commons.codec.binary.Hex;
import java.io.InputStream;
import javax.imageio.ImageIO;
import java.security.DigestInputStream;
import java.io.BufferedInputStream;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import xaero.common.misc.Misc;
import java.io.OutputStream;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.io.File;
import org.lwjgl.opengl.GLContext;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import xaero.common.gui.widget.WidgetBuilder;
import xaero.common.gui.widget.ImageWidgetBuilder;
import xaero.common.gui.widget.Widget;
import java.util.Map;

public class ImageWidgetLoader extends ScalableWidgetLoader
{
    @Override
    public Widget load(final Map<String, String> parsedArgs) throws IOException {
        final ImageWidgetBuilder builder = new ImageWidgetBuilder();
        this.commonLoad(builder, parsedArgs);
        final String image = parsedArgs.get("image");
        final String image_url = parsedArgs.get("image_url");
        int textureId = 0;
        if (image != null) {
            final String image_md5 = parsedArgs.get("image_md5");
            if (image_md5 == null) {
                System.out.println("No image md5.");
                GlStateManager.func_179144_i(0);
                GL11.glDeleteTextures(textureId);
                return null;
            }
            MessageDigest digestMD5;
            try {
                digestMD5 = MessageDigest.getInstance("MD5");
            }
            catch (final NoSuchAlgorithmException e1) {
                System.out.println("No algorithm for MD5.");
                GlStateManager.func_179144_i(0);
                GL11.glDeleteTextures(textureId);
                return null;
            }
            builder.setImageId(image);
            textureId = GL11.glGenTextures();
            if (textureId <= 0) {
                return null;
            }
            builder.setGlTexture(textureId);
            GlStateManager.func_179098_w();
            GlStateManager.func_179144_i(textureId);
            final String tex_base_level = parsedArgs.get("tex_base_level");
            final String tex_max_level = parsedArgs.get("tex_max_level");
            final String tex_min_lod = parsedArgs.get("tex_min_lod");
            final String tex_max_lod = parsedArgs.get("tex_max_lod");
            final String tex_lod_bias = parsedArgs.get("tex_lod_bias");
            final String tex_mag_filter = parsedArgs.get("tex_mag_filter");
            final String tex_min_filter = parsedArgs.get("tex_min_filter");
            final String tex_wrap_s = parsedArgs.get("tex_wrap_s");
            final String tex_wrap_t = parsedArgs.get("tex_wrap_t");
            GL11.glTexParameteri(3553, 33084, (tex_base_level != null) ? Integer.parseInt(tex_base_level) : 0);
            GL11.glTexParameteri(3553, 33085, (tex_max_level != null) ? Integer.parseInt(tex_max_level) : 1);
            GL11.glTexParameterf(3553, 33082, (tex_min_lod != null) ? Float.parseFloat(tex_min_lod) : 0.0f);
            GL11.glTexParameterf(3553, 33083, (tex_max_lod != null) ? Float.parseFloat(tex_max_lod) : 1.0f);
            GL11.glTexParameterf(3553, 34049, (tex_lod_bias != null) ? Float.parseFloat(tex_lod_bias) : 0.0f);
            if (!GLContext.getCapabilities().OpenGL30) {
                GL11.glTexParameteri(3553, 33169, 1);
            }
            GL11.glTexParameteri(3553, 10240, (tex_mag_filter != null) ? Integer.parseInt(tex_mag_filter) : 9728);
            GL11.glTexParameteri(3553, 10241, (tex_min_filter != null) ? Integer.parseInt(tex_min_filter) : 9729);
            GL11.glTexParameteri(3553, 10242, (tex_wrap_s != null) ? Integer.parseInt(tex_wrap_s) : 33071);
            GL11.glTexParameteri(3553, 10243, (tex_wrap_t != null) ? Integer.parseInt(tex_wrap_t) : 33071);
            final File cacheFolder = new File("XaeroCache");
            final Path cacheFolderPath = cacheFolder.toPath();
            if (!Files.exists(cacheFolderPath, new LinkOption[0])) {
                Files.createDirectories(cacheFolderPath, (FileAttribute<?>[])new FileAttribute[0]);
            }
            final ResourceLocation resourceLocation = new ResourceLocation("xaerobetterpvp", "gui/" + image + ".png");
            InputStream inputStream = null;
            DigestInputStream digestStream = null;
            BufferedImage bufferedImage = null;
            try {
                try {
                    final IResource resource = Minecraft.func_71410_x().func_110442_L().func_110536_a(resourceLocation);
                    inputStream = resource.func_110527_b();
                }
                catch (final FileNotFoundException e2) {
                    System.out.println("Widget image not included in jar. Checking cache...");
                    final Path cacheFilePath = cacheFolderPath.resolve(image + ".cache");
                    if (!Files.exists(cacheFilePath, new LinkOption[0])) {
                        System.out.println("Widget image not in cache. Downloading...");
                        if (image_url == null) {
                            System.out.println("No image URL.");
                            GlStateManager.func_179144_i(0);
                            GL11.glDeleteTextures(textureId);
                            return null;
                        }
                        final URL url = new URL(image_url);
                        final HttpURLConnection conn = (HttpURLConnection)url.openConnection();
                        conn.setReadTimeout(900);
                        conn.setConnectTimeout(900);
                        conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 5.1) AppleWebKit/535.11 (KHTML, like Gecko) Chrome/17.0.963.56 Safari/535.11");
                        if (conn.getContentLengthLong() > 5242880L) {
                            throw new IOException("Image too big to trust!");
                        }
                        InputStream input = null;
                        BufferedOutputStream output = null;
                        try {
                            input = conn.getInputStream();
                            output = new BufferedOutputStream(new FileOutputStream(cacheFilePath.toFile()));
                            Misc.download(output, input);
                        }
                        finally {
                            if (input != null) {
                                input.close();
                            }
                            if (output != null) {
                                output.close();
                            }
                        }
                    }
                    inputStream = new FileInputStream(cacheFilePath.toFile());
                }
                inputStream = new BufferedInputStream(inputStream);
                digestStream = new DigestInputStream(inputStream, digestMD5);
                bufferedImage = ImageIO.read(digestStream);
                while (digestStream.read() != -1) {}
                final byte[] digest = digestMD5.digest();
                final String fileMD5 = Hex.encodeHexString(digest);
                if (!image_md5.equals(fileMD5)) {
                    System.out.println("Invalid image MD5: " + fileMD5);
                    bufferedImage.flush();
                    bufferedImage = null;
                }
            }
            finally {
                if (inputStream != null) {
                    inputStream.close();
                }
                if (digestStream != null) {
                    digestStream.close();
                }
            }
            if (bufferedImage == null) {
                GlStateManager.func_179144_i(0);
                GL11.glDeleteTextures(textureId);
                return null;
            }
            final int imageW = bufferedImage.getWidth();
            final int imageH = bufferedImage.getHeight();
            final ByteBuffer buffer = BufferUtils.createByteBuffer(imageW * imageH * 4);
            for (int y = 0; y < imageH; ++y) {
                for (int x = 0; x < imageW; ++x) {
                    final int color = bufferedImage.getRGB(x, y);
                    buffer.putInt(color);
                }
            }
            BufferCompatibilityFix.flip(buffer);
            bufferedImage.flush();
            GL11.glTexImage2D(3553, 0, 6408, imageW, imageH, 0, 32993, 33639, buffer);
            if (GLContext.getCapabilities().OpenGL30) {
                GL30.glGenerateMipmap(3553);
            }
            GlStateManager.func_179144_i(0);
            builder.setImageW(imageW);
            builder.setImageH(imageH);
        }
        if (builder.validate()) {
            return builder.build();
        }
        if (textureId > 0) {
            GL11.glDeleteTextures(textureId);
        }
        return null;
    }
}
