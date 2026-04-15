// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.parts;

public enum CableRenderMode
{
    STANDARD(false), 
    CABLE_VIEW(true);
    
    public final boolean transparentFacades;
    public final boolean opaqueFacades;
    
    private CableRenderMode(final boolean hideFacades) {
        this.transparentFacades = hideFacades;
        this.opaqueFacades = !hideFacades;
    }
}
