// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.alleles;

public interface IAlleleValue<V>
{
    boolean isDominant();
    
    V getValue();
}
