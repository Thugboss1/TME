// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.generator;

import javax.annotation.Nonnull;
import cofh.cofhworld.parser.variables.BlockData;
import java.util.ArrayList;
import cofh.cofhworld.world.generator.WorldGenAdvLakes;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import org.apache.logging.log4j.Logger;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.generator.base.AbstractGenParserBlock;

public class GenParserLake extends AbstractGenParserBlock
{
    @Nonnull
    @Override
    public WorldGenerator parseGenerator(final String name, final Config genObject, final Logger log, final List<WeightedBlock> resList, final List<WeightedBlock> matList) {
        boolean useMaterial = false;
        useMaterial = (genObject.hasPath("use-material") ? genObject.getBoolean("use-material") : useMaterial);
        final WorldGenAdvLakes r = new WorldGenAdvLakes(resList, useMaterial ? matList : null);
        ArrayList<WeightedBlock> list = new ArrayList<WeightedBlock>();
        if (genObject.hasPath("outline-block")) {
            if (!BlockData.parseBlockList(genObject.getValue("outline-block"), list, true)) {
                log.warn("Entry specifies invalid outline-block for 'lake' generator! Not outlining!");
            }
            else {
                r.setOutlineBlock(list);
            }
            list = new ArrayList<WeightedBlock>();
        }
        if (genObject.hasPath("gap-block")) {
            if (!BlockData.parseBlockList(genObject.getValue("gap-block"), list, true)) {
                log.warn("Entry specifies invalid gap block for 'lake' generator! Not filling!");
            }
            else {
                r.setGapBlock(list);
            }
        }
        if (genObject.hasPath("solid-outline")) {
            r.setSolidOutline(genObject.getBoolean("solid-outline"));
        }
        if (genObject.hasPath("total-outline")) {
            r.setTotalOutline(genObject.getBoolean("total-outline"));
        }
        return r;
    }
}
