// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import javax.annotation.Nullable;
import net.minecraft.util.math.MathHelper;
import java.util.LinkedHashMap;
import java.util.Map;

public class IconProperties
{
    private final Map<String, String> map;
    
    public IconProperties() {
        this.map = new LinkedHashMap<String, String>();
    }
    
    public void set(final String key, final String value) {
        this.map.remove(key);
        this.map.put(key, value);
    }
    
    public String getString(final String key, final String def) {
        return this.map.getOrDefault(key, def);
    }
    
    public int getInt(final String key, final int def, final int min, final int max) {
        if (this.map.containsKey(key)) {
            return MathHelper.func_76125_a(Integer.parseInt(this.map.get(key)), min, max);
        }
        return def;
    }
    
    public int getInt(final String key, final int def) {
        return this.getInt(key, def, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
    
    public double getDouble(final String key, final double def, final double min, final double max) {
        if (this.map.containsKey(key)) {
            return MathHelper.func_151237_a(Double.parseDouble(this.map.get(key)), min, max);
        }
        return def;
    }
    
    public double getDouble(final String key, final double def) {
        return this.getDouble(key, def, -1.7976931348623157E308, Double.MAX_VALUE);
    }
    
    public boolean getBoolean(final String key, final boolean def) {
        return this.map.containsKey(key) ? this.map.get(key).equals("1") : def;
    }
    
    @Nullable
    public Color4I getColor(final String key) {
        final String s = this.map.get(key);
        return (s == null) ? null : Color4I.fromString(s);
    }
}
