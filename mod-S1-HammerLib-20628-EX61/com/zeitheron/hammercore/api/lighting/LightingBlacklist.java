// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.lighting;

import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.tileentity.TileEntityEndGateway;
import net.minecraft.tileentity.TileEntityEndPortal;
import java.util.ArrayList;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import java.util.List;

public class LightingBlacklist
{
    private static final List<Class<? extends TileEntity>> TILE_BLACKLIST;
    private static final List<Class<? extends Entity>> ENTITIES_BLACKLIST;
    
    public static void registerShadedEntity(final Class<? extends Entity> blacklist) {
        if (!LightingBlacklist.ENTITIES_BLACKLIST.contains(blacklist)) {
            LightingBlacklist.ENTITIES_BLACKLIST.add(blacklist);
        }
    }
    
    public static void registerShadedTile(final Class<? extends TileEntity> blacklist) {
        if (!LightingBlacklist.TILE_BLACKLIST.contains(blacklist)) {
            LightingBlacklist.TILE_BLACKLIST.add(blacklist);
        }
    }
    
    public static List<Class<? extends TileEntity>> getTileBlacklist() {
        return LightingBlacklist.TILE_BLACKLIST;
    }
    
    public static List<Class<? extends Entity>> getEntitiesBlacklist() {
        return LightingBlacklist.ENTITIES_BLACKLIST;
    }
    
    public static boolean blocksShader(final TileEntity tile) {
        if (tile == null) {
            return false;
        }
        final Class<? extends TileEntity> tt = tile.getClass();
        return LightingBlacklist.TILE_BLACKLIST.stream().filter(c -> c.isAssignableFrom(tt)).findAny().isPresent();
    }
    
    public static boolean blocksShader(final Entity entity) {
        if (entity == null) {
            return false;
        }
        final Class<? extends Entity> tt = entity.getClass();
        return LightingBlacklist.ENTITIES_BLACKLIST.stream().filter(c -> c.isAssignableFrom(tt)).findAny().isPresent();
    }
    
    static {
        TILE_BLACKLIST = new ArrayList<Class<? extends TileEntity>>();
        ENTITIES_BLACKLIST = new ArrayList<Class<? extends Entity>>();
        registerShadedTile((Class<? extends TileEntity>)TileEntityEndPortal.class);
        registerShadedTile((Class<? extends TileEntity>)TileEntityEndGateway.class);
        registerShadedEntity((Class<? extends Entity>)EntityLightningBolt.class);
    }
}
