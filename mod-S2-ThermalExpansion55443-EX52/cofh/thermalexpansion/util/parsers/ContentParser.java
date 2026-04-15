// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.parsers;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import com.google.gson.GsonBuilder;
import java.nio.file.Path;
import java.util.function.Function;
import net.minecraftforge.common.crafting.CraftingHelper;
import org.apache.commons.io.FilenameUtils;
import java.util.Iterator;
import java.io.BufferedReader;
import org.apache.commons.io.IOUtils;
import cofh.thermalexpansion.ThermalExpansion;
import com.google.gson.JsonElement;
import java.io.Reader;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonObject;
import java.nio.file.Files;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.Collection;
import java.util.Arrays;
import java.util.Locale;
import java.util.ArrayList;
import cofh.thermalexpansion.util.parsers.dynamo.NumismaticParser;
import cofh.thermalexpansion.util.parsers.dynamo.EnervationParser;
import cofh.thermalexpansion.util.parsers.dynamo.ReactantParser;
import cofh.thermalexpansion.util.parsers.dynamo.CompressionParser;
import cofh.thermalexpansion.util.parsers.dynamo.MagmaticParser;
import cofh.thermalexpansion.util.parsers.dynamo.SteamParser;
import cofh.thermalexpansion.util.parsers.machine.CentrifugeParser;
import cofh.thermalexpansion.util.parsers.machine.ChargerParser;
import cofh.thermalexpansion.util.parsers.machine.RefineryParser;
import cofh.thermalexpansion.util.parsers.machine.CrucibleParser;
import cofh.thermalexpansion.util.parsers.machine.CompactorParser;
import cofh.thermalexpansion.util.parsers.machine.SmelterParser;
import cofh.thermalexpansion.util.parsers.machine.SawmillParser;
import cofh.thermalexpansion.util.parsers.machine.PulverizerParser;
import cofh.thermalexpansion.util.parsers.machine.FurnaceParser;
import cofh.core.init.CoreProps;
import java.util.Map;
import java.io.File;
import com.google.gson.Gson;

public class ContentParser
{
    private static Gson GSON;
    private static File contentFolder;
    private static Map<String, IContentParser> contentParsers;
    
    private ContentParser() {
    }
    
    public static void initialize() {
        ContentParser.contentFolder = new File(CoreProps.configDir, "/cofh/thermalexpansion/content/");
        if (!ContentParser.contentFolder.exists()) {
            try {
                ContentParser.contentFolder.mkdir();
            }
            catch (final Throwable t) {}
        }
        ContentParser.contentParsers.put("oredict", new OreDictParser());
        ContentParser.contentParsers.put("constants", new ConstantParser());
        ContentParser.contentParsers.put("furnace", new FurnaceParser());
        ContentParser.contentParsers.put("pulverizer", new PulverizerParser());
        ContentParser.contentParsers.put("sawmill", new SawmillParser());
        ContentParser.contentParsers.put("smelter", new SmelterParser());
        ContentParser.contentParsers.put("compactor", new CompactorParser());
        ContentParser.contentParsers.put("crucible", new CrucibleParser());
        ContentParser.contentParsers.put("refinery", new RefineryParser());
        ContentParser.contentParsers.put("charger", new ChargerParser());
        ContentParser.contentParsers.put("centrifuge", new CentrifugeParser());
        ContentParser.contentParsers.put("dynamo_steam", new SteamParser());
        ContentParser.contentParsers.put("dynamo_magmatic", new MagmaticParser());
        ContentParser.contentParsers.put("dynamo_compression", new CompressionParser());
        ContentParser.contentParsers.put("dynamo_reactant", new ReactantParser());
        ContentParser.contentParsers.put("dynamo_enervation", new EnervationParser());
        ContentParser.contentParsers.put("dynamo_numismatic", new NumismaticParser());
    }
    
    private static void copyInternalFiles() {
    }
    
    private static void addConstantFiles(final ArrayList<File> list, final File folder) {
        final File[] fList = folder.listFiles((file, name) -> {
            final boolean b;
            if (name != null) {
                if (!name.toLowerCase(Locale.US).endsWith(".json") || !name.startsWith("_")) {
                    if (!new File(file, name).isDirectory()) {
                        return 0 != 0;
                    }
                }
                return b;
            }
            return b;
        });
        if (fList == null || fList.length <= 0) {
            return;
        }
        list.addAll(Arrays.asList(fList));
    }
    
    private static void addContentFiles(final ArrayList<File> list, final File folder) {
        final File[] fList = folder.listFiles((file, name) -> {
            final boolean b;
            if (name != null) {
                if (!name.toLowerCase(Locale.US).endsWith(".json") || name.startsWith("_")) {
                    if (!new File(file, name).isDirectory()) {
                        return 0 != 0;
                    }
                }
                return b;
            }
            return b;
        });
        if (fList == null || fList.length <= 0) {
            return;
        }
        list.addAll(Arrays.asList(fList));
    }
    
    public static void parseFiles() {
        final ModContainer mod = FMLCommonHandler.instance().findContainerFor((Object)"thermalexpansion");
        parseCustomConstants();
        parseConstants(mod);
        parseCustomContent();
        parseContent(mod);
    }
    
    public static void parseCustomConstants() {
        final ArrayList<File> constantList = new ArrayList<File>();
        addConstantFiles(constantList, ContentParser.contentFolder);
        for (int i = 0; i < constantList.size(); ++i) {
            final File file = constantList.get(i);
            if (file.isDirectory()) {
                addConstantFiles(constantList, file);
            }
            else {
                final String fileName = file.getName();
                BufferedReader reader = null;
                try {
                    reader = Files.newBufferedReader(file.toPath());
                    final JsonObject json = (JsonObject)JsonUtils.func_193839_a(ContentParser.GSON, (Reader)reader, (Class)JsonObject.class);
                    for (final Map.Entry<String, JsonElement> contentEntry : json.entrySet()) {
                        if (parseEntry(contentEntry.getKey(), contentEntry.getValue())) {
                            ThermalExpansion.LOG.debug("Content entry added from file " + fileName + ": \"" + contentEntry.getKey() + "\"");
                        }
                        else {
                            ThermalExpansion.LOG.error("Error parsing entry from file " + fileName + ": \"" + contentEntry.getKey() + "\" > Please make sure the entry is a valid JSON Array.");
                        }
                    }
                }
                catch (final Exception e) {
                    ThermalExpansion.LOG.error("Error parsing content file " + fileName + "!", (Throwable)e);
                }
                finally {
                    IOUtils.closeQuietly((Reader)reader);
                }
            }
        }
    }
    
    public static void parseCustomContent() {
        final ArrayList<File> contentList = new ArrayList<File>();
        addContentFiles(contentList, ContentParser.contentFolder);
        for (int i = 0; i < contentList.size(); ++i) {
            final File file = contentList.get(i);
            if (file.isDirectory()) {
                addContentFiles(contentList, file);
            }
            else {
                final String fileName = file.getName();
                BufferedReader reader = null;
                try {
                    reader = Files.newBufferedReader(file.toPath());
                    final JsonObject json = (JsonObject)JsonUtils.func_193839_a(ContentParser.GSON, (Reader)reader, (Class)JsonObject.class);
                    for (final Map.Entry<String, JsonElement> contentEntry : json.entrySet()) {
                        if (parseEntry(contentEntry.getKey(), contentEntry.getValue())) {
                            ThermalExpansion.LOG.debug("Content entry added from file " + fileName + ": \"" + contentEntry.getKey() + "\"");
                        }
                        else {
                            ThermalExpansion.LOG.error("Error parsing entry from file " + fileName + ": \"" + contentEntry.getKey() + "\" > Please make sure the entry is a valid JSON Array.");
                        }
                    }
                }
                catch (final Exception e) {
                    ThermalExpansion.LOG.error("Error parsing content file " + fileName + "!", (Throwable)e);
                }
                finally {
                    IOUtils.closeQuietly((Reader)reader);
                }
            }
        }
    }
    
    public static void parseConstants(final ModContainer mod) {
        CraftingHelper.findFiles(mod, "assets/" + mod.getModId() + "/content/", (Function)null, (root, file) -> {
            final String fileName = file.getFileName().toString();
            if (!"json".equals(FilenameUtils.getExtension(fileName)) || !fileName.startsWith("_")) {
                return Boolean.valueOf(true);
            }
            else {
                BufferedReader reader = null;
                try {
                    reader = Files.newBufferedReader(file);
                    final JsonObject json = (JsonObject)JsonUtils.func_193839_a(ContentParser.GSON, (Reader)reader, (Class)JsonObject.class);
                    json.entrySet().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final Map.Entry<String, JsonElement> contentEntry = iterator.next();
                        if (parseEntry(contentEntry.getKey(), contentEntry.getValue())) {
                            ThermalExpansion.LOG.debug("Content entry added from file " + fileName + ": \"" + contentEntry.getKey() + "\"");
                        }
                        else {
                            ThermalExpansion.LOG.error("Error parsing entry from file " + fileName + ": \"" + contentEntry.getKey() + "\" > Please make sure the entry is a valid JSON Array.");
                        }
                    }
                }
                catch (final Exception e) {
                    ThermalExpansion.LOG.error("Error parsing content file " + fileName + "!", (Throwable)e);
                }
                finally {
                    IOUtils.closeQuietly((Reader)reader);
                }
                return Boolean.valueOf(true);
            }
        }, false, false);
    }
    
    public static void parseContent(final ModContainer mod) {
        CraftingHelper.findFiles(mod, "assets/" + mod.getModId() + "/content/", (Function)null, (root, file) -> {
            final String fileName = file.getFileName().toString();
            if (!"json".equals(FilenameUtils.getExtension(fileName)) || fileName.startsWith("_")) {
                return Boolean.valueOf(true);
            }
            else {
                BufferedReader reader = null;
                try {
                    reader = Files.newBufferedReader(file);
                    final JsonObject json = (JsonObject)JsonUtils.func_193839_a(ContentParser.GSON, (Reader)reader, (Class)JsonObject.class);
                    json.entrySet().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final Map.Entry<String, JsonElement> contentEntry = iterator.next();
                        if (parseEntry(contentEntry.getKey(), contentEntry.getValue())) {
                            ThermalExpansion.LOG.debug("Content entry added from file " + fileName + ": \"" + contentEntry.getKey() + "\"");
                        }
                        else {
                            ThermalExpansion.LOG.error("Error parsing entry from file " + fileName + ": \"" + contentEntry.getKey() + "\" > Please make sure the entry is a valid JSON Array.");
                        }
                    }
                }
                catch (final Exception e) {
                    ThermalExpansion.LOG.error("Error parsing content file " + fileName + "!", (Throwable)e);
                }
                finally {
                    IOUtils.closeQuietly((Reader)reader);
                }
                return Boolean.valueOf(true);
            }
        }, false, false);
    }
    
    public static void postProcess() {
        for (final IContentParser parser : ContentParser.contentParsers.values()) {
            parser.postProcess();
        }
    }
    
    private static boolean parseEntry(final String type, final JsonElement content) {
        return ContentParser.contentParsers.containsKey(type) && ContentParser.contentParsers.get(type).parseContent(content);
    }
    
    static {
        ContentParser.GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
        ContentParser.contentParsers = (Map<String, IContentParser>)new Object2ObjectOpenHashMap();
    }
}
