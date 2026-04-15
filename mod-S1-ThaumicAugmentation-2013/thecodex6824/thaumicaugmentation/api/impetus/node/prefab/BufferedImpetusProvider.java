// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.impetus.node.prefab;

import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import net.minecraft.util.math.BlockPos;
import thecodex6824.thaumicaugmentation.api.impetus.IImpetusStorage;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusProvider;

public class BufferedImpetusProvider extends ImpetusNode implements IImpetusProvider
{
    protected IImpetusStorage buffer;
    
    public BufferedImpetusProvider(final int totalInputs, final int totalOutputs, final IImpetusStorage owning) {
        this(totalInputs, totalOutputs, new DimensionalBlockPos(new BlockPos(0, 0, 0), 0), owning);
    }
    
    public BufferedImpetusProvider(final int totalInputs, final int totalOutputs, final DimensionalBlockPos location, final IImpetusStorage storage) {
        super(totalInputs, totalOutputs, location);
        this.buffer = storage;
    }
    
    @Override
    public long provide(final long energy, final boolean simulate) {
        return this.buffer.extractEnergy(energy, simulate);
    }
    
    public IImpetusStorage getProvider() {
        return this.buffer;
    }
}
