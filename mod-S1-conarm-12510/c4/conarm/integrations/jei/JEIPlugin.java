// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.jei;

import java.util.Iterator;
import net.minecraft.block.Block;
import c4.conarm.common.ConstructsRegistry;
import net.minecraft.item.Item;
import c4.conarm.lib.armor.ArmorCore;
import c4.conarm.lib.ArmoryRegistry;
import slimeknights.tconstruct.plugin.jei.interpreter.TableSubtypeInterpreter;
import slimeknights.tconstruct.plugin.jei.interpreter.ToolSubtypeInterpreter;
import javax.annotation.Nonnull;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.IModPlugin;

@mezz.jei.api.JEIPlugin
public class JEIPlugin implements IModPlugin
{
    public void registerItemSubtypes(@Nonnull final ISubtypeRegistry registry) {
        final ToolSubtypeInterpreter armorInterpreter = new ToolSubtypeInterpreter();
        final TableSubtypeInterpreter tableInterpreter = new TableSubtypeInterpreter();
        for (final ArmorCore armor : ArmoryRegistry.getArmor()) {
            registry.registerSubtypeInterpreter((Item)armor, (ISubtypeRegistry.ISubtypeInterpreter)armorInterpreter);
        }
        registry.registerSubtypeInterpreter(Item.func_150898_a((Block)ConstructsRegistry.armorForge), (ISubtypeRegistry.ISubtypeInterpreter)tableInterpreter);
    }
}
