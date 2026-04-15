// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts;

import appeng.client.render.cablebus.CableBusRenderState;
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

public class NullCableBusContainer implements ICableBusContainer
{
    @Override
    public int isProvidingStrongPower(final EnumFacing opposite) {
        return 0;
    }
    
    @Override
    public int isProvidingWeakPower(final EnumFacing opposite) {
        return 0;
    }
    
    @Override
    public boolean canConnectRedstone(final EnumSet<EnumFacing> of) {
        return false;
    }
    
    @Override
    public void onEntityCollision(final Entity e) {
    }
    
    @Override
    public boolean activate(final EntityPlayer player, final EnumHand hand, final Vec3d vecFromPool) {
        return false;
    }
    
    @Override
    public void onNeighborChanged(final IBlockAccess w, final BlockPos pos, final BlockPos neighbor) {
    }
    
    @Override
    public boolean isSolidOnSide(final EnumFacing side) {
        return false;
    }
    
    @Override
    public boolean isEmpty() {
        return true;
    }
    
    @Override
    public SelectedPart selectPart(final Vec3d v3) {
        return new SelectedPart();
    }
    
    @Override
    public boolean recolourBlock(final EnumFacing side, final AEColor colour, final EntityPlayer who) {
        return false;
    }
    
    @Override
    public boolean isLadder(final EntityLivingBase entity) {
        return false;
    }
    
    @Override
    public void randomDisplayTick(final World world, final BlockPos pos, final Random r) {
    }
    
    @Override
    public int getLightValue() {
        return 0;
    }
    
    @Override
    public CableBusRenderState getRenderState() {
        return new CableBusRenderState();
    }
    
    @Override
    public boolean clicked(final EntityPlayer player, final EnumHand hand, final Vec3d hitVec) {
        return false;
    }
}
