// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.localization;

import java.util.HashMap;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import java.util.Iterator;
import de.keksuccino.konkrete.file.FileUtils;
import com.google.common.io.Files;
import java.io.File;
import java.util.Map;

public class Locals
{
    private static Map<String, LocalizationPackage> locals;
    
    public static void getLocalsFromDir(final String dir) {
        final File f = new File(dir);
        if (f.exists() && f.isDirectory()) {
            for (final File f2 : f.listFiles()) {
                getLocalsFromFile(f2);
            }
        }
    }
    
    public static void getLocalsFromFile(final String file) {
        final File f = new File(file);
        getLocalsFromFile(f);
    }
    
    public static void getLocalsFromFile(final File f) {
        if (f.exists() && f.isFile() && f.getName().toLowerCase().endsWith(".local")) {
            final String language = Files.getNameWithoutExtension(f.getPath());
            LocalizationPackage p;
            if (Locals.locals.containsKey(language)) {
                p = Locals.locals.get(language);
            }
            else {
                p = new LocalizationPackage(language);
            }
            for (final String s : FileUtils.getFileLines(f)) {
                if (s.contains("=")) {
                    final String key = s.split("[=]", 2)[0].replace(" ", "");
                    String value = s.split("[=]", 2)[1];
                    if (value.startsWith(" ")) {
                        value = value.substring(1);
                    }
                    if (!p.containsKey(key)) {
                        p.addLocalizedString(key, value);
                    }
                    else {
                        System.out.println("################ [KONKRETE] ERROR ################");
                        System.out.println("FAILED TO REGISTER LOCALIZATION KEY!");
                        System.out.println("Key already exists! (Key: " + key + " ; Language: " + language + " ; Value: " + p.getLocalizedString(key) + ")");
                        System.out.println("##################################################");
                    }
                }
            }
            if (!p.isEmpty() && !Locals.locals.containsKey(language)) {
                Locals.locals.put(language, p);
            }
        }
    }
    
    public static void copyLocalsFileToDir(final ResourceLocation file, final String language, final String saveDirWithoutFilename) {
        final File lang = new File(saveDirWithoutFilename + "/" + language + ".local");
        if (lang.exists()) {
            lang.delete();
        }
        BufferedReader br = null;
        BufferedWriter bw = null;
        try {
            try {
                br = new BufferedReader(new InputStreamReader(Minecraft.func_71410_x().func_110442_L().func_110536_a(file).func_110527_b(), StandardCharsets.UTF_8));
                bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(lang, false), StandardCharsets.UTF_8));
                String full = "";
                for (String line = br.readLine(); line != null; line = br.readLine()) {
                    full = full + line + "\n";
                }
                bw.write(full);
                bw.flush();
            }
            finally {
                bw.close();
                br.close();
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static String localizeTo(final String key, final String language, final String... dynamicValues) {
        final LocalizationPackage p = getPackage(language);
        if (p == null) {
            return key;
        }
        final String rawLocal = p.getLocalizedString(key);
        if (rawLocal != null) {
            String local = rawLocal;
            for (final String s : dynamicValues) {
                if (!local.contains("{}")) {
                    break;
                }
                local = local.replaceFirst("[{][}]", s);
            }
            return local;
        }
        if (!language.equals("en_us")) {
            return localizeTo(key, "en_us", dynamicValues);
        }
        return key;
    }
    
    public static String localize(final String key, final String... dynamicValues) {
        final String playerLang = Minecraft.func_71410_x().field_71474_y.field_74363_ab;
        if (Locals.locals.containsKey(playerLang)) {
            return localizeTo(key, playerLang, dynamicValues);
        }
        return localizeTo(key, "en_us", dynamicValues);
    }
    
    public static LocalizationPackage getPackage(final String language) {
        if (Locals.locals.containsKey(language)) {
            return Locals.locals.get(language);
        }
        return null;
    }
    
    static {
        Locals.locals = new HashMap<String, LocalizationPackage>();
    }
}
