// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.jei;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Iterator;
import java.io.IOException;
import appeng.core.AELog;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketJEIRecipe;
import appeng.core.sync.network.NetworkHandler;
import net.minecraft.nbt.NBTBase;
import appeng.util.Platform;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagList;
import appeng.container.slot.SlotFakeCraftingMatrix;
import appeng.container.slot.SlotCraftingMatrix;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.IGuiIngredient;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import net.minecraft.entity.player.EntityPlayer;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import net.minecraft.inventory.Container;

class RecipeTransferHandler<T extends Container> implements IRecipeTransferHandler<T>
{
    private final Class<T> containerClass;
    
    RecipeTransferHandler(final Class<T> containerClass) {
        this.containerClass = containerClass;
    }
    
    public Class<T> getContainerClass() {
        return this.containerClass;
    }
    
    @Nullable
    public IRecipeTransferError transferRecipe(final T container, final IRecipeLayout recipeLayout, final EntityPlayer player, final boolean maxTransfer, final boolean doTransfer) {
        if (!doTransfer) {
            return null;
        }
        final Map<Integer, ? extends IGuiIngredient<ItemStack>> ingredients = recipeLayout.getItemStacks().getGuiIngredients();
        final NBTTagCompound recipe = new NBTTagCompound();
        int slotIndex = 0;
        for (final Map.Entry<Integer, ? extends IGuiIngredient<ItemStack>> ingredientEntry : ingredients.entrySet()) {
            final IGuiIngredient<ItemStack> ingredient = (IGuiIngredient<ItemStack>)ingredientEntry.getValue();
            if (!ingredient.isInput()) {
                continue;
            }
            for (final Slot slot : container.field_75151_b) {
                if ((slot instanceof SlotCraftingMatrix || slot instanceof SlotFakeCraftingMatrix) && slot.getSlotIndex() == slotIndex) {
                    final NBTTagList tags = new NBTTagList();
                    final List<ItemStack> list = new ArrayList<ItemStack>();
                    final ItemStack displayed = (ItemStack)ingredient.getDisplayedIngredient();
                    if (displayed != null && !displayed.func_190926_b()) {
                        list.add(displayed);
                    }
                    for (final ItemStack stack : ingredient.getAllIngredients()) {
                        if (Platform.isRecipePrioritized(stack)) {
                            list.add(0, stack);
                        }
                        else {
                            list.add(stack);
                        }
                    }
                    for (final ItemStack is : list) {
                        final NBTTagCompound tag = new NBTTagCompound();
                        is.func_77955_b(tag);
                        tags.func_74742_a((NBTBase)tag);
                    }
                    recipe.func_74782_a("#" + slot.getSlotIndex(), (NBTBase)tags);
                    break;
                }
            }
            ++slotIndex;
        }
        try {
            NetworkHandler.instance().sendToServer(new PacketJEIRecipe(recipe));
        }
        catch (final IOException e) {
            AELog.debug(e);
        }
        return null;
    }
}
