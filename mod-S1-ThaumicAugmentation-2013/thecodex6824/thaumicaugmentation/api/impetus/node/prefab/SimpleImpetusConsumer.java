// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.impetus.node.prefab;

import thecodex6824.thaumicaugmentation.api.impetus.node.NodeHelper;
import thecodex6824.thaumicaugmentation.api.impetus.node.ConsumeResult;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import net.minecraft.util.math.BlockPos;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusConsumer;

public class SimpleImpetusConsumer extends ImpetusNode implements IImpetusConsumer
{
    public SimpleImpetusConsumer(final int totalInputs, final int totalOutputs) {
        this(totalInputs, totalOutputs, new DimensionalBlockPos(new BlockPos(0, 0, 0), 0));
    }
    
    public SimpleImpetusConsumer(final int totalInputs, final int totalOutputs, final DimensionalBlockPos location) {
        super(totalInputs, totalOutputs, location);
    }
    
    @Override
    public ConsumeResult consume(final long amount, final boolean simulate) {
        return NodeHelper.consumeImpetusFromConnectedProviders(amount, this, simulate);
    }
}
