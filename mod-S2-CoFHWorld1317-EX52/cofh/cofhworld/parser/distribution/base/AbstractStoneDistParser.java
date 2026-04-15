// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.distribution.base;

import java.util.Arrays;
import net.minecraft.init.Blocks;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;

public abstract class AbstractStoneDistParser extends AbstractDistParser
{
    @Override
    protected List<WeightedBlock> generateDefaultMaterial() {
        return Arrays.asList(new WeightedBlock(Blocks.field_150348_b, -1));
    }
}
