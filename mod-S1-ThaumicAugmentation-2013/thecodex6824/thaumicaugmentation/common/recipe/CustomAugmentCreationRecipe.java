// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.recipe;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.ICustomCasterAugment;
import thecodex6824.thaumicaugmentation.api.TAItems;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.CasterAugmentBuilder;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class CustomAugmentCreationRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 2;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        ItemStack strength = ItemStack.field_190927_a;
        ItemStack effect = ItemStack.field_190927_a;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (!stack.func_77942_o()) {
                    return false;
                }
                if (CasterAugmentBuilder.doesStrengthProviderExist(new ResourceLocation(stack.func_77978_p().func_74779_i("id")))) {
                    if (!strength.func_190926_b()) {
                        return false;
                    }
                    strength = stack;
                }
                else {
                    if (!CasterAugmentBuilder.doesEffectProviderExist(new ResourceLocation(stack.func_77978_p().func_74779_i("id")))) {
                        return false;
                    }
                    if (!effect.func_190926_b()) {
                        return false;
                    }
                    effect = stack;
                }
            }
        }
        return !strength.func_190926_b() && !effect.func_190926_b();
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack strength = ItemStack.field_190927_a;
        ItemStack effect = ItemStack.field_190927_a;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (!stack.func_77942_o()) {
                    return ItemStack.field_190927_a;
                }
                if (CasterAugmentBuilder.doesStrengthProviderExist(new ResourceLocation(stack.func_77978_p().func_74779_i("id")))) {
                    if (!strength.func_190926_b()) {
                        return ItemStack.field_190927_a;
                    }
                    strength = stack;
                }
                else {
                    if (!CasterAugmentBuilder.doesEffectProviderExist(new ResourceLocation(stack.func_77978_p().func_74779_i("id")))) {
                        return ItemStack.field_190927_a;
                    }
                    if (!effect.func_190926_b()) {
                        return ItemStack.field_190927_a;
                    }
                    effect = stack;
                }
            }
        }
        final ItemStack output = new ItemStack(TAItems.AUGMENT_CUSTOM);
        final ICustomCasterAugment augment = (ICustomCasterAugment)output.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
        augment.setStrengthProvider(strength);
        augment.setEffectProvider(effect);
        return output;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
