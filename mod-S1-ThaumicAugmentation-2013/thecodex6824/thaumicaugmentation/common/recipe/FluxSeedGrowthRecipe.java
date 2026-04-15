// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.recipe;

import java.util.Iterator;
import thaumcraft.api.aspects.IEssentiaContainerItem;
import thaumcraft.api.items.ItemsTC;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import net.minecraft.world.World;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.item.ItemStack;
import thaumcraft.api.crafting.InfusionRecipe;

public class FluxSeedGrowthRecipe extends InfusionRecipe
{
    private static final ItemStack ALLOWED_STACK;
    
    public FluxSeedGrowthRecipe() {
        super("RIFT_STUDIES", (Object)new ItemStack(TAItems.RIFT_SEED, 1, 1), 6, new AspectList().add(Aspect.FLUX, 50), (Object)new ItemStack(TAItems.RIFT_SEED, 1, 1), new Object[0]);
    }
    
    public int getInstability(final EntityPlayer player, final ItemStack input, final List<ItemStack> comps) {
        return comps.size();
    }
    
    public boolean matches(final List<ItemStack> input, final ItemStack central, final World world, final EntityPlayer player) {
        if (input.size() > 9 || input.isEmpty() || !ThaumcraftCapabilities.knowsResearch(player, new String[] { this.research })) {
            return false;
        }
        if (!central.func_77969_a(FluxSeedGrowthRecipe.ALLOWED_STACK) || !ThaumcraftCapabilities.knowsResearch(player, new String[] { this.research }) || !central.func_77942_o() || central.func_77978_p().func_74762_e("flux") >= 1000 || central.func_77978_p().func_74767_n("grown")) {
            return false;
        }
        for (final ItemStack stack : input) {
            if (stack.func_77973_b() != ItemsTC.crystalEssence || ((IEssentiaContainerItem)stack.func_77973_b()).getAspects(stack).getAspects()[0] != Aspect.FLUX) {
                return false;
            }
        }
        return true;
    }
    
    public AspectList getAspects(final EntityPlayer player, final ItemStack input, final List<ItemStack> comps) {
        return new AspectList().add(Aspect.FLUX, comps.size() * 50);
    }
    
    public Object getRecipeOutput(final EntityPlayer player, final ItemStack input, final List<ItemStack> comps) {
        final ItemStack toReturn = input.func_77946_l();
        toReturn.func_77978_p().func_74768_a("flux", comps.size() * 100 + 100);
        toReturn.func_77978_p().func_74757_a("grown", true);
        return toReturn;
    }
    
    static {
        ALLOWED_STACK = new ItemStack(TAItems.RIFT_SEED, 1, 1);
    }
}
