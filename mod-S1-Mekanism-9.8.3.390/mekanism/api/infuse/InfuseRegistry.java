// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.infuse;

import java.util.HashMap;
import java.util.Iterator;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;
import java.util.Map;

public class InfuseRegistry
{
    private static Map<ItemStack, InfuseObject> infuseObjects;
    private static Map<String, InfuseType> infuseTypes;
    
    public static void registerInfuseType(final InfuseType infuse) {
        if (InfuseRegistry.infuseTypes.containsKey(infuse.name)) {
            return;
        }
        InfuseRegistry.infuseTypes.put(infuse.name, infuse);
    }
    
    public static InfuseType get(final String name) {
        if (name.equals("null")) {
            return null;
        }
        return InfuseRegistry.infuseTypes.get(name);
    }
    
    public static boolean contains(final String name) {
        return get(name) != null;
    }
    
    public static void registerInfuseObject(final ItemStack itemStack, final InfuseObject infuseObject) {
        if (getObject(itemStack) != null) {
            return;
        }
        InfuseRegistry.infuseObjects.put(itemStack, infuseObject);
    }
    
    public static InfuseObject getObject(final ItemStack itemStack) {
        for (final Map.Entry<ItemStack, InfuseObject> obj : InfuseRegistry.infuseObjects.entrySet()) {
            if (ItemHandlerHelper.canItemStacksStack((ItemStack)obj.getKey(), itemStack)) {
                return obj.getValue();
            }
        }
        return null;
    }
    
    public static Map<ItemStack, InfuseObject> getObjectMap() {
        return InfuseRegistry.infuseObjects;
    }
    
    public static Map<String, InfuseType> getInfuseMap() {
        return InfuseRegistry.infuseTypes;
    }
    
    static {
        InfuseRegistry.infuseObjects = new HashMap<ItemStack, InfuseObject>();
        InfuseRegistry.infuseTypes = new HashMap<String, InfuseType>();
    }
}
