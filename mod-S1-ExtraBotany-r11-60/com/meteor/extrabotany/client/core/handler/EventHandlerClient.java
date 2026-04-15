// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.core.handler;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;
import java.io.InputStream;
import javax.imageio.ImageIO;
import java.io.FileInputStream;
import org.lwjgl.LWJGLException;
import org.lwjgl.input.Mouse;
import java.nio.IntBuffer;
import org.lwjgl.input.Cursor;
import org.lwjgl.BufferUtils;
import java.awt.image.BufferedImage;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraft.util.ResourceLocation;

public class EventHandlerClient
{
    private static final ResourceLocation texture;
    public static final EventHandlerClient INSTANCE;
    
    @SubscribeEvent
    public void handleTextureStitchPreEvent(final TextureStitchEvent.Pre event) {
        event.getMap().func_174942_a(new ResourceLocation("extrabotany", "blocks/fluid/mana_still"));
        event.getMap().func_174942_a(new ResourceLocation("extrabotany", "blocks/fluid/mana_flow"));
    }
    
    public static void loadCursor(final BufferedImage img) throws LWJGLException {
        final int w = img.getWidth();
        final int h = img.getHeight();
        final int[] rgbData = new int[w * h];
        for (int i = 0; i < rgbData.length; ++i) {
            final int x = i % w;
            final int y = h - 1 - i / w;
            rgbData[i] = img.getRGB(x, y);
        }
        final IntBuffer buffer = BufferUtils.createIntBuffer(w * h);
        buffer.put(rgbData);
        buffer.rewind();
        final Cursor cursor = new Cursor(w, h, 2, h - 2, 1, buffer, (IntBuffer)null);
        Mouse.setNativeCursor(cursor);
    }
    
    public static void loadCursor() {
        try {
            final BufferedImage image = ImageIO.read(new FileInputStream("mods/cursor.png"));
            loadCursor(image);
        }
        catch (final IOException | LWJGLException e) {
            e.printStackTrace();
            try {
                Files.write(Paths.get("", "exbot-error.txt"), e.getMessage().getBytes(), new OpenOption[0]);
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
    }
    
    static {
        texture = new ResourceLocation("extrabotany", "textures/gui/cursor.png");
        INSTANCE = new EventHandlerClient();
    }
}
