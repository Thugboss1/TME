// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.fluids;

import com.rwtema.extrautils2.ExtraUtils2;
import com.rwtema.extrautils2.utils.Lang;
import java.awt.Color;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;

public class XUFluid extends Fluid
{
    public static final ResourceLocation BLANK_WATER_STILL;
    public static final ResourceLocation BLANK_LAVA_STILL;
    public static final ResourceLocation BLANK_WATER_FLOW;
    public static final ResourceLocation BLANK_LAVA_FLOW;
    private int xuColor;
    
    public XUFluid(final String locName, final String fluidName, final ResourceLocation still, final ResourceLocation flowing, final Color color) {
        this(locName, fluidName, still, flowing);
        this.xuColor = color.getRGB();
    }
    
    public XUFluid(final String locName, final String fluidName, final ResourceLocation still, final ResourceLocation flowing, final int color) {
        this(locName, fluidName, still, flowing);
        this.xuColor = color;
    }
    
    public XUFluid(final String locName, final String fluidName, final ResourceLocation still, final ResourceLocation flowing) {
        super(fluidName, still, flowing);
        Lang.translate("fluid." + fluidName, locName);
        ExtraUtils2.proxy.registerTexture(still.toString(), flowing.toString());
    }
    
    public Fluid setColor(final Color color) {
        this.xuColor = color.getRGB();
        return this;
    }
    
    public Fluid setColor(final int color) {
        this.xuColor = color;
        return this;
    }
    
    public int getColor() {
        return this.xuColor;
    }
    
    static {
        BLANK_WATER_STILL = new ResourceLocation("extrautils2", "blank_water_still");
        BLANK_LAVA_STILL = new ResourceLocation("extrautils2", "blank_lava_still");
        BLANK_WATER_FLOW = new ResourceLocation("extrautils2", "blank_water_flow");
        BLANK_LAVA_FLOW = new ResourceLocation("extrautils2", "blank_lava_flow");
    }
}
