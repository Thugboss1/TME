// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.generator;

import javax.annotation.Nonnull;
import cofh.cofhworld.world.generator.WorldGenStalagmite;
import cofh.cofhworld.world.generator.WorldGenStalactite;
import cofh.cofhworld.parser.variables.BlockData;
import net.minecraft.init.Blocks;
import java.util.ArrayList;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import org.apache.logging.log4j.Logger;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.generator.base.AbstractGenParserBlock;

public class GenParserStalagmite extends AbstractGenParserBlock
{
    private final boolean stalactite;
    
    public GenParserStalagmite(final boolean stalactite) {
        this.stalactite = stalactite;
    }
    
    @Nonnull
    @Override
    public WorldGenerator parseGenerator(final String generatorName, final Config genObject, final Logger log, final List<WeightedBlock> resList, final List<WeightedBlock> matList) {
        final ArrayList<WeightedBlock> list = new ArrayList<WeightedBlock>();
        if (!genObject.hasPath("gen-body")) {
            log.info("Entry does not specify gen body for 'stalagmite' generator. Using air.");
            list.add(new WeightedBlock(Blocks.field_150350_a));
        }
        else if (!BlockData.parseBlockList(genObject.getValue("gen-body"), list, false)) {
            log.warn("Entry specifies invalid gen body for 'stalagmite' generator! Using air!");
            list.clear();
            list.add(new WeightedBlock(Blocks.field_150350_a));
        }
        final WorldGenStalagmite r = this.stalactite ? new WorldGenStalactite(resList, matList, list) : new WorldGenStalagmite(resList, matList, list);
        if (genObject.hasPath("min-height")) {
            r.minHeight = genObject.getInt("min-height");
        }
        if (genObject.hasPath("height-variance")) {
            r.heightVariance = genObject.getInt("height-variance");
        }
        if (genObject.hasPath("size-variance")) {
            r.sizeVariance = genObject.getInt("size-variance");
        }
        if (genObject.hasPath("height-mod")) {
            r.heightMod = genObject.getInt("height-mod");
        }
        if (genObject.hasPath("gen-size")) {
            r.genSize = genObject.getInt("gen-size");
        }
        if (genObject.hasPath("smooth")) {
            r.smooth = genObject.getBoolean("smooth");
        }
        if (genObject.hasPath("fat")) {
            r.fat = genObject.getBoolean("fat");
        }
        if (genObject.hasPath("alt-sinc")) {
            r.altSinc = genObject.getBoolean("alt-sinc");
        }
        return r;
    }
}
