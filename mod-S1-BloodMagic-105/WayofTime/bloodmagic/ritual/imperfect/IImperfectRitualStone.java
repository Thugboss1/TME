// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.imperfect;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IImperfectRitualStone
{
    boolean performRitual(final World p0, final BlockPos p1, final ImperfectRitual p2, final EntityPlayer p3);
    
    World getRitualWorld();
    
    BlockPos getRitualPos();
}
