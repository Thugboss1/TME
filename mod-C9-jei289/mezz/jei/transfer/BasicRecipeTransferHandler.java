// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.transfer;

import javax.annotation.Nullable;
import java.util.List;
import mezz.jei.api.gui.IGuiItemStackGroup;
import java.util.Iterator;
import mezz.jei.network.packets.PacketJei;
import mezz.jei.JustEnoughItems;
import mezz.jei.network.packets.PacketRecipeTransfer;
import java.util.Map;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Collection;
import mezz.jei.util.Log;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.IGuiIngredient;
import net.minecraft.inventory.Slot;
import java.util.HashMap;
import mezz.jei.util.Translator;
import mezz.jei.config.ServerInfo;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import net.minecraft.entity.player.EntityPlayer;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.recipe.transfer.IRecipeTransferInfo;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import mezz.jei.startup.StackHelper;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import net.minecraft.inventory.Container;

public class BasicRecipeTransferHandler<C extends Container> implements IRecipeTransferHandler<C>
{
    private final StackHelper stackHelper;
    private final IRecipeTransferHandlerHelper handlerHelper;
    private final IRecipeTransferInfo<C> transferHelper;
    
    public BasicRecipeTransferHandler(final StackHelper stackHelper, final IRecipeTransferHandlerHelper handlerHelper, final IRecipeTransferInfo<C> transferHelper) {
        this.stackHelper = stackHelper;
        this.handlerHelper = handlerHelper;
        this.transferHelper = transferHelper;
    }
    
    @Override
    public Class<C> getContainerClass() {
        return this.transferHelper.getContainerClass();
    }
    
    @Nullable
    @Override
    public IRecipeTransferError transferRecipe(final C container, final IRecipeLayout recipeLayout, final EntityPlayer player, final boolean maxTransfer, final boolean doTransfer) {
        if (!ServerInfo.isJeiOnServer()) {
            final String tooltipMessage = Translator.translateToLocal("jei.tooltip.error.recipe.transfer.no.server");
            return this.handlerHelper.createUserErrorWithTooltip(tooltipMessage);
        }
        if (!this.transferHelper.canHandle(container)) {
            return this.handlerHelper.createInternalError();
        }
        final Map<Integer, Slot> inventorySlots = new HashMap<Integer, Slot>();
        for (final Slot slot : this.transferHelper.getInventorySlots(container)) {
            inventorySlots.put(slot.field_75222_d, slot);
        }
        final Map<Integer, Slot> craftingSlots = new HashMap<Integer, Slot>();
        for (final Slot slot2 : this.transferHelper.getRecipeSlots(container)) {
            craftingSlots.put(slot2.field_75222_d, slot2);
        }
        int inputCount = 0;
        final IGuiItemStackGroup itemStackGroup = recipeLayout.getItemStacks();
        for (final IGuiIngredient<ItemStack> ingredient : itemStackGroup.getGuiIngredients().values()) {
            if (ingredient.isInput() && !ingredient.getAllIngredients().isEmpty()) {
                ++inputCount;
            }
        }
        if (inputCount > craftingSlots.size()) {
            Log.get().error("Recipe Transfer helper {} does not work for container {}", (Object)this.transferHelper.getClass(), (Object)container.getClass());
            return this.handlerHelper.createInternalError();
        }
        final Map<Integer, ItemStack> availableItemStacks = new HashMap<Integer, ItemStack>();
        int filledCraftSlotCount = 0;
        int emptySlotCount = 0;
        for (final Slot slot3 : craftingSlots.values()) {
            final ItemStack stack = slot3.func_75211_c();
            if (!stack.func_190926_b()) {
                if (!slot3.func_82869_a(player)) {
                    Log.get().error("Recipe Transfer helper {} does not work for container {}. Player can't move item out of Crafting Slot number {}", (Object)this.transferHelper.getClass(), (Object)container.getClass(), (Object)slot3.field_75222_d);
                    return this.handlerHelper.createInternalError();
                }
                ++filledCraftSlotCount;
                availableItemStacks.put(slot3.field_75222_d, stack.func_77946_l());
            }
        }
        for (final Slot slot3 : inventorySlots.values()) {
            final ItemStack stack = slot3.func_75211_c();
            if (!stack.func_190926_b()) {
                availableItemStacks.put(slot3.field_75222_d, stack.func_77946_l());
            }
            else {
                ++emptySlotCount;
            }
        }
        if (filledCraftSlotCount - inputCount > emptySlotCount) {
            final String message = Translator.translateToLocal("jei.tooltip.error.recipe.transfer.inventory.full");
            return this.handlerHelper.createUserErrorWithTooltip(message);
        }
        final StackHelper.MatchingItemsResult matchingItemsResult = this.stackHelper.getMatchingItems(availableItemStacks, itemStackGroup.getGuiIngredients());
        if (matchingItemsResult.missingItems.size() > 0) {
            final String message2 = Translator.translateToLocal("jei.tooltip.error.recipe.transfer.missing");
            return this.handlerHelper.createUserErrorForSlots(message2, matchingItemsResult.missingItems);
        }
        final List<Integer> craftingSlotIndexes = new ArrayList<Integer>(craftingSlots.keySet());
        Collections.sort(craftingSlotIndexes);
        final List<Integer> inventorySlotIndexes = new ArrayList<Integer>(inventorySlots.keySet());
        Collections.sort(inventorySlotIndexes);
        for (final Map.Entry<Integer, Integer> entry : matchingItemsResult.matchingItems.entrySet()) {
            final int craftNumber = entry.getKey();
            final int slotNumber = craftingSlotIndexes.get(craftNumber);
            if (slotNumber < 0 || slotNumber >= container.field_75151_b.size()) {
                Log.get().error("Recipes Transfer Helper {} references slot {} outside of the inventory's size {}", (Object)this.transferHelper.getClass(), (Object)slotNumber, (Object)container.field_75151_b.size());
                return this.handlerHelper.createInternalError();
            }
        }
        if (doTransfer) {
            final PacketRecipeTransfer packet = new PacketRecipeTransfer(matchingItemsResult.matchingItems, craftingSlotIndexes, inventorySlotIndexes, maxTransfer, this.transferHelper.requireCompleteSets());
            JustEnoughItems.getProxy().sendPacketToServer(packet);
        }
        return null;
    }
}
