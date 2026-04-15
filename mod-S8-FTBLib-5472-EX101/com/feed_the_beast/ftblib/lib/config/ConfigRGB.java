// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraftforge.common.config.Config;

public class ConfigRGB
{
    @Config.RangeInt(min = 0, max = 255)
    @Config.LangKey("item.fireworksCharge.red")
    public int red;
    @Config.RangeInt(min = 0, max = 255)
    @Config.LangKey("item.fireworksCharge.green")
    public int green;
    @Config.RangeInt(min = 0, max = 255)
    @Config.LangKey("item.fireworksCharge.blue")
    public int blue;
    
    public ConfigRGB(final int r, final int g, final int b) {
        this.red = (r & 0xFF);
        this.green = (g & 0xFF);
        this.blue = (b & 0xFF);
    }
    
    public ConfigRGB(final Color4I col) {
        this.red = col.redi();
        this.green = col.greeni();
        this.blue = col.bluei();
    }
    
    public Color4I createColor(final int a) {
        return Color4I.rgba(this.red, this.green, this.blue, a);
    }
    
    public Color4I createColor() {
        return this.createColor(255);
    }
}
