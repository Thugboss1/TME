// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.items;

import javax.annotation.Nullable;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.book.IForesterBook;
import forestry.book.gui.GuiForestryBookCategories;
import forestry.book.gui.GuiForesterBook;
import forestry.book.BookLoader;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import forestry.core.items.ItemWithGui;

public class ItemForesterBook extends ItemWithGui
{
    @Override
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        this.openGui(playerIn);
        final ItemStack stack = playerIn.func_184586_b(handIn);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public GuiScreen getGui(final EntityPlayer player, final ItemStack heldItem, final int data) {
        final IForesterBook book = BookLoader.INSTANCE.loadBook();
        GuiForesterBook guiScreen = GuiForesterBook.getGuiScreen();
        if (guiScreen != null && guiScreen.getBook() != book) {
            GuiForesterBook.setGuiScreen(null);
            guiScreen = null;
        }
        return (guiScreen != null) ? guiScreen : new GuiForestryBookCategories(book);
    }
    
    @Nullable
    @Override
    public Container getContainer(final EntityPlayer player, final ItemStack heldItem, final int data) {
        return null;
    }
}
