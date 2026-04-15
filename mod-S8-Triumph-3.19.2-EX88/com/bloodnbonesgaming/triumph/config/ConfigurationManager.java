// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config;

import java.nio.charset.StandardCharsets;
import net.minecraft.command.FunctionObject;
import net.minecraft.advancements.FunctionManager;
import net.minecraft.util.JsonUtils;
import net.minecraft.advancements.AdvancementManager;
import java.io.BufferedReader;
import javax.script.ScriptEngine;
import java.io.Reader;
import com.bloodnbonesgaming.lib.util.FileHelper;
import javax.script.ScriptEngineManager;
import net.minecraft.util.text.ITextComponent;
import java.util.stream.Stream;
import com.bloodnbonesgaming.triumph.advancements.criterion.data.triumph.CompletedAdvancementData;
import com.bloodnbonesgaming.triumph.advancements.display.VisibilityOption;
import java.util.List;
import java.util.Collection;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.FileVisitOption;
import java.nio.file.Paths;
import com.bloodnbonesgaming.triumph.config.data.AdvancementData;
import java.util.ArrayList;
import java.io.File;
import java.util.Iterator;
import net.minecraft.advancements.Advancement;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import com.bloodnbonesgaming.lib.util.script.ScriptDocumentationHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import com.bloodnbonesgaming.triumph.Triumph;

public class ConfigurationManager
{
    private static MainConfig mainConfig;
    
    public static MainConfig getMainConfig() {
        return ConfigurationManager.mainConfig;
    }
    
    public static void init() {
        loadMainConfig();
        handleDefaultConfigsAndDocumentation();
    }
    
    public static void loadMainConfig() {
        Triumph.instance.getLog().info((Object)"Attempting to read config Triumph.txt");
        final MainConfig mainConfig = new MainConfig();
        final boolean canceled = IOHelper.loadMainConfig(mainConfig);
        if (!canceled) {
            ConfigurationManager.mainConfig = mainConfig;
        }
        else {
            ConfigurationManager.mainConfig = new MainConfig();
        }
    }
    
    public static void reloadFunctions() {
        FMLCommonHandler.instance().getMinecraftServerInstance().func_193030_aL().func_193059_f();
    }
    
    public static void handleDefaultConfigsAndDocumentation() {
        if (ConfigurationManager.mainConfig.shouldPrintDocumentation()) {
            Triumph.instance.getLog().info((Object)"Printing documentation to ./config/triumph/documentation/");
            ScriptDocumentationHandler.printAnnotatedDocumentation("com.bloodnbonesgaming.triumph");
            ScriptDocumentationHandler.copyDocumentationFolder((Class)ConfigurationManager.class, "./config/triumph/documentation/");
        }
        if (ConfigurationManager.mainConfig.shouldPrintDefaultConfigs()) {
            Triumph.instance.getLog().info((Object)"Printing default configs.");
            DefaultConfigs.printDefaultConfigs();
            loadMainConfig();
            handleDefaultConfigsAndDocumentation();
        }
    }
    
    public static void removeModAdvancements(final Map<ResourceLocation, Advancement.Builder> advancementMap) {
        if (ConfigurationManager.mainConfig.shouldRemoveModAdvancements()) {
            Triumph.instance.getLog().info((Object)"Removing Mod Advancements");
            final Iterator<Map.Entry<ResourceLocation, Advancement.Builder>> iterator = advancementMap.entrySet().iterator();
            while (iterator.hasNext()) {
                final Map.Entry<ResourceLocation, Advancement.Builder> entry = iterator.next();
                if (!entry.getKey().func_110624_b().equals("minecraft")) {
                    iterator.remove();
                }
            }
        }
        final String[] keepAdvancements = ConfigurationManager.mainConfig.getKeepAdvancements();
        if (keepAdvancements.length > 0) {
            final Iterator<Map.Entry<ResourceLocation, Advancement.Builder>> iterator2 = advancementMap.entrySet().iterator();
            while (iterator2.hasNext()) {
                final Map.Entry<ResourceLocation, Advancement.Builder> entry2 = iterator2.next();
                boolean remove = true;
                for (int i = 0; i < keepAdvancements.length; ++i) {
                    if (keepAdvancements[i].equals(entry2.getKey().func_110624_b()) || keepAdvancements[i].equals(entry2.getKey().toString())) {
                        remove = false;
                        break;
                    }
                }
                if (remove) {
                    iterator2.remove();
                }
            }
        }
        final String[] removeAdvancements = ConfigurationManager.mainConfig.getRemoveAdvancements();
        if (removeAdvancements.length > 0) {
            final Iterator<Map.Entry<ResourceLocation, Advancement.Builder>> iterator3 = advancementMap.entrySet().iterator();
            while (iterator3.hasNext()) {
                final Map.Entry<ResourceLocation, Advancement.Builder> entry3 = iterator3.next();
                for (int i = 0; i < removeAdvancements.length; ++i) {
                    if (removeAdvancements[i].equals(entry3.getKey().func_110624_b()) || removeAdvancements[i].equals(entry3.getKey().toString())) {
                        iterator3.remove();
                        break;
                    }
                }
            }
        }
    }
    
    public static void loadAdvancments(final Map<ResourceLocation, Advancement.Builder> advancementMap) {
        Triumph.instance.getLog().info((Object)"Loading Custom Advancements");
        loadScriptAdvancments(advancementMap);
        loadJsonAdvancements(advancementMap);
    }
    
    public static void loadScriptAdvancments(final Map<ResourceLocation, Advancement.Builder> advancementMap) {
        final File scriptFolder = new File("./config/triumph/script/");
        if (!scriptFolder.exists()) {
            scriptFolder.mkdirs();
            scriptFolder.mkdir();
        }
        final List<AdvancementData> advancements = new ArrayList<AdvancementData>();
        final List<AdvancementData> roots = new ArrayList<AdvancementData>();
        try (final Stream<Path> walk = Files.walk(Paths.get("./config/triumph/script/", new String[0]), Integer.MAX_VALUE, new FileVisitOption[0]).filter(p -> p.toString().endsWith(".txt"))) {
            for (final Path path : walk) {
                final File scriptFile = path.toFile();
                final String filePath = scriptFile.getPath();
                final String string = filePath.substring("./config/triumph/script/".length(), filePath.length() - 4).replace("\\", "/");
                final String[] splitLocation = string.split("/", 2);
                String location;
                if (splitLocation.length == 2) {
                    location = splitLocation[0].toLowerCase() + ":" + splitLocation[1].toLowerCase();
                }
                else {
                    location = "triumph:" + splitLocation[0].toLowerCase();
                }
                final AdvancementData data = new AdvancementData(location);
                final boolean canceled = IOHelper.readAdvancementData(scriptFile, data);
                if (!canceled) {
                    if (data.getParent() == null) {
                        roots.add(data);
                    }
                    advancements.add(data);
                }
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        for (final AdvancementData root : roots) {
            final List<VisibilityOption> options = root.getPageVisibilityOptions();
            if (root.doesPageRequireRoot() || !options.isEmpty()) {
                final List<AdvancementData> children = findAllChildrenOfRoot(root.advancementID, new ArrayList<AdvancementData>(advancements));
                for (final AdvancementData child : children) {
                    if (root.doesPageRequireRoot()) {
                        child.requireRoot(root.advancementID);
                    }
                    for (final VisibilityOption option : options) {
                        child.addVisibilityOption(option);
                    }
                }
                for (final VisibilityOption option2 : options) {
                    root.addVisibilityOption(option2);
                }
            }
        }
        for (final AdvancementData data2 : advancements) {
            if (data2.requiresParents && data2.getParent() != null) {
                AdvancementData parent = getAdvancement(advancements, data2.getParent());
                if (parent != null) {
                    if (!getMainConfig().useNewNames()) {
                        final CompletedAdvancementData parentData = (CompletedAdvancementData)data2.addCriteria("completedParent", "triumph:completed_advancement");
                        parentData.setAdvancement(data2.getParent());
                        final List<String> exceptions = new ArrayList<String>();
                        exceptions.add("completedParent");
                        int parentNumber = 1;
                        for (final ResourceLocation location2 : data2.getDisplayData().getExtraConnections()) {
                            ++parentNumber;
                            final String name = "completedParent" + parentNumber;
                            final CompletedAdvancementData advData = (CompletedAdvancementData)data2.addCriteria(name, "triumph:completed_advancement");
                            advData.setAdvancement(location2.toString());
                            exceptions.add(name);
                        }
                        data2.exceptionRequirements = exceptions.toArray(new String[0]);
                    }
                    else {
                        final List<String> exceptions2 = new ArrayList<String>();
                        final ITextComponent title = parent.getDisplayData().buildTitle();
                        final CompletedAdvancementData parentData2 = (CompletedAdvancementData)data2.addCriteria("Completed " + title.func_150254_d(), "triumph:completed_advancement");
                        parentData2.setAdvancement(data2.getParent());
                        exceptions2.add("Completed " + title.func_150254_d());
                        for (final ResourceLocation location3 : data2.getDisplayData().getExtraConnections()) {
                            parent = getAdvancement(advancements, location3.toString());
                            if (parent != null) {
                                final ITextComponent title2 = parent.getDisplayData().buildTitle();
                                final CompletedAdvancementData advData2 = (CompletedAdvancementData)data2.addCriteria("Completed " + title2.func_150254_d(), "triumph:completed_advancement");
                                advData2.setAdvancement(location3.toString());
                                exceptions2.add("Completed " + title2.func_150254_d());
                            }
                        }
                        data2.exceptionRequirements = exceptions2.toArray(new String[0]);
                    }
                }
            }
            final ResourceLocation advancementName = new ResourceLocation(data2.advancementID);
            try {
                final Advancement.Builder builder = data2.makeBuilder(advancementName);
                if (builder != null) {
                    advancementMap.put(advancementName, builder);
                }
                else {
                    Triumph.instance.getLog().error((Object)("Could not build Advancement.Builder for " + data2.advancementID + ". It will not be added."));
                }
            }
            catch (final Exception e2) {
                Triumph.instance.getLog().error((Object)("Could not build advancement " + advancementName + ": " + e2.getLocalizedMessage()));
            }
        }
    }
    
    public static void loadJSAdvancments(final Map<ResourceLocation, Advancement.Builder> advancementMap) {
        final File scriptFolder = new File("./config/triumph/js/");
        if (!scriptFolder.exists()) {
            scriptFolder.mkdirs();
            scriptFolder.mkdir();
        }
        final ScriptEngineManager factory = new ScriptEngineManager(null);
        try (final Stream<Path> walk = Files.walk(Paths.get("./config/triumph/js/", new String[0]), Integer.MAX_VALUE, new FileVisitOption[0]).filter(p -> p.toString().endsWith(".txt"))) {
            for (final Path path : walk) {
                final File scriptFile = path.toFile();
                final String filePath = scriptFile.getPath();
                final String string = filePath.substring("./config/triumph/js/".length(), filePath.length() - 4).replace("\\", "/");
                final String[] splitLocation = string.split("/", 2);
                String location;
                if (splitLocation.length == 2) {
                    location = splitLocation[0] + ":" + splitLocation[1];
                }
                else {
                    location = "triumph:" + splitLocation[0];
                }
                final AdvancementData data = new AdvancementData(location);
                final ScriptEngine engine = factory.getEngineByName("nashorn");
                try (final BufferedReader reader = FileHelper.openReader(scriptFile)) {
                    engine.put("setIcon", data::setIcon);
                    engine.put("setTitle", data::setTitle);
                    engine.put("setDescription", data::setDescription);
                    engine.put("addParent", data::addParent);
                    engine.put("setPos", data::setPos);
                    engine.put("hideLines", data::hideLines);
                    engine.put("addCriteria", data::addCriteria);
                    engine.eval("Blocks = Java.type('net.minecraft.init.Blocks')");
                    engine.eval(reader);
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
                final ResourceLocation advancementName = new ResourceLocation(location);
                try {
                    final Advancement.Builder builder = data.makeBuilder(advancementName);
                    if (builder != null) {
                        advancementMap.put(advancementName, builder);
                    }
                    else {
                        Triumph.instance.getLog().error((Object)("Could not build Advancement.Builder for " + location + ". It will not be added."));
                    }
                }
                catch (final Exception e2) {
                    Triumph.instance.getLog().error((Object)("Could not build advancement " + advancementName + ": " + e2.getLocalizedMessage()));
                }
            }
        }
        catch (final IOException e3) {
            e3.printStackTrace();
        }
    }
    
    public static void loadJsonAdvancements(final Map<ResourceLocation, Advancement.Builder> advancementMap) {
        final File jsonFolder = new File("./config/triumph/json/");
        if (!jsonFolder.exists()) {
            jsonFolder.mkdirs();
            jsonFolder.mkdir();
        }
        try (final Stream<Path> walk = Files.walk(Paths.get("./config/triumph/json/", new String[0]), Integer.MAX_VALUE, new FileVisitOption[0]).filter(p -> p.toString().endsWith(".json"))) {
            for (final Path path : walk) {
                final File jsonFile = path.toFile();
                final BufferedReader reader = FileHelper.openReader(jsonFile);
                final Advancement.Builder builder = (Advancement.Builder)JsonUtils.func_193839_a(AdvancementManager.field_192783_b, (Reader)reader, (Class)Advancement.Builder.class);
                if (builder != null) {
                    final String filePath = jsonFile.getPath();
                    final String sub = filePath.substring(22, filePath.length() - 5).replace("\\", "/");
                    final String[] splitLocation = sub.split("/", 2);
                    String location;
                    if (splitLocation.length == 2) {
                        location = splitLocation[0] + ":" + splitLocation[1];
                    }
                    else {
                        location = "triumph:" + splitLocation[0];
                    }
                    advancementMap.put(new ResourceLocation(location), builder);
                }
                reader.close();
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void loadFunctions(final FunctionManager manager, final Map<ResourceLocation, FunctionObject> functionMap) {
        Triumph.instance.getLog().info((Object)"Loading Custom Functions");
        final String folder = "./config/triumph/functions/";
        final String extension = ".txt";
        final File functionFolder = new File("./config/triumph/functions/");
        if (!functionFolder.exists()) {
            functionFolder.mkdirs();
            functionFolder.mkdir();
        }
        try (final Stream<Path> walk = Files.walk(Paths.get("./config/triumph/functions/", new String[0]), Integer.MAX_VALUE, new FileVisitOption[0]).filter(p -> p.toString().endsWith(".txt"))) {
            for (final Path path : walk) {
                final File functionFile = path.toFile();
                final String filePath = functionFile.getPath();
                final String sub = filePath.substring("./config/triumph/functions/".length(), filePath.length() - ".txt".length()).replace("\\", "/");
                final String[] splitLocation = sub.split("/", 2);
                String location;
                if (splitLocation.length == 2) {
                    location = splitLocation[0] + ":" + splitLocation[1];
                }
                else {
                    location = "triumph:" + splitLocation[0];
                }
                final ResourceLocation functionName = new ResourceLocation(location);
                try {
                    functionMap.put(functionName, FunctionObject.func_193527_a(manager, com.google.common.io.Files.readLines(functionFile, StandardCharsets.UTF_8)));
                }
                catch (final Exception e) {
                    Triumph.instance.getLog().info((Object)("Failed to add function " + functionName + " because: " + e.getLocalizedMessage()));
                }
            }
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
    }
    
    private static List<AdvancementData> findAllChildrenOfRoot(final String root, final List<AdvancementData> advancements) {
        final List<AdvancementData> children = new ArrayList<AdvancementData>();
        final List<String> childNames = new ArrayList<String>();
        while (!advancements.isEmpty()) {
            boolean foundChild = false;
            final Iterator<AdvancementData> iterator = advancements.iterator();
            while (iterator.hasNext()) {
                final AdvancementData advancement = iterator.next();
                if (advancement.getParent() != null) {
                    if (advancement.getParent().equals(root) || childNames.contains(advancement.getParent())) {
                        children.add(advancement);
                        childNames.add(advancement.advancementID);
                        iterator.remove();
                        foundChild = true;
                    }
                    else {
                        for (final ResourceLocation location : advancement.getDisplayData().getExtraConnections()) {
                            final String parent = location.toString();
                            if (parent.equals(root) || childNames.contains(parent)) {
                                children.add(advancement);
                                childNames.add(advancement.advancementID);
                                iterator.remove();
                                foundChild = true;
                                break;
                            }
                        }
                    }
                }
            }
            if (!foundChild) {
                break;
            }
        }
        return children;
    }
    
    private static AdvancementData getAdvancement(final List<AdvancementData> advancements, final String id) {
        for (final AdvancementData data : advancements) {
            if (data.advancementID.equals(id)) {
                return data;
            }
        }
        return null;
    }
}
