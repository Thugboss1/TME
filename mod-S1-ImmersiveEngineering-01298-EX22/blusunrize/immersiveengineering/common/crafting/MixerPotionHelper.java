// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import java.util.HashSet;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.init.PotionTypes;
import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.api.crafting.BottlingMachineRecipe;
import net.minecraft.potion.PotionUtils;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import blusunrize.immersiveengineering.api.crafting.MixerRecipe;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.potion.PotionType;
import java.util.Set;

public class MixerPotionHelper
{
    public static final Set<String> BLACKLIST;
    
    public static void registerPotionRecipe(final PotionType output, final PotionType input, final IngredientStack reagent) {
        if (!MixerPotionHelper.BLACKLIST.contains(((ResourceLocation)PotionType.field_185176_a.func_177774_c((Object)output)).toString())) {
            final MixerRecipe recipe = new MixerRecipe(getFluidStackForType(output, 1000), getFluidStackForType(input, 1000), new IngredientStack[] { reagent }, 6400);
            MixerRecipe.recipeList.add(recipe);
            BottlingMachineRecipe.addRecipe(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), output), new ItemStack(Items.field_151069_bo), getFluidStackForType(output, 250));
        }
    }
    
    public static FluidStack getFluidStackForType(final PotionType type, final int amount) {
        if (type == PotionTypes.field_185230_b || type == null) {
            return new FluidStack(FluidRegistry.WATER, amount);
        }
        final FluidStack stack = new FluidStack(IEContent.fluidPotion, amount);
        (stack.tag = new NBTTagCompound()).func_74778_a("Potion", ((ResourceLocation)PotionType.field_185176_a.func_177774_c((Object)type)).toString());
        return stack;
    }
    
    static {
        BLACKLIST = new HashSet<String>();
    }
}
