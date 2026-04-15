// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.genetics;

import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.AlleleManager;
import forestry.api.apiculture.IAlleleBeeSpecies;
import binnie.extrabees.items.ItemHoneyComb;
import forestry.api.apiculture.IAlleleBeeSpeciesBuilder;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.IClassification;
import forestry.apiculture.genetics.alleles.AlleleBeeSpecies;

public class ExtraBeeSpecies extends AlleleBeeSpecies
{
    private State state;
    
    public ExtraBeeSpecies(final String modId, final String uid, final String unlocalizedName, final String authority, final String unlocalizedDescription, final boolean dominant, final IClassification branch, final String binomial, final int primaryColor, final int secondaryColor) {
        super(modId, uid, unlocalizedName, authority, unlocalizedDescription, dominant, branch, binomial, primaryColor, secondaryColor);
        this.state = State.ACTIVE;
    }
    
    public IAlleleBeeSpeciesBuilder addProduct(final ItemStack product, final Float chance) {
        if ((product.func_190926_b() || ItemHoneyComb.isInvalidComb(product)) && this.state == State.ACTIVE) {
            this.state = State.INACTIVE;
            return (IAlleleBeeSpeciesBuilder)this;
        }
        return super.addProduct(product, chance);
    }
    
    public IAlleleBeeSpeciesBuilder addSpecialty(final ItemStack specialty, final Float chance) {
        if ((specialty.func_190926_b() || ItemHoneyComb.isInvalidComb(specialty)) && this.state == State.ACTIVE) {
            this.state = State.INACTIVE;
            return (IAlleleBeeSpeciesBuilder)this;
        }
        return super.addSpecialty(specialty, chance);
    }
    
    public IAlleleBeeSpecies build() {
        if (this.state == State.INACTIVE && this.state != State.ACTIVE) {
            AlleleManager.alleleRegistry.blacklistAllele(this.getUID());
        }
        return super.build();
    }
    
    public boolean isActive() {
        return this.state == State.ACTIVE;
    }
    
    public enum State
    {
        ACTIVE, 
        INACTIVE, 
        DEPRECATED;
    }
}
