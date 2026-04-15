// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.minions.vampire;

import de.teamlapen.vampirism.entity.vampire.EntityVampireBase;
import de.teamlapen.vampirism.entity.ai.VampireAIFleeGarlic;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIFleeSun;
import net.minecraft.entity.ai.EntityAIBase;
import de.teamlapen.vampirism.entity.minions.ai.MinionAIFollowLord;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.entity.minions.IMinion;
import de.teamlapen.vampirism.entity.minions.commands.DefendLordCommand;
import net.minecraft.util.math.BlockPos;
import de.teamlapen.vampirism.VampirismMod;
import javax.annotation.Nullable;
import java.util.List;
import de.teamlapen.vampirism.api.entity.minions.IMinionLord;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
import de.teamlapen.vampirism.api.entity.minions.IMinionLordWithSaveable;
import de.teamlapen.vampirism.api.entity.minions.IMinionCommand;
import java.util.ArrayList;
import de.teamlapen.vampirism.api.entity.vampire.IVampireMinion;

public class EntityVampireMinionSaveable extends EntityVampireMinionBase implements IVampireMinion.Saveable
{
    private static final String TAG = "SVampireMinion";
    private final ArrayList<IMinionCommand> commands;
    protected IMinionLordWithSaveable lord;
    
    public EntityVampireMinionSaveable(final World world) {
        super(world);
        (this.commands = new ArrayList<IMinionCommand>()).add(this.getActiveCommand());
    }
    
    @Override
    public boolean func_70097_a(final DamageSource damageSource, final float value) {
        return !DamageSource.field_76368_d.equals(damageSource) && super.func_70097_a(damageSource, value);
    }
    
    @Override
    public ArrayList<IMinionCommand> getAvailableCommands(final IMinionLord lord) {
        return this.commands;
    }
    
    @Override
    public List<IMinionCommand> getAvailableRemoteCommands(final IMinionLord lord) {
        return null;
    }
    
    @Override
    public IMinionCommand getCommand(final int id) {
        if (id < this.commands.size()) {
            return this.commands.get(id);
        }
        return null;
    }
    
    @Nullable
    @Override
    public IMinionLord getLord() {
        return this.lord;
    }
    
    @Override
    public void setLord(final IMinionLord lord) {
        if (lord instanceof IMinionLordWithSaveable) {
            if (!lord.equals(this.lord)) {
                ((IMinionLordWithSaveable<EntityVampireMinionSaveable>)lord).getSaveableMinionHandler().registerMinion(this, true);
                this.lord = (IMinionLordWithSaveable<EntityVampireMinionSaveable>)lord;
            }
        }
        else {
            VampirismMod.log.w("SVampireMinion", "Cannot set lord %s since it is not a IMinionLordWithSaveable", lord);
        }
    }
    
    @Override
    public void func_70636_d() {
        if (!this.field_70170_p.field_72995_K) {
            if (this.lord != null) {
                if (!this.lord.isTheEntityAlive()) {
                    this.lord = null;
                    this.func_70097_a(DamageSource.field_76376_m, 1000.0f);
                }
            }
        }
        super.func_70636_d();
    }
    
    public void func_181015_d(final BlockPos blockPos) {
    }
    
    @Nonnull
    @Override
    protected IMinionCommand createDefaultCommand() {
        return new DefendLordCommand(0, this, 1);
    }
    
    @Override
    protected void func_184651_r() {
        super.func_184651_r();
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new MinionAIFollowLord(this, 1.0));
        this.field_70714_bg.func_75776_a(14, (EntityAIBase)new EntityAIFleeSun((EntityCreature)this, 0.8999999761581421));
        this.field_70714_bg.func_75776_a(14, (EntityAIBase)new VampireAIFleeGarlic(this, 0.8999999761581421, false));
    }
}
