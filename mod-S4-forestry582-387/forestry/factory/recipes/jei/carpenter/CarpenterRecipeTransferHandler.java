// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.carpenter;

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
import forestry.factory.gui.ContainerCarpenter;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;

@SideOnly(Side.CLIENT)
public class CarpenterRecipeTransferHandler implements IRecipeTransferHandler<ContainerCarpenter>
{
    public Class<ContainerCarpenter> getContainerClass() {
        return ContainerCarpenter.class;
    }
    
    public IRecipeTransferError transferRecipe(final ContainerCarpenter container, final IRecipeLayout recipeLayout, final EntityPlayer player, final boolean maxTransfer, final boolean doTransfer) {
        if (doTransfer) {
            final IInventory craftingInventory = container.getCarpenter().getCraftingInventory();
            final NonNullList<ItemStack> items = (NonNullList<ItemStack>)NonNullList.func_191197_a(9, (Object)ItemStack.field_190927_a);
            for (final Map.Entry<Integer, ? extends IGuiIngredient<ItemStack>> guiIngredientEntry : recipeLayout.getItemStacks().getGuiIngredients().entrySet()) {
                final IGuiIngredient<ItemStack> guiIngredient = (IGuiIngredient<ItemStack>)guiIngredientEntry.getValue();
                if (guiIngredient != null && guiIngredient.getDisplayedIngredient() != null) {
                    final int index = guiIngredientEntry.getKey();
                    if (index < 2) {
                        continue;
                    }
                    final ItemStack ingredient = ((ItemStack)guiIngredient.getDisplayedIngredient()).func_77946_l();
                    craftingInventory.func_70299_a(index - 2, ingredient);
                    items.set(index - 2, (Object)ingredient);
                }
            }
            NetworkUtil.sendToServer(new PacketRecipeTransferRequest(container.getCarpenter(), items));
        }
        return null;
    }
}
