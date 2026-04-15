// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.distribution;

import java.util.Collections;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;

public class DistParserDecoration extends DistParserSurface
{
    @Override
    protected List<WeightedBlock> generateDefaultMaterial() {
        return Collections.singletonList(new WeightedBlock((Block)Blocks.field_150349_c, -1));
    }
    
    @Override
    protected String getDefaultGenerator() {
        return "decoration";
    }
}
