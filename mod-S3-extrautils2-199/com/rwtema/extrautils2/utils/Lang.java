// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils;

import com.google.common.collect.Maps;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.IResource;
import com.google.common.base.Throwables;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import com.rwtema.extrautils2.backend.ClientRunnable;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.util.Random;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import java.util.IllegalFormatException;
import net.minecraft.util.text.TextComponentTranslation;
import java.io.File;
import java.io.PrintWriter;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.FMLLaunchHandler;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.ExtraUtils2;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import net.minecraft.util.text.translation.LanguageMap;
import java.io.InputStream;
import gnu.trove.map.hash.TObjectIntHashMap;
import java.util.HashMap;
import java.util.TreeMap;

public class Lang
{
    private static final TreeMap<String, String> lang;
    private static final HashMap<String, String> textKey;
    private static final HashMap<String, String> existingMCLangMap;
    private static final HashMap<String, String> injectingMCLangMap;
    private static final int MAX_KEY_LEN = 32;
    private static final TObjectIntHashMap<String> numRandomEntries;
    private static int size;
    
    public static void init() {
    }
    
    public static void readStream(final InputStream stream, final boolean safe) {
        final Map<String, String> langMap = LanguageMap.parseLangFile(stream);
        if (safe) {
            for (final Map.Entry<String, String> entry : langMap.entrySet()) {
                final String key = makeKey(entry.getValue());
                if (!key.equals(entry.getKey())) {
                    Lang.lang.put(entry.getKey().toLowerCase(Locale.ENGLISH), entry.getValue());
                }
            }
        }
        else {
            for (final Map.Entry<String, String> entry : langMap.entrySet()) {
                Lang.lang.put(entry.getKey().toLowerCase(Locale.ENGLISH), entry.getValue());
            }
        }
    }
    
    public static String translate(final String text) {
        return translatePrefix(text);
    }
    
    public static String translatePrefix(final String text) {
        final String key = getKey(text);
        return translate(key, text);
    }
    
    public static String getKey(final String text) {
        String key = Lang.textKey.get(text);
        if (key == null) {
            key = makeKey(text);
            Lang.textKey.put(text, key);
            if (ExtraUtils2.deobf_folder) {
                translate(key, text);
            }
        }
        return key;
    }
    
    private static String makeKey(final String text) {
        final String t = stripText(text);
        final String key = "extrautils2.text." + t;
        return key;
    }
    
    @Nonnull
    public static String stripText(final String text) {
        String t = text.replaceAll("([^A-Za-z\\s])", "").trim();
        t = t.replaceAll("\\s+", ".").toLowerCase();
        if (t.length() > 32) {
            final int n = t.indexOf(46, 32);
            if (n != -1) {
                t = t.substring(0, n);
            }
        }
        return t;
    }
    
    public static String translate(final String key, final String _default) {
        if (ExtraUtils2.deobf_folder && FMLLaunchHandler.side() == Side.CLIENT) {
            if (!key.equals(key.toLowerCase())) {
                LogHelper.oneTimeInfo("Lang: " + key + " is not lowercased");
            }
            if (Lang.size != Lang.existingMCLangMap.size()) {
                Lang.existingMCLangMap.putAll(Lang.injectingMCLangMap);
                Lang.size = Lang.existingMCLangMap.size();
            }
        }
        if (I18n.func_94522_b(key)) {
            return I18n.func_74838_a(key);
        }
        initKey(key, _default);
        return _default;
    }
    
    public static String initKey(final String key, final String _default) {
        if (ExtraUtils2.deobf_folder && FMLLaunchHandler.side() == Side.CLIENT) {
            if (!_default.equals(Lang.lang.get(key))) {
                Lang.lang.put(key, _default);
                createMissedFile();
            }
            if (!Lang.existingMCLangMap.containsKey(key)) {
                Lang.injectingMCLangMap.put(key, _default);
                Lang.existingMCLangMap.put(key, _default);
            }
        }
        return key;
    }
    
    public static void createMissedFile() {
        PrintWriter out = null;
        try {
            try {
                final File file = getMissedEntriesFile();
                if (file.getParentFile() != null && file.getParentFile().mkdirs()) {
                    LogHelper.fine("Making Translation Directory", new Object[0]);
                }
                out = new PrintWriter(new BufferedWriter(new FileWriter(file)));
                String t = null;
                for (final Map.Entry<String, String> entry : Lang.lang.entrySet()) {
                    int i = entry.getKey().indexOf(46);
                    if (i < 0) {
                        i = 1;
                    }
                    final String s = entry.getKey().substring(0, i);
                    if (t != null && !t.equals(s)) {
                        out.println("");
                    }
                    t = s;
                    out.println(entry.getKey() + "=" + entry.getValue());
                }
            }
            finally {
                if (out != null) {
                    out.close();
                }
            }
            out = null;
            try {
                final File file = getNonTrivialFile();
                if (file.getParentFile() != null && file.getParentFile().mkdirs()) {
                    LogHelper.fine("Making Translation Directory", new Object[0]);
                }
                out = new PrintWriter(new BufferedWriter(new FileWriter(file)));
                String t = null;
                for (final Map.Entry<String, String> entry : Lang.lang.entrySet()) {
                    final String key = entry.getKey();
                    final String value = entry.getValue();
                    if (key.equals(makeKey(value))) {
                        continue;
                    }
                    int j = key.indexOf(46);
                    if (j < 0) {
                        j = 1;
                    }
                    final String s2 = key.substring(0, j);
                    if (t != null && !t.equals(s2)) {
                        out.println("");
                    }
                    t = s2;
                    out.println(key.toLowerCase() + "=" + value);
                }
            }
            finally {
                if (out != null) {
                    out.close();
                }
            }
        }
        catch (final Exception err) {
            err.printStackTrace();
        }
    }
    
    private static File getMissedEntriesFile() {
        return new File(new File(new File("."), "debug_text"), "missed_en_US.lang");
    }
    
    private static File getNonTrivialFile() {
        return new File(new File(new File("."), "debug_text"), "non_trivial_en_US.lang");
    }
    
    public static TextComponentTranslation chat(final String message, final Object... args) {
        final String key = getKey(message);
        if (I18n.func_94522_b(key)) {
            return new TextComponentTranslation(key, args);
        }
        return new TextComponentTranslation(message, args);
    }
    
    public static TextComponentTranslation chat(final boolean dummy, final String key, final String _default, final Object... args) {
        return new TextComponentTranslation(translate(key, _default), args);
    }
    
    public static String translateArgs(final boolean dummy, final String key, final String _default, final Object... args) {
        final String translate = translate(key, _default);
        try {
            return String.format(translate, args);
        }
        catch (final IllegalFormatException err) {
            throw new RuntimeException("Message: \"" + _default + "\" with key : \"" + key + "\" and translation: \"" + translate + "\"", err);
        }
    }
    
    public static String translateArgs(final String message, final Object... args) {
        final String translate = translate(message);
        try {
            return String.format(translate, args);
        }
        catch (final IllegalFormatException err) {
            throw new RuntimeException("Message: \"" + message + "\" with key : \"" + getKey(message) + "\" and translation: \"" + translate + "\"", err);
        }
    }
    
    public static String getItemName(final Block block) {
        return getItemName(new ItemStack(block));
    }
    
    public static String getItemName(final Item item) {
        return getItemName(new ItemStack(item));
    }
    
    public static String getItemName(final ItemStack stack) {
        return stack.func_82833_r();
    }
    
    public static String random(final String key) {
        return random(key, XURandom.rand);
    }
    
    public static String random(final String key, final Random rand) {
        final int n = getNumSelections(key);
        if (n == 0) {
            return I18n.func_74838_a(key);
        }
        return I18n.func_74838_a(key + "." + rand.nextInt(n));
    }
    
    public static String random(final String key, final int index) {
        final int n = getNumSelections(key);
        final int i = Math.abs(index) % n;
        return I18n.func_74838_a(key + "." + i);
    }
    
    private static int getNumSelections(final String key) {
        int i;
        if (Lang.numRandomEntries.containsKey((Object)key)) {
            i = Lang.numRandomEntries.get((Object)key);
        }
        else {
            for (i = 0; I18n.func_94522_b(key + "." + i); ++i) {}
            ++i;
            Lang.numRandomEntries.put((Object)key, i);
        }
        return i;
    }
    
    static {
        lang = (ExtraUtils2.deobf_folder ? new TreeMap<String, String>() : null);
        textKey = new HashMap<String, String>();
        numRandomEntries = new TObjectIntHashMap();
        Lang.size = 0;
        if (ExtraUtils2.deobf_folder && FMLLaunchHandler.side() == Side.CLIENT) {
            try {
                FileInputStream fis = null;
                try {
                    final File file = getMissedEntriesFile();
                    fis = new FileInputStream(file);
                    readStream(fis, true);
                }
                finally {
                    if (fis != null) {
                        fis.close();
                    }
                }
            }
            catch (final FileNotFoundException ex) {}
            catch (final IOException e) {
                e.printStackTrace();
            }
            ExtraUtils2.proxy.run(new ClientRunnable() {
                @SideOnly(Side.CLIENT)
                @Override
                public void run() {
                    final ResourceLocation resourceLocation = new ResourceLocation("extrautils2", "lang/en_US.lang");
                    try {
                        final IResource resource = Minecraft.func_71410_x().func_110442_L().func_110536_a(resourceLocation);
                        try (final InputStream stream = resource.func_110527_b()) {
                            Lang.readStream(stream, false);
                        }
                    }
                    catch (final IOException e) {
                        throw Throwables.propagate((Throwable)e);
                    }
                    Lang.createMissedFile();
                }
            });
            final LanguageMap instance = (LanguageMap)ObfuscationReflectionHelper.getPrivateValue((Class)LanguageMap.class, (Object)null, new String[] { "instance" });
            existingMCLangMap = (HashMap)ObfuscationReflectionHelper.getPrivateValue((Class)LanguageMap.class, (Object)instance, new String[] { "languageList" });
            Lang.size = Lang.existingMCLangMap.size();
            injectingMCLangMap = Maps.newHashMap();
        }
        else {
            existingMCLangMap = null;
            injectingMCLangMap = Maps.newHashMap();
        }
    }
}
