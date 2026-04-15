// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.machine;

import java.util.List;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.compatibility.StackHelper;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class XUMachineCrusher
{
    public static final MachineSlotItem INPUT;
    public static final MachineSlotItem OUTPUT;
    public static final MachineSlotItem OUTPUT_SECONDARY;
    public static final Machine INSTANCE;
    
    public static void addRecipe(@Nonnull final ItemStack input, @Nonnull final ItemStack output) {
        addRecipe(input, output, null, 0.0f);
    }
    
    public static void addRecipe(@Nonnull final ItemStack input, @Nonnull final ItemStack output, @Nullable final ItemStack outputSecondary, final float outputSecondaryProbability) {
        final RecipeBuilder recipeBuilder = RecipeBuilder.newbuilder(XUMachineCrusher.INSTANCE);
        recipeBuilder.setItemInput(XUMachineCrusher.INPUT, input.func_77946_l());
        recipeBuilder.setItemOutput(XUMachineCrusher.OUTPUT, output.func_77946_l());
        if (StackHelper.isNonNull(outputSecondary)) {
            recipeBuilder.setItemOutput(XUMachineCrusher.OUTPUT_SECONDARY, outputSecondary.func_77946_l());
            recipeBuilder.setProbability(XUMachineCrusher.OUTPUT_SECONDARY, outputSecondaryProbability);
        }
        recipeBuilder.setEnergy(4000);
        recipeBuilder.setProcessingTime(200);
        XUMachineCrusher.INSTANCE.recipes_registry.addRecipe(recipeBuilder.build());
    }
    
    static {
        INPUT = new MachineSlotItem("input");
        OUTPUT = new MachineSlotItem("output");
        OUTPUT_SECONDARY = new MachineSlotItem("output_secondary", true, 64);
        INSTANCE = new Machine("extrautils2:crusher", 20000, 80, (List<MachineSlotItem>)ImmutableList.of((Object)XUMachineCrusher.INPUT), (List<MachineSlotFluid>)ImmutableList.of(), (List<MachineSlotItem>)ImmutableList.of((Object)XUMachineCrusher.OUTPUT, (Object)XUMachineCrusher.OUTPUT_SECONDARY), (List<MachineSlotFluid>)ImmutableList.of(), "extrautils2:machine/crusher_off", "extrautils2:machine/crusher_on", Machine.EnergyMode.USES_ENERGY, 16777215, null, null, null, null).setDefaults(4000, 200);
    }
}
