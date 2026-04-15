// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.generator;

import javax.annotation.Nonnull;
import cofh.cofhworld.world.generator.WorldGenBoulder;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import org.apache.logging.log4j.Logger;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.IGeneratorParser;

public class GenParserBoulder implements IGeneratorParser
{
    private static String[] FIELDS;
    
    @Override
    public String[] getRequiredFields() {
        return GenParserBoulder.FIELDS;
    }
    
    @Nonnull
    @Override
    public WorldGenerator parseGenerator(final String name, final Config genObject, final Logger log, final List<WeightedBlock> resList, final List<WeightedBlock> matList) throws InvalidGeneratorException {
        final int clusterSize = genObject.getInt("diameter");
        if (clusterSize <= 0) {
            log.warn("Invalid `diameter` for generator '{}'", (Object)name);
            throw new InvalidGeneratorException("Invalid `diameter`", genObject.getValue("diameter").origin());
        }
        final WorldGenBoulder r = new WorldGenBoulder(resList, clusterSize, matList);
        if (genObject.hasPath("size-variance")) {
            r.sizeVariance = genObject.getInt("size-variance");
        }
        if (genObject.hasPath("count")) {
            r.clusters = genObject.getInt("count");
        }
        if (genObject.hasPath("count-variance")) {
            r.clusterVariance = genObject.getInt("count-variance");
        }
        if (genObject.hasPath("hollow")) {
            r.hollow = genObject.getBoolean("hollow");
        }
        if (genObject.hasPath("hollow-size")) {
            r.hollowAmt = (float)genObject.getDouble("hollow-size");
        }
        if (genObject.hasPath("hollow-variance")) {
            r.hollowVar = (float)genObject.getDouble("hollow-variance");
        }
        return r;
    }
    
    static {
        GenParserBoulder.FIELDS = new String[] { "block", "diameter" };
    }
}
