// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei;

import net.minecraft.inventory.Container;
import javax.annotation.Nullable;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.List;
import java.util.Iterator;
import mezz.jei.api.gui.IGuiItemStackGroup;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.util.network.MessageSetGhostSlots;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import mezz.jei.api.gui.IGuiIngredient;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityAssembler;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import net.minecraft.entity.player.EntityPlayer;
import mezz.jei.api.gui.IRecipeLayout;
import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.common.gui.ContainerAssembler;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;

public class AssemblerRecipeTransferHandler implements IRecipeTransferHandler<ContainerAssembler>
{
    public Class getContainerClass() {
        return ContainerAssembler.class;
    }
    
    @Nullable
    public IRecipeTransferError transferRecipe(@Nonnull final ContainerAssembler container, @Nonnull final IRecipeLayout recipeLayout, @Nonnull final EntityPlayer player, final boolean maxTransfer, final boolean doTransfer) {
        for (int i = 0; i < 3; ++i) {
            if (((TileEntityAssembler)container.tile).patterns[i].recipe == null) {
                if (doTransfer) {
                    final IGuiItemStackGroup stacks = recipeLayout.getItemStacks();
                    final NonNullList<ItemStack> convertedInput = (NonNullList<ItemStack>)NonNullList.func_191197_a(stacks.getGuiIngredients().size() - 1, (Object)ItemStack.field_190927_a);
                    int j = 0;
                    for (final IGuiIngredient<ItemStack> ingr : stacks.getGuiIngredients().values()) {
                        if (j > 0) {
                            final List<ItemStack> list = ingr.getAllIngredients();
                            if (list != null && list.size() > 0) {
                                convertedInput.set(j - 1, (Object)list.get(0));
                            }
                        }
                        ++j;
                    }
                    final Int2ObjectMap<ItemStack> changes = (Int2ObjectMap<ItemStack>)new Int2ObjectOpenHashMap();
                    for (int slot = 0; slot < Math.min(convertedInput.size(), 9); ++slot) {
                        changes.put(i * 10 + slot, convertedInput.get(slot));
                    }
                    ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageSetGhostSlots(changes));
                }
                return null;
            }
        }
        return JEIHelper.jeiHelpers.recipeTransferHandlerHelper().createUserErrorWithTooltip(I18n.func_74838_a("gui.immersiveengineering.assembler.nospace"));
    }
}
