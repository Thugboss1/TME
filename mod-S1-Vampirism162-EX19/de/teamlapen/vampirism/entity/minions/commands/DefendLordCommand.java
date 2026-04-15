// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.minions.commands;

import net.minecraft.entity.ai.EntityAIBase;
import de.teamlapen.vampirism.entity.minions.ai.MinionAIDefendLord;
import net.minecraft.entity.ai.EntityAITarget;
import de.teamlapen.vampirism.api.entity.minions.IMinion;

public class DefendLordCommand extends DefaultMinionCommand
{
    protected final IMinion m;
    protected final EntityAITarget defend;
    protected final int aiPrio;
    
    public DefendLordCommand(final int id, final IMinion m, final int targetAiPrio) {
        super(id, m);
        this.m = m;
        this.defend = new MinionAIDefendLord(m);
        this.aiPrio = targetAiPrio;
    }
    
    @Override
    public int getMinU() {
        return 64;
    }
    
    @Override
    public int getMinV() {
        return 0;
    }
    
    @Override
    public String getUnlocalizedName() {
        return "minioncommand.vampirism.defendlord";
    }
    
    @Override
    public void onActivated() {
        this.minionEntity.field_70715_bh.func_75776_a(this.aiPrio, (EntityAIBase)this.defend);
    }
    
    @Override
    public void onDeactivated() {
        this.minionEntity.field_70715_bh.func_85156_a((EntityAIBase)this.defend);
    }
}
