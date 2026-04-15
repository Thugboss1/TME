// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.recipe;

import thaumcraft.api.ThaumcraftApiHelper;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.util.NonNullList;
import thaumcraft.api.aspects.IEssentiaContainerItem;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.ICustomCasterAugment;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class ElementChangeRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 2;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        ItemStack crystal = ItemStack.field_190927_a;
        ItemStack augment = ItemStack.field_190927_a;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (stack.func_77942_o() && stack.func_77978_p().func_74779_i("id").equals(new ResourceLocation("thaumicaugmentation", "strength_elemental").toString())) {
                    if (!augment.func_190926_b()) {
                        return false;
                    }
                    augment = stack;
                }
                else if (stack.func_77973_b() == ItemsTC.crystalEssence) {
                    if (!crystal.func_190926_b()) {
                        return false;
                    }
                    crystal = stack;
                }
                else {
                    final IAugment aug = (IAugment)stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
                    if (!(aug instanceof ICustomCasterAugment)) {
                        return false;
                    }
                    final ItemStack strength = ((ICustomCasterAugment)aug).getStrengthProvider();
                    if (strength.func_77978_p().func_74779_i("id").equals(new ResourceLocation("thaumicaugmentation", "strength_elemental").toString())) {
                        if (!augment.func_190926_b()) {
                            return false;
                        }
                        augment = stack;
                    }
                }
            }
        }
        return !crystal.func_190926_b() && !augment.func_190926_b();
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack crystal = ItemStack.field_190927_a;
        ItemStack augment = ItemStack.field_190927_a;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (stack.func_77942_o() && stack.func_77978_p().func_74779_i("id").equals(new ResourceLocation("thaumicaugmentation", "strength_elemental").toString())) {
                    if (!augment.func_190926_b()) {
                        return ItemStack.field_190927_a;
                    }
                    augment = stack;
                }
                else if (stack.func_77973_b() == ItemsTC.crystalEssence) {
                    if (!crystal.func_190926_b()) {
                        return ItemStack.field_190927_a;
                    }
                    crystal = stack;
                }
                else {
                    final IAugment aug = (IAugment)stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
                    if (!(aug instanceof ICustomCasterAugment)) {
                        return ItemStack.field_190927_a;
                    }
                    final ItemStack strength = ((ICustomCasterAugment)aug).getStrengthProvider();
                    if (strength.func_77978_p().func_74779_i("id").equals(new ResourceLocation("thaumicaugmentation", "strength_elemental").toString())) {
                        if (!augment.func_190926_b()) {
                            return ItemStack.field_190927_a;
                        }
                        augment = stack;
                    }
                }
            }
        }
        final ItemStack newAugment = augment.func_77946_l();
        if (newAugment.hasCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null)) {
            final ICustomCasterAugment aug2 = (ICustomCasterAugment)newAugment.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            aug2.getStrengthProvider().func_77982_d(aug2.getStrengthProvider().func_77978_p().func_74737_b());
            aug2.getStrengthProvider().func_77978_p().func_74778_a("aspect", ((IEssentiaContainerItem)crystal.func_77973_b()).getAspects(crystal).getAspects()[0].getTag());
        }
        else {
            newAugment.func_77978_p().func_74778_a("aspect", ((IEssentiaContainerItem)crystal.func_77973_b()).getAspects(crystal).getAspects()[0].getTag());
        }
        return newAugment;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        ItemStack augment = ItemStack.field_190927_a;
        int crystalIndex = 0;
        final NonNullList<ItemStack> ret = (NonNullList<ItemStack>)NonNullList.func_191197_a(inv.func_70302_i_(), (Object)ItemStack.field_190927_a);
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (i < 9 && stack != null && !stack.func_190926_b()) {
                if (stack.func_77942_o() && stack.func_77978_p().func_74779_i("id").equals(new ResourceLocation("thaumicaugmentation", "strength_elemental").toString())) {
                    augment = stack;
                }
                else if (stack.hasCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null) && stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null) instanceof ICustomCasterAugment) {
                    final ItemStack strength = ((ICustomCasterAugment)stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null)).getStrengthProvider();
                    if (strength.func_77978_p().func_74779_i("id").equals(new ResourceLocation("thaumicaugmentation", "strength_elemental").toString())) {
                        augment = strength;
                    }
                }
                else if (stack.func_77973_b() == ItemsTC.crystalEssence) {
                    crystalIndex = i;
                }
            }
        }
        Aspect oldAspect = Aspect.getAspect(augment.func_77978_p().func_74779_i("aspect"));
        oldAspect = ((oldAspect != null) ? oldAspect : Aspect.ORDER);
        ret.set(crystalIndex, (Object)ThaumcraftApiHelper.makeCrystal(oldAspect));
        return ret;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
