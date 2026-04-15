// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.core.handler;

import java.util.ArrayList;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileInputStream;
import java.io.IOException;
import net.minecraft.nbt.NBTBase;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import java.io.File;

public class PersistentVariableHandler
{
    private static File cacheFile;
    private static final String TAG_CONTRIBUTORS = "contributors";
    private static final String TAG_CONTRIBUTORS_PREFIX = "contributor";
    private static final String TAG_CONTRIBUTORS_COUNT = "contributorCount";
    private static final String TAG_CONTRIBUTORSUUID = "contributorsuuid";
    private static final String TAG_CONTRIBUTORSUUID_PREFIX = "contributoruuid";
    private static final String TAG_CONTRIBUTORSUUID_COUNT = "contributoruuidCount";
    private static final String TAG_ADVERTISEMENT = "advertisements";
    private static final String TAG_ADVERTISEMENT_PREFIX = "ads";
    private static final String TAG_ADVERTISEMENT_COUNT = "advertisementCount";
    public static final List<String> contributors;
    public static final List<String> contributorsuuid;
    public static final List<String> advertisements;
    
    public static void save() throws IOException {
        final NBTTagCompound cmp = new NBTTagCompound();
        try {
            final URL url = new URL("https://meteorofficial.coding.net/p/ExtraBotany/d/ExtraBotany/git/raw/master/contributors.md");
            final BufferedReader r = new BufferedReader(new InputStreamReader(url.openStream()));
            String str;
            while ((str = r.readLine()) != null) {
                PersistentVariableHandler.contributors.add(str);
            }
            r.close();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        final int count = PersistentVariableHandler.contributors.size();
        cmp.func_74768_a("contributorCount", count);
        final NBTTagCompound contributorsCmp = new NBTTagCompound();
        for (int i = 0; i < count; ++i) {
            final NBTTagCompound contributorCmp = new NBTTagCompound();
            contributorCmp.func_74778_a("contributor", (String)PersistentVariableHandler.contributors.get(i));
            contributorsCmp.func_74782_a("contributor" + i, (NBTBase)contributorCmp);
        }
        cmp.func_74782_a("contributors", (NBTBase)contributorsCmp);
        try {
            final URL url2 = new URL("https://raw.githubusercontent.com/ExtraMeteorP/Extra-Botany/master/contributorsuuid.md");
            final BufferedReader r2 = new BufferedReader(new InputStreamReader(url2.openStream()));
            String str2;
            while ((str2 = r2.readLine()) != null) {
                PersistentVariableHandler.contributorsuuid.add(str2);
            }
            r2.close();
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
        final int countuuid = PersistentVariableHandler.contributorsuuid.size();
        cmp.func_74768_a("contributoruuidCount", countuuid);
        final NBTTagCompound contributorsuuidCmp = new NBTTagCompound();
        for (int j = 0; j < countuuid; ++j) {
            final NBTTagCompound contributoruuidCmp = new NBTTagCompound();
            contributoruuidCmp.func_74778_a("contributoruuid", (String)PersistentVariableHandler.contributorsuuid.get(j));
            contributorsuuidCmp.func_74782_a("contributoruuid" + j, (NBTBase)contributoruuidCmp);
        }
        cmp.func_74782_a("contributorsuuid", (NBTBase)contributorsuuidCmp);
    }
    
    public static void load() throws IOException {
        final NBTTagCompound cmp = new NBTTagCompound();
        final int count = cmp.func_74762_e("contributorCount");
        PersistentVariableHandler.contributors.clear();
        if (count > 0) {
            final NBTTagCompound contributorsCmp = cmp.func_74775_l("contributors");
            for (int i = 0; i < count; ++i) {
                final NBTTagCompound contributorCmp = contributorsCmp.func_74775_l("contributor" + i);
                if (contributorCmp.func_74779_i("contributor") != null) {
                    PersistentVariableHandler.contributors.add(contributorCmp.func_74779_i("contributor"));
                }
            }
        }
        final int countuuid = cmp.func_74762_e("contributoruuidCount");
        PersistentVariableHandler.contributorsuuid.clear();
        if (countuuid > 0) {
            final NBTTagCompound contributorsuuidCmp = cmp.func_74775_l("contributorsuuid");
            for (int j = 0; j < countuuid; ++j) {
                final NBTTagCompound contributoruuidCmp = contributorsuuidCmp.func_74775_l("contributoruuid" + j);
                if (contributoruuidCmp.func_74779_i("contributoruuid") != null) {
                    PersistentVariableHandler.contributorsuuid.add(contributoruuidCmp.func_74779_i("contributoruuid"));
                }
            }
        }
        final int countads = cmp.func_74762_e("advertisementCount");
        PersistentVariableHandler.advertisements.clear();
        if (countads > 0) {
            final NBTTagCompound adsCmp = cmp.func_74775_l("advertisements");
            for (int k = 0; k < countads; ++k) {
                final NBTTagCompound adCmp = adsCmp.func_74775_l("ads" + k);
                if (adCmp.func_74779_i("ads") != null) {
                    PersistentVariableHandler.advertisements.add(adCmp.func_74779_i("ads"));
                }
            }
        }
        injectNBTToFile(cmp, getCacheFile());
    }
    
    public static void saveSafe() {
        try {
            save();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void setCacheFile(final File f) {
        PersistentVariableHandler.cacheFile = f;
    }
    
    private static File getCacheFile() throws IOException {
        if (!PersistentVariableHandler.cacheFile.exists()) {
            PersistentVariableHandler.cacheFile.createNewFile();
        }
        return PersistentVariableHandler.cacheFile;
    }
    
    private static NBTTagCompound getCacheCompound() throws IOException {
        return getCacheCompound(getCacheFile());
    }
    
    private static NBTTagCompound getCacheCompound(final File cache) throws IOException {
        if (cache == null) {
            throw new RuntimeException("No cache file!");
        }
        try {
            return CompressedStreamTools.func_74796_a((InputStream)new FileInputStream(cache));
        }
        catch (final IOException e) {
            final NBTTagCompound cmp = new NBTTagCompound();
            CompressedStreamTools.func_74799_a(cmp, (OutputStream)new FileOutputStream(cache));
            return getCacheCompound(cache);
        }
    }
    
    private static void injectNBTToFile(final NBTTagCompound cmp, final File f) {
        try {
            CompressedStreamTools.func_74799_a(cmp, (OutputStream)new FileOutputStream(f));
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    static {
        contributors = new ArrayList<String>();
        contributorsuuid = new ArrayList<String>();
        advertisements = new ArrayList<String>();
    }
}
