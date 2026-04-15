// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.recipes;

import com.google.common.base.Preconditions;
import net.minecraftforge.fluids.FluidStack;
import forestry.api.recipes.IHygroregulatorRecipe;

public class HygroregulatorRecipe implements IHygroregulatorRecipe
{
    private final FluidStack liquid;
    private final int transferTime;
    private final float humidChange;
    private final float tempChange;
    
    public HygroregulatorRecipe(final FluidStack liquid, final int transferTime, final float humidChange, final float tempChange) {
        Preconditions.checkNotNull((Object)liquid);
        Preconditions.checkArgument(transferTime > 0);
        this.liquid = liquid;
        this.transferTime = transferTime;
        this.humidChange = humidChange;
        this.tempChange = tempChange;
    }
    
    @Override
    public FluidStack getResource() {
        return this.liquid;
    }
    
    @Override
    public int getTransferTime() {
        return this.transferTime;
    }
    
    @Override
    public float getHumidChange() {
        return this.humidChange;
    }
    
    @Override
    public float getTempChange() {
        return this.tempChange;
    }
}
