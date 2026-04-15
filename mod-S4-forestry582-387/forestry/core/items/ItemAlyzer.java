// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.utils.Translator;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import forestry.core.gui.ContainerAlyzer;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.GuiAlyzer;
import forestry.core.inventory.ItemInventoryAlyzer;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.core.Tabs;

public class ItemAlyzer extends ItemWithGui
{
    public ItemAlyzer() {
        this.func_77637_a(Tabs.tabApiculture);
    }
    
    public void openGui(final EntityPlayer entityplayer) {
        super.openGui(entityplayer);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final ItemStack heldItem, final int data) {
        return new GuiAlyzer(player, new ItemInventoryAlyzer(player, heldItem));
    }
    
    @Override
    public Container getContainer(final EntityPlayer player, final ItemStack heldItem, final int data) {
        return new ContainerAlyzer(new ItemInventoryAlyzer(player, heldItem), player);
    }
    
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag advanced) {
        super.func_77624_a(stack, world, tooltip, advanced);
        int charges = 0;
        final NBTTagCompound compound = stack.func_77978_p();
        if (compound != null) {
            charges = compound.func_74762_e("Charges");
        }
        tooltip.add(TextFormatting.GOLD + Translator.translateToLocalFormatted(stack.func_77977_a() + ".charges", charges));
    }
}
