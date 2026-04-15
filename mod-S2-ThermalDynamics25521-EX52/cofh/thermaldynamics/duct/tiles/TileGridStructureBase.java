// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.tiles;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.GridStructural;
import javax.annotation.OverridingMethodsMustInvokeSuper;
import javax.annotation.Nullable;
import cofh.thermaldynamics.multiblock.ISingleTick;
import cofh.thermaldynamics.util.TickHandler;
import cofh.thermaldynamics.duct.DuctUnitStructural;
import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import java.util.Iterator;
import com.google.common.collect.ImmutableSortedMap;
import java.util.Map;

public abstract class TileGridStructureBase extends TileGrid
{
    private Map<DuctToken, DuctUnit> ducts;
    
    public TileGridStructureBase() {
        this.ducts = null;
    }
    
    public <T extends TileGridStructureBase> T addDuctUnits(final DuctToken token, final DuctUnit unit) {
        final ImmutableSortedMap.Builder<DuctToken, DuctUnit> builder = (ImmutableSortedMap.Builder<DuctToken, DuctUnit>)ImmutableSortedMap.naturalOrder();
        if (this.ducts != null) {
            for (final Map.Entry<DuctToken, DuctUnit> entry : this.ducts.entrySet()) {
                if (!entry.getKey().equals(token)) {
                    builder.put((Object)entry.getKey(), (Object)entry.getValue());
                }
            }
        }
        builder.put((Object)token, (Object)unit);
        this.ducts = (Map<DuctToken, DuctUnit>)builder.build();
        return (T)this;
    }
    
    @Nullable
    @OverridingMethodsMustInvokeSuper
    public <T extends DuctUnit<T, G, C>, G extends MultiBlockGrid<T>, C> T getDuct(final DuctToken<T, G, C> token) {
        final DuctUnit ductUnit = this.ducts.get(token);
        if (ductUnit == null && token == DuctToken.STRUCTURAL) {
            final ImmutableSortedMap.Builder<DuctToken, DuctUnit> builder = (ImmutableSortedMap.Builder<DuctToken, DuctUnit>)ImmutableSortedMap.naturalOrder();
            builder.putAll((Map)this.ducts);
            final DuctUnitStructural structural;
            builder.put((Object)DuctToken.STRUCTURAL, (Object)(structural = new DuctUnitStructural(this, this.ducts.get(this.getPrimaryDuctToken()))));
            TickHandler.addMultiBlockToNextTickBatch(structural);
            this.ducts = (Map<DuctToken, DuctUnit>)builder.build();
            return (T)structural;
        }
        return (T)ductUnit;
    }
    
    protected abstract DuctToken getPrimaryDuctToken();
    
    public DuctUnit getPrimaryDuctUnit() {
        return this.getDuct((DuctToken<DuctUnit, MultiBlockGrid, Object>)this.getPrimaryDuctToken());
    }
    
    @Override
    public Iterable<DuctUnit> getDuctUnits() {
        return this.ducts.values();
    }
    
    @Nullable
    public DuctUnitStructural getStructureUnitIfPresent() {
        return this.ducts.get(DuctToken.STRUCTURAL);
    }
    
    @Override
    public boolean isPowered() {
        final DuctUnitStructural ductUnit = this.ducts.get(DuctToken.STRUCTURAL);
        if (ductUnit != null && ductUnit.grid != null && ((GridStructural)ductUnit.grid).rs != null) {
            for (int i = 0; i < 16; ++i) {
                if (((GridStructural)ductUnit.grid).rs.redstoneLevels[i] > 0) {
                    return true;
                }
            }
        }
        return super.isPowered();
    }
    
    @Override
    public Duct getDuctType() {
        return this.getPrimaryDuctUnit().getDuctType();
    }
    
    @Override
    public TextureAtlasSprite getBaseIcon() {
        return this.getPrimaryDuctUnit().getBaseIcon();
    }
}
