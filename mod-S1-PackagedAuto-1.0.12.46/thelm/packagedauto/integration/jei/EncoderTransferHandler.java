// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.integration.jei;

import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import thelm.packagedauto.api.IRecipeType;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thelm.packagedauto.network.packet.PacketSetRecipe;
import thelm.packagedauto.network.PacketHandler;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import net.minecraft.entity.player.EntityPlayer;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import thelm.packagedauto.container.ContainerEncoder;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;

public class EncoderTransferHandler implements IRecipeTransferHandler<ContainerEncoder>
{
    private final IRecipeTransferHandlerHelper transferHelper;
    
    public EncoderTransferHandler(final IRecipeTransferHandlerHelper transferHelper) {
        this.transferHelper = transferHelper;
    }
    
    public Class<ContainerEncoder> getContainerClass() {
        return ContainerEncoder.class;
    }
    
    public IRecipeTransferError transferRecipe(final ContainerEncoder container, final IRecipeLayout recipeLayout, final EntityPlayer player, final boolean maxTransfer, final boolean doTransfer) {
        final String category = recipeLayout.getRecipeCategory().getUid();
        final IRecipeType recipeType = container.patternInventory.recipeType;
        if (!recipeType.getJEICategories().contains(category)) {
            return this.transferHelper.createInternalError();
        }
        final Int2ObjectMap<ItemStack> map = recipeType.getRecipeTransferMap(recipeLayout, category);
        if (map == null || map.isEmpty()) {
            return this.transferHelper.createInternalError();
        }
        if (!doTransfer) {
            return null;
        }
        PacketHandler.INSTANCE.sendToServer((IMessage)new PacketSetRecipe(map));
        return null;
    }
}
