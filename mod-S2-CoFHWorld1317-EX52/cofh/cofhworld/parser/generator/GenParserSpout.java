// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.generator;

import javax.annotation.Nonnull;
import cofh.cofhworld.data.numbers.INumberProvider;
import cofh.cofhworld.data.PlaneShape;
import cofh.cofhworld.world.generator.WorldGenSpout;
import cofh.cofhworld.parser.variables.NumberData;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import org.apache.logging.log4j.Logger;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.IGeneratorParser;

public class GenParserSpout implements IGeneratorParser
{
    private static String[] FIELDS;
    
    @Override
    public String[] getRequiredFields() {
        return GenParserSpout.FIELDS;
    }
    
    @Nonnull
    @Override
    public WorldGenerator parseGenerator(final String name, final Config genObject, final Logger log, final List<WeightedBlock> resList, final List<WeightedBlock> matList) throws InvalidGeneratorException {
        final INumberProvider radius = NumberData.parseNumberValue(genObject.getValue("radius"), 0, 8);
        final INumberProvider height = NumberData.parseNumberValue(genObject.getValue("height"), 0, Integer.MAX_VALUE);
        final WorldGenSpout r = new WorldGenSpout(resList, matList, radius, height);
        if (genObject.hasPath("shape")) {
            r.setShape(PlaneShape.valueOf(genObject.getString("shape")));
        }
        return r;
    }
    
    static {
        GenParserSpout.FIELDS = new String[] { "block", "radius", "height" };
    }
}
