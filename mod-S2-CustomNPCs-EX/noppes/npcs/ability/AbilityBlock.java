// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ability;

import net.minecraft.entity.Entity;
import net.minecraft.world.WorldServer;
import noppes.npcs.api.event.NpcEvent;
import noppes.npcs.constants.EnumAbilityType;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.entity.EntityNPCInterface;

public class AbilityBlock extends AbstractAbility implements IAbilityDamaged
{
    public AbilityBlock(final EntityNPCInterface npc) {
        super(npc);
    }
    
    @Override
    public boolean canRun(final EntityLivingBase target) {
        return super.canRun(target);
    }
    
    @Override
    public boolean isType(final EnumAbilityType type) {
        return type == EnumAbilityType.ATTACKED;
    }
    
    @Override
    public void handleEvent(final NpcEvent.DamagedEvent event) {
        final WorldServer world = (WorldServer)this.npc.func_130014_f_();
        world.func_72960_a((Entity)this.npc, (byte)29);
        event.setCanceled(true);
        this.endAbility();
    }
}
