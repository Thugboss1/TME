// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.mca;

import java.util.Iterator;
import de.teamlapen.vampirism.api.VampirismAPI;
import java.util.Comparator;
import radixcore.math.Point3D;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityCreature;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import mca.enums.EnumSleepingState;
import mca.actions.ActionSleep;
import com.google.common.collect.Lists;
import mca.entity.EntityVillagerMCA;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.IExtendedCreatureVampirism;
import net.minecraft.entity.Entity;
import java.util.List;
import mca.actions.AbstractAction;

class ActionSuckBlood extends AbstractAction
{
    private final EntityConvertedVillagerMCA actorVampirism;
    private final List<Entity> blackList;
    private boolean hunt;
    private int biting;
    private int walkingHome;
    @Nullable
    private IExtendedCreatureVampirism target;
    
    public ActionSuckBlood(final EntityConvertedVillagerMCA actor) {
        super((EntityVillagerMCA)actor);
        this.blackList = Lists.newArrayList();
        this.walkingHome = 0;
        this.actorVampirism = actor;
        this.hunt = false;
    }
    
    public void onUpdateServer() {
        final boolean day = this.actorVampirism.func_130014_f_().func_72935_r();
        if (!day && this.actorVampirism.wantsBlood()) {
            final ActionSleep sleep = (ActionSleep)this.actor.getBehavior((Class)ActionSleep.class);
            if (sleep.getIsSleeping() && this.actor.func_70681_au().nextInt(200) == 0) {
                sleep.setSleepingState(EnumSleepingState.INTERRUPTED);
                this.hunt = true;
            }
        }
        else {
            this.hunt = false;
        }
        if (this.hunt) {
            if (this.target != null && this.target.getEntity().field_70128_L) {
                this.target = null;
                this.biting = 0;
            }
            if (this.target == null) {
                this.findTarget();
                if (this.target == null) {
                    this.blackList.clear();
                }
            }
            if (this.target != null) {
                if (this.target.getEntity().func_174813_aQ().func_72326_a(this.getBiteBoundingBox())) {
                    if (this.biting == 0) {
                        this.biting = 40;
                    }
                    final EntityCreature e = this.target.getEntity();
                    this.actor.func_70671_ap().func_75650_a(e.field_70165_t, e.field_70163_u + e.func_70047_e(), e.field_70161_v, 10.0f, (float)this.actor.func_70646_bf());
                    --this.biting;
                    if (this.biting == 0) {
                        final int amount = this.target.onBite((IVampire)this.actorVampirism);
                        this.actor.func_184185_a(MCACompatREFERENCE.player_bite, 1.0f, 1.0f);
                        this.actorVampirism.drinkBlood(amount, this.target.getBloodSaturation());
                        this.onFinish();
                    }
                }
                else {
                    this.biting = 0;
                    if (this.actor.func_70661_as().func_75500_f()) {
                        this.blackList.add((Entity)this.target.getEntity());
                        this.target = null;
                    }
                    else {
                        this.actor.func_70661_as().func_75497_a((Entity)this.target.getEntity(), 0.4000000059604645);
                    }
                }
            }
        }
        else {
            this.biting = 0;
            this.target = null;
            this.blackList.clear();
            if (this.walkingHome > 0) {
                this.tryWalkHome();
            }
        }
    }
    
    protected AxisAlignedBB getBiteBoundingBox() {
        return this.actorVampirism.func_174813_aQ().func_72314_b(1.0, 1.3, 1.0);
    }
    
    public void reset() {
        this.hunt = false;
        this.target = null;
        this.biting = 0;
        this.walkingHome = 0;
    }
    
    private void onFinish() {
        this.walkingHome = 100;
        this.hunt = false;
        this.target = null;
    }
    
    private void tryWalkHome() {
        final ActionSleep sleep = (ActionSleep)this.actor.getBehavior((Class)ActionSleep.class);
        if (sleep.hasHomePoint() && sleep.isHomePointValid() && this.walkingHome > 1) {
            --this.walkingHome;
            final Point3D home = sleep.getHomePoint();
            this.actor.func_70661_as().func_75492_a(home.dX(), home.dY(), home.dZ(), 0.6000000238418579);
        }
        else {
            ((ActionSleep)this.actor.getBehavior((Class)ActionSleep.class)).setSleepingState(EnumSleepingState.AWAKE);
            this.reset();
        }
    }
    
    private void findTarget() {
        final List<Entity> list = this.actor.func_130014_f_().func_72872_a((Class)EntityCreature.class, this.actor.func_174813_aQ().func_72314_b(20.0, 10.0, 20.0));
        list.removeIf(entity -> this.blackList.contains(entity));
        if (list.size() > 1) {
            try {
                final Object o;
                list.sort(Comparator.comparingDouble(o -> this.actor.func_70068_e(o)));
            }
            catch (final Exception ex) {}
        }
        final Iterator<Entity> iterator = list.iterator();
        while (iterator.hasNext()) {
            final Object o = iterator.next();
            final IExtendedCreatureVampirism bittingTarget = VampirismAPI.getExtendedCreatureVampirism((EntityCreature)o);
            if (bittingTarget.canBeBitten((IVampire)this.actorVampirism)) {
                this.target = bittingTarget;
                this.actor.func_70661_as().func_75497_a((Entity)this.target.getEntity(), 0.6000000238418579);
            }
        }
    }
}
