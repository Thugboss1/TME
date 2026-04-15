// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.generator;

import com.google.common.collect.Lists;
import javax.annotation.Nonnull;
import java.util.Iterator;
import cofh.cofhworld.parser.variables.EnumData;
import cofh.cofhworld.parser.variables.NumberData;
import cofh.cofhworld.world.generator.WorldGenStructure;
import cofh.cofhworld.parser.variables.BlockData;
import org.apache.commons.io.IOUtils;
import net.minecraft.nbt.NBTBase;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileInputStream;
import java.io.File;
import java.io.IOException;
import cofh.cofhworld.init.WorldProps;
import cofh.cofhworld.parser.variables.StringData;
import org.apache.commons.io.FilenameUtils;
import cofh.cofhworld.util.random.WeightedString;
import cofh.cofhworld.util.random.WeightedNBTTag;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import org.apache.logging.log4j.Logger;
import cofh.shade.com.typesafe.config.Config;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import cofh.cofhworld.util.random.WeightedEnum;
import java.util.ArrayList;
import cofh.cofhworld.parser.IGeneratorParser;

public class GenParserStructure implements IGeneratorParser
{
    protected static ArrayList<WeightedEnum<Rotation>> ALL_ROTATION;
    protected static ArrayList<WeightedEnum<Mirror>> NO_MIRROR;
    private static String[] FIELDS;
    
    @Override
    public String[] getRequiredFields() {
        return GenParserStructure.FIELDS;
    }
    
    @Nonnull
    @Override
    public WorldGenerator parseGenerator(final String name, final Config genObject, final Logger log, final List<WeightedBlock> resList, final List<WeightedBlock> matList) throws InvalidGeneratorException {
        final ArrayList<WeightedNBTTag> tags = new ArrayList<WeightedNBTTag>();
        if (!genObject.hasPath("structure")) {
            log.error("Tag `structure` missing for `structure` generator!");
            throw new InvalidGeneratorException("Missing `structure` tag", genObject.origin());
        }
        final ArrayList<WeightedString> files = new ArrayList<WeightedString>();
        final String dir = FilenameUtils.getFullPath(genObject.origin().filename());
        if (!StringData.parseStringList(genObject.getValue("structure"), files)) {
            log.error("Tag `structure` invalid!");
            throw new InvalidGeneratorException("Invalid `structure` tag", genObject.getValue("structure").origin());
        }
        if (files.size() == 0) {
            log.error("No structures provided for `structure` geenrator!");
            throw new InvalidGeneratorException("Empty `structure` array", genObject.getValue("structure").origin());
        }
        tags.ensureCapacity(files.size());
        for (final WeightedString file : files) {
            final String path = FilenameUtils.normalize(dir + file.value);
            try {
                if (!FilenameUtils.directoryContains(WorldProps.cannonicalWorldGenDir, path)) {
                    throw new InvalidGeneratorException("Structure NBT file not contained in worldgen folder", genObject.getValue("structure").origin());
                }
            }
            catch (final IOException ex) {}
            try {
                final FileInputStream stream = new FileInputStream(new File(path));
                tags.add(new WeightedNBTTag(file.field_76292_a, (NBTBase)CompressedStreamTools.func_74796_a((InputStream)stream)));
                IOUtils.closeQuietly((InputStream)stream);
            }
            catch (final IOException e) {
                throw new InvalidGeneratorException("Structure NBT file cannot be read.", genObject.getValue("structure").origin()).causedBy(e);
            }
        }
        resList.clear();
        if (genObject.hasPath("ignored-block") && !BlockData.parseBlockList(genObject.getValue("ignored-block"), resList, false)) {
            log.warn("Error parsing `ignored-block`, generating all template blocks instead");
            resList.clear();
        }
        boolean ignoreEntities = false;
        if (genObject.hasPath("ignore-entities")) {
            ignoreEntities = genObject.getBoolean("ignore-entities");
        }
        final WorldGenStructure gen = new WorldGenStructure(tags, resList, ignoreEntities);
        if (genObject.hasPath("integrity")) {
            gen.setIntegrity(NumberData.parseNumberValue(genObject.getValue("integrity"), 0.0, 1.01));
        }
        ArrayList<WeightedEnum<Rotation>> rots = GenParserStructure.ALL_ROTATION;
        if (genObject.hasPath("rotation")) {
            rots = new ArrayList<WeightedEnum<Rotation>>(4);
            if (!EnumData.parseEnumList(genObject.getValue("rotation"), rots, Rotation.class)) {
                rots.clear();
            }
        }
        ArrayList<WeightedEnum<Mirror>> mirror = GenParserStructure.NO_MIRROR;
        if (genObject.hasPath("mirror")) {
            mirror = new ArrayList<WeightedEnum<Mirror>>(3);
            if (!EnumData.parseEnumList(genObject.getValue("mirror"), mirror, Mirror.class)) {
                mirror.clear();
            }
        }
        gen.setDetails(rots, mirror);
        return gen;
    }
    
    @Override
    public boolean isMeta() {
        return true;
    }
    
    static {
        GenParserStructure.ALL_ROTATION = Lists.newArrayList((Object[])new WeightedEnum[] { new WeightedEnum((T)Rotation.NONE, 1), new WeightedEnum((T)Rotation.CLOCKWISE_90, 1), new WeightedEnum((T)Rotation.CLOCKWISE_180, 1), new WeightedEnum((T)Rotation.COUNTERCLOCKWISE_90, 1) });
        GenParserStructure.NO_MIRROR = new ArrayList<WeightedEnum<Mirror>>();
        GenParserStructure.FIELDS = new String[] { "structure" };
    }
}
