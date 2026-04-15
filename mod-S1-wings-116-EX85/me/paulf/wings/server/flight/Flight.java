// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.flight;

import net.minecraft.entity.player.EntityPlayerMP;
import java.util.function.Consumer;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public interface Flight
{
    default void setIsFlying(final boolean isFlying) {
        this.setIsFlying(isFlying, PlayerSet.empty());
    }
    
    void setIsFlying(final boolean p0, final PlayerSet p1);
    
    boolean isFlying();
    
    default void toggleIsFlying(final PlayerSet players) {
        this.setIsFlying(!this.isFlying(), players);
    }
    
    void setTimeFlying(final int p0);
    
    int getTimeFlying();
    
    float getFlyingAmount(final float p0);
    
    void registerFlyingListener(final FlyingListener p0);
    
    void registerSyncListener(final SyncListener p0);
    
    boolean canFly(final EntityPlayer p0);
    
    boolean canLand(final EntityPlayer p0, final ItemStack p1);
    
    void tick(final EntityPlayer p0, final ItemStack p1);
    
    void onFlown(final EntityPlayer p0, final ItemStack p1, final Vec3d p2);
    
    void clone(final Flight p0);
    
    void sync(final PlayerSet p0);
    
    void serialize(final PacketBuffer p0);
    
    void deserialize(final PacketBuffer p0);
    
    public interface FlyingListener
    {
        void onChange(final boolean p0);
        
        default Consumer<FlyingListener> onChangeUsing(final boolean isFlying) {
            return l -> l.onChange(isFlying);
        }
    }
    
    public interface SyncListener
    {
        void onSync(final PlayerSet p0);
        
        default Consumer<SyncListener> onSyncUsing(final PlayerSet players) {
            return l -> l.onSync(players);
        }
    }
    
    public interface PlayerSet
    {
        void notify(final Notifier p0);
        
        default PlayerSet empty() {
            return n -> {};
        }
        
        default PlayerSet ofSelf() {
            return Notifier::notifySelf;
        }
        
        default PlayerSet ofPlayer(final EntityPlayerMP player) {
            return n -> n.notifyPlayer(player);
        }
        
        default PlayerSet ofOthers() {
            return Notifier::notifyOthers;
        }
        
        default PlayerSet ofAll() {
            return n -> {
                n.notifySelf();
                n.notifyOthers();
            };
        }
    }
    
    public interface Notifier
    {
        void notifySelf();
        
        void notifyPlayer(final EntityPlayerMP p0);
        
        void notifyOthers();
        
        default Notifier of(final Runnable notifySelf, final Consumer<EntityPlayerMP> notifyPlayer, final Runnable notifyOthers) {
            return new Notifier() {
                @Override
                public void notifySelf() {
                    notifySelf.run();
                }
                
                @Override
                public void notifyPlayer(final EntityPlayerMP player) {
                    notifyPlayer.accept(player);
                }
                
                @Override
                public void notifyOthers() {
                    notifyOthers.run();
                }
            };
        }
    }
}
