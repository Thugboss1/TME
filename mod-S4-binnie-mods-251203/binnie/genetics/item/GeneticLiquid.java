// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.item;

import net.minecraftforge.fluids.FluidStack;
import binnie.core.liquid.FluidContainerType;
import net.minecraft.util.ResourceLocation;
import binnie.genetics.Genetics;
import binnie.core.liquid.FluidType;
import binnie.core.liquid.IFluidDefinition;

public enum GeneticLiquid implements IFluidDefinition
{
    GrowthMedium("growth.medium", 15460533), 
    Bacteria("bacteria", 14203521), 
    BacteriaPoly("bacteria.poly", 11443396), 
    RawDNA("dna.raw", 15089129), 
    BacteriaVector("bacteria.vector", 15960958);
    
    private final FluidType type;
    
    private GeneticLiquid(final String ident, final int color) {
        this.type = new FluidType(ident, String.format("%s.fluid.%s.%s", Genetics.instance.getModId(), "GeneticLiquid", this.name()), color).setTextures(new ResourceLocation(Genetics.instance.getModId(), "blocks/liquids/" + ident.replace(".", "_"))).setColor(16777215).setContainerColor(color).setPlaceHandler(type -> this.ordinal() == 0 || type == FluidContainerType.CYLINDER).setShowHandler(type -> type == FluidContainerType.CYLINDER);
    }
    
    @Override
    public String toString() {
        return this.type.toString();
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
