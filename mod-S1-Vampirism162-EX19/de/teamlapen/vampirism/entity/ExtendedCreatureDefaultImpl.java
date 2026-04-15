// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity;

import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.convertible.IConvertedCreature;
import net.minecraft.entity.EntityCreature;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.api.entity.IExtendedCreatureVampirism;

@Deprecated
class ExtendedCreatureDefaultImpl implements IExtendedCreatureVampirism
{
    public ExtendedCreatureDefaultImpl() {
        VampirismMod.log.e("ExtendedCreatureCapability", "Created Default Implementation. THIS SHOULD NOT BE DONE. The default impl does absolutely nothing", new Object[0]);
    }
    
    @Override
    public boolean canBeBitten(final IVampire biter) {
        return false;
    }
    
    @Override
    public boolean canBecomeVampire() {
        return false;
    }
    
    @Override
    public int getBlood() {
        return 0;
    }
    
    @Override
    public void setBlood(final int blood) {
    }
    
    @Override
    public float getBloodSaturation() {
        return 0.0f;
    }
    
    @Override
    public EntityCreature getEntity() {
        return null;
    }
    
    @Override
    public int getMaxBlood() {
        return 0;
    }
    
    @Nullable
    @Override
    public IConvertedCreature makeVampire() {
        return null;
    }
    
    @Override
    public int onBite(final IVampire biter) {
        return 0;
    }
    
    @Override
    public void onUpdate() {
    }
    
    @Override
    public boolean hasPoisonousBlood() {
        return false;
    }
    
    @Override
    public void setPoisonousBlood(final boolean poisonous) {
    }
}
