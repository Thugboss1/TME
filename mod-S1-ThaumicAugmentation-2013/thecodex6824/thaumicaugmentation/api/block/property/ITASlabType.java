// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.block.property;

import thecodex6824.thaumicaugmentation.api.TABlocks;
import javax.annotation.Nullable;
import net.minecraft.block.material.MapColor;
import net.minecraft.item.ItemStack;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import java.util.function.Supplier;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;

public interface ITASlabType
{
    public static final PropertyEnum<SlabType> SLAB_TYPE = PropertyEnum.func_177709_a("ta_slab_type", (Class)SlabType.class);
    public static final PropertyBool DOUBLE = PropertyBool.func_177716_a("ta_slab_double");
    
    public enum SlabType implements IStringSerializable
    {
        ANCIENT_TILE(0, () -> Material.field_151576_e, () -> SoundType.field_185851_d, () -> new ItemStack(TABlocks.SLAB, 1, 0), MapColor.field_151676_q);
        
        private int meta;
        private Supplier<Material> mat;
        private Supplier<SoundType> sound;
        private Supplier<ItemStack> drop;
        private MapColor color;
        
        private SlabType(final int m, final Supplier<Material> mt, final Supplier<SoundType> s, final Supplier<ItemStack> b, final MapColor c) {
            this.meta = m;
            this.mat = mt;
            this.sound = s;
            this.drop = b;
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
        
        public ItemStack getDrop() {
            return this.drop.get();
        }
        
        public MapColor getMapColor() {
            return this.color;
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase();
        }
        
        @Nullable
        public static SlabType fromMeta(final int id) {
            for (final SlabType type : values()) {
                if (type.getMeta() == id) {
                    return type;
                }
            }
            return null;
        }
    }
}
