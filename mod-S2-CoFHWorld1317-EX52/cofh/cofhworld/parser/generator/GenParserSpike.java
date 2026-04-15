// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.generator;

import javax.annotation.Nonnull;
import cofh.cofhworld.world.generator.WorldGenSpike;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import org.apache.logging.log4j.Logger;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.generator.base.AbstractGenParserBlock;

public class GenParserSpike extends AbstractGenParserBlock
{
    @Nonnull
    @Override
    public WorldGenerator parseGenerator(final String generatorName, final Config genObject, final Logger log, final List<WeightedBlock> resList, final List<WeightedBlock> matList) {
        final WorldGenSpike r = new WorldGenSpike(resList, matList);
        if (genObject.hasPath("min-height")) {
            r.minHeight = genObject.getInt("min-height");
        }
        if (genObject.hasPath("height-variance")) {
            r.heightVariance = genObject.getInt("height-variance");
        }
        if (genObject.hasPath("size-variance")) {
            r.sizeVariance = genObject.getInt("size-variance");
        }
        if (genObject.hasPath("position-variance")) {
            r.positionVariance = genObject.getInt("position-variance");
        }
        if (genObject.hasPath("large-spikes")) {
            r.largeSpikes = genObject.getBoolean("large-spikes");
        }
        if (genObject.hasPath("large-spike-chance")) {
            r.largeSpikeChance = genObject.getInt("large-spike-chance");
        }
        if (genObject.hasPath("min-large-spike-height-gain")) {
            r.minLargeSpikeHeightGain = genObject.getInt("min-large-spike-height-gain");
        }
        if (genObject.hasPath("large-spike-height-variance")) {
            r.largeSpikeHeightVariance = genObject.getInt("large-spike-height-variance");
        }
        if (genObject.hasPath("large-spike-filler-size")) {
            r.largeSpikeFillerSize = genObject.getInt("large-spike-filler-size");
        }
        return r;
    }
}
