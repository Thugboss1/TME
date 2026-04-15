// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.farming;

import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import java.util.Collection;
import java.util.function.BiFunction;

public interface IFarmRegistry
{
    @Deprecated
    void registerLogic(final String p0, final IFarmLogic p1);
    
    IFarmProperties registerLogic(final String p0, final IFarmProperties p1);
    
    IFarmProperties registerLogic(final String p0, final BiFunction<IFarmProperties, Boolean, IFarmLogic> p1, final String... p2);
    
    void registerFarmables(final String p0, final IFarmable... p1);
    
    Collection<IFarmable> getFarmables(final String p0);
    
    IFarmableInfo getFarmableInfo(final String p0);
    
    @Nullable
    @Deprecated
    default IFarmLogic createLogic(final ISimpleFarmLogic simpleFarmLogic) {
        return null;
    }
    
    void registerFertilizer(final ItemStack p0, final int p1);
    
    int getFertilizeValue(final ItemStack p0);
    
    @Deprecated
    IFarmProperties createFakeInstance(final IFarmLogic p0);
    
    @Nullable
    IFarmLogic createCropLogic(final IFarmProperties p0, final boolean p1, final ISimpleFarmLogic p2);
    
    @Nullable
    IFarmProperties getProperties(final String p0);
}
