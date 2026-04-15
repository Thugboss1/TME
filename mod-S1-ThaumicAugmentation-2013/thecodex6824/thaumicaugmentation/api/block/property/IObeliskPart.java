// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.block.property;

import javax.annotation.Nullable;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.properties.PropertyEnum;

public interface IObeliskPart
{
    public static final PropertyEnum<ObeliskPart> OBELISK_PART = PropertyEnum.func_177709_a("ta_obelisk_part", (Class)ObeliskPart.class);
    
    public enum ObeliskPart implements IStringSerializable
    {
        MIDDLE(0), 
        INNER(1), 
        CAP(2);
        
        private int meta;
        
        private ObeliskPart(final int m) {
            this.meta = m;
        }
        
        public int getMeta() {
            return this.meta;
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase();
        }
        
        @Nullable
        public static ObeliskPart fromMeta(final int id) {
            for (final ObeliskPart type : values()) {
                if (type.getMeta() == id) {
                    return type;
                }
            }
            return null;
        }
    }
}
