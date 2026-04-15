// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.impetus.node.prefab;

import thecodex6824.thaumicaugmentation.api.impetus.node.NodeHelper;
import thecodex6824.thaumicaugmentation.api.impetus.node.ConsumeResult;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import net.minecraft.util.math.BlockPos;
import thecodex6824.thaumicaugmentation.api.impetus.IImpetusStorage;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusConsumer;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusProvider;

public class BufferedImpetusProsumer extends ImpetusNode implements IImpetusProvider, IImpetusConsumer
{
    protected IImpetusStorage buffer;
    
    public BufferedImpetusProsumer(final int totalInputs, final int totalOutputs, final IImpetusStorage owning) {
        this(totalInputs, totalOutputs, new DimensionalBlockPos(new BlockPos(0, 0, 0), 0), owning);
    }
    
    public BufferedImpetusProsumer(final int totalInputs, final int totalOutputs, final DimensionalBlockPos location, final IImpetusStorage storage) {
        super(totalInputs, totalOutputs, location);
        this.buffer = storage;
    }
    
    @Override
    public long provide(final long energy, final boolean simulate) {
        return this.buffer.extractEnergy(energy, simulate);
    }
    
    @Override
    public ConsumeResult consume(long amount, final boolean simulate) {
        amount = Math.min(amount, this.buffer.receiveEnergy(Long.MAX_VALUE, true));
        final ConsumeResult pair = NodeHelper.consumeImpetusFromConnectedProviders(amount, this, simulate);
        return new ConsumeResult(this.buffer.receiveEnergy(pair.energyConsumed, simulate), pair.paths);
    }
    
    public IImpetusStorage getProsumer() {
        return this.buffer;
    }
}
