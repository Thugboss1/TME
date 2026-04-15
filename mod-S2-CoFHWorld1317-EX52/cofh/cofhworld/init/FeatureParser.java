// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.init;

import cofh.shade.com.typesafe.config.ConfigSyntax;
import java.net.URL;
import javax.annotation.Nullable;
import java.io.IOException;
import org.apache.commons.io.FilenameUtils;
import cofh.shade.com.typesafe.config.ConfigIncludeContext;
import cofh.shade.com.typesafe.config.ConfigResolveOptions;
import cofh.shade.com.typesafe.config.ConfigParseOptions;
import cofh.shade.com.typesafe.config.ConfigIncluderURL;
import cofh.shade.com.typesafe.config.ConfigIncluderFile;
import cofh.shade.com.typesafe.config.ConfigIncluderClasspath;
import cofh.shade.com.typesafe.config.ConfigIncluder;
import org.apache.logging.log4j.Level;
import cofh.cofhworld.parser.DistributionData;
import java.util.Iterator;
import cofh.shade.com.typesafe.config.ConfigException;
import java.util.Map;
import net.minecraft.util.EnumActionResult;
import java.util.function.BiFunction;
import net.minecraftforge.fml.common.versioning.ArtifactVersion;
import net.minecraftforge.fml.common.LoaderState;
import net.minecraftforge.fml.common.versioning.DefaultArtifactVersion;
import cofh.shade.com.typesafe.config.ConfigObject;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.versioning.VersionParser;
import cofh.shade.com.typesafe.config.ConfigList;
import cofh.shade.com.typesafe.config.ConfigValue;
import cofh.shade.com.typesafe.config.Config;
import cofh.shade.com.typesafe.config.ConfigValueType;
import cofh.shade.com.typesafe.config.impl.CoFHOrderedParsableFile;
import java.util.Collection;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import java.nio.file.Paths;
import java.io.File;
import cofh.cofhworld.CoFHWorld;
import cofh.cofhworld.world.IFeatureGenerator;
import java.util.ArrayList;
import cofh.cofhworld.parser.IGeneratorParser;
import cofh.cofhworld.parser.IDistributionParser;
import java.util.HashMap;

public class FeatureParser
{
    private static HashMap<String, IDistributionParser> distributionHandlers;
    private static HashMap<String, IGeneratorParser> generatorHandlers;
    public static ArrayList<IFeatureGenerator> parsedFeatures;
    
    private FeatureParser() {
    }
    
    public static IDistributionParser getDistribution(final String distribution) {
        return FeatureParser.distributionHandlers.get(distribution);
    }
    
    public static IGeneratorParser getGenerator(final String generator) {
        return FeatureParser.generatorHandlers.get(generator);
    }
    
    public static boolean registerTemplate(final String template, final IDistributionParser handler) {
        if (!FeatureParser.distributionHandlers.containsKey(template)) {
            FeatureParser.distributionHandlers.put(template, handler);
            return true;
        }
        CoFHWorld.log.error("Attempted to register duplicate template '{}'!", (Object)template);
        return false;
    }
    
    public static boolean registerGenerator(final String generator, final IGeneratorParser handler) {
        if (!FeatureParser.generatorHandlers.containsKey(generator)) {
            FeatureParser.generatorHandlers.put(generator, handler);
            return true;
        }
        CoFHWorld.log.error("Attempted to register duplicate generator '{}'!", (Object)generator);
        return false;
    }
    
    public static void addFiles(final ArrayList<File> list, final File folder) {
        final String logPath = WorldProps.worldGenPath.relativize(Paths.get(folder.getPath(), new String[0])).toString();
        CoFHWorld.log.trace("Scanning folder \"{}\": ", (Object)logPath);
        final AtomicInteger dirs = new AtomicInteger(0);
        final File[] fList = folder.listFiles((file, name) -> {
            if (name == null) {
                return false;
            }
            else if (new File(file, name).isDirectory()) {
                dirs.incrementAndGet();
                return !"includes".equalsIgnoreCase(name);
            }
            else {
                return name.toLowerCase(Locale.US).endsWith(".json");
            }
        });
        if (fList == null || fList.length <= 0) {
            CoFHWorld.log.debug("There are no World Generation files present in \"{}\".", (Object)logPath);
            return;
        }
        final int d = dirs.get();
        CoFHWorld.log.trace("Found {} World Generation files and {} folders present in \"{}\".", (Object)(fList.length - d), (Object)d, (Object)logPath);
        list.addAll(Arrays.asList(fList));
    }
    
    public static void processGenerationFiles() {
        CoFHWorld.log.info("Accumulating world generation files from: \"{}\"", (Object)WorldProps.worldGenDir.toString());
        final ArrayList<File> worldGenList = new ArrayList<File>(5);
        int i = 0;
        if (WorldProps.replaceStandardGeneration) {
            CoFHWorld.log.info("Replacing standard generation with file \"{}\"", (Object)WorldProps.worldGenPath.relativize(Paths.get(WorldProps.standardGenFile.getPath(), new String[0])));
            worldGenList.add(WorldProps.standardGenFile);
            ++i;
        }
        addFiles(worldGenList, WorldProps.worldGenDir);
        for (int e = worldGenList.size(); i < e; ++i) {
            final File genFile = worldGenList.get(i);
            if (genFile.equals(WorldProps.standardGenFile)) {
                worldGenList.remove(i);
                break;
            }
        }
        for (i = 0; i < worldGenList.size(); ++i) {
            final File genFile2 = worldGenList.get(i);
            if (genFile2.isDirectory()) {
                worldGenList.remove(i--);
                addFiles(worldGenList, genFile2);
            }
        }
        CoFHWorld.log.info("Found a total of {} world generation files.", (Object)worldGenList.size());
        final ArrayList<ConfigContainer> processedGenList = new ArrayList<ConfigContainer>(worldGenList.size());
        for (int j = 0, e2 = worldGenList.size(); j < e2; ++j) {
            final File genFile3 = worldGenList.get(j);
            final String file = WorldProps.worldGenPath.relativize(Paths.get(genFile3.getPath(), new String[0])).toString();
            Config genList;
            try {
                CoFHWorld.log.debug("Parsing world generation file: \"{}\"", (Object)file);
                genList = new CoFHOrderedParsableFile(genFile3, Includer.options).parse().toConfig().resolve(Includer.resolveOptions);
            }
            catch (final Throwable t) {
                CoFHWorld.log.fatal("Critical error reading from a world generation file: \"{}\" > Please be sure the file is correct!", (Object)genFile3, (Object)t);
                continue;
            }
            if (genList.hasPath("dependencies") && !processDependencies(genList.getValue("dependencies"))) {
                CoFHWorld.log.debug("Unmet dependencies to load file \"{}\"", (Object)file);
            }
            else {
                if (genList.hasPath("enabled")) {
                    final ConfigValue en = genList.getValue("enabled");
                    if (en.valueType() != ConfigValueType.BOOLEAN) {
                        CoFHWorld.log.warn("Generation file \"{}\" is being skipped because the file's global `enabled` flag is not a boolean.", (Object)file);
                        continue;
                    }
                    if (!genList.getBoolean("enabled")) {
                        CoFHWorld.log.debug("Generation file \"{}\" is being skipped because it is disabled.", (Object)file);
                        continue;
                    }
                }
                try {
                    final long pri = genList.hasPath("priority") ? genList.getLong("priority") : 0L;
                    final String namespace = genList.hasPath("namespace") ? (genList.getString("namespace") + ":") : "";
                    processedGenList.add(new ConfigContainer(genList, pri, namespace));
                }
                catch (final Throwable t) {
                    CoFHWorld.log.error("Error reading world generation file: \"{}\" > Please be sure the file is correct!", (Object)genFile3, (Object)t);
                    continue;
                }
                CoFHWorld.log.trace("World generation file \"{}\" ready to be processed", (Object)file);
            }
        }
        processedGenList.sort((l, r) -> {
            final long lv = l.priority;
            final long rv = r.priority;
            return Long.compare(rv, lv);
        });
        parseGenerationFiles(processedGenList);
    }
    
    public static boolean processDependencies(final ConfigValue value) {
        if (value.valueType() == ConfigValueType.LIST) {
            final ConfigList list = (ConfigList)value;
            boolean r = true;
            for (int i = 0, e = list.size(); i < e; ++i) {
                r &= processDependency(list.get(i));
            }
            return r;
        }
        return processDependency(value);
    }
    
    public static boolean processDependency(final ConfigValue value) {
        ArtifactVersion vers = null;
        boolean retComp = true;
        String id = null;
        ModContainer con = null;
        switch (value.valueType()) {
            case STRING: {
                id = (String)value.unwrapped();
                if (id.contains("@")) {
                    vers = VersionParser.parseVersionReference(id);
                    id = vers.getLabel();
                }
                con = Loader.instance().getIndexedModList().get(id);
                break;
            }
            case OBJECT: {
                final Config data = ((ConfigObject)value).toConfig();
                id = data.getString("id");
                con = Loader.instance().getIndexedModList().get(id);
                if (data.hasPath("version")) {
                    vers = (ArtifactVersion)new DefaultArtifactVersion(id, data.getString("version"));
                }
                if (data.hasPath("exclude")) {
                    retComp = !data.getBoolean("exclude");
                    break;
                }
                break;
            }
            default: {
                CoFHWorld.log.fatal("Invalid dependency at line {}!", (Object)value.origin().lineNumber());
                return false;
            }
        }
        if (con == null) {
            con = WorldHandler.getLoadedAPIs().get(id);
            if (con == null) {
                CoFHWorld.log.debug("Dependency '{}' is not loaded.", (Object)id);
                return !retComp;
            }
        }
        final LoaderState.ModState state = Loader.instance().getModState(con);
        if (state == LoaderState.ModState.DISABLED || state == LoaderState.ModState.ERRORED) {
            CoFHWorld.log.debug("Dependency '{}' is disabled or crashed.", (Object)id);
            return !retComp;
        }
        if (vers == null) {
            return retComp;
        }
        if (retComp != vers.containsVersion(con.getProcessedVersion())) {
            CoFHWorld.log.debug("Dependency '{}' has an incompatible version.", (Object)id);
            return false;
        }
        return true;
    }
    
    public static void parseGenerationFiles(final ArrayList<ConfigContainer> processedGenList) {
        for (int i = 0, e = processedGenList.size(); i < e; ++i) {
            final ConfigContainer genList = processedGenList.get(i);
            final String file = WorldProps.worldGenPath.relativize(Paths.get(genList.config.origin().filename(), new String[0])).toString();
            CoFHWorld.log.info("Reading world generation info from: \"{}\":", (Object)file);
            parseGenerationTag(genList, "populate", FeatureParser::parsePopulateEntry);
            parseGenerationTag(genList, "structure", FeatureParser::parseStructureEntry);
            CoFHWorld.log.debug("Finished reading \"{}\"", (Object)file);
        }
    }
    
    public static void parseGenerationTag(final ConfigContainer genList, final String tag, final BiFunction<String, Config, EnumActionResult> parseEntry) {
        if (genList.config.hasPath(tag)) {
            CoFHWorld.log.trace("Processing `{}` entries", (Object)tag);
            final Config genData = genList.config.getConfig(tag);
            for (final Map.Entry<String, ConfigValue> genEntry : genData.root().entrySet()) {
                final String key = genEntry.getKey();
                final ConfigValue value = genEntry.getValue();
                try {
                    if (value.valueType() != ConfigValueType.OBJECT) {
                        CoFHWorld.log.error("Error parsing `{}` entry: '{}' > This must be an object and is not.", (Object)tag, (Object)key);
                    }
                    else {
                        CoFHWorld.log.debug("Parsing `{}` entry '{}':", (Object)tag, (Object)key);
                        switch (parseEntry.apply(genList.namespace + key, genData.getConfig(key))) {
                            case SUCCESS: {
                                CoFHWorld.log.debug("Parsed `{}` entry successfully: '{}'", (Object)tag, (Object)key);
                                continue;
                            }
                            case FAIL: {
                                CoFHWorld.log.error("Error parsing `{}` entry: '{}' > Please check the parameters.", (Object)tag, (Object)key);
                                continue;
                            }
                            case PASS: {
                                CoFHWorld.log.error("Error parsing `{}` entry: '{}' > It is a duplicate.", (Object)tag, (Object)key);
                                continue;
                            }
                        }
                    }
                }
                catch (final ConfigException ex) {
                    String line = "";
                    if (ex.origin() != null) {
                        line = String.format(" on line %s", ex.origin().lineNumber());
                    }
                    CoFHWorld.log.error("Error parsing `{}` entry '{}'{}: {}", (Object)tag, (Object)key, (Object)line, (Object)ex.getMessage());
                }
                catch (final Throwable t) {
                    CoFHWorld.log.fatal("There was a severe error parsing `{}` entry '{}' on line {}!", (Object)tag, (Object)key, (Object)t, (Object)value.origin().lineNumber());
                }
            }
            CoFHWorld.log.trace("Finished processing `{}` entries", (Object)tag);
        }
        else {
            CoFHWorld.log.trace("File does not contain tag `{}`", (Object)tag);
        }
    }
    
    public static EnumActionResult parsePopulateEntry(final String featureName, final Config genObject) {
        if (genObject.hasPath("enabled") && !genObject.getBoolean("enabled")) {
            CoFHWorld.log.debug("\"{}\" is disabled.", (Object)featureName);
            return EnumActionResult.SUCCESS;
        }
        try {
            final IFeatureGenerator feature = DistributionData.parseFeature(featureName, genObject);
            if (feature.getFeatureName() != null) {
                FeatureParser.parsedFeatures.add(feature);
                return WorldHandler.registerFeature(feature) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
            }
            throw new IDistributionParser.InvalidDistributionException("Distribution doesn't have a name", genObject.origin());
        }
        catch (final IDistributionParser.InvalidDistributionException e) {
            CoFHWorld.log.error("Distribution '{}' failed to parse its entry on line {}!", (Object)featureName, (Object)e.origin().lineNumber());
            CoFHWorld.log.catching(Level.DEBUG, (Throwable)e);
            return EnumActionResult.FAIL;
        }
    }
    
    public static EnumActionResult parseStructureEntry(final String featureName, final Config genObject) {
        if (genObject.hasPath("enabled") && !genObject.getBoolean("enabled")) {
            CoFHWorld.log.debug("\"{}\" is disabled.", (Object)featureName);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    static {
        FeatureParser.distributionHandlers = new HashMap<String, IDistributionParser>();
        FeatureParser.generatorHandlers = new HashMap<String, IGeneratorParser>();
        FeatureParser.parsedFeatures = new ArrayList<IFeatureGenerator>();
    }
    
    private static class ConfigContainer
    {
        public final Config config;
        public final long priority;
        public final String namespace;
        
        public ConfigContainer(final Config config, final long priority, final String namespace) {
            this.config = config;
            this.priority = priority;
            this.namespace = namespace;
        }
    }
    
    public static class Includer implements ConfigIncluder, ConfigIncluderClasspath, ConfigIncluderFile, ConfigIncluderURL
    {
        public static Includer includer;
        public static ConfigParseOptions options;
        public static ConfigResolveOptions resolveOptions;
        
        @Override
        public ConfigIncluder withFallback(final ConfigIncluder fallback) {
            return this;
        }
        
        @Override
        public ConfigObject include(final ConfigIncludeContext context, final String what) {
            return this.includeFile(context, new File(what));
        }
        
        @Nullable
        @Override
        public ConfigObject includeFile(final ConfigIncludeContext context, final File file) {
            try {
                if (!FilenameUtils.directoryContains(WorldProps.worldGenDir.getCanonicalPath(), file.getCanonicalPath())) {
                    return null;
                }
            }
            catch (final IOException e) {
                return null;
            }
            return new CoFHOrderedParsableFile(file, context.parseOptions()).parse();
        }
        
        @Override
        public ConfigObject includeResources(final ConfigIncludeContext context, final String what) {
            throw new IllegalArgumentException("Cannot include resources!");
        }
        
        @Override
        public ConfigObject includeURL(final ConfigIncludeContext context, final URL what) {
            throw new IllegalArgumentException("Cannot include URLs!");
        }
        
        static {
            Includer.includer = new Includer();
            Includer.options = ConfigParseOptions.defaults().setSyntax(ConfigSyntax.CONF).setIncluder(Includer.includer);
            Includer.resolveOptions = ConfigResolveOptions.noSystem();
        }
    }
}
