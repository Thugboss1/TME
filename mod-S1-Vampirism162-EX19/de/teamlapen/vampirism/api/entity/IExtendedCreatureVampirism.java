// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity;

import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.convertible.IConvertedCreature;
import net.minecraft.entity.EntityCreature;

public interface IExtendedCreatureVampirism extends IBiteableEntity
{
    boolean canBecomeVampire();
    
    int getBlood();
    
    void setBlood(final int p0);
    
    EntityCreature getEntity();
    
    int getMaxBlood();
    
    @Nullable
    IConvertedCreature makeVampire();
    
    void onUpdate();
    
    boolean hasPoisonousBlood();
    
    void setPoisonousBlood(final boolean p0);
}
