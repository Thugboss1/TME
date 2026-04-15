// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.item;

public interface IExoflameHeatable
{
    boolean canSmelt();
    
    int getBurnTime();
    
    void boostBurnTime();
    
    void boostCookTime();
}
