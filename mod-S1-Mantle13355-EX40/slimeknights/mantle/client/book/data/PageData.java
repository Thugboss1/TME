// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.data;

import slimeknights.mantle.client.book.data.element.BlockData;
import slimeknights.mantle.client.book.data.element.ItemStackData;
import net.minecraft.client.renderer.texture.TextureMap;
import slimeknights.mantle.client.book.data.element.DataLocation;
import java.util.Iterator;
import java.lang.reflect.Field;
import net.minecraft.client.resources.IResource;
import java.lang.reflect.Modifier;
import slimeknights.mantle.client.book.data.content.ContentError;
import slimeknights.mantle.client.book.BookLoader;
import slimeknights.mantle.client.book.data.content.PageContent;
import slimeknights.mantle.client.book.repository.BookRepository;
import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class PageData implements IDataItem
{
    private static final transient ArrayList<ValueHotswap> hotswaps;
    public String name;
    public String type;
    public String data;
    public float scale;
    public transient SectionData parent;
    public transient BookRepository source;
    public transient PageContent content;
    
    public PageData() {
        this(false);
    }
    
    public PageData(final boolean custom) {
        this.name = null;
        this.type = "";
        this.data = "";
        this.scale = 1.0f;
        if (custom) {
            this.data = "no-load";
        }
    }
    
    public String translate(final String string) {
        return this.parent.translate(string);
    }
    
    @Override
    public void load() {
        if (this.name == null) {
            this.name = "page" + this.parent.unnamedPageCounter++;
        }
        this.name = this.name.toLowerCase();
        if (!this.data.equals("no-load")) {
            final IResource pageInfo = this.source.getResource(this.source.getResourceLocation(this.data));
            if (pageInfo != null) {
                final String data = this.source.resourceToString(pageInfo);
                if (!data.isEmpty()) {
                    final Class<? extends PageContent> ctype = BookLoader.getPageType(this.type);
                    try {
                        this.content = (PageContent)BookLoader.GSON.fromJson(data, (Class)ctype);
                    }
                    catch (final Exception e) {
                        this.content = new ContentError((ctype == null) ? ("Failed to create a page of type \"" + this.type + "\", perhaps the type is not registered?") : ("Failed to create a page of type \"" + this.type + "\", perhaps the page file \"" + this.data + "\" is missing or invalid?"), e);
                    }
                }
            }
        }
        if (this.content == null) {
            try {
                this.content = (PageContent)BookLoader.getPageType(this.type).newInstance();
            }
            catch (final InstantiationException | IllegalAccessException | NullPointerException e2) {
                this.content = new ContentError("Failed to create a page of type \"" + this.type + "\", perhaps the type is not registered?");
            }
        }
        try {
            this.content.parent = this;
            this.content.load();
        }
        catch (final Exception e2) {
            this.content = new ContentError("Failed to load page " + this.parent.name + "." + this.name + ".", e2);
            e2.printStackTrace();
        }
        this.content.source = this.source;
        for (final Field f : this.content.getClass().getFields()) {
            Label_0654: {
                if (!Modifier.isTransient(f.getModifiers()) && !Modifier.isStatic(f.getModifiers())) {
                    if (!Modifier.isFinal(f.getModifiers())) {
                        try {
                            if (f.get(this.content) == null) {
                                break Label_0654;
                            }
                        }
                        catch (final IllegalAccessException e3) {
                            e3.printStackTrace();
                        }
                        for (final ValueHotswap swap : PageData.hotswaps) {
                            final Class<?> c = f.getType();
                            if (c.isArray() && c.getComponentType().isAssignableFrom(swap.t)) {
                                try {
                                    f.setAccessible(true);
                                    final Object[] array;
                                    final Object[] o = array = (Object[])f.get(this.content);
                                    for (final Object ob : array) {
                                        swap.swap(this.source, ob);
                                    }
                                }
                                catch (final IllegalAccessException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            else {
                                if (!swap.t.isAssignableFrom(c)) {
                                    continue;
                                }
                                try {
                                    f.setAccessible(true);
                                    final Object o2 = f.get(this.content);
                                    swap.swap(this.source, o2);
                                }
                                catch (final IllegalAccessException e4) {
                                    e4.printStackTrace();
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    public static void addSwap(final Class<?> t, final Class<? extends ValueHotswap> swap) {
        try {
            final ValueHotswap hotswap = (ValueHotswap)swap.newInstance();
            hotswap.t = t;
            PageData.hotswaps.add(hotswap);
        }
        catch (final InstantiationException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }
    
    public String getTitle() {
        final String title = this.parent.parent.strings.get(this.parent.name + "." + this.name);
        return (title == null) ? this.name : title;
    }
    
    static {
        hotswaps = new ArrayList<ValueHotswap>();
        addSwap(DataLocation.class, new ValueHotswap<DataLocation>() {
            @Override
            public void swap(final BookRepository source, final DataLocation object) {
                object.location = ((object.file == "$BLOCK_ATLAS") ? TextureMap.field_110575_b : source.getResourceLocation(object.file, true));
            }
        }.getClass());
        addSwap(ItemStackData.class, new ValueHotswap<ItemStackData>() {
            @Override
            public void swap(final BookRepository source, final ItemStackData object) {
                object.source = source;
                object.itemListLocation = source.getResourceLocation(object.itemList);
                if (object.itemListLocation != null) {
                    object.id = "->itemList";
                }
            }
        }.getClass());
        addSwap(BlockData.class, new ValueHotswap<BlockData>() {
            @Override
            public void swap(final BookRepository source, final BlockData object) {
                if (object.endPos == null) {
                    object.endPos = object.pos;
                }
            }
        }.getClass());
    }
    
    public abstract static class ValueHotswap<T>
    {
        protected Class<?> t;
        
        public abstract void swap(final BookRepository p0, final T p1);
    }
}
