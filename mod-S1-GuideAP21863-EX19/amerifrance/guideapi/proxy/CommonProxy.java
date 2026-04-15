// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.proxy;

import net.minecraft.util.SoundEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import amerifrance.guideapi.gui.GuiHome;
import amerifrance.guideapi.gui.GuiCategory;
import amerifrance.guideapi.gui.GuiEntry;
import net.minecraft.util.ResourceLocation;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.util.NBTBookTags;
import amerifrance.guideapi.api.GuideAPI;
import amerifrance.guideapi.api.impl.Book;
import amerifrance.guideapi.api.IGuideItem;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class CommonProxy implements IGuiHandler
{
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return null;
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final ItemStack bookStack = player.func_184586_b(EnumHand.values()[x]);
        if (!bookStack.func_190926_b() && bookStack.func_77973_b() instanceof IGuideItem) {
            final Book book = GuideAPI.getIndexedBooks().get(ID);
            try {
                if (bookStack.func_77942_o()) {
                    final NBTTagCompound tagCompound = bookStack.func_77978_p();
                    if (tagCompound.func_74764_b(NBTBookTags.ENTRY_TAG) && tagCompound.func_74764_b(NBTBookTags.CATEGORY_TAG)) {
                        final CategoryAbstract category = book.getCategoryList().get(tagCompound.func_74762_e(NBTBookTags.CATEGORY_TAG));
                        final EntryAbstract entry = category.entries.get(new ResourceLocation(tagCompound.func_74779_i(NBTBookTags.ENTRY_TAG)));
                        final int pageNumber = tagCompound.func_74762_e(NBTBookTags.PAGE_TAG);
                        final GuiEntry guiEntry = new GuiEntry(book, category, entry, player, bookStack);
                        guiEntry.pageNumber = pageNumber;
                        return guiEntry;
                    }
                    if (tagCompound.func_74764_b(NBTBookTags.CATEGORY_TAG)) {
                        final CategoryAbstract category = book.getCategoryList().get(tagCompound.func_74762_e(NBTBookTags.CATEGORY_TAG));
                        final int entryPage = tagCompound.func_74762_e(NBTBookTags.ENTRY_PAGE_TAG);
                        final GuiCategory guiCategory = new GuiCategory(book, category, player, bookStack, null);
                        guiCategory.entryPage = entryPage;
                        return guiCategory;
                    }
                    final int categoryNumber = tagCompound.func_74762_e(NBTBookTags.CATEGORY_PAGE_TAG);
                    final GuiHome guiHome = new GuiHome(book, player, bookStack);
                    guiHome.categoryPage = categoryNumber;
                    return guiHome;
                }
            }
            catch (final Exception ex) {}
            return new GuiHome(book, player, bookStack);
        }
        return null;
    }
    
    public void playSound(final SoundEvent sound) {
    }
    
    public void openEntry(final Book book, final CategoryAbstract categoryAbstract, final EntryAbstract entryAbstract, final EntityPlayer player, final ItemStack stack) {
    }
    
    public void initColors() {
    }
}
