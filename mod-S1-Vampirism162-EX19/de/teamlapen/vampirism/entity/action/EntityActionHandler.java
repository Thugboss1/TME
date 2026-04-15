// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.action;

import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.util.WeightedRandom;
import de.teamlapen.vampirism.api.entity.actions.EntityActionEntry;
import de.teamlapen.vampirism.api.entity.actions.DefaultEntityAction;
import com.google.common.collect.Lists;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.api.difficulty.IAdjustableLevel;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.actions.IInstantAction;
import de.teamlapen.vampirism.api.entity.actions.ILastingAction;
import de.teamlapen.vampirism.api.entity.actions.IEntityAction;
import java.util.List;
import de.teamlapen.vampirism.api.entity.actions.IEntityActionUser;
import net.minecraft.entity.EntityCreature;

public class EntityActionHandler<T extends EntityCreature & IEntityActionUser>
{
    private T entity;
    private List<IEntityAction> availableActions;
    private int preActivation;
    private int cooldown;
    private int duration;
    private float healthThresholdForDisruption;
    private IEntityAction action;
    private boolean isPlayerTarget;
    
    public EntityActionHandler(final T entityIn) {
        this.preActivation = 0;
        this.cooldown = 0;
        this.duration = 0;
        this.entity = entityIn;
        this.availableActions = entityIn.getAvailableActions();
    }
    
    public void startExecuting() {
        this.action = null;
        this.cooldown = 50;
        this.duration = -1;
        this.preActivation = -1;
    }
    
    private void activateAction() {
        if (this.action instanceof ILastingAction) {
            ((ILastingAction)this.action).activate(this.entity);
        }
        else if (this.action instanceof IInstantAction) {
            ((IInstantAction)this.action).activate(this.entity);
        }
    }
    
    private void cancelActivation() {
        this.preActivation = -1;
        this.duration = -1;
        this.cooldown = 100;
    }
    
    private void deactivateAction(@Nullable final IEntityAction actionIn) {
        final IEntityAction action = (actionIn != null) ? actionIn : this.action;
        if (action instanceof ILastingAction) {
            ((ILastingAction)action).deactivate(this.entity);
        }
    }
    
    public void deactivateAction() {
        this.deactivateAction(null);
    }
    
    private void updateAction() {
        if (this.action instanceof ILastingAction) {
            ((ILastingAction)this.action).onUpdate(this.entity, this.duration);
        }
    }
    
    private void updateHandler() {
        if (this.preActivation == 0) {
            this.activateAction();
            --this.preActivation;
        }
        else if (this.preActivation > 0) {
            this.updatePreAction();
            --this.preActivation;
            if (this.entity.func_110143_aJ() < this.healthThresholdForDisruption) {
                this.cancelActivation();
            }
        }
        else if (this.duration == 0) {
            this.deactivateAction();
            --this.duration;
        }
        else if (this.duration > 0) {
            --this.duration;
            this.updateAction();
        }
        else if (this.cooldown > 0) {
            --this.cooldown;
        }
        else {
            this.action = this.chooseNewAction();
            if (this.action == null) {
                this.cancelActivation();
                return;
            }
            this.cooldown = this.action.getCooldown(this.entity.getLevel());
            this.preActivation = this.action.getPreActivationTime();
            this.healthThresholdForDisruption = this.entity.func_110143_aJ() - this.entity.func_110138_aP() * (float)Balance.ea.DISRUPTION_HEALTH_AMOUNT;
            if (this.action instanceof ILastingAction) {
                this.duration = ((ILastingAction)this.action).getDuration(this.entity.getLevel());
            }
        }
    }
    
    @Nullable
    private IEntityAction chooseNewAction() {
        final List<EntityActionEntry> entry = Lists.newArrayList();
        int weightsum = 0;
        for (final IEntityAction e : this.availableActions) {
            final int weight = ((DefaultEntityAction)e).getWeight(this.entity);
            if (weight > 0) {
                entry.add(new EntityActionEntry(weight, e));
                weightsum += weight;
            }
        }
        if (weightsum > 0) {
            return ((EntityActionEntry)WeightedRandom.func_76273_a(this.entity.func_70681_au(), (List)entry, weightsum)).getAction();
        }
        return null;
    }
    
    public void handle() {
        if (this.availableActions != null && !this.availableActions.isEmpty()) {
            if (this.entity.func_70638_az() instanceof EntityPlayer) {
                if (this.isPlayerTarget) {
                    this.updateHandler();
                }
                else {
                    this.startExecuting();
                    this.isPlayerTarget = true;
                }
            }
            else if (this.isPlayerTarget) {
                this.isPlayerTarget = false;
                this.deactivateAction();
            }
        }
    }
    
    public IEntityAction getAction() {
        return this.action;
    }
    
    public boolean isPlayerTarget() {
        return this.isPlayerTarget;
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("activeAction")) {
            this.deactivateAction((IEntityAction)VampirismAPI.entityActionManager().getRegistry().getValue(new ResourceLocation(nbt.func_74779_i("activeAction"))));
            this.isPlayerTarget = true;
        }
    }
    
    public void writeToNBT(final NBTTagCompound nbt) {
        if (this.isPlayerTarget() && this.getAction() != null) {
            nbt.func_74778_a("activeAction", this.action.getRegistryName().toString());
        }
    }
    
    private void updatePreAction() {
        if (this.action instanceof ILastingAction) {
            ((ILastingAction)this.action).updatePreAction(this.entity, this.preActivation);
        }
        else if (this.action instanceof IInstantAction) {
            ((IInstantAction)this.action).updatePreAction(this.entity, this.preActivation);
        }
    }
    
    public boolean isActionActive(@Nonnull final IEntityAction action) {
        return action.equals(this.action);
    }
}
