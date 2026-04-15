// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.compat.jei;

import java.util.ArrayList;
import arcaratus.bloodarsenal.compat.jei.infusion.SanguineInfusionCategory;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalItems;
import net.minecraft.item.Item;
import mezz.jei.api.ISubtypeRegistry;
import net.minecraft.potion.Potion;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import arcaratus.bloodarsenal.item.types.EnumBaseTypes;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalBlocks;
import net.minecraft.item.ItemSplashPotion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionUtils;
import net.minecraft.item.ItemPotion;
import WayofTime.bloodmagic.iface.IActivatable;
import WayofTime.bloodmagic.iface.ISigil;
import arcaratus.bloodarsenal.modifier.IModifiableItem;
import mezz.jei.api.ingredients.VanillaTypes;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import arcaratus.bloodarsenal.compat.jei.infusion.SanguineInfusionRecipeJEI;
import arcaratus.bloodarsenal.recipe.RecipeSanguineInfusion;
import java.util.Collection;
import arcaratus.bloodarsenal.recipe.SanguineInfusionRecipeRegistry;
import javax.annotation.Nonnull;
import mezz.jei.api.IModRegistry;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class BloodArsenalPlugin implements IModPlugin
{
    public static IJeiHelpers jeiHelper;
    public static List<ItemStack> modifiables;
    public static List<ItemStack> sigils;
    public static List<ItemStack> badPotions;
    public static List<ItemStack> beneficialPotions;
    
    public void register(@Nonnull final IModRegistry registry) {
        BloodArsenalPlugin.jeiHelper = registry.getJeiHelpers();
        registry.addRecipes((Collection)SanguineInfusionRecipeRegistry.getInfusionRecipes(), "bloodarsenal:sanguineInfusion");
        registry.handleRecipes((Class)RecipeSanguineInfusion.class, SanguineInfusionRecipeJEI::new, "bloodarsenal:sanguineInfusion");
        registry.addRecipeCatalyst((Object)new ItemStack(RegistrarBloodMagicBlocks.RITUAL_CONTROLLER), new String[] { "bloodarsenal:sanguineInfusion" });
        for (final ItemStack itemStack : registry.getIngredientRegistry().getAllIngredients(VanillaTypes.ITEM)) {
            if (!itemStack.func_190926_b()) {
                if (itemStack.func_77973_b() instanceof IModifiableItem) {
                    BloodArsenalPlugin.modifiables.add(itemStack);
                }
                else if (itemStack.func_77973_b() instanceof ISigil && itemStack.func_77973_b() instanceof IActivatable) {
                    BloodArsenalPlugin.sigils.add(itemStack);
                }
                else {
                    if (!(itemStack.func_77973_b() instanceof ItemPotion)) {
                        continue;
                    }
                    final List<PotionEffect> potionEffects = PotionUtils.func_185189_a(itemStack);
                    if (potionEffects.isEmpty()) {
                        continue;
                    }
                    final Potion potion = potionEffects.get(0).func_188419_a();
                    if (itemStack.func_77973_b() instanceof ItemSplashPotion && potion.func_76398_f()) {
                        BloodArsenalPlugin.badPotions.add(itemStack);
                    }
                    else {
                        if (!potion.func_188408_i() || itemStack.func_77973_b() instanceof ItemSplashPotion) {
                            continue;
                        }
                        BloodArsenalPlugin.beneficialPotions.add(itemStack);
                    }
                }
            }
        }
        BloodArsenalPlugin.jeiHelper.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack(RegistrarBloodArsenalBlocks.BLOCK_BLOOD_BURNED_STRING));
        registry.addIngredientInfo((Object)EnumBaseTypes.GLASS_SHARD.getStack(), VanillaTypes.ITEM, new String[] { "jei.bloodarsenal.desc.glass_shard" });
        registry.addIngredientInfo((Object)EnumBaseTypes.REAGENT_LIGHTNING.getStack(), VanillaTypes.ITEM, new String[] { "jei.bloodarsenal.desc.reagent_lightning" });
        registry.addIngredientInfo((Object)new FluidStack(RegistrarBloodArsenalBlocks.FLUID_REFINED_LIFE_ESSENCE, 1000), VanillaTypes.FLUID, new String[] { "jei.bloodarsenal.desc.refined_life_essence" });
    }
    
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
        subtypeRegistry.useNbtForSubtypes(new Item[] { RegistrarBloodArsenalItems.MODIFIER_TOME });
    }
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        if (BloodArsenalPlugin.jeiHelper == null) {
            BloodArsenalPlugin.jeiHelper = registry.getJeiHelpers();
        }
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new SanguineInfusionCategory() });
    }
    
    static {
        BloodArsenalPlugin.modifiables = new ArrayList<ItemStack>();
        BloodArsenalPlugin.sigils = new ArrayList<ItemStack>();
        BloodArsenalPlugin.badPotions = new ArrayList<ItemStack>();
        BloodArsenalPlugin.beneficialPotions = new ArrayList<ItemStack>();
    }
}
