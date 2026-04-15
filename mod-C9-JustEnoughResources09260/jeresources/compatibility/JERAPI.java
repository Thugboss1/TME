// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.compatibility;

import net.minecraft.world.World;
import jeresources.util.ReflectionHelper;
import jeresources.api.JERPlugin;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import jeresources.api.IDungeonRegistry;
import jeresources.api.IPlantRegistry;
import jeresources.api.IMobRegistry;
import jeresources.api.IWorldGenRegistry;
import jeresources.api.IJERAPI;

public class JERAPI implements IJERAPI
{
    private IWorldGenRegistry worldGenRegistry;
    private IMobRegistry mobRegistry;
    private IPlantRegistry plantRegistry;
    private IDungeonRegistry dungeonRegistry;
    private static IJERAPI instance;
    
    public static IJERAPI getInstance() {
        if (JERAPI.instance == null) {
            JERAPI.instance = new JERAPI();
        }
        return JERAPI.instance;
    }
    
    private JERAPI() {
        this.worldGenRegistry = new WorldGenRegistryImpl();
        this.mobRegistry = new MobRegistryImpl();
        this.plantRegistry = new PlantRegistryImpl();
        this.dungeonRegistry = new DungeonRegistryImpl();
    }
    
    public static void init(final ASMDataTable asmDataTable) {
        ReflectionHelper.injectIntoFields(asmDataTable, JERPlugin.class, IJERAPI.class, getInstance());
    }
    
    @Override
    public IMobRegistry getMobRegistry() {
        return this.mobRegistry;
    }
    
    @Override
    public IWorldGenRegistry getWorldGenRegistry() {
        return this.worldGenRegistry;
    }
    
    @Override
    public IPlantRegistry getPlantRegistry() {
        return this.plantRegistry;
    }
    
    @Override
    public IDungeonRegistry getDungeonRegistry() {
        return this.dungeonRegistry;
    }
    
    @Override
    public World getWorld() {
        return CompatBase.getWorld();
    }
}
