// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.generator;

import javax.annotation.Nonnull;
import cofh.cofhworld.world.generator.WorldGenGeode;
import cofh.cofhworld.parser.variables.BlockData;
import net.minecraft.init.Blocks;
import java.util.ArrayList;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import org.apache.logging.log4j.Logger;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.generator.base.AbstractGenParserBlock;

public class GenParserGeode extends AbstractGenParserBlock
{
    @Nonnull
    @Override
    public WorldGenerator parseGenerator(final String name, final Config genObject, final Logger log, final List<WeightedBlock> resList, final List<WeightedBlock> matList) {
        ArrayList<WeightedBlock> list = new ArrayList<WeightedBlock>();
        if (!genObject.hasPath("crust")) {
            log.debug("Entry does not specify crust for 'geode' generator. Using stone.");
            list.add(new WeightedBlock(Blocks.field_150348_b));
        }
        else if (!BlockData.parseBlockList(genObject.getValue("crust"), list, true)) {
            log.warn("Entry specifies invalid crust for 'geode' generator! Using obsidian!");
            list.clear();
            list.add(new WeightedBlock(Blocks.field_150343_Z));
        }
        final WorldGenGeode r = new WorldGenGeode(resList, matList, list);
        if (genObject.hasPath("hollow")) {
            r.setHollow(genObject.getBoolean("hollow"));
        }
        if (genObject.hasPath("filler")) {
            list = new ArrayList<WeightedBlock>();
            if (!BlockData.parseBlockList(genObject.getValue("filler"), list, true)) {
                log.warn("Entry specifies invalid filler for 'geode' generator! Not filling!");
            }
            else {
                r.setFillBlock(list);
            }
        }
        return r;
    }
}
