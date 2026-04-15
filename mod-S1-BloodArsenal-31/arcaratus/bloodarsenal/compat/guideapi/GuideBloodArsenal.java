// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.compat.guideapi;

import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidStack;
import WayofTime.bloodmagic.block.BlockLifeEssence;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraft.init.Items;
import amerifrance.guideapi.api.GuideAPI;
import net.minecraft.item.crafting.IRecipe;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import java.util.Map;
import amerifrance.guideapi.category.CategoryItemStack;
import arcaratus.bloodarsenal.item.types.EnumBaseTypes;
import arcaratus.bloodarsenal.compat.guideapi.book.CategoryLifebringer;
import java.awt.Color;
import amerifrance.guideapi.api.impl.BookBinder;
import net.minecraft.util.ResourceLocation;
import amerifrance.guideapi.api.impl.Book;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import amerifrance.guideapi.api.GuideBook;
import amerifrance.guideapi.api.IGuideBook;

@GuideBook(priority = EventPriority.HIGHEST)
public class GuideBloodArsenal implements IGuideBook
{
    public static Book GUIDE_BOOK;
    
    @Nullable
    public Book buildBook() {
        final BookBinder binder = new BookBinder(new ResourceLocation("bloodarsenal", "guide"));
        binder.setGuideTitle("guide.bloodarsenal.title");
        binder.setItemName("guide.bloodarsenal.display");
        binder.setHeader("guide.bloodarsenal.welcome");
        binder.setAuthor("guide.bloodarsenal.author");
        binder.setColor(new Color(119, 0, 0));
        binder.addCategory((CategoryAbstract)new CategoryItemStack((Map)CategoryLifebringer.buildCategory(), "guide.bloodarsenal.category.lifebringer", EnumBaseTypes.BLOOD_INFUSED_IRON_INGOT.getStack()));
        return GuideBloodArsenal.GUIDE_BOOK = binder.build();
    }
    
    public IRecipe getRecipe(@Nonnull final ItemStack bookStack) {
        return (IRecipe)new ShapelessOreRecipe(new ResourceLocation("bloodarsenal", "guide"), GuideAPI.getStackFromBook(GuideBloodArsenal.GUIDE_BOOK), new Object[] { Items.field_151122_aG, Items.field_151033_d, RegistrarBloodMagicItems.BLOOD_ORB, FluidUtil.getFilledBucket(new FluidStack(BlockLifeEssence.getLifeEssence(), 0)) }).setRegistryName("bloodarsenal_guide");
    }
}
