// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.io.BufferedWriter;
import com.bloodnbonesgaming.triumph.Triumph;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import com.bloodnbonesgaming.lib.util.script.ScriptUtil;
import com.bloodnbonesgaming.triumph.config.data.AdvancementData;
import java.io.File;

public class IOHelper
{
    public static boolean readAdvancementData(final File file, final AdvancementData data) {
        return ScriptUtil.readScript(file, (Object)data, (Map)null);
    }
    
    public static boolean loadMainConfig(final MainConfig config) {
        return ScriptUtil.readScript(new File("./config/triumph/Triumph.txt"), (Object)config, (Map)null);
    }
    
    public static boolean readAdvancementData(final String advancementID, final AdvancementData data) {
        final ResourceLocation location = new ResourceLocation(advancementID);
        final File file = new File("./config/triumph/script/" + location.func_110624_b() + "/" + location.func_110623_a() + ".txt");
        return ScriptUtil.readScript(file, (Object)data, (Map)null);
    }
    
    public static void writeText(final File file, final String text) {
        file.getParentFile().mkdirs();
        try (final BufferedWriter writer = Files.newBufferedWriter(file.toPath(), new OpenOption[0])) {
            writer.write(text);
        }
        catch (final Exception e1) {
            Triumph.instance.getLog().error((Object)("Failed to write file " + file.getName()));
            e1.printStackTrace();
        }
    }
    
    public static List<String> getAdvancementsInFolder(final String folderName, final String exclusion) {
        final List<String> advancements = new ArrayList<String>();
        final File folder = new File("./config/triumph/script/" + folderName.replaceAll(":", "/"));
        if (folder.exists() && folder.isDirectory()) {
            for (final File file : folder.listFiles()) {
                if (!file.isDirectory()) {
                    final String filePath = file.getPath();
                    final String string = filePath.substring("./config/triumph/script/".length(), filePath.length() - 4).replace("\\", "/");
                    final String[] splitLocation = string.split("/", 2);
                    String location;
                    if (splitLocation.length == 2) {
                        location = splitLocation[0] + ":" + splitLocation[1];
                    }
                    else {
                        location = "triumph:" + splitLocation[0];
                    }
                    if (!location.equals(exclusion)) {
                        advancements.add(location);
                    }
                }
                else {
                    final String filePath = file.getPath();
                    final String string = filePath.substring("./config/triumph/script/".length()).replace("\\", "/");
                    advancements.addAll(getAdvancementsInFolder(string, ""));
                }
            }
        }
        return advancements;
    }
    
    public static String findRootForAdvancement(String advancement) throws Exception {
        final List<String> tested = new ArrayList<String>();
    Label_0008:
        while (!tested.contains(advancement)) {
            final ResourceLocation location = new ResourceLocation(advancement);
            final File file = new File("./config/triumph/script/" + location.func_110624_b() + "/" + location.func_110623_a() + ".txt");
            if (file.exists()) {
                final List<String> lines = ScriptUtil.getScriptLines(file);
                if (lines != null && !lines.isEmpty()) {
                    for (final String line : lines) {
                        final String trim = line.trim();
                        if (trim.startsWith("addParent") || trim.startsWith("setParent")) {
                            final String parent = trim.substring(trim.indexOf("\"") + 1, trim.lastIndexOf("\""));
                            tested.add(advancement);
                            advancement = parent;
                            continue Label_0008;
                        }
                    }
                    return advancement;
                }
            }
            throw new Exception("Failed to find root. Unable to read script for advancement: " + advancement);
        }
        throw new Exception("Failed to find root. Circular parents detected.");
    }
}
