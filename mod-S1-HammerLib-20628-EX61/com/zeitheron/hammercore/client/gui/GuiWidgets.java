// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.gui;

import java.util.Iterator;
import net.minecraft.inventory.Slot;
import com.zeitheron.hammercore.client.utils.texture.gui.GuiTexBakery;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import org.lwjgl.opengl.GL11;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import com.zeitheron.hammercore.client.utils.texture.gui.theme.GuiTheme;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import net.minecraftforge.fluids.FluidStack;
import java.util.Arrays;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import java.util.List;
import net.minecraftforge.fluids.FluidTank;
import net.minecraft.util.ResourceLocation;

public class GuiWidgets
{
    public static final ResourceLocation TEXTURE;
    public static final long fullCycle = 1500L;
    
    public static List<String> createTooltipForFluidTank(final FluidTank tank) {
        final FluidStack fs = tank.getFluid();
        if (fs != null) {
            String mod = "Unknown";
            final ModContainer mc = Loader.instance().getIndexedModList().get(FluidRegistry.getModId(fs));
            if (mc != null) {
                mod = mc.getName();
            }
            return Arrays.asList(fs.getLocalizedName(), TextFormatting.GRAY + String.format("%,d / %,d mB", fs.amount, tank.getCapacity()), TextFormatting.BLUE.toString() + TextFormatting.ITALIC + mod);
        }
        return Arrays.asList("Empty", TextFormatting.GRAY + String.format("%,d / %,d mB", 0, tank.getCapacity()));
    }
    
    public static void drawFurnaceArrow(final float x, final float y, final double l) {
        UtilsFX.bindTexture("textures/gui/def_widgets.png");
        int col = GuiTheme.current().slotColor;
        GL11.glColor4f(ColorHelper.getRed(col), ColorHelper.getGreen(col), ColorHelper.getBlue(col), 1.0f);
        RenderUtil.drawTexturedModalRect(x, y, 0.0, 14.0, 22.0, 16.0);
        RenderUtil.drawTexturedModalRect(x, y, 0.0, 30.0, l * 24.0, 16.0);
        col = GuiTheme.current().getColor(1);
        GL11.glColor4f(ColorHelper.getRed(col), ColorHelper.getGreen(col), ColorHelper.getBlue(col), 1.0f);
        RenderUtil.drawTexturedModalRect(x, y, 0.0, 14.0, l * 24.0, 16.0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public static void drawLine(final float x, final float y) {
        bind();
        RenderUtil.drawTexturedModalRect(x, y, 0.0, 8.0, 8.0, 1.0);
    }
    
    public static void drawSquare(final float x, final float y, final float red, final float green, final float blue) {
        drawSquare(x, y, red, green, blue, 1.0f);
    }
    
    public static void drawSquare(final float x, final float y, final float red, final float green, final float blue, final float alpha) {
        GL11.glColor4f(red, green, blue, alpha);
        drawSquare(x, y);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public static void drawSquare(final float x, final float y) {
        bind();
        RenderUtil.drawTexturedModalRect(x, y, 0.0, 0.0, 8.0, 8.0);
    }
    
    public static void drawEnergy(final float x, final float y, final float w, final float h) {
        drawEnergy(x, y, w, h, true);
    }
    
    public static void drawEnergy(final float x, final float y, final float w, final float h, final boolean animate) {
        drawEnergy(x, y, w, h, animate ? ((x > y) ? EnumPowerAnimation.RIGHT : EnumPowerAnimation.UP) : EnumPowerAnimation.NONE);
    }
    
    public static void drawEnergy(final float x, final float y, final float w, final float h, final EnumPowerAnimation animate) {
        bind();
        final float time = System.currentTimeMillis() % 1500L / 1500.0f;
        float animX = Math.abs(time * animate.x) * 8.0f;
        float animY = Math.abs(time * animate.y) * 8.0f;
        if (animate.x < 0) {
            animX = 8.0f - animX;
        }
        if (animate.y < 0) {
            animY = 8.0f - animY;
        }
        final int fullX = (int)Math.floor(w / 8.0f);
        final int fullY = (int)Math.floor(h / 8.0f);
        final float leftX = w % 8.0f;
        final float leftY = h % 8.0f;
        if (fullX >= 0) {
            for (int cy = 0; cy < fullY || (cy == 0 && fullY == 0); ++cy) {
                RenderUtil.drawTexturedModalRect(x + fullX * 8, y + cy * 8, 8.0f + animX, animY, leftX, 8.0);
            }
        }
        if (fullY >= 0) {
            for (int cx = 0; cx < fullX || (cx == 0 && fullX == 0); ++cx) {
                RenderUtil.drawTexturedModalRect(x + cx * 8, y + fullY * 8, 8.0f + animX, animY, 8.0, leftY);
            }
        }
        if (fullX > 0 && fullY > 0) {
            RenderUtil.drawTexturedModalRect(x + fullX * 8, y + fullY * 8, 8.0f + animX, animY, leftX, leftY);
        }
        for (int cx = 0; cx < fullX; ++cx) {
            for (int cy2 = 0; cy2 < fullY; ++cy2) {
                RenderUtil.drawTexturedModalRect(x + cx * 8, y + cy2 * 8, 8.0f + animX, animY, 8.0, 8.0);
            }
        }
    }
    
    public static void bind() {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(GuiWidgets.TEXTURE);
    }
    
    public static GuiTexBakery bakeTexture(final GuiContainer gui) {
        final GuiTexBakery b = GuiTexBakery.start();
        b.body(0, 0, gui.getXSize(), gui.getYSize());
        for (final Slot s : gui.field_147002_h.field_75151_b) {
            b.slot(s.field_75223_e - 1, s.field_75221_f - 1);
        }
        return b;
    }
    
    static {
        TEXTURE = new ResourceLocation("hammercore", "textures/gui/widgets.png");
    }
    
    public enum EnumPowerAnimation
    {
        UP(0, 1), 
        DOWN(0, -1), 
        LEFT(1, 0), 
        RIGHT(-1, 0), 
        RIGHT_UP(-1, 1), 
        LEFT_DOWN(1, -1), 
        NONE(0, 0);
        
        public final int x;
        public final int y;
        
        private EnumPowerAnimation(final int x, final int y) {
            this.x = x;
            this.y = y;
        }
    }
}
