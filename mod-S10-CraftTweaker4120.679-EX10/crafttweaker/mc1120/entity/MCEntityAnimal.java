// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity;

import net.minecraft.entity.player.EntityPlayer;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.passive.EntityAnimal;
import crafttweaker.api.entity.IEntityAnimal;

public class MCEntityAnimal extends MCEntityAgeable implements IEntityAnimal
{
    private final EntityAnimal entityAnimal;
    
    public MCEntityAnimal(final EntityAnimal entity) {
        super((EntityAgeable)entity);
        this.entityAnimal = entity;
    }
    
    @Override
    public boolean isBreedingItem(final IItemStack itemStack) {
        return this.entityAnimal.func_70877_b(CraftTweakerMC.getItemStack(itemStack));
    }
    
    @Override
    public void setInLove(final IPlayer player) {
        this.entityAnimal.func_146082_f(CraftTweakerMC.getPlayer(player));
    }
    
    @Override
    public IPlayer getLoveCause() {
        return CraftTweakerMC.getIPlayer((EntityPlayer)this.entityAnimal.func_191993_do());
    }
    
    @Override
    public boolean isInLove() {
        return this.entityAnimal.func_70880_s();
    }
    
    @Override
    public void resetInLove() {
        this.entityAnimal.func_70875_t();
    }
    
    @Override
    public boolean canMateWith(final IEntityAnimal other) {
        return this.entityAnimal.func_70878_b(CraftTweakerMC.getEntityAnimal(other));
    }
}
