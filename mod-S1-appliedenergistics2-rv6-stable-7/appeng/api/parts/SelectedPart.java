// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.parts;

import appeng.api.util.AEPartLocation;

public class SelectedPart
{
    public final IPart part;
    public final IFacadePart facade;
    public final AEPartLocation side;
    
    public SelectedPart() {
        this.part = null;
        this.facade = null;
        this.side = AEPartLocation.INTERNAL;
    }
    
    public SelectedPart(final IPart part, final AEPartLocation side) {
        this.part = part;
        this.facade = null;
        this.side = side;
    }
    
    public SelectedPart(final IFacadePart facade, final AEPartLocation side) {
        this.part = null;
        this.facade = facade;
        this.side = side;
    }
}
