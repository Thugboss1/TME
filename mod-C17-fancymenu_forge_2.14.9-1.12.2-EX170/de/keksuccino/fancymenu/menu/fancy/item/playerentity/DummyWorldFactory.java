// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item.playerentity;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.profiler.Profiler;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;
import net.minecraft.world.GameType;
import net.minecraft.world.DimensionType;
import net.minecraft.world.WorldProvider;
import de.keksuccino.fancymenu.FancyMenu;
import net.minecraft.world.World;

public class DummyWorldFactory
{
    public static World getDummyWorld() {
        if (!(boolean)FancyMenu.config.getOrDefault("allow_level_registry_interactions", (Object)false)) {
            return null;
        }
        return new DummyWorld();
    }
    
    private static WorldProvider getDummyProvider() {
        return new WorldProvider() {
            public DimensionType func_186058_p() {
                return DimensionType.OVERWORLD;
            }
        };
    }
    
    public static class DummyWorld extends World
    {
        protected DummyWorld() {
            super((ISaveHandler)null, new WorldInfo(new WorldSettings(1L, GameType.SURVIVAL, false, false, WorldType.field_77137_b), ""), getDummyProvider(), (Profiler)null, false);
        }
        
        protected IChunkProvider func_72970_h() {
            return null;
        }
        
        protected boolean func_175680_a(final int x, final int z, final boolean allowEmpty) {
            return false;
        }
        
        public BlockPos func_175694_M() {
            return new BlockPos(0, 0, 0);
        }
    }
}
