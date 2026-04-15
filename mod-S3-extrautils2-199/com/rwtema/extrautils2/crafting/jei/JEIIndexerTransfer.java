// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting.jei;

import java.util.Iterator;
import net.minecraft.item.ItemStack;
import java.util.Map;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import com.rwtema.extrautils2.gui.backend.IWidgetClientNetwork;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.rwtema.extrautils2.utils.Lang;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import mezz.jei.api.gui.IGuiIngredient;
import com.rwtema.extrautils2.utils.datastructures.ItemRef;
import java.util.Set;
import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraft.inventory.Container;
import java.util.List;
import com.google.common.collect.ImmutableList;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import net.minecraft.entity.player.EntityPlayer;
import mezz.jei.api.gui.IRecipeLayout;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.transfernodes.TileIndexer;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.api.recipe.transfer.IRecipeTransferRegistry;
import mezz.jei.api.IModRegistry;

public class JEIIndexerTransfer
{
    static ContainerIndexerSubContainer INSTANCE;
    private static ContainerIndexerIRecipeTransferHandler recipeTransferHandler;
    
    public static void init(final IModRegistry registry, final IRecipeTransferRegistry recipeTransferRegistry) {
        recipeTransferRegistry.addUniversalRecipeTransferHandler((IRecipeTransferHandler)(JEIIndexerTransfer.recipeTransferHandler = new ContainerIndexerIRecipeTransferHandler()));
        recipeTransferRegistry.addRecipeTransferHandler((Class)ContainerIndexerSubContainer.class, "minecraft.crafting", 0, 9, 10, 54);
        recipeTransferRegistry.addRecipeTransferHandler((IRecipeTransferHandler)new CraftingWrapper(), "minecraft.crafting");
    }
    
    static {
        JEIIndexerTransfer.INSTANCE = new ContainerIndexerSubContainer();
    }
    
    private static class CraftingWrapper implements IRecipeTransferHandler<TileIndexer.ContainerIndexer>
    {
        @Nonnull
        public Class<TileIndexer.ContainerIndexer> getContainerClass() {
            return TileIndexer.ContainerIndexer.class;
        }
        
        @Nonnull
        public String getRecipeCategoryUid() {
            return "minecraft.crafting";
        }
        
        @Nullable
        public IRecipeTransferError transferRecipe(@Nonnull final TileIndexer.ContainerIndexer container, @Nonnull final IRecipeLayout recipeLayout, @Nonnull final EntityPlayer player, final boolean maxTransfer, final boolean doTransfer) {
            final IRecipeTransferHandler handler = XUJEIPlugin.recipeRegistry.getRecipeTransferHandler((Container)JEIIndexerTransfer.INSTANCE, (IRecipeCategory)XUJEIPlugin.recipeRegistry.getRecipeCategories((List)ImmutableList.of((Object)"minecraft.crafting")).get(0));
            final IRecipeTransferError result = handler.transferRecipe((Container)container, recipeLayout, player, maxTransfer, false);
            if (result != null) {
                return JEIIndexerTransfer.recipeTransferHandler.transferRecipe(container, recipeLayout, player, maxTransfer, doTransfer);
            }
            if (doTransfer) {
                return handler.transferRecipe((Container)container, recipeLayout, player, maxTransfer, true);
            }
            return null;
        }
    }
    
    private static class ContainerIndexerIRecipeTransferHandler implements IRecipeTransferHandler<TileIndexer.ContainerIndexer>
    {
        @Nonnull
        public Class<TileIndexer.ContainerIndexer> getContainerClass() {
            return TileIndexer.ContainerIndexer.class;
        }
        
        @Nonnull
        public String getRecipeCategoryUid() {
            return "universal recipe transfer handler";
        }
        
        @Nullable
        public IRecipeTransferError transferRecipe(@Nonnull final TileIndexer.ContainerIndexer container, @Nonnull final IRecipeLayout recipeLayout, @Nonnull final EntityPlayer player, final boolean maxTransfer, final boolean doTransfer) {
            final IRecipeTransferHandlerHelper handlerHelper = XUJEIPlugin.jeiHelpers.recipeTransferHandlerHelper();
            final List<Set<ItemRef>> toFind = new ArrayList<Set<ItemRef>>();
            final IGuiItemStackGroup itemStackGroup = recipeLayout.getItemStacks();
            final Map<Integer, ? extends IGuiIngredient<ItemStack>> guiIngredients = itemStackGroup.getGuiIngredients();
            for (final IGuiIngredient<ItemStack> ingredient : guiIngredients.values()) {
                if (ingredient.isInput()) {
                    final Set<ItemRef> collect = (Set<ItemRef>)ingredient.getAllIngredients().stream().map(ItemRef::wrapCrafting).collect(Collectors.toSet());
                    if (collect.isEmpty()) {
                        continue;
                    }
                    toFind.add(collect);
                }
            }
            final ArrayList<ItemRef> toRequest = new ArrayList<ItemRef>();
            final ArrayList<ItemRef> list = container.list;
            for (final ItemRef itemRef : list) {
                final ItemRef craftingRef = itemRef.toCraftingVersion();
                final ItemRef wildRef = craftingRef.toNoMetaVersion();
                final Iterator<Set<ItemRef>> iterator = toFind.iterator();
                while (iterator.hasNext()) {
                    final Set<ItemRef> itemRefs = iterator.next();
                    if (itemRefs.contains(craftingRef) || itemRefs.contains(wildRef)) {
                        toRequest.add(itemRef);
                        iterator.remove();
                    }
                }
                if (toFind.isEmpty()) {
                    break;
                }
            }
            if (toRequest.isEmpty()) {
                return handlerHelper.createUserErrorWithTooltip(Lang.translate("Unable to find any ingredients"));
            }
            if (doTransfer) {
                for (final ItemRef itemRef : toRequest) {
                    final XUPacketBuffer pkt = new XUPacketBuffer();
                    if (itemRef == ItemRef.NULL) {
                        continue;
                    }
                    itemRef.write(pkt);
                    pkt.writeBoolean(maxTransfer);
                    container.sendInputPacket(container.mainButton, pkt);
                }
            }
            return null;
        }
    }
    
    public static class ContainerIndexerSubContainer extends TileIndexer.ContainerIndexer
    {
    }
}
