// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.block.property;

import javax.annotation.Nullable;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import java.util.function.Supplier;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.properties.PropertyEnum;

public interface ITABarsType
{
    public static final PropertyEnum<BarsType> BARS_TYPE = PropertyEnum.func_177709_a("ta_bars_type", (Class)BarsType.class);
    
    public enum BarsType implements IStringSerializable
    {
        BARS_ANCIENT(0, () -> Material.field_151573_f, () -> SoundType.field_185852_e, MapColor.field_151676_q);
        
        private int meta;
        private Supplier<Material> mat;
        private Supplier<SoundType> sound;
        private MapColor color;
        
        private BarsType(final int m, final Supplier<Material> mt, final Supplier<SoundType> s, final MapColor c) {
            this.meta = m;
            this.mat = mt;
            this.sound = s;
            this.color = c;
        }
        
        public int getMeta() {
            return this.meta;
        }
        
        public Material getMaterial() {
            return this.mat.get();
        }
        
        public SoundType getSoundType() {
            return this.sound.get();
        }
        
        public MapColor getMapColor() {
            return this.color;
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase();
        }
        
        @Nullable
        public static BarsType fromMeta(final int id) {
            for (final BarsType type : values()) {
                if (type.getMeta() == id) {
                    return type;
                }
            }
            return null;
        }
    }
}
