// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.guideapi;

import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraft.init.Items;
import amerifrance.guideapi.api.GuideAPI;
import net.minecraft.item.crafting.IRecipe;
import javax.annotation.Nonnull;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import WayofTime.bloodmagic.compat.guideapi.book.CategoryRitual;
import WayofTime.bloodmagic.compat.guideapi.book.CategoryDemon;
import WayofTime.bloodmagic.compat.guideapi.book.CategoryArchitect;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import java.util.Map;
import amerifrance.guideapi.category.CategoryItemStack;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import WayofTime.bloodmagic.compat.guideapi.book.CategoryAlchemy;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import java.awt.Color;
import net.minecraft.util.ResourceLocation;
import amerifrance.guideapi.api.impl.Book;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import amerifrance.guideapi.api.GuideBook;
import amerifrance.guideapi.api.IGuideBook;

@GuideBook(priority = EventPriority.HIGHEST)
public class GuideBloodMagic implements IGuideBook
{
    public static final Book GUIDE_BOOK;
    
    @Nullable
    public Book buildBook() {
        GuideBloodMagic.GUIDE_BOOK.setTitle("guide.bloodmagic.title");
        GuideBloodMagic.GUIDE_BOOK.setDisplayName("guide.bloodmagic.display");
        GuideBloodMagic.GUIDE_BOOK.setWelcomeMessage("guide.bloodmagic.welcome");
        GuideBloodMagic.GUIDE_BOOK.setAuthor("guide.bloodmagic.author");
        GuideBloodMagic.GUIDE_BOOK.setRegistryName(new ResourceLocation("bloodmagic", "guide"));
        GuideBloodMagic.GUIDE_BOOK.setColor(Color.RED);
        return GuideBloodMagic.GUIDE_BOOK;
    }
    
    public void handlePost(final ItemStack bookStack) {
        GuideBloodMagic.GUIDE_BOOK.addCategory((CategoryAbstract)new CategoryItemStack((Map)CategoryAlchemy.buildCategory(), "guide.bloodmagic.category.alchemy", new ItemStack(RegistrarBloodMagicItems.ARCANE_ASHES)));
        GuideBloodMagic.GUIDE_BOOK.addCategory((CategoryAbstract)new CategoryItemStack((Map)CategoryArchitect.buildCategory(), "guide.bloodmagic.category.architect", new ItemStack(RegistrarBloodMagicItems.SIGIL_DIVINATION)));
        GuideBloodMagic.GUIDE_BOOK.addCategory((CategoryAbstract)new CategoryItemStack((Map)CategoryDemon.buildCategory(), "guide.bloodmagic.category.demon", new ItemStack(RegistrarBloodMagicItems.BLOOD_SHARD)));
        GuideBloodMagic.GUIDE_BOOK.addCategory((CategoryAbstract)new CategoryItemStack((Map)CategoryRitual.buildCategory(), "guide.bloodmagic.category.ritual", new ItemStack(RegistrarBloodMagicBlocks.RITUAL_CONTROLLER)));
    }
    
    @Nullable
    public IRecipe getRecipe(@Nonnull final ItemStack bookStack) {
        return (IRecipe)new ShapelessOreRecipe(new ResourceLocation("bloodmagic", "guide"), GuideAPI.getStackFromBook(GuideBloodMagic.GUIDE_BOOK), new Object[] { new ItemStack(Items.field_151122_aG), "blockGlass", "feather" }).setRegistryName("bloodmagic_guide");
    }
    
    static {
        GUIDE_BOOK = new Book();
    }
}
