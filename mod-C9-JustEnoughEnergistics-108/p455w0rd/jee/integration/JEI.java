// 
// Decompiled by Procyon v0.6.0
// 

package p455w0rd.jee.integration;

import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.text.TextFormatting;
import mezz.jei.transfer.RecipeTransferErrorTooltip;
import net.minecraft.inventory.Container;
import javax.annotation.Nullable;
import java.util.List;
import java.util.Iterator;
import mezz.jei.transfer.RecipeTransferErrorInternal;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import p455w0rd.jee.packets.PacketJEIPatternRecipe;
import p455w0rd.jee.init.ModNetworking;
import net.minecraft.nbt.NBTBase;
import appeng.util.Platform;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.IGuiIngredient;
import java.util.Map;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.ingredients.IModIngredientRegistration;
import mezz.jei.api.IJeiRuntime;
import com.google.common.collect.UnmodifiableIterator;
import mezz.jei.api.recipe.IStackHelper;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import p455w0rd.jee.util.WrappedTable;
import p455w0rd.jee.init.ModLogger;
import appeng.container.implementations.ContainerPatternTerm;
import mezz.jei.recipes.RecipeTransferRegistry;
import mezz.jei.collect.Table;
import javax.annotation.Nonnull;
import mezz.jei.api.IModRegistry;
import mezz.jei.startup.StackHelper;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class JEI implements IModPlugin
{
    private static final IRecipeTransferError NEEDED_MODE_CRAFTING;
    private static final IRecipeTransferError NEEDED_MODE_PROCESSING;
    private static StackHelper stackHelper;
    
    public void register(@Nonnull final IModRegistry registry) {
        final IStackHelper ish = registry.getJeiHelpers().getStackHelper();
        if (ish instanceof StackHelper) {
            JEI.stackHelper = (StackHelper)registry.getJeiHelpers().getStackHelper();
        }
        Table<Class<?>, String, IRecipeTransferHandler> newRegistry = (Table<Class<?>, String, IRecipeTransferHandler>)Table.hashBasedTable();
        boolean ae2found = false;
        for (final com.google.common.collect.Table.Cell<Class, String, IRecipeTransferHandler> currentCell : ((RecipeTransferRegistry)registry.getRecipeTransferRegistry()).getRecipeTransferHandlers().cellSet()) {
            if (currentCell.getRowKey().equals(ContainerPatternTerm.class)) {
                ae2found = true;
            }
            else {
                newRegistry.put(currentCell.getRowKey(), currentCell.getColumnKey(), currentCell.getValue());
            }
        }
        newRegistry.put((Object)ContainerPatternTerm.class, (Object)"universal recipe transfer handler", (Object)new RecipeTransferHandler());
        if (ae2found) {
            ModLogger.info("AE2 RecipeTransferHandler Replaced Successfully (Registered prior)");
        }
        else {
            newRegistry = new WrappedTable<Class<?>, String, IRecipeTransferHandler>(newRegistry);
        }
        ReflectionHelper.setPrivateValue((Class)RecipeTransferRegistry.class, (Object)registry.getRecipeTransferRegistry(), (Object)newRegistry, new String[] { "recipeTransferHandlers" });
    }
    
    public void onRuntimeAvailable(final IJeiRuntime jeiRuntime) {
    }
    
    public void registerIngredients(final IModIngredientRegistration registry) {
    }
    
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
    }
    
    public static StackHelper getStackHelper() {
        return JEI.stackHelper;
    }
    
    static {
        NEEDED_MODE_CRAFTING = (IRecipeTransferError)new IncorrectTerminalModeError(true);
        NEEDED_MODE_PROCESSING = (IRecipeTransferError)new IncorrectTerminalModeError(false);
        JEI.stackHelper = null;
    }
    
    public static class RecipeTransferHandler implements IRecipeTransferHandler<ContainerPatternTerm>
    {
        public static final String OUTPUTS_KEY = "Outputs";
        
        public Class<ContainerPatternTerm> getContainerClass() {
            return ContainerPatternTerm.class;
        }
        
        @Nullable
        public IRecipeTransferError transferRecipe(final ContainerPatternTerm container, final IRecipeLayout recipeLayout, final EntityPlayer player, final boolean maxTransfer, final boolean doTransfer) {
            final String recipeType = recipeLayout.getRecipeCategory().getUid();
            if (doTransfer) {
                final Map<Integer, ? extends IGuiIngredient<ItemStack>> ingredients = recipeLayout.getItemStacks().getGuiIngredients();
                final NBTTagCompound recipeInputs = new NBTTagCompound();
                NBTTagCompound recipeOutputs = null;
                final NBTTagList outputList = new NBTTagList();
                int inputIndex = 0;
                int outputIndex = 0;
                for (final Map.Entry<Integer, ? extends IGuiIngredient<ItemStack>> ingredientEntry : ingredients.entrySet()) {
                    final IGuiIngredient<ItemStack> guiIngredient = (IGuiIngredient<ItemStack>)ingredientEntry.getValue();
                    if (guiIngredient != null) {
                        ItemStack ingredient = ItemStack.field_190927_a;
                        if (guiIngredient.getDisplayedIngredient() != null) {
                            ingredient = ((ItemStack)guiIngredient.getDisplayedIngredient()).func_77946_l();
                        }
                        if (guiIngredient.isInput()) {
                            final List<ItemStack> currentList = guiIngredient.getAllIngredients();
                            ItemStack stack = currentList.isEmpty() ? ItemStack.field_190927_a : currentList.get(0);
                            for (final ItemStack currentStack : currentList) {
                                if (currentStack != null && Platform.isRecipePrioritized(currentStack)) {
                                    stack = currentStack.func_77946_l();
                                }
                            }
                            if (stack == null) {
                                stack = ItemStack.field_190927_a;
                            }
                            recipeInputs.func_74782_a("#" + inputIndex, (NBTBase)stack.func_77955_b(new NBTTagCompound()));
                            ++inputIndex;
                        }
                        else {
                            if (outputIndex >= 3 || ingredient.func_190926_b()) {
                                continue;
                            }
                            if (container.isCraftingMode()) {
                                continue;
                            }
                            outputList.func_74742_a((NBTBase)ingredient.func_77955_b(new NBTTagCompound()));
                            ++outputIndex;
                        }
                    }
                }
                if (!outputList.func_82582_d()) {
                    recipeOutputs = new NBTTagCompound();
                    recipeOutputs.func_74782_a("Outputs", (NBTBase)outputList);
                }
                ModNetworking.getInstance().sendToServer((IMessage)new PacketJEIPatternRecipe(recipeInputs, recipeOutputs));
            }
            if (!recipeType.equals("jei.information") && !recipeType.equals("minecraft.fuel")) {
                if (!container.isCraftingMode()) {
                    if (recipeType.equals("minecraft.crafting")) {
                        return JEI.NEEDED_MODE_CRAFTING;
                    }
                }
                else if (!recipeType.equals("minecraft.crafting")) {
                    return JEI.NEEDED_MODE_PROCESSING;
                }
                return null;
            }
            return (IRecipeTransferError)RecipeTransferErrorInternal.INSTANCE;
        }
    }
    
    private static class IncorrectTerminalModeError extends RecipeTransferErrorTooltip
    {
        private static final String CRAFTING;
        private static final String PROCESSING;
        
        public IncorrectTerminalModeError(final boolean needsCrafting) {
            super(I18n.func_74837_a("tooltip.jee.errormsg", new Object[] { TextFormatting.BOLD + (needsCrafting ? IncorrectTerminalModeError.CRAFTING : IncorrectTerminalModeError.PROCESSING) + TextFormatting.RESET + "" + TextFormatting.RED }));
        }
        
        static {
            CRAFTING = I18n.func_74837_a("tooltip.jee.crafting", new Object[0]);
            PROCESSING = I18n.func_74837_a("tooltip.jee.processing", new Object[0]);
        }
    }
}
