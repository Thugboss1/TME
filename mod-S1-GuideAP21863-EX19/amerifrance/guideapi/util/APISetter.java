// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.util;

import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import java.lang.reflect.Field;
import java.util.Map;
import amerifrance.guideapi.api.GuideAPI;
import com.google.common.base.Throwables;
import amerifrance.guideapi.api.impl.Book;

public class APISetter
{
    public static void registerBook(final Book book) {
        try {
            sanityCheck();
        }
        catch (final IllegalAccessException e) {
            Throwables.propagate((Throwable)e);
            return;
        }
        try {
            final Field books = GuideAPI.class.getDeclaredField("BOOKS");
            books.setAccessible(true);
            final Map<ResourceLocation, Book> BOOKS = (Map<ResourceLocation, Book>)books.get(null);
            BOOKS.put(book.getRegistryName(), book);
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
    }
    
    public static void setBookForStack(final Book book, final ItemStack stack) {
        try {
            sanityCheck();
        }
        catch (final IllegalAccessException e) {
            Throwables.propagate((Throwable)e);
            return;
        }
        try {
            final Field stacks = GuideAPI.class.getDeclaredField("BOOK_TO_STACK");
            stacks.setAccessible(true);
            final Map<Book, ItemStack> BOOK_TO_STACK = (Map<Book, ItemStack>)stacks.get(null);
            BOOK_TO_STACK.put(book, stack);
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
    }
    
    public static void setIndexedBooks(final List<Book> books) {
        try {
            sanityCheck();
        }
        catch (final IllegalAccessException e) {
            Throwables.propagate((Throwable)e);
            return;
        }
        try {
            final Field indexedBooks = GuideAPI.class.getDeclaredField("indexedBooks");
            indexedBooks.setAccessible(true);
            indexedBooks.set(null, books);
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
    }
    
    private static void sanityCheck() throws IllegalAccessException {
        final ModContainer activeMod = Loader.instance().activeModContainer();
        if (!activeMod.getModId().equals("guideapi")) {
            throw new IllegalAccessException("Mod " + activeMod.getModId() + " tried to access an internal-only method in GuideAPI. Please report this.");
        }
    }
}
