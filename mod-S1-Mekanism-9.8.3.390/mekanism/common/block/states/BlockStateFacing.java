// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block.states;

import net.minecraft.block.properties.IProperty;
import mekanism.common.base.IFactory;
import mekanism.common.tier.BaseTier;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.Block;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockStateContainer;

public class BlockStateFacing extends BlockStateContainer
{
    public static final PropertyDirection facingProperty;
    
    public BlockStateFacing(final Block block, final PropertyEnum<?> typeProperty, final PropertyBool activeProperty, final PropertyEnum<BaseTier> tierProperty, final PropertyEnum<IFactory.RecipeType> recipeProperty) {
        super(block, new IProperty[] { (IProperty)BlockStateFacing.facingProperty, (IProperty)typeProperty, (IProperty)activeProperty, (IProperty)tierProperty, (IProperty)recipeProperty });
    }
    
    public BlockStateFacing(final Block block, final PropertyEnum<?> typeProperty, final PropertyBool activeProperty) {
        super(block, new IProperty[] { (IProperty)BlockStateFacing.facingProperty, (IProperty)typeProperty, (IProperty)activeProperty });
    }
    
    public BlockStateFacing(final Block block, final PropertyEnum<?> typeProperty) {
        super(block, new IProperty[] { (IProperty)BlockStateFacing.facingProperty, (IProperty)typeProperty });
    }
    
    public BlockStateFacing(final Block block) {
        super(block, new IProperty[] { (IProperty)BlockStateFacing.facingProperty });
    }
    
    static {
        facingProperty = PropertyDirection.func_177714_a("facing");
    }
}
