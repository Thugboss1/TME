// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.distribution;

import javax.annotation.Nonnull;
import cofh.cofhworld.world.distribution.DistributionSurface;
import cofh.cofhworld.world.distribution.DistributionTopBlock;
import cofh.cofhworld.parser.variables.BlockData;
import java.util.ArrayList;
import cofh.cofhworld.world.distribution.Distribution;
import org.apache.logging.log4j.Logger;
import cofh.cofhworld.data.numbers.INumberProvider;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.shade.com.typesafe.config.Config;
import java.util.Arrays;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import cofh.cofhworld.parser.distribution.base.AbstractDistParser;

public class DistParserSurface extends AbstractDistParser
{
    @Override
    protected List<WeightedBlock> generateDefaultMaterial() {
        return Arrays.asList(new WeightedBlock(Blocks.field_150348_b, -1), new WeightedBlock(Blocks.field_150346_d, -1), new WeightedBlock((Block)Blocks.field_150349_c, -1), new WeightedBlock((Block)Blocks.field_150354_m, -1), new WeightedBlock(Blocks.field_150351_n, -1), new WeightedBlock(Blocks.field_150433_aE, -1), new WeightedBlock(Blocks.field_150350_a, -1), new WeightedBlock((Block)Blocks.field_150355_j, -1));
    }
    
    @Nonnull
    @Override
    protected Distribution getFeature(final String featureName, final Config genObject, final WorldGenerator gen, final INumberProvider numClusters, final boolean retrogen, final Logger log) {
        List<WeightedBlock> matList = this.defaultMaterial;
        if (genObject.hasPath("material")) {
            matList = new ArrayList<WeightedBlock>();
            if (!BlockData.parseBlockList(genObject.getValue("material"), matList, false)) {
                log.warn("Invalid material list! Using default list.");
                matList = this.defaultMaterial;
            }
        }
        if (genObject.hasPath("follow-terrain") && genObject.getBoolean("follow-terrain")) {
            return new DistributionTopBlock(featureName, gen, matList, numClusters, retrogen);
        }
        return new DistributionSurface(featureName, gen, matList, numClusters, retrogen);
    }
}
