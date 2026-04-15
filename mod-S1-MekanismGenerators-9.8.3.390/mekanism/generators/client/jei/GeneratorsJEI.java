// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.jei;

import mekanism.client.jei.MekanismJEI;
import net.minecraft.item.Item;
import mekanism.generators.common.GeneratorsBlocks;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class GeneratorsJEI implements IModPlugin
{
    public void registerItemSubtypes(final ISubtypeRegistry registry) {
        registry.registerSubtypeInterpreter(Item.func_150898_a(GeneratorsBlocks.Generator), MekanismJEI.NBT_INTERPRETER);
    }
}
