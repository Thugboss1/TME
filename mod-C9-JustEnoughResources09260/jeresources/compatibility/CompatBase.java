// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.compatibility;

import jeresources.api.render.IMobRenderHook;
import net.minecraft.entity.EntityLivingBase;
import jeresources.registry.PlantRegistry;
import jeresources.entry.PlantEntry;
import jeresources.registry.WorldGenRegistry;
import jeresources.entry.WorldGenEntry;
import jeresources.registry.DungeonRegistry;
import jeresources.entry.DungeonEntry;
import jeresources.registry.MobRegistry;
import jeresources.entry.MobEntry;
import jeresources.util.FakeClientWorld;
import net.minecraft.client.Minecraft;
import net.minecraft.world.World;

public abstract class CompatBase
{
    public static World getWorld() {
        World world = (World)Minecraft.func_71410_x().field_71441_e;
        if (world == null) {
            world = new FakeClientWorld();
        }
        return world;
    }
    
    public abstract void init(final boolean p0);
    
    protected void registerMob(final MobEntry entry) {
        MobRegistry.getInstance().registerMob(entry);
    }
    
    protected void registerDungeonEntry(final DungeonEntry entry) {
        DungeonRegistry.getInstance().registerDungeonEntry(entry);
    }
    
    protected void registerWorldGen(final WorldGenEntry entry) {
        WorldGenRegistry.getInstance().registerEntry(entry);
    }
    
    protected void registerPlant(final PlantEntry entry) {
        PlantRegistry.getInstance().registerPlant(entry);
    }
    
    protected void registerMobRenderHook(final Class<? extends EntityLivingBase> clazz, final IMobRenderHook renderHook) {
        JERAPI.getInstance().getMobRegistry().registerRenderHook(clazz, renderHook);
    }
}
