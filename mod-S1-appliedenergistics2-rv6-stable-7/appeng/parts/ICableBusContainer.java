// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts;

import appeng.client.render.cablebus.CableBusRenderState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import appeng.api.util.AEColor;
import appeng.api.parts.SelectedPart;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;

public interface ICableBusContainer
{
    int isProvidingStrongPower(final EnumFacing p0);
    
    int isProvidingWeakPower(final EnumFacing p0);
    
    boolean canConnectRedstone(final EnumSet<EnumFacing> p0);
    
    void onEntityCollision(final Entity p0);
    
    boolean activate(final EntityPlayer p0, final EnumHand p1, final Vec3d p2);
    
    boolean clicked(final EntityPlayer p0, final EnumHand p1, final Vec3d p2);
    
    void onNeighborChanged(final IBlockAccess p0, final BlockPos p1, final BlockPos p2);
    
    boolean isSolidOnSide(final EnumFacing p0);
    
    boolean isEmpty();
    
    SelectedPart selectPart(final Vec3d p0);
    
    boolean recolourBlock(final EnumFacing p0, final AEColor p1, final EntityPlayer p2);
    
    boolean isLadder(final EntityLivingBase p0);
    
    @SideOnly(Side.CLIENT)
    void randomDisplayTick(final World p0, final BlockPos p1, final Random p2);
    
    int getLightValue();
    
    CableBusRenderState getRenderState();
}
