// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.generator;

import javax.annotation.Nonnull;
import cofh.cofhworld.world.generator.WorldGenMinableLargeVein;
import cofh.cofhworld.parser.IGeneratorParser;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import org.apache.logging.log4j.Logger;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.generator.base.AbstractGenParserClusterCount;

public class GenParserLargeVein extends AbstractGenParserClusterCount
{
    @Nonnull
    @Override
    public WorldGenerator parseGenerator(final String name, final Config genObject, final Logger log, final List<WeightedBlock> resList, final List<WeightedBlock> matList) throws IGeneratorParser.InvalidGeneratorException {
        final int clusterSize = genObject.getInt("cluster-size");
        if (clusterSize <= 0) {
            log.warn("Invalid `cluster-size` for generator '{}'", (Object)name);
            throw new IGeneratorParser.InvalidGeneratorException("Invalid `cluster-size`", genObject.getValue("cluster-size").origin());
        }
        boolean sparse = true;
        boolean spindly = false;
        sparse = (genObject.hasPath("sparse") ? genObject.getBoolean("sparse") : sparse);
        spindly = (genObject.hasPath("spindly") ? genObject.getBoolean("spindly") : spindly);
        final WorldGenMinableLargeVein vein = new WorldGenMinableLargeVein(resList, clusterSize, matList, sparse);
        return vein.setSpindly(spindly);
    }
}
