// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.block.property;

import java.util.Collection;
import java.util.Arrays;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.PropertyDirection;

public interface IVerticallyDirectionalBlock
{
    public static final PropertyDirection DIRECTION = PropertyDirection.func_177713_a("ta_direction_v", (Collection)Arrays.asList(EnumFacing.DOWN, EnumFacing.UP));
}
