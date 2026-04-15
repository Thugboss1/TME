// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.block.property;

import javax.annotation.Nullable;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.properties.PropertyEnum;

public interface IObeliskType
{
    public static final PropertyEnum<ObeliskType> OBELISK_TYPE = PropertyEnum.func_177709_a("ta_obelisk_type", (Class)ObeliskType.class);
    
    public enum ObeliskType implements IStringSerializable
    {
        ELDRITCH(0), 
        ANCIENT(1);
        
        private int meta;
        
        private ObeliskType(final int m) {
            this.meta = m;
        }
        
        public int getMeta() {
            return this.meta;
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase();
        }
        
        @Nullable
        public static ObeliskType fromMeta(final int id) {
            for (final ObeliskType type : values()) {
                if (type.getMeta() == id) {
                    return type;
                }
            }
            return null;
        }
    }
}
