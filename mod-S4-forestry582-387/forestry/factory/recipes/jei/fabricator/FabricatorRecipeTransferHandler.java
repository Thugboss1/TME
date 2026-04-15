// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.fabricator;

import net.minecraft.inventory.Container;
import java.util.Iterator;
import net.minecraft.inventory.IInventory;
import forestry.core.network.IForestryPacketServer;
import forestry.core.utils.NetworkUtil;
import forestry.core.tiles.TileBase;
import forestry.factory.network.packets.PacketRecipeTransferRequest;
import mezz.jei.api.gui.IGuiIngredient;
import java.util.Map;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import net.minecraft.entity.player.EntityPlayer;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.factory.gui.ContainerFabricator;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;

@SideOnly(Side.CLIENT)
public class FabricatorRecipeTransferHandler implements IRecipeTransferHandler<ContainerFabricator>
{
    public Class<ContainerFabricator> getContainerClass() {
        return ContainerFabricator.class;
    }
    
    public IRecipeTransferError transferRecipe(final ContainerFabricator container, final IRecipeLayout recipeLayout, final EntityPlayer player, final boolean maxTransfer, final boolean doTransfer) {
        if (doTransfer) {
            final IInventory craftingInventory = (IInventory)container.getFabricator().getCraftingInventory();
            final NonNullList<ItemStack> items = (NonNullList<ItemStack>)NonNullList.func_191197_a(9, (Object)ItemStack.field_190927_a);
            for (final Map.Entry<Integer, ? extends IGuiIngredient<ItemStack>> guiIngredientEntry : recipeLayout.getItemStacks().getGuiIngredients().entrySet()) {
                final IGuiIngredient<ItemStack> guiIngredient = (IGuiIngredient<ItemStack>)guiIngredientEntry.getValue();
                final int index = guiIngredientEntry.getKey();
                if (index >= 3 && guiIngredient.getDisplayedIngredient() != null) {
                    final ItemStack ingredient = ((ItemStack)guiIngredient.getDisplayedIngredient()).func_77946_l();
                    craftingInventory.func_70299_a(index - 3, ingredient);
                    items.set(index - 3, (Object)ingredient);
                }
            }
            NetworkUtil.sendToServer(new PacketRecipeTransferRequest(container.getFabricator(), items));
        }
        return null;
    }
}
