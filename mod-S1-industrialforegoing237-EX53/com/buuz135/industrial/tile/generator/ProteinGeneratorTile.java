// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.generator;

import com.buuz135.industrial.proxy.FluidsRegistry;
import net.minecraftforge.fluids.Fluid;
import com.buuz135.industrial.proxy.BlockRegistry;

public class ProteinGeneratorTile extends AbstractReactorGeneratorTile
{
    public ProteinGeneratorTile() {
        super(ProteinReactorTile.class.getName().hashCode(), BlockRegistry.proteinGeneratorBlock.powerGeneration);
    }
    
    @Override
    public Fluid getFluid() {
        return FluidsRegistry.PROTEIN;
    }
}
