// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.tiles;

import cofh.thermaldynamics.duct.light.DuctUnitLight;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.TDDucts;

public class TileDuctLight extends TileGridSingle
{
    public TileDuctLight() {
        super(DuctToken.LIGHT, TDDucts.lightDuct);
    }
    
    @Override
    protected DuctUnit createDuctUnit(final DuctToken token, final Duct ductType) {
        return new DuctUnitLight(this, ductType);
    }
}
