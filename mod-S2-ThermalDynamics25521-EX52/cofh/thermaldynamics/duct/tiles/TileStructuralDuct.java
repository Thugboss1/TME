// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.tiles;

import cofh.thermaldynamics.duct.Duct;
import java.util.Collections;
import javax.annotation.Nullable;
import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import cofh.thermaldynamics.duct.TDDucts;
import cofh.thermaldynamics.duct.DuctUnitStructural;

public class TileStructuralDuct extends TileGrid
{
    DuctUnitStructural structural;
    
    public TileStructuralDuct() {
        this.structural = new DuctUnitStructural(this, TDDucts.structure);
    }
    
    @Nullable
    public <T extends DuctUnit<T, G, C>, G extends MultiBlockGrid<T>, C> T getDuct(final DuctToken<T, G, C> token) {
        if (token == DuctToken.STRUCTURAL) {
            return (T)this.structural;
        }
        return null;
    }
    
    @Override
    public Iterable<DuctUnit> getDuctUnits() {
        return (Iterable<DuctUnit>)Collections.singleton(this.structural);
    }
    
    @Override
    public Duct getDuctType() {
        return TDDucts.structure;
    }
}
