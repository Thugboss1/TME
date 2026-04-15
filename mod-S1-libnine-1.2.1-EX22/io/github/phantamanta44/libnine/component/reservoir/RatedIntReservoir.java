// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.component.reservoir;

public class RatedIntReservoir extends DelegatedIntReservoir
{
    private final int rateInwards;
    private final int rateOutwards;
    
    public RatedIntReservoir(final IIntReservoir backing, final int rateInwards, final int rateOutwards) {
        super(backing);
        this.rateInwards = rateInwards;
        this.rateOutwards = rateOutwards;
    }
    
    @Override
    public int draw(final int amount, final boolean notSimulated) {
        return (this.rateOutwards == -1) ? super.draw(amount, notSimulated) : ((this.rateOutwards == 0) ? 0 : super.draw(Math.min(amount, this.rateOutwards), notSimulated));
    }
    
    @Override
    public int offer(final int amount, final boolean notSimulated) {
        return (this.rateInwards == -1) ? super.offer(amount, notSimulated) : ((this.rateInwards == 0) ? 0 : super.offer(Math.min(amount, this.rateInwards), notSimulated));
    }
}
