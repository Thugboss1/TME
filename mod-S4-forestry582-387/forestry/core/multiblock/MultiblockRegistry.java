// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.multiblock;

import java.util.HashMap;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import forestry.core.utils.Log;
import forestry.api.multiblock.IMultiblockComponent;
import net.minecraft.world.World;
import java.util.Map;

public class MultiblockRegistry
{
    private static final Map<World, MultiblockWorldRegistry> registries;
    
    public static void tickStart(final World world) {
        if (MultiblockRegistry.registries.containsKey(world)) {
            final MultiblockWorldRegistry registry = MultiblockRegistry.registries.get(world);
            registry.processMultiblockChanges();
            registry.tickStart();
        }
    }
    
    public static void onChunkLoaded(final World world, final int chunkX, final int chunkZ) {
        if (MultiblockRegistry.registries.containsKey(world)) {
            MultiblockRegistry.registries.get(world).onChunkLoaded(chunkX, chunkZ);
        }
    }
    
    public static void onPartAdded(final World world, final IMultiblockComponent part) {
        final MultiblockWorldRegistry registry = getOrCreateRegistry(world);
        registry.onPartAdded(part);
    }
    
    public static void onPartRemovedFromWorld(final World world, final IMultiblockComponent part) {
        if (MultiblockRegistry.registries.containsKey(world)) {
            MultiblockRegistry.registries.get(world).onPartRemovedFromWorld(part);
        }
    }
    
    public static void onWorldUnloaded(final World world) {
        if (MultiblockRegistry.registries.containsKey(world)) {
            MultiblockRegistry.registries.get(world).onWorldUnloaded();
            MultiblockRegistry.registries.remove(world);
        }
    }
    
    public static void addDirtyController(final World world, final IMultiblockControllerInternal controller) {
        if (MultiblockRegistry.registries.containsKey(world)) {
            MultiblockRegistry.registries.get(world).addDirtyController(controller);
            return;
        }
        throw new IllegalArgumentException("Adding a dirty controller to a world that has no registered controllers!");
    }
    
    public static void addDeadController(final World world, final IMultiblockControllerInternal controller) {
        if (MultiblockRegistry.registries.containsKey(world)) {
            MultiblockRegistry.registries.get(world).addDeadController(controller);
        }
        else {
            Log.warning("Controller {} in world {} marked as dead, but that world is not tracked! Controller is being ignored.", controller.hashCode(), world);
        }
    }
    
    public static Set<IMultiblockControllerInternal> getControllersFromWorld(final World world) {
        if (MultiblockRegistry.registries.containsKey(world)) {
            return MultiblockRegistry.registries.get(world).getControllers();
        }
        return (Set<IMultiblockControllerInternal>)ImmutableSet.of();
    }
    
    private static MultiblockWorldRegistry getOrCreateRegistry(final World world) {
        if (MultiblockRegistry.registries.containsKey(world)) {
            return MultiblockRegistry.registries.get(world);
        }
        final MultiblockWorldRegistry newRegistry = new MultiblockWorldRegistry(world);
        MultiblockRegistry.registries.put(world, newRegistry);
        return newRegistry;
    }
    
    static {
        registries = new HashMap<World, MultiblockWorldRegistry>();
    }
}
