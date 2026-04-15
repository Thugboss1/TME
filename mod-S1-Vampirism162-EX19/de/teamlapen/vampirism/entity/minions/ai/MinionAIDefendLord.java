// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.minions.ai;

import de.teamlapen.vampirism.api.entity.minions.IMinionLord;
import de.teamlapen.vampirism.util.MinionHelper;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.api.entity.minions.IMinion;
import net.minecraft.entity.ai.EntityAITarget;

public class MinionAIDefendLord extends EntityAITarget
{
    protected IMinion minion;
    protected EntityLivingBase field_188509_g;
    protected int lastUpdate;
    
    public MinionAIDefendLord(final IMinion minion) {
        super(MinionHelper.entity(minion), false, false);
        this.lastUpdate = 0;
        this.minion = minion;
        this.func_75248_a(1);
    }
    
    public boolean func_75250_a() {
        if (this.field_75299_d.field_70173_aa < this.lastUpdate + 100) {
            return false;
        }
        final IMinionLord l = this.minion.getLord();
        if (l != null) {
            this.field_188509_g = l.getMinionTarget();
            return this.func_75296_a(this.field_188509_g, false);
        }
        return false;
    }
    
    public void func_75249_e() {
        this.field_75299_d.func_70624_b(this.field_188509_g);
        this.lastUpdate = this.field_75299_d.field_70173_aa;
        super.func_75249_e();
    }
}
