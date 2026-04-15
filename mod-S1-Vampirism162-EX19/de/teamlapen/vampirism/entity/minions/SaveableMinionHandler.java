// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.minions;

import net.minecraft.entity.EntityList;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.util.DamageSource;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import net.minecraft.world.World;
import de.teamlapen.vampirism.util.MinionHelper;
import de.teamlapen.vampirism.api.entity.minions.IMinion;
import java.util.ArrayList;
import net.minecraft.entity.EntityLivingBase;
import java.util.function.Predicate;
import de.teamlapen.vampirism.api.entity.minions.IMinionLord;
import java.util.List;
import de.teamlapen.vampirism.api.entity.minions.ISaveableMinionHandler;
import de.teamlapen.vampirism.api.entity.minions.ISaveableMinion;

public class SaveableMinionHandler<T extends ISaveableMinion> implements ISaveableMinionHandler<T>
{
    private static final String TAG = "MinionHandler";
    private final List<T> minions;
    private final IMinionLord lord;
    private final Predicate<EntityLivingBase> entityPredicate;
    private List<T> loadedMinions;
    
    public SaveableMinionHandler(final IMinionLord lord) {
        this.lord = lord;
        this.minions = new ArrayList<T>();
        this.entityPredicate = (e -> {
            if (e == null) {
                return false;
            }
            else if (e instanceof IMinion && this.lord.equals(((IMinion)e).getLord())) {
                return false;
            }
            else {
                return !e.equals((Object)this.lord);
            }
        });
    }
    
    @Override
    public void addLoadedMinions() {
        if (this.loadedMinions == null) {
            return;
        }
        final List<T> list = this.loadedMinions;
        this.loadedMinions = null;
        final World world = this.lord.getRepresentingEntity().field_70170_p;
        for (final T m : list) {
            final Entity entity = (Entity)MinionHelper.entity(m);
            entity.field_98038_p = true;
            world.func_72838_d(entity);
            m.setLord(this.lord);
        }
        list.clear();
    }
    
    @Override
    public void checkMinions() {
        this.minions.removeIf(m -> MinionHelper.entity(m).field_70128_L || !this.lord.equals(m.getLord()));
    }
    
    @Override
    public int getLeftMinionSlots() {
        return Math.max(this.lord.getMaxMinionCount() - this.getMinionCount(), 0);
    }
    
    @Override
    public int getMinionCount() {
        return this.minions.size();
    }
    
    public NBTTagList getMinionsToSave() {
        final NBTTagList list = new NBTTagList();
        for (final IMinion m : this.minions) {
            final Entity e = (Entity)MinionHelper.entity(m);
            final boolean dead = e.field_70128_L;
            e.field_70128_L = false;
            final NBTTagCompound nbt = new NBTTagCompound();
            e.func_184198_c(nbt);
            list.func_74742_a((NBTBase)nbt);
            if (dead) {
                e.field_70128_L = true;
            }
        }
        return list;
    }
    
    @Override
    public Predicate<EntityLivingBase> getNonMinionSelector() {
        return this.entityPredicate;
    }
    
    @Override
    public void killMinions(final boolean instant) {
        for (final T m : this.minions) {
            final EntityLivingBase e = (EntityLivingBase)MinionHelper.entity(m);
            if (instant) {
                e.func_70106_y();
            }
            else {
                e.func_70097_a(DamageSource.field_76376_m, 100.0f);
            }
        }
    }
    
    public void loadMinions(final NBTTagList list) {
        if (list == null || list.func_74745_c() == 0) {
            VampirismMod.log.d("MinionHandler", "Empty minion list to load", new Object[0]);
            return;
        }
        this.loadedMinions = new ArrayList<T>();
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = list.func_150305_b(i);
            final Entity entity = EntityList.func_75615_a(nbttagcompound, this.lord.getRepresentingEntity().field_70170_p);
            if (entity != null && entity instanceof ISaveableMinion) {
                entity.field_70163_u += entity.field_70131_O;
                this.loadedMinions.add((T)entity);
                VampirismMod.log.d("MinionHandler", "Loaded minion from nbt", new Object[0]);
            }
            else {
                VampirismMod.log.d("MinionHandler", "Failed to load minion from NBT", new Object[0]);
            }
        }
    }
    
    @Override
    public void registerMinion(final T m, final boolean force) {
        if (force || this.getLeftMinionSlots() > 0) {
            this.minions.add(m);
        }
    }
    
    @Override
    public void teleportMinionsToLord() {
        final List<T> toTeleportDim = new ArrayList<T>();
        final Entity e1 = (Entity)this.lord.getRepresentingEntity();
        final Iterator<T> it = this.minions.iterator();
        while (it.hasNext()) {
            final T m = it.next();
            final Entity e2 = (Entity)MinionHelper.entity(m);
            if (e1.field_71093_bK != e2.field_71093_bK) {
                toTeleportDim.add(m);
                it.remove();
            }
        }
        for (final IMinion i : this.minions) {
            final Entity e3 = (Entity)MinionHelper.entity(i);
            e3.func_82149_j(e1);
        }
        for (final IMinion i : toTeleportDim) {
            final Entity e3 = (Entity)MinionHelper.entity(i);
            e3.func_184204_a(e1.field_71093_bK);
            e3.field_71088_bW = e3.func_82147_ab();
        }
    }
    
    @Override
    public String toString() {
        return "MinionHandler for " + this.lord.toString() + " with " + this.getMinionCount() + " minions";
    }
    
    @Override
    public void unregisterMinion(final T m) {
        this.minions.remove(m);
    }
}
