// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block.trait;

import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;

public interface IStoredBlockstate
{
    public static final IUnlistedProperty<IBlockState> BLOCKSTATE = new IUnlistedProperty<IBlockState>() {
        public String getName() {
            return "ta_blockstate";
        }
        
        public Class<IBlockState> getType() {
            return IBlockState.class;
        }
        
        public boolean isValid(final IBlockState value) {
            return value != null;
        }
        
        public String valueToString(final IBlockState value) {
            return value.toString();
        }
    };
}
