// 
// Decompiled by Procyon v0.6.0
// 

package optifine;

import java.util.regex.Matcher;
import java.util.LinkedHashMap;
import optifine.xdelta.PatchException;
import optifine.xdelta.GDiffPatcher;
import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.regex.Pattern;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.io.OutputStream;
import java.util.zip.ZipOutputStream;
import java.io.FileOutputStream;
import java.util.zip.ZipFile;
import java.io.IOException;
import java.io.File;

public class Patcher
{
    public static final String CONFIG_FILE = "patch.cfg";
    public static final String CONFIG_FILE2 = "patch2.cfg";
    public static final String CONFIG_FILE3 = "patch3.cfg";
    public static final String PREFIX_PATCH = "patch/";
    public static final String SUFFIX_DELTA = ".xdelta";
    public static final String SUFFIX_MD5 = ".md5";
    
    public static void main(final String[] args) throws Exception {
        if (args.length < 3) {
            Utils.dbg("Usage: Patcher <base.jar> <diff.jar> <mod.jar>");
            return;
        }
        File baseFile = new File(args[0]);
        final File diffFile = new File(args[1]);
        final File modFile = new File(args[2]);
        if (baseFile.getName().equals("AUTO")) {
            baseFile = Differ.detectBaseFile(diffFile);
        }
        if (!baseFile.exists() || !baseFile.isFile()) {
            throw new IOException("Base file not found: " + baseFile);
        }
        if (!diffFile.exists() || !diffFile.isFile()) {
            throw new IOException("Diff file not found: " + modFile);
        }
        process(baseFile, diffFile, modFile);
    }
    
    public static void process(final File baseFile, final File diffFile, final File modFile) throws Exception {
        final ZipFile diffZip = new ZipFile(diffFile);
        final Map<String, String> cfgMap = getConfigurationMap(diffZip);
        final Pattern[] patterns = getConfigurationPatterns(cfgMap);
        final ZipOutputStream zipOut = new ZipOutputStream(new FileOutputStream(modFile));
        final ZipFile baseZip = new ZipFile(baseFile);
        final ZipResourceProvider zrp = new ZipResourceProvider(baseZip);
        final Enumeration diffZipEntries = diffZip.entries();
        while (diffZipEntries.hasMoreElements()) {
            final ZipEntry diffZipEntry = diffZipEntries.nextElement();
            final InputStream in = diffZip.getInputStream(diffZipEntry);
            final byte[] bytes = Utils.readAll(in);
            String name = diffZipEntry.getName();
            if (name.startsWith("patch/") && name.endsWith(".xdelta")) {
                name = name.substring("patch/".length());
                name = name.substring(0, name.length() - ".xdelta".length());
                final byte[] bytesMod = applyPatch(name, bytes, patterns, cfgMap, zrp);
                final String nameMd5 = "patch/" + name + ".md5";
                final ZipEntry diffZipEntryMd5 = diffZip.getEntry(nameMd5);
                if (diffZipEntryMd5 != null) {
                    final byte[] md5 = Utils.readAll(diffZip.getInputStream(diffZipEntryMd5));
                    final String md5Str = new String(md5, "ASCII");
                    final byte[] md5Mod = HashUtils.getHashMd5(bytesMod);
                    final String md5ModStr = HashUtils.toHexString(md5Mod);
                    if (!md5Str.equals(md5ModStr)) {
                        throw new Exception("MD5 not matching, name: " + name + ", saved: " + md5Str + ", patched: " + md5ModStr);
                    }
                }
                final ZipEntry zipEntryMod = new ZipEntry(name);
                zipOut.putNextEntry(zipEntryMod);
                zipOut.write(bytesMod);
                zipOut.closeEntry();
                Utils.dbg("Mod: " + name);
            }
            else {
                if (name.startsWith("patch/") && name.endsWith(".md5")) {
                    continue;
                }
                final ZipEntry zipEntrySame = new ZipEntry(name);
                zipOut.putNextEntry(zipEntrySame);
                zipOut.write(bytes);
                zipOut.closeEntry();
                Utils.dbg("Same: " + zipEntrySame.getName());
            }
        }
        zipOut.close();
    }
    
    public static byte[] applyPatch(String name, final byte[] bytesDiff, final Pattern[] patterns, final Map<String, String> cfgMap, final IResourceProvider resourceProvider) throws IOException, PatchException {
        name = Utils.removePrefix(name, "/");
        final String baseName = getPatchBase(name, patterns, cfgMap);
        if (baseName == null) {
            throw new IOException("No patch base, name: " + name + ", patterns: " + Utils.arrayToCommaSeparatedString(patterns));
        }
        final InputStream baseIn = resourceProvider.getResourceStream(baseName);
        if (baseIn == null) {
            throw new IOException("Base resource not found: " + baseName);
        }
        final byte[] baseBytes = Utils.readAll(baseIn);
        final InputStream patchStream = new ByteArrayInputStream(bytesDiff);
        final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        new GDiffPatcher(baseBytes, patchStream, outputStream);
        outputStream.close();
        return outputStream.toByteArray();
    }
    
    public static Pattern[] getConfigurationPatterns(final Map<String, String> cfgMap) {
        final String[] cfgKeys = cfgMap.keySet().toArray(new String[0]);
        final Pattern[] patterns = new Pattern[cfgKeys.length];
        for (int i = 0; i < cfgKeys.length; ++i) {
            final String key = cfgKeys[i];
            patterns[i] = Pattern.compile(key);
        }
        return patterns;
    }
    
    public static Map<String, String> getConfigurationMap(final ZipFile modZip) throws IOException {
        final Map<String, String> cfgMap = getConfigurationMap(modZip, "patch.cfg");
        final Map<String, String> cfgMap2 = getConfigurationMap(modZip, "patch2.cfg");
        final Map<String, String> cfgMap3 = getConfigurationMap(modZip, "patch3.cfg");
        cfgMap.putAll(cfgMap2);
        cfgMap.putAll(cfgMap3);
        return cfgMap;
    }
    
    public static Map<String, String> getConfigurationMap(final ZipFile modZip, final String pathConfig) throws IOException {
        final Map<String, String> cfgMap = new LinkedHashMap<String, String>();
        if (modZip == null) {
            return cfgMap;
        }
        final ZipEntry entryPatch = modZip.getEntry(pathConfig);
        if (entryPatch == null) {
            return cfgMap;
        }
        final InputStream inPatch = modZip.getInputStream(entryPatch);
        final String[] lines = Utils.readLines(inPatch, "ASCII");
        inPatch.close();
        for (int i = 0; i < lines.length; ++i) {
            final String line = lines[i].trim();
            if (!line.startsWith("#")) {
                if (line.length() > 0) {
                    final String[] parts = Utils.tokenize(line, "=");
                    if (parts.length != 2) {
                        throw new IOException("Invalid patch configuration: " + line);
                    }
                    final String key = parts[0].trim();
                    final String val = parts[1].trim();
                    cfgMap.put(key, val);
                }
            }
        }
        return cfgMap;
    }
    
    public static String getPatchBase(String name, final Pattern[] patterns, final Map<String, String> cfgMap) {
        name = Utils.removePrefix(name, "/");
        int i = 0;
        while (i < patterns.length) {
            final Pattern pattern = patterns[i];
            final Matcher matcher = pattern.matcher(name);
            if (!matcher.matches()) {
                ++i;
            }
            else {
                final String base = cfgMap.get(pattern.pattern());
                if (base != null && base.trim().equals("*")) {
                    return name;
                }
                return base;
            }
        }
        return null;
    }
}
