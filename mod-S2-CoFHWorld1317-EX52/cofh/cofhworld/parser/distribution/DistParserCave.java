// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.distribution;

import javax.annotation.Nonnull;
import cofh.cofhworld.parser.variables.NumberData;
import cofh.cofhworld.world.distribution.DistributionCave;
import cofh.cofhworld.world.distribution.Distribution;
import org.apache.logging.log4j.Logger;
import cofh.cofhworld.data.numbers.INumberProvider;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.distribution.base.AbstractStoneDistParser;

public class DistParserCave extends AbstractStoneDistParser
{
    @Nonnull
    @Override
    protected Distribution getFeature(final String featureName, final Config genObject, final WorldGenerator gen, final INumberProvider numClusters, final boolean retrogen, final Logger log) {
        final boolean ceiling = genObject.hasPath("ceiling") && genObject.getBoolean("ceiling");
        final DistributionCave cave = new DistributionCave(featureName, gen, ceiling, numClusters, retrogen);
        if (genObject.hasPath("ground-level")) {
            cave.setGroundLevel(NumberData.parseNumberValue(genObject.getValue("ground-level"), 0, 255));
        }
        return cave;
    }
}
