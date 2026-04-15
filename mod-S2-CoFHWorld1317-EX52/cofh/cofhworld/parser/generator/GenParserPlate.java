// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.generator;

import javax.annotation.Nonnull;
import cofh.cofhworld.data.PlaneShape;
import cofh.cofhworld.parser.variables.NumberData;
import cofh.cofhworld.world.generator.WorldGenMinablePlate;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import org.apache.logging.log4j.Logger;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.IGeneratorParser;

public class GenParserPlate implements IGeneratorParser
{
    private static String[] FIELDS;
    
    @Override
    public String[] getRequiredFields() {
        return GenParserPlate.FIELDS;
    }
    
    @Nonnull
    @Override
    public WorldGenerator parseGenerator(final String name, final Config genObject, final Logger log, final List<WeightedBlock> resList, final List<WeightedBlock> matList) throws InvalidGeneratorException {
        final int clusterSize = genObject.getInt("radius");
        if (clusterSize <= 0) {
            log.warn("Invalid `radius` for generator '{}'", (Object)name);
            throw new InvalidGeneratorException("Invalid `radius`", genObject.getValue("radius").origin());
        }
        final WorldGenMinablePlate r = new WorldGenMinablePlate(resList, MathHelper.func_76125_a(clusterSize, 0, 32), matList);
        if (genObject.hasPath("height")) {
            r.setHeight(NumberData.parseNumberValue(genObject.getValue("height"), 0, 64));
        }
        if (genObject.hasPath("slim")) {
            r.setSlim(genObject.getBoolean("slim"));
        }
        if (genObject.hasPath("shape")) {
            r.setShape(PlaneShape.valueOf(genObject.getString("shape")));
        }
        return r;
    }
    
    static {
        GenParserPlate.FIELDS = new String[] { "block", "radius" };
    }
}
