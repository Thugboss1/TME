// 
// Decompiled by Procyon v0.6.0
// 

package forestry.modules;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import forestry.api.storage.ICrateRegistry;
import forestry.api.storage.StorageManager;
import forestry.api.storage.IBackpackInterface;
import forestry.api.storage.BackpackManager;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;
import java.util.stream.Stream;

public final class ModuleHelper
{
    private ModuleHelper() {
    }
    
    public static boolean isEnabled(final String moduleID) {
        return isModuleEnabled("forestry", moduleID);
    }
    
    public static boolean allEnabled(final String... moduleIDs) {
        return Stream.of(moduleIDs).allMatch(ModuleHelper::isEnabled);
    }
    
    public static boolean anyEnabled(final String... moduleIDs) {
        return Stream.of(moduleIDs).anyMatch(ModuleHelper::isEnabled);
    }
    
    public static boolean isModuleEnabled(final String containerID, final String moduleID) {
        final ModuleManager manager = ModuleManager.getInstance();
        return manager.isModuleEnabled(containerID, moduleID);
    }
    
    public static void addItemToBackpack(final String backpackUid, @Nullable final ItemStack stack) {
        if (stack == null || stack.func_190926_b()) {
            return;
        }
        final IBackpackInterface backpackInterface = BackpackManager.backpackInterface;
        if (backpackInterface == null) {
            return;
        }
        backpackInterface.addItemToForestryBackpack(backpackUid, stack);
    }
    
    public static void registerCrate(@Nullable final ItemStack stack) {
        if (stack == null || stack.func_190926_b()) {
            return;
        }
        final ICrateRegistry crateRegistry = StorageManager.crateRegistry;
        if (crateRegistry == null) {
            return;
        }
        crateRegistry.registerCrate(stack);
    }
    
    public static void registerCrate(@Nullable final Item item) {
        if (item == null) {
            return;
        }
        final ICrateRegistry crateRegistry = StorageManager.crateRegistry;
        if (crateRegistry == null) {
            return;
        }
        crateRegistry.registerCrate(item);
    }
    
    public static void registerCrate(@Nullable final Block block) {
        if (block == null) {
            return;
        }
        final ICrateRegistry crateRegistry = StorageManager.crateRegistry;
        if (crateRegistry == null) {
            return;
        }
        crateRegistry.registerCrate(block);
    }
    
    public static void registerCrate(@Nullable final String oreDict) {
        if (oreDict == null || oreDict.isEmpty()) {
            return;
        }
        final ICrateRegistry crateRegistry = StorageManager.crateRegistry;
        if (crateRegistry == null) {
            return;
        }
        crateRegistry.registerCrate(oreDict);
    }
}
