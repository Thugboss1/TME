// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.recipe;

import javax.annotation.Nonnull;
import thaumcraft.api.aspects.IEssentiaContainerItem;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import thaumcraft.api.items.ItemsTC;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.CasterAugmentBuilder;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.crafting.ShapelessArcaneRecipe;

public class ElementalAugmentCraftingRecipe extends ShapelessArcaneRecipe
{
    public ElementalAugmentCraftingRecipe() {
        super(new ResourceLocation(""), "GAUNTLET_AUGMENTATION@2", 25, new AspectList().add(Aspect.AIR, 1).add(Aspect.EARTH, 1).add(Aspect.FIRE, 1).add(Aspect.ENTROPY, 1).add(Aspect.ORDER, 1).add(Aspect.WATER, 1), CasterAugmentBuilder.createStackForStrengthProvider(new ResourceLocation("thaumicaugmentation", "strength_elemental")), new Object[] { new ItemStack(ItemsTC.plate, 1, 2), ItemsTC.crystalEssence, ItemsTC.visResonator });
    }
    
    @Nonnull
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack crystal = ItemStack.field_190927_a;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack.func_77973_b() == ItemsTC.crystalEssence) {
                crystal = stack;
                break;
            }
        }
        if (!crystal.func_190926_b()) {
            final ItemStack output = CasterAugmentBuilder.createStackForStrengthProvider(new ResourceLocation("thaumicaugmentation", "strength_elemental"));
            output.func_77978_p().func_74778_a("aspect", ((IEssentiaContainerItem)crystal.func_77973_b()).getAspects(crystal).getAspects()[0].getTag());
            return output;
        }
        return ItemStack.field_190927_a;
    }
}
