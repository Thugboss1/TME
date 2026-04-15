// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.hunter;

import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import de.teamlapen.vampirism.api.entity.hunter.IHunter;
import de.teamlapen.vampirism.entity.EntityVampirism;

public abstract class EntityHunterBase extends EntityVampirism implements IHunter
{
    private final boolean countAsMonster;
    
    public EntityHunterBase(final World world, final boolean countAsMonster) {
        super(world);
        this.countAsMonster = countAsMonster;
    }
    
    public float func_70047_e() {
        return this.field_70131_O * 0.875f;
    }
    
    public EntityLivingBase getRepresentingEntity() {
        return (EntityLivingBase)this;
    }
    
    public boolean isCreatureType(final EnumCreatureType type, final boolean forSpawnCount) {
        return (forSpawnCount && this.countAsMonster && type == EnumCreatureType.MONSTER) || super.isCreatureType(type, forSpawnCount);
    }
    
    protected void func_184651_r() {
        super.func_184651_r();
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
    }
}
