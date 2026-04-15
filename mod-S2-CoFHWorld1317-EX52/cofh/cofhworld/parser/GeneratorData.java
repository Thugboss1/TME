// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser;

import cofh.cofhworld.parser.variables.BlockData;
import cofh.cofhworld.init.FeatureParser;
import java.util.Iterator;
import cofh.shade.com.typesafe.config.ConfigValue;
import cofh.cofhworld.CoFHWorld;
import cofh.cofhworld.world.generator.WorldGenMulti;
import cofh.cofhworld.util.random.WeightedWorldGenerator;
import java.util.ArrayList;
import cofh.shade.com.typesafe.config.ConfigValueType;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import cofh.shade.com.typesafe.config.Config;

public class GeneratorData
{
    public static WorldGenerator parseGenerator(final String def, final Config genObject, final List<WeightedBlock> defaultMaterial) throws IGeneratorParser.InvalidGeneratorException {
        if (!genObject.hasPath("generator")) {
            throw new IGeneratorParser.InvalidGeneratorException("No `generator` entry present", genObject.origin());
        }
        final ConfigValue genData = genObject.getValue("generator");
        if (genData.valueType() == ConfigValueType.LIST) {
            final List<? extends Config> list = genObject.getConfigList("generator");
            final ArrayList<WeightedWorldGenerator> gens = new ArrayList<WeightedWorldGenerator>(list.size());
            for (final Config genElement : list) {
                final WorldGenerator gen = parseGeneratorData(def, genElement, defaultMaterial);
                final int weight = genElement.hasPath("weight") ? genElement.getInt("weight") : 100;
                gens.add(new WeightedWorldGenerator(gen, weight));
            }
            return new WorldGenMulti(gens);
        }
        if (genData.valueType() == ConfigValueType.OBJECT) {
            return parseGeneratorData(def, genObject.getConfig("generator"), defaultMaterial);
        }
        CoFHWorld.log.error("Invalid data type for field 'generator'. > It must be an object or list.");
        throw new IGeneratorParser.InvalidGeneratorException("Invalid data type", genData.origin());
    }
    
    public static WorldGenerator parseGeneratorData(final String def, final Config genObject, final List<WeightedBlock> defaultMaterial) throws IGeneratorParser.InvalidGeneratorException {
        String name = def;
        if (genObject.hasPath("type")) {
            name = genObject.getString("type");
            if (null == FeatureParser.getGenerator(name)) {
                CoFHWorld.log.warn("Unknown generator '{}'! using '{}'", (Object)name, (Object)def);
                name = def;
            }
        }
        final IGeneratorParser parser = FeatureParser.getGenerator(name);
        if (parser == null) {
            throw new IGeneratorParser.InvalidGeneratorException("Generator '" + name + "' is not registered!", genObject.origin());
        }
        if (parser.isMeta() && name == def) {
            throw new IllegalStateException("Default generator for a distribution is a meta generator!");
        }
        boolean missedFields = false;
        for (final String field : parser.getRequiredFields()) {
            if (!genObject.hasPath(field)) {
                CoFHWorld.log.error("Missing required setting `{}` for generator type '{}' on line {}.", (Object)field, (Object)name, (Object)genObject.origin().lineNumber());
                missedFields = true;
            }
        }
        if (missedFields) {
            throw new IGeneratorParser.InvalidGeneratorException("Missing fields", genObject.origin());
        }
        final List<WeightedBlock> resList = new ArrayList<WeightedBlock>();
        if (!parser.isMeta() && !genObject.hasPath("block")) {
            CoFHWorld.log.error("Generators cannot generate blocks unless `block` is specified.");
            throw new IGeneratorParser.InvalidGeneratorException("`block` not specified", genObject.origin());
        }
        if (!BlockData.parseBlockList(genObject.root().get((Object)"block"), resList, true) && !parser.isMeta()) {
            throw new IGeneratorParser.InvalidGeneratorException("`block` not valid", genObject.origin());
        }
        List<WeightedBlock> matList = new ArrayList<WeightedBlock>();
        if (!genObject.hasPath("material")) {
            CoFHWorld.log.debug("Using the default material list.");
            matList = defaultMaterial;
        }
        else if (!BlockData.parseBlockList(genObject.root().get((Object)"material"), matList, false)) {
            CoFHWorld.log.warn("Invalid material list! Using default list.");
            matList = defaultMaterial;
        }
        return parser.parseGenerator(parser.isMeta() ? def : name, genObject, CoFHWorld.log, resList, matList);
    }
}
