// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.utils;

import java.util.HashMap;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.ForgeModContainer;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import java.util.Map;

public class ModIdentification
{
    public static Map<String, ModContainer> containers;
    
    public static void init() {
        ModIdentification.containers.put("minecraft", (ModContainer)Loader.instance().getMinecraftModContainer());
        ModIdentification.containers.put("forge", (ModContainer)ForgeModContainer.getInstance());
    }
    
    public static String nameFromStack(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return "";
        }
        final String domain = stack.func_77973_b().getCreatorModId(stack);
        final ModContainer container = findModContainer(domain);
        return container.getName();
    }
    
    public static ModContainer findModContainer(final String modID) {
        return ModIdentification.containers.computeIfAbsent(modID, s -> {
            Loader.instance().getModList().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final ModContainer container = iterator.next();
                if (modID.equalsIgnoreCase(container.getModId())) {
                    return (ModContainer)container;
                }
            }
            return (ModContainer)(ModContainer)Loader.instance().getMinecraftModContainer();
        });
    }
    
    static {
        ModIdentification.containers = new HashMap<String, ModContainer>();
    }
}
