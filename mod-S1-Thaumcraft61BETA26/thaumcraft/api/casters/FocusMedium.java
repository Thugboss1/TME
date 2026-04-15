// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.casters;

public abstract class FocusMedium extends FocusNode
{
    @Override
    public IFocusElement.EnumUnitType getType() {
        return IFocusElement.EnumUnitType.MEDIUM;
    }
    
    @Override
    public final EnumSupplyType[] mustBeSupplied() {
        return (this instanceof FocusMediumRoot) ? null : new EnumSupplyType[] { EnumSupplyType.TRAJECTORY };
    }
    
    @Override
    public EnumSupplyType[] willSupply() {
        return new EnumSupplyType[] { EnumSupplyType.TARGET };
    }
    
    public boolean hasIntermediary() {
        return false;
    }
    
    public boolean execute(final Trajectory trajectory) {
        return true;
    }
}
