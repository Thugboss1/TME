// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.block.property;

import thecodex6824.thaumicaugmentation.api.TAItems;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import java.util.function.Supplier;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.properties.PropertyEnum;

public interface IEldritchLockType
{
    public static final PropertyEnum<LockType> LOCK_TYPE = PropertyEnum.func_177709_a("ta_lock_type", (Class)LockType.class);
    
    public enum LockType implements IStringSerializable
    {
        LABYRINTH(0, () -> new ItemStack(TAItems.ELDRITCH_LOCK_KEY, 1, 0)), 
        PRISON(1, () -> new ItemStack(TAItems.ELDRITCH_LOCK_KEY, 1, 1)), 
        LIBRARY(2, () -> new ItemStack(TAItems.ELDRITCH_LOCK_KEY, 1, 2)), 
        BOSS(3, () -> new ItemStack(TAItems.ELDRITCH_LOCK_KEY, 1, 3));
        
        private int meta;
        private Supplier<ItemStack> keyGen;
        
        private LockType(final int m, final Supplier<ItemStack> k) {
            this.meta = m;
            this.keyGen = k;
        }
        
        public int getMeta() {
            return this.meta;
        }
        
        public boolean isKey(final ItemStack input) {
            final ItemStack key = this.keyGen.get();
            return key.func_77973_b() == input.func_77973_b() && key.func_77960_j() == input.func_77960_j();
        }
        
        public ItemStack getKey() {
            return this.keyGen.get();
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase();
        }
        
        @Nullable
        public static LockType fromMeta(final int id) {
            for (final LockType type : values()) {
                if (type.getMeta() == id) {
                    return type;
                }
            }
            return null;
        }
    }
}
