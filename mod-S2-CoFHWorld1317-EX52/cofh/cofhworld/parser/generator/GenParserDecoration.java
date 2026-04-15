// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.generator;

import javax.annotation.Nonnull;
import cofh.cofhworld.parser.variables.NumberData;
import cofh.cofhworld.world.generator.WorldGenDecoration;
import cofh.cofhworld.parser.variables.BlockData;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import java.util.ArrayList;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import org.apache.logging.log4j.Logger;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.IGeneratorParser;

public class GenParserDecoration implements IGeneratorParser
{
    private static String[] FIELDS;
    
    @Override
    public String[] getRequiredFields() {
        return GenParserDecoration.FIELDS;
    }
    
    @Nonnull
    @Override
    public WorldGenerator parseGenerator(final String name, final Config genObject, final Logger log, final List<WeightedBlock> resList, final List<WeightedBlock> matList) {
        final int clusterSize = genObject.getInt("cluster-size");
        if (clusterSize <= 0) {
            log.warn("Invalid cluster size for generator '{}'", (Object)name);
            return null;
        }
        final ArrayList<WeightedBlock> list = new ArrayList<WeightedBlock>();
        if (!genObject.hasPath("surface")) {
            log.debug("Entry does not specify surface for 'decoration' generator. Using grass.");
            list.add(new WeightedBlock((Block)Blocks.field_150349_c));
        }
        else if (!BlockData.parseBlockList(genObject.getValue("surface"), list, false)) {
            log.warn("Entry specifies invalid surface for 'decoration' generator! Using grass!");
            list.clear();
            list.add(new WeightedBlock((Block)Blocks.field_150349_c));
        }
        final WorldGenDecoration r = new WorldGenDecoration(resList, clusterSize, matList, list);
        if (genObject.hasPath("see-sky")) {
            r.setSeeSky(genObject.getBoolean("see-sky"));
        }
        if (genObject.hasPath("check-stay")) {
            r.setCheckStay(genObject.getBoolean("check-stay"));
        }
        if (genObject.hasPath("stack-height")) {
            r.setStackHeight(NumberData.parseNumberValue(genObject.getValue("stack-height")));
        }
        if (genObject.hasPath("x-variance")) {
            r.setXVar(NumberData.parseNumberValue(genObject.getValue("x-variance"), 0, 15));
        }
        if (genObject.hasPath("y-variance")) {
            r.setYVar(NumberData.parseNumberValue(genObject.getValue("y-variance")));
        }
        if (genObject.hasPath("z-variance")) {
            r.setZVar(NumberData.parseNumberValue(genObject.getValue("z-variance"), 0, 15));
        }
        return r;
    }
    
    static {
        GenParserDecoration.FIELDS = new String[] { "block", "cluster-size" };
    }
}
