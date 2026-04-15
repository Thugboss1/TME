// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.monster.EntityMob;
import crafttweaker.api.entity.IEntityMob;

public class MCEntityMob extends MCEntityCreature implements IEntityMob
{
    private final EntityMob entityMob;
    
    public MCEntityMob(final EntityMob entity) {
        super((EntityCreature)entity);
        this.entityMob = entity;
    }
    
    @Override
    public boolean isPreventingPlayerRest(final IPlayer player) {
        return this.entityMob.func_191990_c(CraftTweakerMC.getPlayer(player));
    }
}
