// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.EntityLiving;

public class HunterAILookAtTrainee<T extends EntityLiving & ITrainer> extends EntityAIWatchClosest
{
    private final T theTrainer;
    
    public HunterAILookAtTrainee(final T theTrainer) {
        super((EntityLiving)theTrainer, (Class)EntityPlayer.class, 8.0f);
        this.theTrainer = theTrainer;
        this.func_75248_a(5);
    }
    
    public boolean func_75250_a() {
        if (this.theTrainer.getTrainee() != null) {
            this.field_75334_a = (Entity)this.theTrainer.getTrainee();
            return true;
        }
        return false;
    }
    
    public interface ITrainer
    {
        EntityPlayer getTrainee();
    }
}
