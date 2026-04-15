// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.recipe;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.item.CapabilityMorphicTool;
import thecodex6824.thaumicaugmentation.api.item.IMorphicTool;
import java.util.Iterator;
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

public class MorphicToolBindingRecipe extends InfusionRecipe
{
    public MorphicToolBindingRecipe() {
        super("MORPHIC_TOOL", (Object)ItemStack.field_190927_a, 5, new AspectList().add(Aspect.VOID, 15), (Object)ItemStack.field_190927_a, new Object[0]);
    }
    
    public boolean matches(final List<ItemStack> input, final ItemStack central, final World world, final EntityPlayer player) {
        if (input.size() != 3 || central.func_77973_b() == TAItems.MORPHIC_TOOL || central.func_77973_b() == ItemsTC.primordialPearl || central.func_77973_b() instanceof ItemArmor || !ThaumcraftCapabilities.knowsResearch(player, new String[] { this.research })) {
            return false;
        }
        boolean morphicFound = false;
        boolean quicksilverFound = false;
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
            if (!ThaumicAugmentationAPI.isCoremodAvailable() && stack.func_77973_b().hasContainerItem(stack)) {
                return false;
            }
            if (stack.func_77973_b() instanceof ItemArmor) {
                return false;
            }
        }
        return morphicFound && quicksilverFound;
    }
    
    public Object getRecipeOutput(final EntityPlayer player, final ItemStack input, final List<ItemStack> comps) {
        final ItemStack toReturn = new ItemStack(TAItems.MORPHIC_TOOL);
        if (input.func_77942_o()) {
            toReturn.func_77982_d(input.func_77978_p().func_74737_b());
        }
        final IMorphicTool tool = (IMorphicTool)toReturn.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
        tool.setFunctionalStack(input);
        for (final ItemStack stack : comps) {
            if (stack.func_77973_b() != ItemsTC.primordialPearl && stack.func_77973_b() != ItemsTC.quicksilver) {
                tool.setDisplayStack(stack);
                return toReturn;
            }
        }
        return toReturn;
    }
}
