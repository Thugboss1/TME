// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load;

import java.util.HashSet;
import java.util.HashMap;
import java.util.Locale;
import java.nio.file.attribute.FileAttribute;
import java.util.Enumeration;
import java.io.InputStreamReader;
import java.util.zip.ZipEntry;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.io.Reader;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;
import java.util.Iterator;
import java.io.IOException;
import java.nio.file.LinkOption;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.nio.file.Files;
import java.util.List;
import java.nio.file.Path;
import java.net.URL;
import java.nio.file.FileSystemNotFoundException;
import java.net.URISyntaxException;
import java.nio.file.Paths;
import java.util.Set;
import java.util.Map;

public class Translation
{
    private static Map<String, Translation> translators;
    private static Translation currentTranslation;
    private Map<String, String> translations;
    private Set<String> failedTranslations;
    
    public static String translate(final String toTranslate) {
        if (Translation.currentTranslation != null) {
            return Translation.currentTranslation.translateInternal(toTranslate);
        }
        CLSLog.log().warn("We don't have a translator!");
        return toTranslate;
    }
    
    public static boolean scanUrlsForTranslations() {
        final URL url = Translation.class.getResource("/assets/customloadingscreen/lang/en_us.lang");
        if (url == null) {
            return false;
        }
        Path langRoot;
        try {
            langRoot = Paths.get(url.toURI()).getParent();
        }
        catch (final URISyntaxException | FileSystemNotFoundException e) {
            System.out.println(e);
            return false;
        }
        return scanLangRoot(langRoot);
    }
    
    static boolean scanLangRoot(final Path langRoot) {
        try {
            for (final Path child : Files.list(langRoot).collect((Collector<? super Path, ?, List<? super Path>>)Collectors.toList())) {
                String fn = child.getFileName().toString();
                if (fn.endsWith(".lang.txt")) {
                    fn = fn.substring(0, fn.length() - 4);
                    CLSLog.warn("Found .lang.txt file in lang root, treating as .lang: " + child);
                }
                if (!fn.endsWith(".lang") || !Files.isRegularFile(child, new LinkOption[0])) {
                    CLSLog.warn("Encountered unknown file in lang root " + child);
                }
                else {
                    final String locale = fn.substring(0, fn.lastIndexOf(46));
                    try (final BufferedReader br = Files.newBufferedReader(child)) {
                        addTranslation(locale, br);
                    }
                    catch (final IOException io) {
                        System.out.println(io);
                    }
                }
            }
        }
        catch (final IOException io2) {
            System.out.println(io2);
            return false;
        }
        return true;
    }
    
    public static void scanFileForTranslations(final File modLocation) {
        final String lookingFor = "assets/customloadingscreen/lang/";
        if (modLocation == null) {
            return;
        }
        if (modLocation.isDirectory()) {
            final File langFolder = new File(modLocation, lookingFor);
            System.out.println(langFolder.getAbsolutePath() + ", " + langFolder.isDirectory());
            for (final File f : langFolder.listFiles()) {
                if (f.getName().endsWith(".lang")) {
                    try (final BufferedReader br = new BufferedReader(new FileReader(f))) {
                        addTranslation(f.getName().replace(".lang", ""), br);
                    }
                    catch (final IOException e) {
                        System.out.println(e);
                    }
                }
            }
        }
        else if (modLocation.isFile()) {
            try (final JarFile modJar = new JarFile(modLocation)) {
                final Enumeration<JarEntry> entries = modJar.entries();
                while (entries.hasMoreElements()) {
                    final JarEntry je = entries.nextElement();
                    final String name = je.getName();
                    if (name.startsWith(lookingFor) && !name.equals(lookingFor)) {
                        try {
                            addTranslation(name.replace(lookingFor, "").replace(".lang", ""), new BufferedReader(new InputStreamReader(modJar.getInputStream(je), "UTF-8")));
                        }
                        catch (final IOException e) {
                            System.out.println("Had trouble opening " + name);
                        }
                    }
                }
            }
            catch (final IOException e2) {
                System.out.println("Could not open file " + e2.getMessage());
            }
        }
    }
    
    public static void setTranslator() {
        final Path cfgLangFolder = Paths.get("config", "customloadingscreen", "lang");
        if (Files.exists(cfgLangFolder, new LinkOption[0])) {
            scanLangRoot(cfgLangFolder);
        }
        else {
            try {
                Files.createDirectories(cfgLangFolder, (FileAttribute<?>[])new FileAttribute[0]);
            }
            catch (final IOException ex) {}
        }
        final File options = new File("./options.txt");
        String language = "en_us";
        try (final BufferedReader reader = new BufferedReader(new FileReader(options))) {
            String line;
            while ((line = reader.readLine()) != null) {
                final String[] parts = line.split(":");
                if (parts[0].equals("lang")) {
                    language = parts[1].toLowerCase(Locale.ROOT);
                }
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        if (Translation.translators.containsKey(language)) {
            Translation.currentTranslation = Translation.translators.get(language);
        }
        else if (Translation.translators.containsKey("en_us")) {
            System.out.println("Failed to load " + language + ", loading en_us insted");
            Translation.currentTranslation = Translation.translators.get("en_us");
        }
        else if (!Translation.translators.isEmpty()) {
            final String name = Translation.translators.keySet().iterator().next();
            System.out.println("Failed to load " + language + ", AND FAILED TO LOAD en_us! One available however is " + name + ", using that and keeping quiet...");
            Translation.currentTranslation = Translation.translators.values().iterator().next();
        }
        else {
            System.out.println("Failed to load ANY languages! All strings fail now!");
        }
    }
    
    public static boolean addTranslation(final String locale, final BufferedReader from) {
        try {
            final Translation added = new Translation(from);
            final Translation current = Translation.translators.get(locale);
            if (current == null) {
                Translation.translators.put(locale, added);
            }
            else {
                current.translations.putAll(added.translations);
            }
        }
        catch (final IOException e) {
            System.out.println("Failed to add" + locale + " because " + e.getMessage());
        }
        return true;
    }
    
    private Translation(final BufferedReader loadFrom) throws IOException {
        this.translations = new HashMap<String, String>();
        this.failedTranslations = new HashSet<String>();
        try {
            String line;
            while ((line = loadFrom.readLine()) != null) {
                final String[] splitter = line.split("=");
                if (splitter.length != 2) {
                    System.out.println("Found an invalid line (" + line + ")");
                }
                else {
                    this.translations.put(splitter[0], splitter[1]);
                }
            }
        }
        finally {
            if (loadFrom != null) {
                loadFrom.close();
            }
        }
    }
    
    private String translateInternal(final String toTranslate) {
        if (this.translations.containsKey(toTranslate)) {
            return this.translations.get(toTranslate);
        }
        if (this.failedTranslations.add(toTranslate)) {
            CLSLog.log().warn("Failed to translate " + toTranslate);
        }
        return toTranslate;
    }
    
    static {
        Translation.translators = new HashMap<String, Translation>();
        Translation.currentTranslation = null;
    }
}
