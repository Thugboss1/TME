// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.farming;

import java.util.Collection;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;

public interface IFarmProperties
{
    default void registerSoil(final ItemStack resource, final IBlockState soilState) {
        this.registerSoil(resource, soilState, false);
    }
    
    void registerSoil(final ItemStack p0, final IBlockState p1, final boolean p2);
    
    void addGermlings(final ItemStack... p0);
    
    void addGermlings(final Collection<ItemStack> p0);
    
    void addProducts(final ItemStack... p0);
    
    void addProducts(final Collection<ItemStack> p0);
    
    void registerFarmables(final String p0);
    
    boolean isAcceptedSoil(final IBlockState p0);
    
    boolean isAcceptedResource(final ItemStack p0);
    
    Collection<ISoil> getSoils();
    
    Collection<IFarmable> getFarmables();
    
    Collection<IFarmableInfo> getFarmableInfo();
    
    IFarmLogic getLogic(final boolean p0);
}
