// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.item;

import org.apache.commons.lang3.ArrayUtils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.oredict.OreDictionary;
import me.paulf.wings.server.block.WingsBlocks;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "wings")
public final class WingsDict
{
    public static final String AMETHYST_ORE = "oreAmethyst";
    public static final String FAIRY_DUST = "dustFairy";
    public static final String AMETHYST_GEM = "gemAmethyst";
    
    private WingsDict() {
    }
    
    @SubscribeEvent
    public static void onRegister(final RegistryEvent.Register<IRecipe> event) {
        OreDictionary.registerOre("oreAmethyst", WingsBlocks.AMETHYST_ORE);
        OreDictionary.registerOre("dustFairy", WingsItems.FAIRY_DUST);
        OreDictionary.registerOre("gemAmethyst", WingsItems.AMETHYST);
    }
    
    public static boolean test(final ItemStack stack, final String name) {
        return !stack.func_190926_b() && ArrayUtils.contains(OreDictionary.getOreIDs(stack), OreDictionary.getOreID(name));
    }
}
