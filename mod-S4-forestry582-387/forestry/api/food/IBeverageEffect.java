// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.food;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public interface IBeverageEffect
{
    int getId();
    
    void doEffect(final World p0, final EntityPlayer p1);
    
    String getDescription();
}
