// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.internal;

import java.util.UUID;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;

public interface IManaBurst
{
    boolean isFake();
    
    void setMotion(final double p0, final double p1, final double p2);
    
    int getColor();
    
    void setColor(final int p0);
    
    int getMana();
    
    void setMana(final int p0);
    
    int getStartingMana();
    
    void setStartingMana(final int p0);
    
    int getMinManaLoss();
    
    void setMinManaLoss(final int p0);
    
    float getManaLossPerTick();
    
    void setManaLossPerTick(final float p0);
    
    float getGravity();
    
    void setGravity(final float p0);
    
    BlockPos getBurstSourceBlockPos();
    
    void setBurstSourceCoords(final BlockPos p0);
    
    ItemStack getSourceLens();
    
    void setSourceLens(final ItemStack p0);
    
    boolean hasAlreadyCollidedAt(final BlockPos p0);
    
    void setCollidedAt(final BlockPos p0);
    
    int getTicksExisted();
    
    void setFake(final boolean p0);
    
    void setShooterUUID(final UUID p0);
    
    UUID getShooterUUID();
    
    void ping();
}
