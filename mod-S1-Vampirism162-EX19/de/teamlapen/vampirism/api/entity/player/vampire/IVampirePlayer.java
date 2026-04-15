// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.vampire;

import de.teamlapen.vampirism.api.entity.factions.IFaction;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.entity.player.actions.IActionHandler;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.IBiteableEntity;
import de.teamlapen.vampirism.api.entity.minions.IMinionLord;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;

public interface IVampirePlayer extends IVampire, IFactionPlayer<IVampirePlayer>, IMinionLord, IBiteableEntity
{
    void activateVision(@Nullable final IVampireVision p0);
    
    float calculateFireDamage(final float p0);
    
    BITE_TYPE determineBiteType(final EntityLivingBase p0);
    
    IActionHandler<IVampirePlayer> getActionHandler();
    
    @Nullable
    IVampireVision getActiveVision();
    
    int getBloodLevel();
    
    IBloodStats getBloodStats();
    
    default IPlayableFaction<IVampirePlayer> getFaction() {
        return VReference.VAMPIRE_FACTION;
    }
    
    int getTicksInSun();
    
    boolean isAutoFillEnabled();
    
    boolean isVampireLord();
    
    EntityPlayer.SleepResult trySleep(final BlockPos p0);
    
    void unUnlockVision(@Nonnull final IVampireVision p0);
    
    void unlockVision(@Nonnull final IVampireVision p0);
    
    void wakeUpPlayer(final boolean p0, final boolean p1, final boolean p2);
    
    public enum BITE_TYPE
    {
        ATTACK, 
        ATTACK_HUNTER, 
        SUCK_BLOOD_CREATURE, 
        SUCK_BLOOD_PLAYER, 
        SUCK_BLOOD_HUNTER_PLAYER, 
        SUCK_BLOOD, 
        NONE, 
        HUNTER_CREATURE;
    }
}
