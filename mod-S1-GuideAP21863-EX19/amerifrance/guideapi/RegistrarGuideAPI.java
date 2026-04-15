// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi;

import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import amerifrance.guideapi.page.PageJsonRecipe;
import amerifrance.guideapi.api.IPage;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.IGuideBook;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.Item;
import java.util.Iterator;
import amerifrance.guideapi.util.APISetter;
import net.minecraft.item.ItemStack;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import amerifrance.guideapi.item.ItemGuideBook;
import amerifrance.guideapi.api.impl.Book;
import amerifrance.guideapi.api.GuideAPI;
import amerifrance.guideapi.util.AnnotationHandler;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class RegistrarGuideAPI
{
    @SubscribeEvent
    public static void registerItemsInADifferentRegistryEventBecauseLoadOrderingAndObjectHoldersAreImportant(final RegistryEvent.Register<Biome> event) {
        AnnotationHandler.gatherBooks(GuideMod.dataTable);
        for (final Book book : GuideAPI.getBooks().values()) {
            final Item guideBook = new ItemGuideBook(book);
            guideBook.setRegistryName(book.getRegistryName().toString().replace(":", "-"));
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)guideBook);
            APISetter.setBookForStack(book, new ItemStack(guideBook));
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        for (final Pair<Book, IGuideBook> guide : AnnotationHandler.BOOK_CLASSES) {
            final IRecipe recipe = ((IGuideBook)guide.getRight()).getRecipe(GuideAPI.getStackFromBook((Book)guide.getLeft()));
            if (recipe != null) {
                event.getRegistry().register((IForgeRegistryEntry)recipe);
            }
        }
        for (final Book book : GuideAPI.getBooks().values()) {
            for (final CategoryAbstract cat : book.getCategoryList()) {
                for (final EntryAbstract entry : cat.entries.values()) {
                    for (final IPage page : entry.pageList) {
                        if (page instanceof PageJsonRecipe) {
                            ((PageJsonRecipe)page).init();
                        }
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void registerModels(final ModelRegistryEvent event) {
        for (final Pair<Book, IGuideBook> guide : AnnotationHandler.BOOK_CLASSES) {
            ((IGuideBook)guide.getRight()).handleModel(GuideAPI.getStackFromBook((Book)guide.getLeft()));
        }
    }
}
