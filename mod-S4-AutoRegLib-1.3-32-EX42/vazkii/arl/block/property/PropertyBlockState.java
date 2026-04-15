// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.block.property;

import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;

public class PropertyBlockState implements IUnlistedProperty<IBlockState>
{
    public String getName() {
        return "state";
    }
    
    public boolean isValid(final IBlockState value) {
        return true;
    }
    
    public Class<IBlockState> getType() {
        return IBlockState.class;
    }
    
    public String valueToString(final IBlockState value) {
        return value.toString();
    }
}
