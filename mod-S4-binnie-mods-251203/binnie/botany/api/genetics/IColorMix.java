// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.genetics;

public interface IColorMix
{
    IFlowerColor getColorFirst();
    
    IFlowerColor getColorSecond();
    
    boolean isMutation(final IFlowerColor p0, final IFlowerColor p1);
    
    int getChance();
    
    IFlowerColor getResult();
}
