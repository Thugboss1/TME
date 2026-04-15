// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.items;

import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public interface IArchitect
{
    RayTraceResult getArchitectMOP(final ItemStack p0, final World p1, final EntityLivingBase p2);
    
    boolean useBlockHighlight(final ItemStack p0);
    
    ArrayList<BlockPos> getArchitectBlocks(final ItemStack p0, final World p1, final BlockPos p2, final EnumFacing p3, final EntityPlayer p4);
    
    boolean showAxis(final ItemStack p0, final World p1, final EntityPlayer p2, final EnumFacing p3, final EnumAxis p4);
    
    public enum EnumAxis
    {
        X, 
        Y, 
        Z;
    }
}
