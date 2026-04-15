// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.recipe;

public interface IFocus<V>
{
    V getValue();
    
    Mode getMode();
    
    public enum Mode
    {
        INPUT, 
        OUTPUT;
    }
}
