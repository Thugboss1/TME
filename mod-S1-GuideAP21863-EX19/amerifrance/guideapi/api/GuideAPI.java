// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.google.common.collect.ArrayListMultimap;
import java.util.List;
import net.minecraft.block.Block;
import com.google.common.collect.Multimap;
import net.minecraft.item.ItemStack;
import amerifrance.guideapi.api.impl.Book;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class GuideAPI
{
    private static final Map<ResourceLocation, Book> BOOKS;
    private static final Map<Book, ItemStack> BOOK_TO_STACK;
    private static final Map<Book, Multimap<Class<? extends Block>, IInfoRenderer>> INFO_RENDERERS;
    private static List<Book> indexedBooks;
    
    public static ItemStack getStackFromBook(final Book book) {
        return (GuideAPI.BOOK_TO_STACK.get(book) == null) ? ItemStack.field_190927_a : GuideAPI.BOOK_TO_STACK.get(book);
    }
    
    public static void registerInfoRenderer(final Book book, final IInfoRenderer infoRenderer, final Class<? extends Block>... blockClasses) {
        if (!GuideAPI.INFO_RENDERERS.containsKey(book)) {
            GuideAPI.INFO_RENDERERS.put(book, (Multimap<Class<? extends Block>, IInfoRenderer>)ArrayListMultimap.create());
        }
        for (final Class<? extends Block> blockClass : blockClasses) {
            GuideAPI.INFO_RENDERERS.get(book).put((Object)blockClass, (Object)infoRenderer);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void setModel(final Book book, final ResourceLocation modelLoc, final String variantName) {
        final ModelResourceLocation mrl = new ModelResourceLocation(modelLoc, variantName);
        ModelLoader.setCustomModelResourceLocation(getStackFromBook(book).func_77973_b(), 0, mrl);
    }
    
    @SideOnly(Side.CLIENT)
    public static void setModel(final Book book) {
        setModel(book, new ResourceLocation("guideapi", "ItemGuideBook"), "inventory");
    }
    
    public static void initialize() {
    }
    
    public static Map<ResourceLocation, Book> getBooks() {
        return (Map<ResourceLocation, Book>)ImmutableMap.copyOf((Map)GuideAPI.BOOKS);
    }
    
    public static Map<Book, ItemStack> getBookToStack() {
        return (Map<Book, ItemStack>)ImmutableMap.copyOf((Map)GuideAPI.BOOK_TO_STACK);
    }
    
    public static Map<Book, Multimap<Class<? extends Block>, IInfoRenderer>> getInfoRenderers() {
        return (Map<Book, Multimap<Class<? extends Block>, IInfoRenderer>>)ImmutableMap.copyOf((Map)GuideAPI.INFO_RENDERERS);
    }
    
    public static List<Book> getIndexedBooks() {
        return (List<Book>)ImmutableList.copyOf((Collection)GuideAPI.indexedBooks);
    }
    
    static {
        BOOKS = Maps.newHashMap();
        BOOK_TO_STACK = Maps.newHashMap();
        INFO_RENDERERS = Maps.newHashMap();
        GuideAPI.indexedBooks = Lists.newArrayList();
    }
}
