// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api.restrictions;

import java.util.List;

public class Restriction
{
    public static final Restriction OVERWORLD;
    public static final Restriction NETHER;
    public static final Restriction END;
    public static final Restriction NONE;
    private BiomeRestriction biomeRestriction;
    private DimensionRestriction dimensionRestriction;
    
    private Restriction() {
        this(BiomeRestriction.NONE);
    }
    
    public Restriction(final BiomeRestriction biomeRestriction) {
        this(biomeRestriction, DimensionRestriction.NONE);
    }
    
    public Restriction(final DimensionRestriction dimensionRestriction) {
        this(BiomeRestriction.NONE, dimensionRestriction);
    }
    
    public Restriction(final BiomeRestriction biomeRestriction, final DimensionRestriction dimensionRestriction) {
        this.biomeRestriction = biomeRestriction;
        this.dimensionRestriction = dimensionRestriction;
    }
    
    public List<String> getBiomeRestrictions() {
        return this.biomeRestriction.toStringList();
    }
    
    public String getDimensionRestriction() {
        return this.dimensionRestriction.getDimensionName();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof Restriction)) {
            return false;
        }
        final Restriction other = (Restriction)obj;
        return other.biomeRestriction.equals(this.biomeRestriction) && other.dimensionRestriction.equals(this.dimensionRestriction);
    }
    
    @Override
    public String toString() {
        return this.dimensionRestriction.toString() + ", " + this.biomeRestriction.toString();
    }
    
    @Override
    public int hashCode() {
        return this.dimensionRestriction.hashCode() ^ this.biomeRestriction.hashCode();
    }
    
    static {
        OVERWORLD = new Restriction(DimensionRestriction.OVERWORLD);
        NETHER = new Restriction(DimensionRestriction.NETHER);
        END = new Restriction(DimensionRestriction.END);
        NONE = new Restriction();
    }
}
