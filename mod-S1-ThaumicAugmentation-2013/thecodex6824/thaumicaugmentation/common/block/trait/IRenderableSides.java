// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block.trait;

import net.minecraft.util.EnumFacing;
import java.util.List;
import net.minecraftforge.common.property.IUnlistedProperty;

public interface IRenderableSides
{
    public static final IUnlistedProperty<List<EnumFacing>> SIDES = new IUnlistedProperty<List<EnumFacing>>() {
        public String getName() {
            return "ta_renderable_sides";
        }
        
        public Class<List<EnumFacing>> getType() {
            return (Class<List<EnumFacing>>)List.class;
        }
        
        public boolean isValid(final List<EnumFacing> value) {
            return value != null;
        }
        
        public String valueToString(final List<EnumFacing> value) {
            return value.toString();
        }
    };
}
