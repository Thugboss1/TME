// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.jei;

import net.minecraft.inventory.Container;
import javax.annotation.Nullable;
import mezz.jei.api.gui.IGuiIngredient;
import java.util.Map;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thaumicenergistics.network.PacketHandler;
import thaumicenergistics.network.packets.PacketJEIRecipe;
import thaumicenergistics.util.ForgeUtil;
import net.minecraft.nbt.NBTBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import net.minecraft.entity.player.EntityPlayer;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import thaumicenergistics.container.part.ContainerArcaneTerminal;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;

public class ACTRecipeTransferHandler implements IRecipeTransferHandler<ContainerArcaneTerminal>
{
    private IRecipeTransferHandlerHelper recipeTransferHelper;
    
    public ACTRecipeTransferHandler(final IRecipeTransferHandlerHelper helper) {
        this.recipeTransferHelper = helper;
    }
    
    public Class<ContainerArcaneTerminal> getContainerClass() {
        return ContainerArcaneTerminal.class;
    }
    
    @Nullable
    public IRecipeTransferError transferRecipe(final ContainerArcaneTerminal container, final IRecipeLayout recipeLayout, final EntityPlayer player, final boolean maxTransfer, final boolean doTransfer) {
        final Map<Integer, ? extends IGuiIngredient<ItemStack>> ingredients = recipeLayout.getItemStacks().getGuiIngredients();
        final NBTTagCompound tag = new NBTTagCompound();
        final NBTTagList normalIngredients = new NBTTagList();
        final NBTTagList crystalIngredients = new NBTTagList();
        ingredients.forEach((i, o) -> {
            if (i == 0) {
                return;
            }
            else {
                final NBTTagList subTypes = new NBTTagList();
                final ItemStack displayed = (ItemStack)o.getDisplayedIngredient();
                if (displayed != null && !displayed.func_190926_b()) {
                    subTypes.func_74742_a((NBTBase)((ItemStack)o.getDisplayedIngredient()).serializeNBT());
                }
                o.getAllIngredients().forEach(stack -> {
                    if (!ForgeUtil.areItemStacksEqual(stack, displayed)) {
                        subTypes.func_74742_a((NBTBase)stack.serializeNBT());
                    }
                    return;
                });
                if (o.isInput()) {
                    normalIngredients.func_74742_a((NBTBase)subTypes);
                }
                else {
                    crystalIngredients.func_74742_a((NBTBase)subTypes);
                }
                return;
            }
        });
        tag.func_74782_a("normal", (NBTBase)normalIngredients);
        tag.func_74782_a("crystal", (NBTBase)crystalIngredients);
        if (doTransfer) {
            PacketHandler.sendToServer((IMessage)new PacketJEIRecipe(tag));
        }
        return null;
    }
}
