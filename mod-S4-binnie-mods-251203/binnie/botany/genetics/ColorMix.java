// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics;

import binnie.botany.api.genetics.IFlowerColor;
import binnie.botany.api.genetics.IColorMix;

public final class ColorMix implements IColorMix
{
    private final IFlowerColor colorFirst;
    private final IFlowerColor colorSecond;
    private final IFlowerColor result;
    private final int chance;
    
    public ColorMix(final IFlowerColor colorFirst, final IFlowerColor colorSecond, final IFlowerColor result, final int chance) {
        this.colorFirst = colorFirst;
        this.colorSecond = colorSecond;
        this.result = result;
        this.chance = chance;
    }
    
    @Override
    public IFlowerColor getColorFirst() {
        return this.colorFirst;
    }
    
    @Override
    public IFlowerColor getColorSecond() {
        return this.colorSecond;
    }
    
    @Override
    public boolean isMutation(final IFlowerColor colorFirst, final IFlowerColor colorSecond) {
        return (colorFirst == this.colorFirst && colorSecond == this.colorSecond) || (colorFirst == this.colorSecond && colorSecond == this.colorFirst);
    }
    
    @Override
    public int getChance() {
        return this.chance;
    }
    
    @Override
    public IFlowerColor getResult() {
        return this.result;
    }
}
