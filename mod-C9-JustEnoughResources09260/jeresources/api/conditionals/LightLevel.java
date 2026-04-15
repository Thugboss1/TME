// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api.conditionals;

import net.minecraft.util.text.translation.I18n;

public class LightLevel
{
    public static LightLevel any;
    public static LightLevel bat;
    public static LightLevel hostile;
    public static LightLevel blaze;
    int lightLevel;
    Relative relative;
    
    LightLevel(final int level, final Relative relative) {
        this.lightLevel = level;
        this.relative = relative;
    }
    
    LightLevel(final int level) {
        this(level, Relative.below);
    }
    
    @Override
    public String toString() {
        final String base = I18n.func_74838_a("jer.lightLevel");
        if (this.lightLevel < 0) {
            return base + ": " + I18n.func_74838_a("jer.any");
        }
        return base + ": " + this.relative.toString() + " " + this.lightLevel;
    }
    
    static {
        LightLevel.any = new LightLevel(-1, Relative.above);
        LightLevel.bat = new LightLevel(4);
        LightLevel.hostile = new LightLevel(8);
        LightLevel.blaze = new LightLevel(12);
    }
    
    public enum Relative
    {
        above("Above"), 
        below("Below");
        
        String text;
        
        private Relative(final String string) {
            this.text = string;
        }
        
        @Override
        public String toString() {
            return this.text;
        }
    }
}
