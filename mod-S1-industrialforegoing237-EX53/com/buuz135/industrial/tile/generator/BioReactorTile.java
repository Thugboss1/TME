// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.generator;

import com.buuz135.industrial.proxy.BlockRegistry;
import com.buuz135.industrial.proxy.FluidsRegistry;
import net.minecraftforge.fluids.Fluid;
import com.buuz135.industrial.api.recipe.BioReactorEntry;
import com.buuz135.industrial.api.recipe.IReactorEntry;
import java.util.List;

public class BioReactorTile extends AbstractReactorTile
{
    public BioReactorTile() {
        super(BioReactorTile.class.getName().hashCode());
    }
    
    @Override
    public List<IReactorEntry> getReactorsEntries() {
        return BioReactorEntry.BIO_REACTOR_ENTRIES;
    }
    
    @Override
    public Fluid getProducedFluid() {
        return FluidsRegistry.BIOFUEL;
    }
    
    @Override
    public int amountProduced() {
        return BlockRegistry.bioReactorBlock.getBaseAmount();
    }
}
