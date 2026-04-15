// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import forestry.api.farming.ISoil;

class Soil implements ISoil
{
    private final ItemStack resource;
    private final IBlockState soilState;
    private final boolean hasMetaData;
    
    public Soil(final ItemStack resource, final IBlockState soilState, final boolean hasMetaData) {
        this.resource = resource;
        this.soilState = soilState;
        this.hasMetaData = hasMetaData;
    }
    
    @Override
    public ItemStack getResource() {
        return this.resource;
    }
    
    @Override
    public IBlockState getSoilState() {
        return this.soilState;
    }
    
    @Override
    public boolean hasMetaData() {
        return this.hasMetaData;
    }
}
