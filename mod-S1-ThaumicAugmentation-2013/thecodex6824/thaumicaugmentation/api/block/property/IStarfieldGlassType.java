// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.block.property;

import thecodex6824.thaumicaugmentation.common.util.ShaderType;
import javax.annotation.Nullable;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.properties.PropertyEnum;

public interface IStarfieldGlassType
{
    public static final PropertyEnum<GlassType> GLASS_TYPE = PropertyEnum.func_177709_a("ta_glass_type", (Class)GlassType.class);
    
    public enum GlassType implements IStringSerializable
    {
        GLASS_RIFT(0), 
        GLASS_FRACTURE(1), 
        GLASS_MIRROR(2);
        
        private int meta;
        
        private GlassType(final int m) {
            this.meta = m;
        }
        
        public int getMeta() {
            return this.meta;
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase();
        }
        
        @Nullable
        public static GlassType fromMeta(final int id) {
            for (final GlassType type : values()) {
                if (type.getMeta() == id) {
                    return type;
                }
            }
            return null;
        }
        
        @Nullable
        public ShaderType getShaderType() {
            for (final ShaderType type : ShaderType.values()) {
                if (type.getIndex() == this.meta) {
                    return type;
                }
            }
            return null;
        }
    }
}
