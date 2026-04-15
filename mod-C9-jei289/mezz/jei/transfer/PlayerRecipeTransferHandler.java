// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.transfer;

import net.minecraft.inventory.Container;
import javax.annotation.Nullable;
import java.util.List;
import java.util.Set;
import mezz.jei.api.gui.IGuiItemStackGroup;
import java.util.Iterator;
import mezz.jei.network.packets.PacketJei;
import mezz.jei.JustEnoughItems;
import mezz.jei.network.packets.PacketRecipeTransfer;
import java.util.Map;
import java.util.Collections;
import java.util.Collection;
import mezz.jei.util.Log;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.gui.ingredients.GuiItemStackGroup;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.IGuiIngredient;
import com.google.common.collect.ImmutableSet;
import net.minecraft.inventory.Slot;
import java.util.HashMap;
import mezz.jei.util.Translator;
import mezz.jei.config.ServerInfo;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import net.minecraft.entity.player.EntityPlayer;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.Internal;
import mezz.jei.api.recipe.transfer.IRecipeTransferInfo;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import mezz.jei.startup.StackHelper;
import net.minecraft.inventory.ContainerPlayer;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;

public class PlayerRecipeTransferHandler implements IRecipeTransferHandler<ContainerPlayer>
{
    private final StackHelper stackHelper;
    private final IRecipeTransferHandlerHelper handlerHelper;
    private final IRecipeTransferInfo<ContainerPlayer> transferHelper;
    
    public PlayerRecipeTransferHandler(final IRecipeTransferHandlerHelper handlerHelper) {
        this.stackHelper = Internal.getStackHelper();
        this.handlerHelper = handlerHelper;
        this.transferHelper = new BasicRecipeTransferInfo<ContainerPlayer>(ContainerPlayer.class, "minecraft.crafting", 1, 4, 9, 36);
    }
    
    @Override
    public Class<ContainerPlayer> getContainerClass() {
        return this.transferHelper.getContainerClass();
    }
    
    @Nullable
    @Override
    public IRecipeTransferError transferRecipe(final ContainerPlayer container, final IRecipeLayout recipeLayout, final EntityPlayer player, final boolean maxTransfer, final boolean doTransfer) {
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
        final IGuiItemStackGroup itemStackGroup = recipeLayout.getItemStacks();
        int inputCount = 0;
        final Set<Integer> badIndexes = (Set<Integer>)ImmutableSet.of((Object)2, (Object)5, (Object)6, (Object)7, (Object)8);
        int inputIndex = 0;
        for (final IGuiIngredient<ItemStack> ingredient : itemStackGroup.getGuiIngredients().values()) {
            if (ingredient.isInput()) {
                if (!ingredient.getAllIngredients().isEmpty()) {
                    ++inputCount;
                    if (badIndexes.contains(inputIndex)) {
                        final String tooltipMessage2 = Translator.translateToLocal("jei.tooltip.error.recipe.transfer.too.large.player.inventory");
                        return this.handlerHelper.createUserErrorWithTooltip(tooltipMessage2);
                    }
                }
                ++inputIndex;
            }
        }
        final List<IGuiIngredient<ItemStack>> guiIngredients = new ArrayList<IGuiIngredient<ItemStack>>();
        for (final IGuiIngredient<ItemStack> guiIngredient : itemStackGroup.getGuiIngredients().values()) {
            if (guiIngredient.isInput()) {
                guiIngredients.add(guiIngredient);
            }
        }
        final IGuiItemStackGroup playerInvItemStackGroup = new GuiItemStackGroup(null, 0);
        final int[] playerGridIndexes = { 0, 1, 3, 4 };
        for (int i = 0; i < 4; ++i) {
            final int index = playerGridIndexes[i];
            if (index < guiIngredients.size()) {
                final IGuiIngredient<ItemStack> ingredient2 = guiIngredients.get(index);
                playerInvItemStackGroup.init(i, true, 0, 0);
                playerInvItemStackGroup.set(i, ingredient2.getAllIngredients());
            }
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
        StackHelper.MatchingItemsResult matchingItemsResult = this.stackHelper.getMatchingItems(availableItemStacks, playerInvItemStackGroup.getGuiIngredients());
        if (matchingItemsResult.missingItems.size() > 0) {
            final String message2 = Translator.translateToLocal("jei.tooltip.error.recipe.transfer.missing");
            matchingItemsResult = this.stackHelper.getMatchingItems(availableItemStacks, itemStackGroup.getGuiIngredients());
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
            final PacketRecipeTransfer packet = new PacketRecipeTransfer(matchingItemsResult.matchingItems, craftingSlotIndexes, inventorySlotIndexes, maxTransfer, false);
            JustEnoughItems.getProxy().sendPacketToServer(packet);
        }
        return null;
    }
}
