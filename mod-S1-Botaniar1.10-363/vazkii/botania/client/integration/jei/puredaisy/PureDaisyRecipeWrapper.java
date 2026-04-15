// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.puredaisy;

import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import java.util.Collection;
import net.minecraftforge.oredict.OreDictionary;
import com.google.common.collect.ImmutableList;
import vazkii.botania.api.recipe.RecipePureDaisy;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class PureDaisyRecipeWrapper implements IRecipeWrapper
{
    private List<ItemStack> inputs;
    private ItemStack output;
    private FluidStack fluidInput;
    private FluidStack fluidOutput;
    
    public PureDaisyRecipeWrapper(final RecipePureDaisy recipe) {
        this.inputs = (List<ItemStack>)ImmutableList.of();
        this.output = ItemStack.field_190927_a;
        this.fluidInput = null;
        this.fluidOutput = null;
        if (recipe.getInput() instanceof String) {
            this.inputs = (List<ItemStack>)ImmutableList.copyOf((Collection)OreDictionary.getOres((String)recipe.getInput()));
        }
        else if (recipe.getInput() instanceof Block || recipe.getInput() instanceof IBlockState) {
            final IBlockState state = (IBlockState)((recipe.getInput() instanceof IBlockState) ? recipe.getInput() : ((Block)recipe.getInput()).func_176223_P());
            final Block b = state.func_177230_c();
            if (FluidRegistry.lookupFluidForBlock(b) != null) {
                this.fluidInput = new FluidStack(FluidRegistry.lookupFluidForBlock(b), 1000);
            }
            else {
                this.inputs = (List<ItemStack>)ImmutableList.of((Object)new ItemStack(b, 1, b.func_176201_c(state)));
            }
        }
        final Block outBlock = recipe.getOutputState().func_177230_c();
        if (FluidRegistry.lookupFluidForBlock(outBlock) != null) {
            this.fluidOutput = new FluidStack(FluidRegistry.lookupFluidForBlock(outBlock), 1000);
        }
        else {
            this.output = new ItemStack(outBlock, 1, outBlock.func_176201_c(recipe.getOutputState()));
        }
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setInputs(VanillaTypes.ITEM, (List)this.inputs);
        if (this.fluidInput != null) {
            ingredients.setInput(VanillaTypes.FLUID, (Object)this.fluidInput);
        }
        if (!this.output.func_190926_b()) {
            ingredients.setOutput(VanillaTypes.ITEM, (Object)this.output);
        }
        if (this.fluidOutput != null) {
            ingredients.setOutput(VanillaTypes.FLUID, (Object)this.fluidOutput);
        }
    }
}
