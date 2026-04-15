// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.integration.jei;

import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import thelm.packagedauto.api.IRecipeType;
import thelm.packagedauto.api.IRecipeInfo;
import java.lang.reflect.Field;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thelm.packagedauto.network.packet.PacketSetRecipe;
import thelm.packagedauto.network.PacketHandler;
import thelm.packagedauto.integration.jei.category.PackageRecipeWrapper;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import net.minecraft.entity.player.EntityPlayer;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import thelm.packagedauto.container.ContainerEncoder;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;

public class PackageRecipeTransferHandler implements IRecipeTransferHandler<ContainerEncoder>
{
    private final IRecipeTransferHandlerHelper transferHelper;
    
    public PackageRecipeTransferHandler(final IRecipeTransferHandlerHelper transferHelper) {
        this.transferHelper = transferHelper;
    }
    
    public Class<ContainerEncoder> getContainerClass() {
        return ContainerEncoder.class;
    }
    
    public IRecipeTransferError transferRecipe(final ContainerEncoder container, final IRecipeLayout recipeLayout, final EntityPlayer player, final boolean maxTransfer, final boolean doTransfer) {
        IRecipeInfo recipeInfo;
        try {
            final Field recipeField = recipeLayout.getClass().getDeclaredField("recipeWrapper");
            recipeField.setAccessible(true);
            final Object recipe = recipeField.get(recipeLayout);
            if (!(recipe instanceof PackageRecipeWrapper)) {
                return this.transferHelper.createInternalError();
            }
            recipeInfo = ((PackageRecipeWrapper)recipe).recipe;
        }
        catch (final Exception e) {
            return this.transferHelper.createInternalError();
        }
        final IRecipeType recipeType = container.patternInventory.recipeType;
        Int2ObjectMap<ItemStack> map;
        if (recipeInfo.getRecipeType() == recipeType) {
            map = recipeInfo.getEncoderStacks();
        }
        else {
            if (!recipeType.getJEICategories().contains("packagedauto:package_recipe")) {
                return this.transferHelper.createInternalError();
            }
            map = recipeType.getRecipeTransferMap(recipeLayout, "packagedauto:package_recipe");
        }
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
