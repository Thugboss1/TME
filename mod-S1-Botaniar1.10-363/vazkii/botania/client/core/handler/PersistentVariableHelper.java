// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileInputStream;
import java.util.Set;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.client.challenge.Challenge;
import vazkii.botania.client.challenge.ModChallenges;
import net.minecraft.nbt.NBTBase;
import vazkii.botania.client.gui.lexicon.GuiLexicon;
import net.minecraft.nbt.NBTTagCompound;
import java.io.File;

public final class PersistentVariableHelper
{
    private static final String TAG_FIRST_LOAD = "firstLoad";
    private static final String TAG_DOG = "dog";
    private static final String TAG_BOOKMARK_COUNT = "bookmarkCount";
    private static final String TAG_BOOKMARK_PREFIX = "bookmark";
    private static final String TAG_BOOKMARKS = "bookmarks";
    private static final String TAG_CHALLENGES = "challenges";
    private static final String TAG_LEXICON_NOTES = "lexiconNotes";
    private static final String TAG_LAST_BOTANIA_VERSION = "lastBotaniaVersion";
    private static final String TAG_LEXICON_GUI_SCALE = "lexiconGuiScale";
    private static File cacheFile;
    public static boolean firstLoad;
    public static boolean dog;
    public static String lastBotaniaVersion;
    public static int lexiconGuiScale;
    
    public static void save() throws IOException {
        final NBTTagCompound cmp = new NBTTagCompound();
        final List<GuiLexicon> bookmarks = GuiLexicon.bookmarks;
        final int count = bookmarks.size();
        cmp.func_74768_a("bookmarkCount", count);
        final NBTTagCompound bookmarksCmp = new NBTTagCompound();
        for (int i = 0; i < count; ++i) {
            final GuiLexicon lex = bookmarks.get(i);
            final NBTTagCompound bookmarkCmp = new NBTTagCompound();
            lex.serialize(bookmarkCmp);
            bookmarksCmp.func_74782_a("bookmark" + i, (NBTBase)bookmarkCmp);
        }
        cmp.func_74782_a("bookmarks", (NBTBase)bookmarksCmp);
        final NBTTagCompound challengesCmp = new NBTTagCompound();
        for (final Challenge c : ModChallenges.challengeLookup.values()) {
            c.writeToNBT(challengesCmp);
        }
        cmp.func_74782_a("challenges", (NBTBase)challengesCmp);
        final NBTTagCompound notesCmp = new NBTTagCompound();
        for (final String s : GuiLexicon.notes.keySet()) {
            final String note = GuiLexicon.notes.get(s);
            if (note != null && !note.trim().isEmpty()) {
                notesCmp.func_74778_a(s, note);
            }
        }
        cmp.func_74782_a("lexiconNotes", (NBTBase)notesCmp);
        cmp.func_74757_a("firstLoad", PersistentVariableHelper.firstLoad);
        cmp.func_74757_a("dog", PersistentVariableHelper.dog);
        cmp.func_74778_a("lastBotaniaVersion", PersistentVariableHelper.lastBotaniaVersion);
        cmp.func_74768_a("lexiconGuiScale", PersistentVariableHelper.lexiconGuiScale);
        injectNBTToFile(cmp, getCacheFile());
    }
    
    public static void load() throws IOException {
        final NBTTagCompound cmp = getCacheCompound();
        final int count = cmp.func_74762_e("bookmarkCount");
        GuiLexicon.bookmarks.clear();
        if (count > 0) {
            final NBTTagCompound bookmarksCmp = cmp.func_74775_l("bookmarks");
            for (int i = 0; i < count; ++i) {
                final NBTTagCompound bookmarkCmp = bookmarksCmp.func_74775_l("bookmark" + i);
                final GuiLexicon gui = GuiLexicon.create(bookmarkCmp);
                if (gui != null) {
                    GuiLexicon.bookmarks.add(gui);
                    GuiLexicon.bookmarkKeys.add(gui.getNotesKey());
                }
            }
        }
        if (cmp.func_74764_b("challenges")) {
            final NBTTagCompound challengesCmp = cmp.func_74775_l("challenges");
            for (final Challenge c : ModChallenges.challengeLookup.values()) {
                c.readFromNBT(challengesCmp);
            }
        }
        if (cmp.func_74764_b("lexiconNotes")) {
            final NBTTagCompound notesCmp = cmp.func_74775_l("lexiconNotes");
            final Set<String> keys = notesCmp.func_150296_c();
            GuiLexicon.notes.clear();
            for (final String key : keys) {
                GuiLexicon.notes.put(key, notesCmp.func_74779_i(key));
            }
        }
        PersistentVariableHelper.lastBotaniaVersion = (cmp.func_74764_b("lastBotaniaVersion") ? cmp.func_74779_i("lastBotaniaVersion") : "(N/A)");
        PersistentVariableHelper.firstLoad = (cmp.func_74764_b("firstLoad") ? cmp.func_74767_n("firstLoad") : PersistentVariableHelper.firstLoad);
        if (PersistentVariableHelper.firstLoad) {
            PersistentVariableHelper.lastBotaniaVersion = "r1.10-363";
        }
        PersistentVariableHelper.dog = cmp.func_74767_n("dog");
        PersistentVariableHelper.lexiconGuiScale = cmp.func_74762_e("lexiconGuiScale");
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
        PersistentVariableHelper.cacheFile = f;
    }
    
    private static File getCacheFile() throws IOException {
        if (!PersistentVariableHelper.cacheFile.exists()) {
            PersistentVariableHelper.cacheFile.createNewFile();
        }
        return PersistentVariableHelper.cacheFile;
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
        PersistentVariableHelper.firstLoad = true;
        PersistentVariableHelper.dog = true;
        PersistentVariableHelper.lastBotaniaVersion = "";
        PersistentVariableHelper.lexiconGuiScale = 0;
    }
}
