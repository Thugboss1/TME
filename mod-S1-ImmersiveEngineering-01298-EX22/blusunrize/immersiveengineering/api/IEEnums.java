// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public class IEEnums
{
    public enum SideConfig implements IStringSerializable
    {
        NONE("none"), 
        INPUT("in"), 
        OUTPUT("out");
        
        final String texture;
        
        private SideConfig(final String texture) {
            this.texture = texture;
        }
        
        public String func_176610_l() {
            return this.toString().toLowerCase(Locale.ENGLISH);
        }
        
        public String getTextureName() {
            return this.texture;
        }
        
        public static SideConfig next(final SideConfig current) {
            return (current == SideConfig.INPUT) ? SideConfig.OUTPUT : ((current == SideConfig.OUTPUT) ? SideConfig.NONE : SideConfig.INPUT);
        }
    }
}
