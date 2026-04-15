// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import forestry.api.farming.IFarmProperties;

public abstract class FarmLogicSoil extends FarmLogic
{
    public FarmLogicSoil(final IFarmProperties properties, final boolean isManual) {
        super(properties, isManual);
    }
    
    protected boolean isAcceptedSoil(final IBlockState blockState) {
        return this.properties.isAcceptedSoil(blockState);
    }
    
    @Override
    public boolean isAcceptedResource(final ItemStack itemStack) {
        return this.properties.isAcceptedResource(itemStack);
    }
}
