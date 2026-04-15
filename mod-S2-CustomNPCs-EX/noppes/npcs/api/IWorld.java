// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import noppes.npcs.api.item.IItemStack;
import noppes.npcs.api.entity.data.IData;
import noppes.npcs.api.entity.IPlayer;
import noppes.npcs.api.block.IBlock;
import noppes.npcs.api.entity.IEntity;

public interface IWorld
{
    @Deprecated
    IEntity[] getNearbyEntities(final int p0, final int p1, final int p2, final int p3, final int p4);
    
    IEntity[] getNearbyEntities(final IPos p0, final int p1, final int p2);
    
    @Deprecated
    IEntity getClosestEntity(final int p0, final int p1, final int p2, final int p3, final int p4);
    
    IEntity getClosestEntity(final IPos p0, final int p1, final int p2);
    
    IEntity[] getAllEntities(final int p0);
    
    long getTime();
    
    void setTime(final long p0);
    
    long getTotalTime();
    
    IBlock getBlock(final int p0, final int p1, final int p2);
    
    void setBlock(final int p0, final int p1, final int p2, final String p3, final int p4);
    
    void removeBlock(final int p0, final int p1, final int p2);
    
    float getLightValue(final int p0, final int p1, final int p2);
    
    IPlayer getPlayer(final String p0);
    
    boolean isDay();
    
    boolean isRaining();
    
    IDimension getDimension();
    
    void setRaining(final boolean p0);
    
    void thunderStrike(final double p0, final double p1, final double p2);
    
    void playSoundAt(final IPos p0, final String p1, final float p2, final float p3);
    
    void spawnParticle(final String p0, final double p1, final double p2, final double p3, final double p4, final double p5, final double p6, final double p7, final int p8);
    
    void broadcast(final String p0);
    
    IScoreboard getScoreboard();
    
    IData getTempdata();
    
    IData getStoreddata();
    
    IItemStack createItem(final String p0, final int p1, final int p2);
    
    IItemStack createItemFromNbt(final INbt p0);
    
    void explode(final double p0, final double p1, final double p2, final float p3, final boolean p4, final boolean p5);
    
    IPlayer[] getAllPlayers();
    
    String getBiomeName(final int p0, final int p1);
    
    void spawnEntity(final IEntity p0);
    
    @Deprecated
    IEntity spawnClone(final double p0, final double p1, final double p2, final int p3, final String p4);
    
    @Deprecated
    IEntity getClone(final int p0, final String p1);
    
    int getRedstonePower(final int p0, final int p1, final int p2);
    
    WorldServer getMCWorld();
    
    BlockPos getMCBlockPos(final int p0, final int p1, final int p2);
    
    IEntity getEntity(final String p0);
    
    IEntity createEntityFromNBT(final INbt p0);
    
    IEntity createEntity(final String p0);
    
    IBlock getSpawnPoint();
    
    void setSpawnPoint(final IBlock p0);
    
    String getName();
}
