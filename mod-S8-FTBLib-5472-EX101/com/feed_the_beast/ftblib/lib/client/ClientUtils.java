// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.client;

import java.util.ArrayList;
import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.gui.GuiBase;
import com.feed_the_beast.ftblib.lib.gui.IGuiWrapper;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.command.ICommandSender;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftblib.lib.icon.PlayerHeadIcon;
import java.util.List;
import java.util.function.BooleanSupplier;
import net.minecraft.util.BlockRenderLayer;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;

public class ClientUtils
{
    public static final NameMap<BlockRenderLayer> BLOCK_RENDER_LAYER_NAME_MAP;
    public static final BooleanSupplier IS_CLIENT_OP;
    public static final List<Runnable> RUN_LATER;
    private static float lastBrightnessX;
    private static float lastBrightnessY;
    private static Boolean hasJavaFX;
    public static PlayerHeadIcon localPlayerHead;
    
    public static int getDim() {
        return (Minecraft.func_71410_x().field_71441_e != null) ? Minecraft.func_71410_x().field_71441_e.field_73011_w.getDimension() : 0;
    }
    
    public static void spawnParticle(final Particle particle) {
        Minecraft.func_71410_x().field_71452_i.func_78873_a(particle);
    }
    
    public static void pushBrightness(final int u, final int t) {
        ClientUtils.lastBrightnessX = OpenGlHelper.lastBrightnessX;
        ClientUtils.lastBrightnessY = OpenGlHelper.lastBrightnessY;
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)u, (float)t);
    }
    
    public static void pushMaxBrightness() {
        pushBrightness(240, 240);
    }
    
    public static void popBrightness() {
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, ClientUtils.lastBrightnessX, ClientUtils.lastBrightnessY);
    }
    
    public static void execClientCommand(final String command, final boolean printChat) {
        if (printChat) {
            Minecraft.func_71410_x().field_71456_v.func_146158_b().func_146239_a(command);
        }
        if (ClientCommandHandler.instance.func_71556_a((ICommandSender)Minecraft.func_71410_x().field_71439_g, command) == 0) {
            Minecraft.func_71410_x().field_71439_g.func_71165_d(command);
        }
    }
    
    public static void execClientCommand(final String command) {
        execClientCommand(command, false);
    }
    
    public static void runLater(final Runnable runnable) {
        ClientUtils.RUN_LATER.add(runnable);
    }
    
    @Nullable
    public static <T> T getGuiAs(final GuiScreen gui, final Class<T> clazz) {
        if (gui instanceof IGuiWrapper) {
            final GuiBase guiBase = ((IGuiWrapper)gui).getGui();
            if (clazz.isAssignableFrom(guiBase.getClass())) {
                return (T)guiBase;
            }
        }
        return (T)(clazz.isAssignableFrom(gui.getClass()) ? Minecraft.func_71410_x().field_71462_r : null);
    }
    
    @Nullable
    public static <T> T getCurrentGuiAs(final Class<T> clazz) {
        return (Minecraft.func_71410_x().field_71462_r == null) ? null : getGuiAs(Minecraft.func_71410_x().field_71462_r, clazz);
    }
    
    public static boolean hasJavaFX() {
        if (ClientUtils.hasJavaFX == null) {
            try {
                Class.forName("javafx.scene.image.Image");
                ClientUtils.hasJavaFX = true;
            }
            catch (final Exception ex) {
                ClientUtils.hasJavaFX = false;
            }
        }
        return ClientUtils.hasJavaFX;
    }
    
    static {
        BLOCK_RENDER_LAYER_NAME_MAP = NameMap.create(BlockRenderLayer.SOLID, BlockRenderLayer.values());
        IS_CLIENT_OP = (() -> Minecraft.func_71410_x().field_71439_g != null && Minecraft.func_71410_x().field_71439_g.func_184840_I() > 0);
        RUN_LATER = new ArrayList<Runnable>();
        ClientUtils.hasJavaFX = null;
    }
}
