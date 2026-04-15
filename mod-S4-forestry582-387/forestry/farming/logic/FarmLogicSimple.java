// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmProperties;
import forestry.api.farming.ISimpleFarmLogic;

public class FarmLogicSimple extends FarmLogicCrops
{
    private final ISimpleFarmLogic simpleLogic;
    
    public FarmLogicSimple(final IFarmProperties instance, final boolean isManual, final ISimpleFarmLogic simpleLogic) {
        super(instance, isManual);
        this.simpleLogic = simpleLogic;
    }
    
    @Override
    public String getName() {
        return this.simpleLogic.getName();
    }
    
    @Override
    public ItemStack getIconItemStack() {
        return this.simpleLogic.getIconItemStack();
    }
}
