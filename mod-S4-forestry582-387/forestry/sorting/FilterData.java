// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting;

import java.util.NoSuchElementException;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import javax.annotation.Nullable;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IFilterData;

public class FilterData implements IFilterData
{
    @Nullable
    private ISpeciesRoot root;
    @Nullable
    private IIndividual individual;
    @Nullable
    private ISpeciesType type;
    
    public FilterData(@Nullable final ISpeciesRoot root, @Nullable final IIndividual individual, @Nullable final ISpeciesType type) {
        this.root = root;
        this.individual = individual;
        this.type = type;
    }
    
    @Override
    public ISpeciesRoot getRoot() {
        if (this.root == null) {
            throw new NoSuchElementException("No root present");
        }
        return this.root;
    }
    
    @Override
    public IIndividual getIndividual() {
        if (this.individual == null) {
            throw new NoSuchElementException("No individual present");
        }
        return this.individual;
    }
    
    @Override
    public ISpeciesType getType() {
        if (this.type == null) {
            throw new NoSuchElementException("No type present");
        }
        return this.type;
    }
    
    @Override
    public boolean isPresent() {
        return this.root != null && this.individual != null && this.type != null;
    }
}
