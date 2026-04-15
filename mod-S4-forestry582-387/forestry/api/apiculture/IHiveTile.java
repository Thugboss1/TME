// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IHiveTile
{
    void calmBees();
    
    boolean isAngry();
    
    void onAttack(final World p0, final BlockPos p1, final EntityPlayer p2);
    
    void onBroken(final World p0, final BlockPos p1, final EntityPlayer p2, final boolean p3);
}
