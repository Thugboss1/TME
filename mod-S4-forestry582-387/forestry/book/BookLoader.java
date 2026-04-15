// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book;

import com.google.gson.JsonObject;
import forestry.modules.ModuleHelper;
import java.util.Arrays;
import com.google.gson.JsonDeserializer;
import forestry.book.data.deserializer.BookCategoryDeserializer;
import forestry.book.data.deserializer.BookContentDeserializer;
import com.google.gson.GsonBuilder;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonParseException;
import forestry.core.utils.JsonUtil;
import net.minecraft.item.ItemStack;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import net.minecraft.client.resources.IResourceManager;
import forestry.api.book.IBookEntryBuilder;
import java.io.BufferedReader;
import java.util.Iterator;
import java.util.List;
import forestry.book.data.EntryData;
import java.io.Closeable;
import org.apache.commons.io.IOUtils;
import java.io.IOException;
import forestry.core.utils.Log;
import java.util.Collection;
import java.io.Reader;
import java.util.LinkedList;
import net.minecraft.client.resources.Language;
import net.minecraft.client.Minecraft;
import forestry.core.utils.ResourceUtil;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResource;
import forestry.api.book.IBookCategory;
import forestry.api.book.IForesterBook;
import forestry.book.pages.JsonPageFactory;
import forestry.book.data.content.FabricatorContent;
import forestry.book.data.content.IndexContent;
import forestry.book.data.content.StructureContent;
import forestry.book.data.content.CarpenterContent;
import forestry.book.data.content.MutationContent;
import forestry.book.data.content.CraftingContent;
import forestry.book.data.content.ImageContent;
import forestry.book.data.content.TextContent;
import java.util.HashMap;
import javax.annotation.Nullable;
import forestry.api.book.IBookPageFactory;
import forestry.api.book.BookContent;
import java.util.Map;
import com.google.gson.Gson;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.book.IBookLoader;
import net.minecraft.client.resources.IResourceManagerReloadListener;

@SideOnly(Side.CLIENT)
public class BookLoader implements IResourceManagerReloadListener, IBookLoader
{
    public static final Gson GSON;
    public static final BookLoader INSTANCE;
    private static final String BOOK_LOCATION = "forestry:manual/";
    private static final String BOOK_LOCATION_LANG = "forestry:manual/%s/%s";
    private static final String DEFAULT_LANG = "en_US";
    private final Map<String, Class<? extends BookContent>> contentByType;
    private final Map<String, IBookPageFactory> factoryByName;
    @Nullable
    private ForesterBook book;
    
    private BookLoader() {
        this.contentByType = new HashMap<String, Class<? extends BookContent>>();
        this.factoryByName = new HashMap<String, IBookPageFactory>();
        this.book = null;
        this.registerContentType("text", TextContent.class);
        this.registerContentType("image", ImageContent.class);
        this.registerContentType("crafting", CraftingContent.class);
        this.registerContentType("mutation", MutationContent.class);
        this.registerContentType("carpenter", CarpenterContent.class);
        this.registerContentType("structure", StructureContent.class);
        this.registerContentType("index", IndexContent.class);
        this.registerContentType("fabricator", FabricatorContent.class);
        this.registerPageFactory("json", JsonPageFactory.INSTANCE);
    }
    
    public void registerContentType(final String name, final Class<? extends BookContent> contentClass) {
        this.contentByType.put(name, contentClass);
    }
    
    public void registerPageFactory(final String name, final IBookPageFactory factory) {
        this.factoryByName.put(name, factory);
    }
    
    public IBookPageFactory getPageFactory(final String name) {
        final IBookPageFactory factory = this.factoryByName.get(name);
        if (factory == null) {
            return JsonPageFactory.INSTANCE;
        }
        return factory;
    }
    
    public IForesterBook loadBook() {
        if (this.book != null) {
            return this.book;
        }
        this.book = new ForesterBook();
        final BookCategory[] categories = this.fromJson("forestry:manual/categories.json", BookCategory[].class, new BookCategory[0]);
        if (categories != null) {
            this.book.addCategories(categories);
            for (final BookCategory category : categories) {
                this.loadCategory(category);
            }
        }
        return this.book;
    }
    
    public void invalidateBook() {
        this.book = null;
    }
    
    @Nullable
    public static IResource getResource(final String path) {
        if (path.contains(":")) {
            final ResourceLocation location = new ResourceLocation(path);
            return ResourceUtil.getResource(location);
        }
        final Language currentLanguage = Minecraft.func_71410_x().func_135016_M().func_135041_c();
        final String lang = currentLanguage.func_135034_a();
        ResourceLocation location2 = new ResourceLocation(String.format("forestry:manual/%s/%s", lang, path));
        IResource resource = ResourceUtil.getResource(location2);
        if (resource != null) {
            return resource;
        }
        location2 = new ResourceLocation(String.format("forestry:manual/%s/%s", "en_US", path));
        resource = ResourceUtil.getResource(location2);
        if (resource != null) {
            return resource;
        }
        location2 = new ResourceLocation("forestry:manual/" + path);
        return ResourceUtil.getResource(location2);
    }
    
    @Nullable
    public Class<? extends BookContent> getContentType(final String name) {
        return this.contentByType.get(name);
    }
    
    private void loadCategory(final BookCategory category) {
        final ResourceLocation entriesLocation = new ResourceLocation("forestry:manual/entries/" + category.getName() + ".json");
        final List<String> entryNames = new LinkedList<String>();
        Entries entries = null;
        for (final IResource entryResource : ResourceUtil.getResources(entriesLocation)) {
            try (final BufferedReader reader = ResourceUtil.createReader(entryResource)) {
                entries = (Entries)BookLoader.GSON.fromJson((Reader)reader, (Class)Entries.class);
                entryNames.addAll(entries.names);
            }
            catch (final IOException e) {
                Log.error("Failed to parse entries file {}.{}", entriesLocation, e);
            }
            finally {
                IOUtils.closeQuietly((Closeable)entryResource);
            }
        }
        final Map<String, EntryData> entries2 = new HashMap<String, EntryData>(entryNames.size());
        entryNames.forEach(entry -> this.loadEntries(entries, entry));
        entryNames.forEach(entry -> this.createEntry(entries, category, entry));
    }
    
    private void createEntry(final Map<String, EntryData> entries, final BookCategory category, final String entry) {
        final EntryData data = entries.get(entry);
        if (data != null) {
            final IBookEntryBuilder builder = category.createEntry(entry);
            builder.setStack(data.icon);
            builder.setContent(data.content);
            builder.setTitle(data.title);
            builder.setLoader(BookLoader.INSTANCE.getPageFactory(data.loader));
            for (final String subEntry : data.subEntries) {
                final EntryData subData = entries.get(subEntry);
                if (subData != null) {
                    final IBookEntryBuilder subBuilder = builder.createSubEntry(subEntry, subData.icon);
                    subBuilder.setContent(subData.content);
                    subBuilder.setTitle(subData.title);
                    builder.setLoader(BookLoader.INSTANCE.getPageFactory(subData.loader));
                }
            }
            builder.addToCategory();
        }
    }
    
    private void loadEntries(final Map<String, EntryData> entries, final String entry) {
        final EntryData data = this.fromJson(entry + ".json", EntryData.class, null);
        if (data != null) {
            entries.put(entry, data);
            for (final String subEntry : data.subEntries) {
                this.loadEntries(entries, subEntry);
            }
        }
    }
    
    @Nullable
    private <T> T fromJson(final String location, final Class<T> classOfT, @Nullable final T fallback) {
        final IResource resource = getResource(location);
        if (resource == null) {
            return fallback;
        }
        try (final BufferedReader reader = ResourceUtil.createReader(resource)) {
            return (T)BookLoader.GSON.fromJson((Reader)reader, (Class)classOfT);
        }
        catch (final Exception e) {
            Log.error("Failed to load resource {}: {}", location, e);
            return fallback;
        }
        finally {
            IOUtils.closeQuietly((Closeable)resource);
        }
    }
    
    public void func_110549_a(final IResourceManager resourceManager) {
        this.invalidateBook();
    }
    
    static {
        GSON = new GsonBuilder().registerTypeAdapter((Type)BookContent.class, (Object)new BookContentDeserializer()).registerTypeAdapter((Type)BookCategory.class, (Object)new BookCategoryDeserializer()).registerTypeAdapter((Type)ResourceLocation.class, (Object)((json, typeOfT, context) -> new ResourceLocation(JsonUtils.func_151206_a(json, "location")))).registerTypeAdapter((Type)ItemStack.class, (Object)((json, typeOfT, context) -> JsonUtil.deserializeItemStack(json.getAsJsonObject(), ItemStack.field_190927_a))).registerTypeAdapter((Type)Entries.class, (Object)new EntriesDeserializer()).create();
        INSTANCE = new BookLoader();
    }
    
    private static class Entries
    {
        private final List<String> names;
        
        private Entries() {
            this.names = new LinkedList<String>();
        }
    }
    
    private static class EntriesDeserializer implements JsonDeserializer<Entries>
    {
        public Entries deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) {
            final Entries entries = new Entries();
            this.parseElement(entries, json, context);
            return entries;
        }
        
        private void parseElement(final Entries entries, final JsonElement element, final JsonDeserializationContext context) {
            if (element.isJsonArray()) {
                final String[] array = (String[])context.deserialize(element, (Type)String[].class);
                entries.names.addAll(Arrays.asList(array));
            }
            else {
                final JsonObject object = element.getAsJsonObject();
                for (final Map.Entry<String, JsonElement> member : object.entrySet()) {
                    if (ModuleHelper.isEnabled(member.getKey())) {
                        this.parseElement(entries, member.getValue(), context);
                    }
                }
            }
        }
    }
}
