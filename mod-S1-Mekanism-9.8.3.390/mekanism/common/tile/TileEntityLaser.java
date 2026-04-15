// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.util.InventoryUtils;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.RayTraceResult;
import mekanism.common.Mekanism;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.LaserManager;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.config.MekanismConfig;
import mekanism.api.Coord4D;
import mekanism.common.tile.prefab.TileEntityEffectsBlock;

public class TileEntityLaser extends TileEntityEffectsBlock
{
    public Coord4D digging;
    public double diggingProgress;
    
    public TileEntityLaser() {
        super("machine.laser", "Laser", MekanismConfig.current().storage.laser.val());
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(0, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.field_145850_b.field_72995_K) {
            if (this.isActive) {
                final RayTraceResult mop = LaserManager.fireLaserClient(this, this.facing, MekanismConfig.current().usage.laser.val(), this.field_145850_b);
                final Coord4D hitCoord = (mop == null) ? null : new Coord4D(mop, this.field_145850_b);
                if (hitCoord == null || !hitCoord.equals(this.digging)) {
                    this.digging = hitCoord;
                    this.diggingProgress = 0.0;
                }
                if (hitCoord != null) {
                    final IBlockState blockHit = hitCoord.getBlockState((IBlockAccess)this.field_145850_b);
                    final TileEntity tileHit = hitCoord.getTileEntity((IBlockAccess)this.field_145850_b);
                    final float hardness = blockHit.func_185887_b(this.field_145850_b, hitCoord.getPos());
                    if (hardness >= 0.0f && (!LaserManager.isReceptor(tileHit, mop.field_178784_b) || LaserManager.getReceptor(tileHit, mop.field_178784_b).canLasersDig())) {
                        this.diggingProgress += MekanismConfig.current().usage.laser.val();
                        if (this.diggingProgress < hardness * MekanismConfig.current().general.laserEnergyNeededPerHardness.val()) {
                            Mekanism.proxy.addHitEffects(hitCoord, mop);
                        }
                    }
                }
            }
        }
        else if (this.getEnergy() >= MekanismConfig.current().usage.laser.val()) {
            this.setActive(true);
            final LaserManager.LaserInfo info = LaserManager.fireLaser(this, this.facing, MekanismConfig.current().usage.laser.val(), this.field_145850_b);
            final Coord4D hitCoord = (info.movingPos == null) ? null : new Coord4D(info.movingPos, this.field_145850_b);
            if (hitCoord == null || !hitCoord.equals(this.digging)) {
                this.digging = hitCoord;
                this.diggingProgress = 0.0;
            }
            if (hitCoord != null) {
                final IBlockState blockHit = hitCoord.getBlockState((IBlockAccess)this.field_145850_b);
                final TileEntity tileHit = hitCoord.getTileEntity((IBlockAccess)this.field_145850_b);
                final float hardness = blockHit.func_185887_b(this.field_145850_b, hitCoord.getPos());
                if (hardness >= 0.0f && (!LaserManager.isReceptor(tileHit, info.movingPos.field_178784_b) || LaserManager.getReceptor(tileHit, info.movingPos.field_178784_b).canLasersDig())) {
                    this.diggingProgress += MekanismConfig.current().usage.laser.val();
                    if (this.diggingProgress >= hardness * MekanismConfig.current().general.laserEnergyNeededPerHardness.val()) {
                        LaserManager.breakBlock(hitCoord, true, this.field_145850_b, this.field_174879_c);
                        this.diggingProgress = 0.0;
                    }
                }
            }
            this.setEnergy(this.getEnergy() - MekanismConfig.current().usage.laser.val());
        }
        else {
            this.setActive(false);
            this.diggingProgress = 0.0;
        }
    }
    
    @Override
    public boolean sideIsConsumer(final EnumFacing side) {
        return side == this.facing.func_176734_d();
    }
    
    @Override
    public boolean renderUpdate() {
        return false;
    }
    
    @Override
    public boolean lightUpdate() {
        return false;
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return InventoryUtils.EMPTY;
    }
    
    @Override
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.isCapabilityDisabled(capability, side);
    }
}
