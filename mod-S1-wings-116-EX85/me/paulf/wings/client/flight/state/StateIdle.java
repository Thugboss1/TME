// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client.flight.state;

import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import me.paulf.wings.server.flight.Flight;
import me.paulf.wings.client.flight.Animator;

public final class StateIdle extends State
{
    public StateIdle() {
        super(Animator::beginIdle);
    }
    
    @Override
    protected State createIdle() {
        return this;
    }
    
    @Override
    protected State getDescent(final Flight flight, final EntityPlayer player, final ItemStack wings) {
        final BlockPos below = new BlockPos(player.field_70165_t, player.field_70163_u - 0.25, player.field_70161_v);
        if (player.field_70170_p.func_175623_d(below) && player.field_70170_p.func_175623_d(below.func_177977_b())) {
            return super.getDescent(flight, player, wings);
        }
        return this.createIdle();
    }
}
