// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.recipe;

import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.Iterator;
import net.minecraft.entity.EntityLiving;
import thecodex6824.thaumicaugmentation.common.util.MorphicArmorHelper;
import thecodex6824.thaumicaugmentation.api.ThaumicAugmentationAPI;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import net.minecraft.item.ItemArmor;
import thaumcraft.api.items.ItemsTC;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import java.util.List;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.item.ItemStack;
import thaumcraft.api.crafting.InfusionRecipe;

public class MorphicArmorBindingRecipe extends InfusionRecipe
{
    public MorphicArmorBindingRecipe() {
        super("MORPHIC_ARMOR", (Object)ItemStack.field_190927_a, 8, new AspectList().add(Aspect.VOID, 100), (Object)ItemStack.field_190927_a, new Object[0]);
    }
    
    public boolean matches(final List<ItemStack> input, final ItemStack central, final World world, final EntityPlayer player) {
        if (input.size() != 3 || central.func_77973_b() == TAItems.MORPHIC_TOOL || central.func_77973_b() == ItemsTC.primordialPearl || !(central.func_77973_b() instanceof ItemArmor) || !ThaumcraftCapabilities.knowsResearch(player, new String[] { this.research })) {
            return false;
        }
        boolean morphicFound = false;
        boolean quicksilverFound = false;
        ItemStack disp = ItemStack.field_190927_a;
        for (final ItemStack stack : input) {
            if (stack.func_77973_b() == ItemsTC.primordialPearl) {
                if (morphicFound) {
                    return false;
                }
                morphicFound = true;
            }
            else if (stack.func_77973_b() == ItemsTC.quicksilver) {
                if (quicksilverFound) {
                    return false;
                }
                quicksilverFound = true;
            }
            else {
                if (!ThaumicAugmentationAPI.isCoremodAvailable() && stack.func_77973_b().hasContainerItem(stack)) {
                    return false;
                }
                if (MorphicArmorHelper.hasMorphicArmor(stack)) {
                    return false;
                }
                if (EntityLiving.func_184640_d(central) != EntityLiving.func_184640_d(stack)) {
                    return false;
                }
                disp = stack;
            }
        }
        final EntityEquipmentSlot center = EntityLiving.func_184640_d(central);
        final EntityEquipmentSlot comp = EntityLiving.func_184640_d(disp);
        return center == comp && morphicFound && quicksilverFound;
    }
    
    public Object getRecipeOutput(final EntityPlayer player, final ItemStack input, final List<ItemStack> comps) {
        final ItemStack toReturn = input.func_77946_l();
        for (final ItemStack stack : comps) {
            if (stack.func_77973_b() != ItemsTC.primordialPearl && stack.func_77973_b() != ItemsTC.quicksilver) {
                MorphicArmorHelper.setMorphicArmor(toReturn, stack);
                return toReturn;
            }
        }
        return toReturn;
    }
}
