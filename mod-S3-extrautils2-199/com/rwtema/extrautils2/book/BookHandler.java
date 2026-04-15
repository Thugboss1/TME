// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.book;

import com.google.gson.JsonParseException;
import java.util.Map;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonDeserializer;
import javax.annotation.Nullable;
import java.util.HashSet;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.Language;
import com.google.gson.Gson;
import com.rwtema.extrautils2.utils.LogHelper;
import com.google.common.collect.Sets;
import com.rwtema.extrautils2.backend.entries.EntryHandler;
import com.rwtema.extrautils2.ExtraUtils2;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.IOException;
import net.minecraft.util.ResourceLocation;
import java.lang.reflect.Type;
import com.google.gson.GsonBuilder;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.IReloadableResourceManager;
import com.rwtema.extrautils2.backend.entries.Entry;
import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import java.util.List;
import net.minecraft.init.Items;
import java.util.Arrays;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.text.TextFormatting;
import gnu.trove.map.hash.TIntObjectHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.NBTTagString;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;

public class BookHandler
{
    public static Book book;
    
    public static ItemStack newStack() {
        if (BookHandler.book == null) {
            return StackHelper.empty();
        }
        final NBTTagCompound tags = new NBTTagCompound();
        final List<NBTTagString> pages = new ArrayList<NBTTagString>();
        final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
        final TIntObjectHashMap<String> contents = (TIntObjectHashMap<String>)new TIntObjectHashMap();
        for (final Book.Page page : BookHandler.book.pages) {
            final StringBuilder builder = new StringBuilder();
            String title = null;
            final Entry entry = page.entry;
            if (entry != null) {
                title = entry.getDisplayName(page.meta);
            }
            if (page.title != null) {
                title = page.title;
            }
            if (title != null) {
                contents.put(pages.size(), (Object)title);
                builder.append(TextFormatting.UNDERLINE).append(title).append(TextFormatting.RESET).append("\n\n");
            }
            builder.append(page.text);
            final String string = builder.toString();
            final List<String> strings = fontRenderer.func_78271_c(string, 116);
            StringBuilder builder2 = new StringBuilder();
            int k = 0;
            for (final String s : strings) {
                builder2.append(s).append('\n');
                if (++k >= 13) {
                    pages.add(new NBTTagString(builder2.toString()));
                    builder2 = new StringBuilder();
                    k = 0;
                }
            }
            if (k != 0) {
                pages.add(new NBTTagString(builder2.toString()));
            }
        }
        final NBTTagList pageList = new NBTTagList();
        pageList.func_74742_a((NBTBase)new NBTTagString("Extra Utilities 2\nManual\n(temp GUI stand in)"));
        final int offset = 3 + contents.size() / 13;
        final int[] keys = contents.keys();
        Arrays.sort(keys);
        StringBuilder builder3 = new StringBuilder("Table of Contents\n\n");
        int i = 2;
        for (final int key : keys) {
            StringBuilder line;
            int a;
            for (line = new StringBuilder((String)contents.get(key)), a = key + offset; fontRenderer.func_78271_c((Object)line + " " + a, 116).size() > 1; line = new StringBuilder(line.substring(0, line.length() - 1))) {}
            line.append(" ");
            while (fontRenderer.func_78271_c((Object)line + " " + a, 116).size() == 1) {
                line.append(" ");
            }
            line.append(a);
            builder3.append((CharSequence)line).append('\n');
            if (++i >= 13) {
                i = 0;
                pageList.func_74742_a((NBTBase)new NBTTagString(builder3.toString()));
                builder3 = new StringBuilder();
            }
        }
        if (i != 0) {
            pageList.func_74742_a((NBTBase)new NBTTagString(builder3.toString()));
        }
        for (final NBTTagString page2 : pages) {
            pageList.func_74742_a((NBTBase)page2);
        }
        tags.func_74782_a("pages", (NBTBase)pageList);
        tags.func_74778_a("title", BookHandler.book.title);
        tags.func_74778_a("author", "RWTema");
        final ItemStack stack = new ItemStack(Items.field_151164_bB);
        stack.func_77982_d(tags);
        return stack;
    }
    
    public static void init() {
    }
    
    static {
        ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a((IResourceManagerReloadListener)new IResourceManagerReloadListener() {
            public void func_110549_a(final IResourceManager resourceManager) {
                final Gson DES = new GsonBuilder().registerTypeAdapter((Type)Entry.class, (Object)new EntryDeserializer()).create();
                Book b;
                try {
                    final Language currentLanguage = Minecraft.func_71410_x().func_135016_M().func_135041_c();
                    IResource resource = null;
                    try {
                        try {
                            resource = Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("extrautils2", "lang/book/" + currentLanguage.func_135034_a().toLowerCase() + ".json"));
                        }
                        catch (final IOException | NullPointerException err) {
                            resource = Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("extrautils2", "lang/book/en_us.json"));
                        }
                        final InputStreamReader reader = new InputStreamReader(resource.func_110527_b());
                        b = (Book)DES.fromJson((Reader)reader, (Class)Book.class);
                    }
                    finally {
                        if (resource != null) {
                            resource.close();
                        }
                    }
                }
                catch (final IOException e) {
                    e.printStackTrace();
                    b = null;
                }
                BookHandler.book = b;
                if (ExtraUtils2.deobf_folder && BookHandler.book != null) {
                    final HashSet<Entry> entries = Sets.newHashSet((Iterable)EntryHandler.entries);
                    for (final Book.Page page : BookHandler.book.pages) {
                        entries.remove(page.entry);
                    }
                    for (final Entry entry : entries) {
                        LogHelper.info("Missing Book Data: " + entry.name, new Object[0]);
                    }
                    LogHelper.info("Missing Book Count: ", entries.size());
                }
            }
        });
    }
    
    public static class Book
    {
        public String id;
        public String title;
        public List<Page> pages;
        
        public static class Page
        {
            String title;
            @Nullable
            Entry entry;
            String text;
            int meta;
            
            public Page() {
                this.meta = 0;
            }
        }
    }
    
    public static class EntryDeserializer implements JsonDeserializer<Entry>
    {
        public Entry deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
            final String asString = json.getAsString().toLowerCase();
            final Entry entry = EntryHandler.entryHashMap.get(asString);
            if (entry != null) {
                return entry;
            }
            for (final Map.Entry<String, Entry> e : EntryHandler.entryHashMap.entrySet()) {
                final String key = e.getKey().toLowerCase();
                if (key.contains(asString) || asString.contains(key)) {
                    return e.getValue();
                }
            }
            return null;
        }
    }
}
