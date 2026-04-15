// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.crushing;

import javax.annotation.Nonnull;
import WayofTime.bloodmagic.api.impl.recipe.RecipeAlchemyTable;
import java.util.List;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import java.util.ArrayList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class CrushingHandlerCuttingFluid implements ICrushingHandler
{
    private int lpDrain;
    private double willDrain;
    private ItemStack cuttingStack;
    
    public CrushingHandlerCuttingFluid(final ItemStack cuttingStack, final int lpDrain, final double willDrain) {
        this.lpDrain = lpDrain;
        this.willDrain = willDrain;
        this.cuttingStack = cuttingStack;
    }
    
    @Nonnull
    @Override
    public ItemStack getRecipeOutput(final ItemStack inputStack, final World world, final BlockPos pos) {
        final List<ItemStack> inputList = new ArrayList<ItemStack>();
        inputList.add(this.cuttingStack);
        inputList.add(inputStack.func_77946_l());
        final RecipeAlchemyTable recipeAlchemyTable = BloodMagicAPI.INSTANCE.getRecipeRegistrar().getAlchemyTable(inputList);
        if (recipeAlchemyTable != null) {
            return recipeAlchemyTable.getOutput().func_77946_l();
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public double getWillDrain() {
        return this.willDrain;
    }
    
    @Override
    public int getLpDrain() {
        return this.lpDrain;
    }
}
