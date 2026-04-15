// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.generator;

import javax.annotation.Nonnull;
import java.util.Iterator;
import cofh.shade.com.typesafe.config.ConfigValue;
import cofh.cofhworld.world.generator.WorldGenConsecutive;
import cofh.cofhworld.parser.GeneratorData;
import java.util.ArrayList;
import cofh.shade.com.typesafe.config.ConfigValueType;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import org.apache.logging.log4j.Logger;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.IGeneratorParser;

public class GenParserConsecutive implements IGeneratorParser
{
    private static String[] FIELDS;
    
    @Override
    public String[] getRequiredFields() {
        return GenParserConsecutive.FIELDS;
    }
    
    @Override
    public boolean isMeta() {
        return true;
    }
    
    @Nonnull
    @Override
    public WorldGenerator parseGenerator(final String name, final Config genObject, final Logger log, final List<WeightedBlock> resList, final List<WeightedBlock> matList) throws InvalidGeneratorException {
        final ConfigValue genData = genObject.getValue("generators");
        ArrayList<WorldGenerator> gens;
        if (genData.valueType() == ConfigValueType.LIST) {
            final List<? extends Config> list = genObject.getConfigList("generators");
            gens = new ArrayList<WorldGenerator>(list.size());
            for (final Config genElement : list) {
                gens.add(GeneratorData.parseGenerator(name, genElement.atKey("generator"), matList));
            }
        }
        else {
            if (genData.valueType() != ConfigValueType.OBJECT) {
                log.error("Invalid object type for generator on line {}.", (Object)genData.origin().lineNumber());
                throw new InvalidGeneratorException("Invalid object type", genData.origin());
            }
            gens = new ArrayList<WorldGenerator>(1);
            gens.add(GeneratorData.parseGenerator(name, genObject.getConfig("generators").atKey("generator"), matList));
        }
        return new WorldGenConsecutive(gens);
    }
    
    static {
        GenParserConsecutive.FIELDS = new String[] { "generators" };
    }
}
