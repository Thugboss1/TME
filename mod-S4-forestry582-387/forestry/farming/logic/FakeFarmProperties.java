// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import forestry.api.farming.IFarmableInfo;
import forestry.api.farming.IFarmable;
import java.util.Collections;
import forestry.api.farming.ISoil;
import java.util.Collection;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmLogic;
import forestry.api.farming.IFarmProperties;

public class FakeFarmProperties implements IFarmProperties
{
    private final IFarmLogic logic;
    
    public FakeFarmProperties(final IFarmLogic logic) {
        this.logic = logic;
    }
    
    @Override
    public void registerFarmables(final String identifier) {
    }
    
    @Override
    public void registerSoil(final ItemStack resource, final IBlockState soilState, final boolean hasMetaData) {
    }
    
    @Override
    public void addGermlings(final ItemStack... germlings) {
    }
    
    @Override
    public void addGermlings(final Collection<ItemStack> germlings) {
    }
    
    @Override
    public void addProducts(final Collection<ItemStack> products) {
    }
    
    @Override
    public void addProducts(final ItemStack... products) {
    }
    
    @Override
    public boolean isAcceptedSoil(final IBlockState blockState) {
        return false;
    }
    
    @Override
    public boolean isAcceptedResource(final ItemStack itemStack) {
        return false;
    }
    
    @Override
    public Collection<ISoil> getSoils() {
        return (Collection<ISoil>)Collections.emptySet();
    }
    
    @Override
    public Collection<IFarmable> getFarmables() {
        return (Collection<IFarmable>)Collections.emptySet();
    }
    
    @Override
    public Collection<IFarmableInfo> getFarmableInfo() {
        return (Collection<IFarmableInfo>)Collections.emptySet();
    }
    
    @Override
    public IFarmLogic getLogic(final boolean manuel) {
        return this.logic;
    }
}
