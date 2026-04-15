// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.incubator;

import java.util.ArrayList;
import java.util.Collections;
import binnie.core.Mods;
import binnie.core.BinnieCore;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import binnie.genetics.item.GeneticLiquid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import binnie.genetics.item.GeneticsItems;
import javax.annotation.Nullable;
import java.util.List;

public class Incubator
{
    public static final int[] SLOT_QUEUE;
    public static final int SLOT_INCUBATOR = 3;
    public static final int[] SLOT_OUTPUT;
    public static final int TANK_INPUT = 0;
    public static final int TANK_OUTPUT = 1;
    private static final List<IIncubatorRecipe> RECIPES;
    @Nullable
    private static IncubatorRecipeLarvae LARVAE_RECIPE;
    
    public static void addRecipes() {
        Incubator.RECIPES.add(new IncubatorRecipe(GeneticsItems.GrowthMedium.get(1), new FluidStack(FluidRegistry.WATER, 25), GeneticLiquid.GrowthMedium.get(25), 0.2f));
        Incubator.RECIPES.add(new IncubatorRecipe(new ItemStack(Items.field_151015_O), GeneticLiquid.GrowthMedium.get(25), GeneticLiquid.Bacteria.get(5), 0.2f));
        Incubator.RECIPES.add(new IncubatorRecipe(GeneticsItems.GrowthMedium.get(1), GeneticLiquid.Bacteria.get(0), GeneticLiquid.Bacteria.get(5), 0.05f));
        Incubator.RECIPES.add(new IncubatorRecipe(new ItemStack(Items.field_151102_aT), GeneticLiquid.Bacteria.get(2), null, 0.5f, 0.2f).setOutputStack(GeneticsItems.Enzyme.get(1)));
        Incubator.RECIPES.add(new IncubatorRecipe(GeneticsItems.GrowthMedium.get(1), GeneticLiquid.BacteriaPoly.get(0), GeneticLiquid.BacteriaPoly.get(5), 0.05f));
        Incubator.RECIPES.add(new IncubatorRecipe(GeneticsItems.GrowthMedium.get(1), GeneticLiquid.BacteriaVector.get(0), GeneticLiquid.BacteriaVector.get(5), 0.05f));
        Incubator.RECIPES.add(new IncubatorRecipe(new ItemStack(Items.field_151100_aR, 1, 15), GeneticLiquid.Bacteria.get(10), GeneticLiquid.BacteriaPoly.get(10), 0.1f));
        Incubator.RECIPES.add(new IncubatorRecipe(new ItemStack(Items.field_151065_br), GeneticLiquid.Bacteria.get(10), GeneticLiquid.BacteriaVector.get(10), 0.05f));
        if (BinnieCore.isApicultureActive()) {
            final ItemStack beeLarvaeWildcard = Mods.Forestry.stack("bee_larvae_ge", 1, 32767);
            Incubator.LARVAE_RECIPE = new IncubatorRecipeLarvae(beeLarvaeWildcard);
            Incubator.RECIPES.add(Incubator.LARVAE_RECIPE);
        }
    }
    
    public static List<IIncubatorRecipe> getRecipes() {
        return Collections.unmodifiableList((List<? extends IIncubatorRecipe>)Incubator.RECIPES);
    }
    
    @Nullable
    public static IncubatorRecipeLarvae getLarvaeRecipe() {
        return Incubator.LARVAE_RECIPE;
    }
    
    static {
        SLOT_QUEUE = new int[] { 0, 1, 2 };
        SLOT_OUTPUT = new int[] { 4, 5, 6 };
        RECIPES = new ArrayList<IIncubatorRecipe>();
    }
}
