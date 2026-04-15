// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.integration.jei;

import binnie.botany.api.genetics.IFlower;
import net.minecraft.nbt.NBTTagCompound;
import binnie.botany.genetics.Flower;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import binnie.botany.modules.ModuleFlowers;
import forestry.api.core.ForestryAPI;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class BotanyJeiPlugin implements IModPlugin
{
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
        if (ForestryAPI.moduleManager.isModuleEnabled("botany", "botany.flowers")) {
            subtypeRegistry.registerSubtypeInterpreter((Item)ModuleFlowers.flowerItem, itemStack -> {
                final NBTTagCompound tagCompound = itemStack.func_77978_p();
                if (tagCompound == null) {
                    return ModuleFlowers.flowerItem.func_77658_a();
                }
                final IFlower flower = new Flower(tagCompound);
                return flower.getGenome().getPrimary().getAlleleName();
            });
        }
    }
}
