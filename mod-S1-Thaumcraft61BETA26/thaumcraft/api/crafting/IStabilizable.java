// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.crafting;

@Deprecated
public interface IStabilizable
{
    @Deprecated
    void addStability();
    
    @Deprecated
    EnumStability getStability();
    
    @Deprecated
    public enum EnumStability
    {
        VERY_STABLE, 
        STABLE, 
        UNSTABLE, 
        VERY_UNSTABLE;
    }
}
