// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.compat;

import teamroots.embers.recipe.ItemStampingRecipe;
import teamroots.embers.recipe.RecipeRegistry;
import net.minecraftforge.fluids.FluidRegistry;
import teamroots.embers.ConfigManager;
import teamroots.embers.RegistryManager;
import thaumicperiphery.ThaumicPeriphery;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import mysticalmechanics.api.IGearBehavior;
import net.minecraftforge.oredict.OreIngredient;
import mysticalmechanics.api.MysticalMechanicsAPI;
import net.minecraftforge.oredict.OreDictionary;
import thaumicperiphery.ModContent;
import net.minecraft.util.ResourceLocation;

public class MysticalMechanicsCompat
{
    public static final ResourceLocation BRASS_GEAR_BEHAVIOR;
    
    public static void init() {
        OreDictionary.registerOre("gearBrass", ModContent.gear_brass);
        MysticalMechanicsAPI.IMPL.registerGear(MysticalMechanicsCompat.BRASS_GEAR_BEHAVIOR, (Ingredient)new OreIngredient("gearBrass"), (IGearBehavior)new IGearBehavior() {
            public double transformPower(final TileEntity tile, @Nullable final EnumFacing facing, final ItemStack gear, final double power) {
                return power;
            }
            
            public void visualUpdate(final TileEntity tile, @Nullable final EnumFacing facing, final ItemStack gear) {
            }
        });
    }
    
    public static void initRecipes(final RegistryEvent.Register<IRecipe> event) {
        event.getRegistry().register(new ShapedOreRecipe(new ResourceLocation("thaumcraft", "brass_stuff"), new ItemStack(ModContent.gear_brass, 1), new Object[] { true, { " I ", "INI", " I ", 'N', "nuggetBrass", 'I', "ingotBrass" } }).setRegistryName(new ResourceLocation("thaumicperiphery", "gear_brass")));
        if (ThaumicPeriphery.embersLoaded) {
            final Ingredient stampGear = Ingredient.func_193367_a(RegistryManager.stamp_gear);
            final int gearAmount = ConfigManager.stampGearAmount * 144;
            if (FluidRegistry.isFluidRegistered("brass")) {
                RecipeRegistry.stampingRecipes.add(new ItemStampingRecipe(Ingredient.field_193370_a, FluidRegistry.getFluidStack("brass", gearAmount), stampGear, new ItemStack(ModContent.gear_brass, 1)));
            }
        }
    }
    
    static {
        BRASS_GEAR_BEHAVIOR = new ResourceLocation("thaumicperiphery", "gear_brass");
    }
}
