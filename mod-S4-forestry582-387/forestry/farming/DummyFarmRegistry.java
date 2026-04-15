// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming;

import net.minecraft.item.ItemStack;
import forestry.farming.logic.FakeFarmProperties;
import javax.annotation.Nullable;
import forestry.api.farming.ISimpleFarmLogic;
import java.util.function.BiFunction;
import forestry.api.farming.IFarmProperties;
import forestry.farming.logic.farmables.FarmableInfo;
import forestry.api.farming.IFarmableInfo;
import java.util.Collections;
import java.util.Collection;
import forestry.api.farming.IFarmable;
import forestry.api.farming.IFarmLogic;
import forestry.api.farming.IFarmRegistry;

public class DummyFarmRegistry implements IFarmRegistry
{
    @Override
    public void registerLogic(final String identifier, final IFarmLogic logic) {
    }
    
    @Override
    public void registerFarmables(final String identifier, final IFarmable... farmable) {
    }
    
    @Override
    public Collection<IFarmable> getFarmables(final String identifier) {
        return (Collection<IFarmable>)Collections.emptyList();
    }
    
    @Override
    public IFarmableInfo getFarmableInfo(final String identifier) {
        return new FarmableInfo(identifier);
    }
    
    @Override
    public IFarmProperties registerLogic(final String identifier, final IFarmProperties farmInstance) {
        return null;
    }
    
    @Override
    public IFarmProperties registerLogic(final String identifier, final BiFunction<IFarmProperties, Boolean, IFarmLogic> logicFactory, final String... farmablesIdentifiers) {
        return null;
    }
    
    @Nullable
    @Override
    public IFarmLogic createCropLogic(final IFarmProperties instance, final boolean isManual, final ISimpleFarmLogic simpleFarmLogic) {
        return null;
    }
    
    @Override
    public IFarmProperties createFakeInstance(final IFarmLogic logic) {
        return new FakeFarmProperties(logic);
    }
    
    @Override
    public void registerFertilizer(final ItemStack itemStack, final int value) {
    }
    
    @Override
    public int getFertilizeValue(final ItemStack itemStack) {
        return 0;
    }
    
    @Nullable
    @Override
    public IFarmProperties getProperties(final String identifier) {
        return null;
    }
}
