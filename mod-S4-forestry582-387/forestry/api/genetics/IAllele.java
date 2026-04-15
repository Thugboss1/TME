// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

public interface IAllele
{
    String getUID();
    
    default String getModID() {
        return "forestry";
    }
    
    boolean isDominant();
    
    @Deprecated
    String getName();
    
    default String getAlleleName() {
        return this.getName();
    }
    
    String getUnlocalizedName();
}
