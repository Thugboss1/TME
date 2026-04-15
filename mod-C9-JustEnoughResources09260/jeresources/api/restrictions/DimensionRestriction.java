// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api.restrictions;

import net.minecraftforge.common.DimensionManager;
import net.minecraft.world.DimensionType;

public class DimensionRestriction
{
    public static final DimensionRestriction OVERWORLD;
    public static final DimensionRestriction NETHER;
    public static final DimensionRestriction END;
    public static final DimensionRestriction NONE;
    private Type type;
    private String name;
    
    private DimensionRestriction() {
        this.type = Type.NONE;
    }
    
    public DimensionRestriction(final DimensionType type) {
        this(Type.WHITELIST, type.func_186065_b());
    }
    
    public DimensionRestriction(final Type type, final DimensionType dimensionType) {
        this(type, dimensionType.func_186065_b());
    }
    
    public DimensionRestriction(final int dim) {
        this(DimensionManager.getProviderType(dim));
    }
    
    public DimensionRestriction(final Type type, final int dim) {
        this(type, DimensionManager.getProviderType(dim));
    }
    
    public DimensionRestriction(final String name) {
        this(Type.WHITELIST, name);
    }
    
    public DimensionRestriction(final Type type, final String name) {
        this.type = type;
        this.name = name;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof DimensionRestriction) {
            final DimensionRestriction other = (DimensionRestriction)obj;
            return this.type == other.type && this.name.equals(other.name);
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "Dimension: " + ((this.type == Type.NONE) ? "None" : (this.type.name() + " " + this.name));
    }
    
    @Override
    public int hashCode() {
        return (this.type == Type.NONE) ? super.hashCode() : (this.type.hashCode() ^ this.name.hashCode());
    }
    
    public String getDimensionName() {
        return (this.type == Type.NONE) ? "all" : this.name;
    }
    
    static {
        OVERWORLD = new DimensionRestriction(0);
        NETHER = new DimensionRestriction(-1);
        END = new DimensionRestriction(1);
        NONE = new DimensionRestriction();
    }
}
