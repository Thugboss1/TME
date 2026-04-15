// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.items;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.ResourceLocation;
import binnie.core.liquid.FluidContainerType;
import binnie.extratrees.ExtraTrees;
import binnie.core.liquid.FluidType;
import binnie.core.liquid.ILiquidDefinition;

public enum ExtraTreeLiquid implements ILiquidDefinition
{
    Sap("sap", 12481858), 
    Resin("resin", 13199360), 
    Latex("latex", 14212041), 
    Turpentine("turpentine", 7951162);
    
    private final FluidType type;
    
    private ExtraTreeLiquid(final String ident, final int color) {
        this.type = new FluidType(ident, String.format("%s.fluid.%s.%s", ExtraTrees.instance.getModId(), "ExtraTreeLiquid", this.name()), color).setShowHandler(type -> type == FluidContainerType.CAN || type == FluidContainerType.CAPSULE).setTransparency(255).setTextures(new ResourceLocation("extratrees", "blocks/liquids/" + ident));
    }
    
    @Override
    public FluidStack get(final int amount) {
        return this.type.get(amount);
    }
    
    @Override
    public FluidType getType() {
        return this.type;
    }
}
