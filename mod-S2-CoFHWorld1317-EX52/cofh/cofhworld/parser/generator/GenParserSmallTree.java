// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.generator;

import javax.annotation.Nonnull;
import cofh.cofhworld.world.generator.WorldGenSmallTree;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import cofh.cofhworld.parser.variables.BlockData;
import java.util.ArrayList;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import org.apache.logging.log4j.Logger;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.generator.base.AbstractGenParserBlock;

public class GenParserSmallTree extends AbstractGenParserBlock
{
    @Nonnull
    @Override
    public WorldGenerator parseGenerator(final String name, final Config genObject, final Logger log, final List<WeightedBlock> resList, final List<WeightedBlock> matList) {
        ArrayList<WeightedBlock> list = new ArrayList<WeightedBlock>();
        final ArrayList<WeightedBlock> blocks = new ArrayList<WeightedBlock>();
        if (genObject.hasPath("surface") && !BlockData.parseBlockList(genObject.getValue("surface"), blocks, false)) {
            log.warn("Entry specifies invalid surface for 'smalltree' generator! Using dirt!");
            blocks.clear();
            blocks.add(new WeightedBlock((Block)Blocks.field_150349_c));
            blocks.add(new WeightedBlock(Blocks.field_150346_d));
        }
        if (genObject.hasPath("leaves")) {
            list = new ArrayList<WeightedBlock>();
            if (!BlockData.parseBlockList(genObject.getValue("leaves"), list, true)) {
                log.warn("Entry specifies invalid leaves for 'smalltree' generator!");
                list.clear();
            }
        }
        else {
            log.info("Entry does not specify leaves for 'smalltree' generator! There are none!");
        }
        final WorldGenSmallTree r = new WorldGenSmallTree(resList, list, matList);
        if (blocks.size() > 0) {
            r.genSurface = blocks.toArray(new WeightedBlock[blocks.size()]);
        }
        if (genObject.hasPath("min-height")) {
            r.minHeight = genObject.getInt("min-height");
        }
        if (genObject.hasPath("height-variance")) {
            r.heightVariance = genObject.getInt("height-variance");
        }
        if (genObject.hasPath("tree-checks")) {
            r.treeChecks = genObject.getBoolean("tree-checks");
        }
        if (genObject.hasPath("relaxed-growth")) {
            r.relaxedGrowth = genObject.getBoolean("relaxed-growth");
        }
        if (genObject.hasPath("water-loving")) {
            r.waterLoving = genObject.getBoolean("water-loving");
        }
        if (genObject.hasPath("leaf-variance")) {
            r.leafVariance = genObject.getBoolean("leaf-variance");
        }
        return r;
    }
}
