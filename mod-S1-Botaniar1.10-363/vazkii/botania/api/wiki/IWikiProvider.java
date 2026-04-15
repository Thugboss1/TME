// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.wiki;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;

public interface IWikiProvider
{
    String getBlockName(final World p0, final RayTraceResult p1, final EntityPlayer p2);
    
    String getWikiURL(final World p0, final RayTraceResult p1, final EntityPlayer p2);
    
    String getWikiName(final World p0, final RayTraceResult p1, final EntityPlayer p2);
}
