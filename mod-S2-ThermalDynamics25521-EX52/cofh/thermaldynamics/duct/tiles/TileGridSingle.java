// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.tiles;

import java.util.Collections;
import javax.annotation.Nullable;
import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import cofh.thermaldynamics.duct.Duct;

public abstract class TileGridSingle extends TileGrid
{
    final DuctToken token;
    final DuctUnit unit;
    
    public TileGridSingle(final DuctToken token, final Duct ductType) {
        this.token = token;
        this.unit = this.createDuctUnit(token, ductType);
    }
    
    protected abstract DuctUnit createDuctUnit(final DuctToken p0, final Duct p1);
    
    @Nullable
    public <T extends DuctUnit<T, G, C>, G extends MultiBlockGrid<T>, C> T getDuct(final DuctToken<T, G, C> token) {
        if (token == this.token) {
            return (T)this.unit;
        }
        return null;
    }
    
    @Override
    public Iterable<DuctUnit> getDuctUnits() {
        return (Iterable<DuctUnit>)Collections.singleton(this.unit);
    }
    
    @Override
    public Duct getDuctType() {
        return this.unit.getDuctType();
    }
}
