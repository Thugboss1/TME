// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.input;

import java.util.ArrayList;
import java.util.HashMap;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.client.event.GuiScreenEvent;
import java.nio.IntBuffer;
import java.nio.ByteOrder;
import java.nio.ByteBuffer;
import java.awt.image.DataBufferInt;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.image.BufferedImage;
import de.keksuccino.konkrete.resources.ResourceUtils;
import org.lwjgl.LWJGLException;
import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.ResourceLocation;
import java.util.function.Consumer;
import java.util.List;
import java.util.Map;
import org.lwjgl.input.Cursor;

public class MouseInput
{
    private static Cursor VRESIZE_CURSOR;
    private static Cursor HRESIZE_CURSOR;
    private static boolean leftClicked;
    private static boolean rightClicked;
    private static Map<String, Boolean> vanillainput;
    private static boolean ignoreBlocked;
    private static boolean useRenderScale;
    private static float renderScale;
    private static List<Consumer<MouseData>> listeners;
    
    public static void init() {
        MouseInput.VRESIZE_CURSOR = loadCursor(new ResourceLocation("keksuccino", "cursor/vresize.png"), 32, 32, 16, 16);
        MouseInput.HRESIZE_CURSOR = loadCursor(new ResourceLocation("keksuccino", "cursor/hresize.png"), 32, 32, 16, 16);
        MinecraftForge.EVENT_BUS.register((Object)new MouseInput());
    }
    
    public static boolean isLeftMouseDown() {
        return MouseInput.leftClicked;
    }
    
    public static boolean isRightMouseDown() {
        return MouseInput.rightClicked;
    }
    
    public static int getMouseX() {
        final ScaledResolution scaledresolution = new ScaledResolution(Minecraft.func_71410_x());
        final int i1 = scaledresolution.func_78326_a();
        final int x = Mouse.getX() * i1 / Minecraft.func_71410_x().field_71443_c;
        if (MouseInput.useRenderScale) {
            return (int)(x / MouseInput.renderScale);
        }
        return x;
    }
    
    public static int getMouseY() {
        final ScaledResolution scaledresolution = new ScaledResolution(Minecraft.func_71410_x());
        final int j1 = scaledresolution.func_78328_b();
        final int y = j1 - Mouse.getY() * j1 / Minecraft.func_71410_x().field_71440_d - 1;
        if (MouseInput.useRenderScale) {
            return (int)(y / MouseInput.renderScale);
        }
        return y;
    }
    
    public static void setRenderScale(final float scale) {
        MouseInput.renderScale = scale;
        MouseInput.useRenderScale = true;
    }
    
    public static void resetRenderScale() {
        MouseInput.useRenderScale = false;
    }
    
    public static void setCursor(final CursorType cursor) {
        try {
            if (cursor == null) {
                resetCursor();
            }
            if (cursor == CursorType.HRESIZE) {
                Mouse.setNativeCursor(MouseInput.HRESIZE_CURSOR);
            }
            if (cursor == CursorType.VRESIZE) {
                Mouse.setNativeCursor(MouseInput.VRESIZE_CURSOR);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void resetCursor() {
        try {
            Mouse.setNativeCursor((Cursor)null);
        }
        catch (final LWJGLException e) {
            e.printStackTrace();
        }
    }
    
    private static Cursor loadCursor(final ResourceLocation r, final int width, final int height, final int xHotspot, final int yHotspot) {
        try {
            BufferedImage i = ResourceUtils.getImageResourceAsStream(r);
            if (i.getType() != 2) {
                final BufferedImage tmp = new BufferedImage(i.getWidth(), i.getHeight(), 2);
                tmp.getGraphics().drawImage(i, 0, 0, null);
                i = tmp;
            }
            final int[] srcPixels = ((DataBufferInt)i.getRaster().getDataBuffer()).getData();
            final ByteBuffer byteBuffer = ByteBuffer.allocateDirect(srcPixels.length * 4);
            byteBuffer.order(ByteOrder.nativeOrder());
            final IntBuffer intBuffer = byteBuffer.asIntBuffer();
            intBuffer.put(srcPixels);
            intBuffer.position(0);
            return new Cursor(width, height, xHotspot, yHotspot, 1, intBuffer, (IntBuffer)null);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static void blockVanillaInput(final String category) {
        MouseInput.vanillainput.put(category, true);
    }
    
    public static void unblockVanillaInput(final String category) {
        MouseInput.vanillainput.put(category, false);
    }
    
    public static boolean isVanillaInputBlocked() {
        return !MouseInput.ignoreBlocked && MouseInput.vanillainput.containsValue(true);
    }
    
    public static void ignoreBlockedVanillaInput(final boolean ignore) {
        MouseInput.ignoreBlocked = ignore;
    }
    
    public static void registerMouseListener(final Consumer<MouseData> c) {
        MouseInput.listeners.add(c);
    }
    
    @SubscribeEvent
    public void onMouseClicked(final GuiScreenEvent.MouseInputEvent.Pre e) {
        for (final Consumer<MouseData> c : MouseInput.listeners) {
            c.accept(new MouseData(getMouseX(), getMouseY(), Mouse.getEventDX(), Mouse.getEventDY(), Mouse.getEventDWheel()));
        }
        final int i = Mouse.getEventButton();
        if (i == 0 && Mouse.getEventButtonState()) {
            MouseInput.leftClicked = true;
        }
        if (i == 1 && Mouse.getEventButtonState()) {
            MouseInput.rightClicked = true;
        }
        if (i == 0 && !Mouse.getEventButtonState()) {
            MouseInput.leftClicked = false;
        }
        if (i == 1 && !Mouse.getEventButtonState()) {
            MouseInput.rightClicked = false;
        }
        if (isVanillaInputBlocked()) {
            e.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public void onScreenInit(final GuiScreenEvent.InitGuiEvent.Pre e) {
        MouseInput.leftClicked = false;
        MouseInput.rightClicked = false;
        MouseInput.vanillainput.clear();
    }
    
    @SubscribeEvent
    public void onTick(final TickEvent.ClientTickEvent e) {
        if (Minecraft.func_71410_x() != null && Minecraft.func_71410_x().field_71462_r == null) {
            MouseInput.vanillainput.clear();
        }
    }
    
    static {
        MouseInput.leftClicked = false;
        MouseInput.rightClicked = false;
        MouseInput.vanillainput = new HashMap<String, Boolean>();
        MouseInput.ignoreBlocked = false;
        MouseInput.useRenderScale = false;
        MouseInput.renderScale = 1.0f;
        MouseInput.listeners = new ArrayList<Consumer<MouseData>>();
    }
    
    public enum CursorType
    {
        VRESIZE, 
        HRESIZE;
    }
    
    public static class MouseData
    {
        public int deltaX;
        public int deltaY;
        public int deltaZ;
        public int mouseX;
        public int mouseY;
        
        public MouseData(final int mouseX, final int mouseY, final int deltaX, final int deltaY, final int deltaZ) {
            this.deltaX = deltaX;
            this.deltaY = deltaY;
            this.deltaZ = deltaZ;
            this.mouseX = mouseX;
            this.mouseY = mouseY;
        }
    }
}
