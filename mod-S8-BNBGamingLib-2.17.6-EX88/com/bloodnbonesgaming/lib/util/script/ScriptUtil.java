// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util.script;

import java.util.HashMap;
import java.io.IOException;
import com.bloodnbonesgaming.lib.BNBGamingLib;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.io.File;
import java.util.Map;

public class ScriptUtil
{
    private static Map<String, Class> mainClassKeywords;
    
    public static boolean readScript(final File file, final Object mainObj, final Map<String, Class> classKeywords) {
        return readScript(file, mainObj, classKeywords, null);
    }
    
    public static boolean readScript(final File file, final Object mainObj, final Map<String, Class> classKeywords, final Map<String, Object> localVariables) {
        final List<String> scriptLines = getScriptLines(file);
        return scriptLines.isEmpty() || new ScriptParser(scriptLines, file.getAbsolutePath(), mainObj, classKeywords, localVariables).parseScript();
    }
    
    public static Class getClassForKeyword(final String keyword) {
        return ScriptUtil.mainClassKeywords.get(keyword);
    }
    
    public static List<String> getScriptLines(final File file) {
        final List<String> array = new ArrayList<String>();
        try (final BufferedReader r = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = r.readLine()) != null) {
                array.add(line.trim());
            }
        }
        catch (final IOException e) {
            BNBGamingLib.libInstance.getLog().error("Failed to load script file " + file.getName());
        }
        return array;
    }
    
    public static void addClassKeyword(final String keyword, final Class clazz) {
        if (keyword != null && clazz != null) {
            ScriptUtil.mainClassKeywords.put(keyword, clazz);
        }
    }
    
    public static void addClassKeywords(final Map<String, Class> keywords) {
        if (keywords != null && !keywords.isEmpty()) {
            ScriptUtil.mainClassKeywords.putAll(keywords);
        }
    }
    
    static {
        ScriptUtil.mainClassKeywords = new HashMap<String, Class>();
    }
}
