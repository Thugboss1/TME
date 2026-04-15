// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.energy;

import java.util.Iterator;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.core.util.ItemWrapper;
import java.util.Map;
import net.minecraftforge.fml.common.IFuelHandler;

public class FurnaceFuelHandler implements IFuelHandler
{
    public static final FurnaceFuelHandler INSTANCE;
    private static Map<ItemWrapper, Integer> fuels;
    
    public static void initialize() {
        GameRegistry.registerFuelHandler((IFuelHandler)FurnaceFuelHandler.INSTANCE);
    }
    
    private FurnaceFuelHandler() {
    }
    
    public int getBurnTime(final ItemStack fuel) {
        if (fuel.func_190926_b() || !FurnaceFuelHandler.fuels.containsKey(new ItemWrapper(fuel))) {
            return 0;
        }
        return FurnaceFuelHandler.fuels.get(new ItemWrapper(fuel));
    }
    
    public static boolean registerFuel(final ItemStack fuel, final int burnTime) {
        if (fuel.func_190926_b() || burnTime <= 0 || FurnaceFuelHandler.fuels.containsKey(new ItemWrapper(fuel))) {
            return false;
        }
        FurnaceFuelHandler.fuels.put(new ItemWrapper(fuel), burnTime);
        return true;
    }
    
    public static void refresh() {
        final Map<ItemWrapper, Integer> tempMap = (Map<ItemWrapper, Integer>)new Object2ObjectOpenHashMap();
        for (final Map.Entry<ItemWrapper, Integer> entry : FurnaceFuelHandler.fuels.entrySet()) {
            final ItemWrapper tempItem = new ItemWrapper(entry.getKey().item, entry.getKey().metadata);
            tempMap.put(tempItem, entry.getValue());
        }
        FurnaceFuelHandler.fuels.clear();
        FurnaceFuelHandler.fuels = tempMap;
    }
    
    static {
        INSTANCE = new FurnaceFuelHandler();
        FurnaceFuelHandler.fuels = (Map<ItemWrapper, Integer>)new Object2ObjectOpenHashMap();
    }
}
