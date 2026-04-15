// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player;

import de.teamlapen.lib.HelperLib;
import net.minecraft.nbt.NBTTagCompound;
import de.teamlapen.vampirism.VampirismMod;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.api.entity.minions.IMinionLord;
import de.teamlapen.lib.lib.entity.IPlayerEventListener;
import de.teamlapen.lib.lib.network.ISyncable;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;

public abstract class VampirismPlayer<T extends IFactionPlayer> implements IFactionPlayer<T>, ISyncable.ISyncableEntityCapabilityInst, IPlayerEventListener, IMinionLord
{
    private static final String TAG = "VampirismPlayer";
    protected final EntityPlayer player;
    
    public VampirismPlayer(final EntityPlayer player) {
        this.player = player;
    }
    
    @Override
    public long getLastComebackCall() {
        return 0L;
    }
    
    @Override
    public int getLevel() {
        return VampirismAPI.getFactionPlayerHandler(this.player).getCurrentLevel(this.getFaction());
    }
    
    @Override
    public int getMaxMinionCount() {
        return 0;
    }
    
    @Override
    public EntityLivingBase getMinionTarget() {
        return null;
    }
    
    @Override
    public EntityLivingBase getRepresentingEntity() {
        return (EntityLivingBase)this.player;
    }
    
    @Override
    public EntityPlayer getRepresentingPlayer() {
        return this.player;
    }
    
    @Override
    public double getTheDistanceSquared(final Entity e) {
        if (e == null) {
            return Double.MAX_VALUE;
        }
        return this.player.func_70068_e(e);
    }
    
    @Override
    public int getTheEntityID() {
        return this.player.func_145782_y();
    }
    
    @Override
    public UUID getThePersistentID() {
        return this.player.func_110124_au();
    }
    
    @Override
    public boolean isRemote() {
        if (this.player.func_130014_f_() == null) {
            VampirismMod.log.e("VampirismPlayer", new Throwable("World not loaded").fillInStackTrace(), "Trying to check if remote, but world is not set yet", new Object[0]);
            return false;
        }
        return this.player.func_130014_f_().field_72995_K;
    }
    
    @Override
    public boolean isTheEntityAlive() {
        return this.player.func_70089_S();
    }
    
    @Override
    public final void loadUpdateFromNBT(final NBTTagCompound nbt) {
        this.loadUpdate(nbt);
    }
    
    @Override
    public void onPlayerClone(final EntityPlayer original, final boolean wasDeath) {
        this.copyFrom(original);
    }
    
    public void sync(final boolean all) {
        HelperLib.sync(this, (Entity)this.player, all);
    }
    
    @Override
    public final void writeFullUpdateToNBT(final NBTTagCompound nbt) {
        this.writeFullUpdate(nbt);
    }
    
    protected abstract VampirismPlayer copyFromPlayer(final EntityPlayer p0);
    
    protected void loadUpdate(final NBTTagCompound nbt) {
    }
    
    protected void sync(final NBTTagCompound data, final boolean all) {
        HelperLib.sync(this, data, (Entity)this.player, all);
    }
    
    protected void writeFullUpdate(final NBTTagCompound nbt) {
    }
    
    private void copyFrom(final EntityPlayer old) {
        final VampirismPlayer p = this.copyFromPlayer(old);
    }
}
