// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

public interface IAlleleProperty<A extends IAlleleProperty<A>> extends IAllele, Comparable<A>
{
    int compareTo(final A p0);
}
