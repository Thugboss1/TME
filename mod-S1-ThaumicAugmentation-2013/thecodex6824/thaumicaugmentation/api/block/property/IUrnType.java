// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.block.property;

import javax.annotation.Nullable;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.properties.PropertyEnum;

public interface IUrnType
{
    public static final PropertyEnum<UrnType> URN_TYPE = PropertyEnum.func_177709_a("ta_urn_type", (Class)UrnType.class);
    
    public enum UrnType implements IStringSerializable
    {
        URN_COMMON(0), 
        URN_UNCOMMON(1), 
        URN_RARE(2);
        
        private int meta;
        
        private UrnType(final int m) {
            this.meta = m;
        }
        
        public int getMeta() {
            return this.meta;
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase();
        }
        
        @Nullable
        public static UrnType fromMeta(final int id) {
            for (final UrnType type : values()) {
                if (type.getMeta() == id) {
                    return type;
                }
            }
            return null;
        }
    }
}
