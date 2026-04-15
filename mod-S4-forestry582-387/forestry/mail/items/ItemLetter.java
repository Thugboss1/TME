// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.items;

import net.minecraft.client.gui.GuiScreen;
import forestry.mail.gui.ContainerLetter;
import net.minecraft.inventory.Container;
import forestry.mail.gui.GuiLetter;
import forestry.mail.inventory.ItemInventoryLetter;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import forestry.api.mail.ILetter;
import net.minecraft.nbt.NBTTagCompound;
import forestry.mail.Letter;
import forestry.core.utils.Translator;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.mail.LetterProperties;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import forestry.core.items.ItemWithGui;

public class ItemLetter extends ItemWithGui
{
    public ItemLetter() {
        this.func_77625_d(64);
    }
    
    @Override
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack heldItem = playerIn.func_184586_b(handIn);
        if (heldItem.func_190916_E() == 1) {
            return super.func_77659_a(worldIn, playerIn, handIn);
        }
        playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("for.chat.mail.wrongstacksize", new Object[0]));
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)heldItem);
    }
    
    public boolean func_77651_p() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        LetterProperties.registerModel(item, manager);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack itemstack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        super.func_77624_a(itemstack, world, list, flag);
        final NBTTagCompound nbttagcompound = itemstack.func_77978_p();
        if (nbttagcompound == null) {
            list.add('<' + Translator.translateToLocal("for.gui.blank") + '>');
            return;
        }
        final ILetter letter = new Letter(nbttagcompound);
        letter.addTooltip(list);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            LetterProperties.getSubItems(this, tab, (List<ItemStack>)subItems);
        }
    }
    
    public List<ItemStack> getEmptiedLetters() {
        return LetterProperties.getEmptiedLetters(this);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final ItemStack heldItem, final int data) {
        return new GuiLetter(player, new ItemInventoryLetter(player, heldItem));
    }
    
    @Override
    public Container getContainer(final EntityPlayer player, final ItemStack heldItem, final int data) {
        return new ContainerLetter(player, new ItemInventoryLetter(player, heldItem));
    }
}
