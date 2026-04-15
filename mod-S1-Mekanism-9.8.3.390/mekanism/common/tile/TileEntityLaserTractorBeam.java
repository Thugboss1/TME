// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.util.InventoryUtils;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.api.TileNetworkList;
import javax.annotation.Nonnull;
import java.util.Iterator;
import net.minecraft.block.Block;
import mekanism.common.util.StackUtils;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.RayTraceResult;
import mekanism.common.Mekanism;
import mekanism.common.config.MekanismConfig;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.LaserManager;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.tile.component.TileComponentSecurity;
import mekanism.api.Coord4D;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.security.ISecurityTile;
import mekanism.api.lasers.ILaserReceptor;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

public class TileEntityLaserTractorBeam extends TileEntityContainerBlock implements ILaserReceptor, ISecurityTile, IComparatorSupport
{
    public static final double MAX_ENERGY = 5.0E9;
    public static int[] availableSlotIDs;
    public double collectedEnergy;
    public double lastFired;
    public boolean on;
    public Coord4D digging;
    public double diggingProgress;
    public TileComponentSecurity securityComponent;
    
    public TileEntityLaserTractorBeam() {
        super("LaserTractorBeam");
        this.collectedEnergy = 0.0;
        this.lastFired = 0.0;
        this.on = false;
        this.securityComponent = new TileComponentSecurity(this);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(27, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void receiveLaserEnergy(final double energy, final EnumFacing side) {
        this.setEnergy(this.getEnergy() + energy);
    }
    
    @Override
    public boolean canLasersDig() {
        return false;
    }
    
    @Override
    public void onUpdate() {
        if (this.field_145850_b.field_72995_K) {
            if (this.on) {
                final RayTraceResult mop = LaserManager.fireLaserClient(this, this.facing, this.lastFired, this.field_145850_b);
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
                        this.diggingProgress += this.lastFired;
                        if (this.diggingProgress < hardness * MekanismConfig.current().general.laserEnergyNeededPerHardness.val()) {
                            Mekanism.proxy.addHitEffects(hitCoord, mop);
                        }
                    }
                }
            }
        }
        else if (this.collectedEnergy > 0.0) {
            final double firing = this.collectedEnergy;
            if (!this.on || firing != this.lastFired) {
                this.on = true;
                this.lastFired = firing;
                Mekanism.packetHandler.sendUpdatePacket(this);
            }
            final LaserManager.LaserInfo info = LaserManager.fireLaser(this, this.facing, firing, this.field_145850_b);
            final Coord4D hitCoord2 = (info.movingPos == null) ? null : new Coord4D(info.movingPos, this.field_145850_b);
            if (hitCoord2 == null || !hitCoord2.equals(this.digging)) {
                this.digging = hitCoord2;
                this.diggingProgress = 0.0;
            }
            if (hitCoord2 != null) {
                final IBlockState blockHit2 = hitCoord2.getBlockState((IBlockAccess)this.field_145850_b);
                final TileEntity tileHit2 = hitCoord2.getTileEntity((IBlockAccess)this.field_145850_b);
                final float hardness2 = blockHit2.func_185887_b(this.field_145850_b, hitCoord2.getPos());
                if (hardness2 >= 0.0f && (!LaserManager.isReceptor(tileHit2, info.movingPos.field_178784_b) || LaserManager.getReceptor(tileHit2, info.movingPos.field_178784_b).canLasersDig())) {
                    this.diggingProgress += firing;
                    if (this.diggingProgress >= hardness2 * MekanismConfig.current().general.laserEnergyNeededPerHardness.val()) {
                        final List<ItemStack> drops = LaserManager.breakBlock(hitCoord2, false, this.field_145850_b, this.field_174879_c);
                        if (drops != null) {
                            this.receiveDrops(drops);
                        }
                        this.diggingProgress = 0.0;
                    }
                }
            }
            this.setEnergy(this.getEnergy() - firing);
        }
        else if (this.on) {
            this.on = false;
            this.diggingProgress = 0.0;
            Mekanism.packetHandler.sendUpdatePacket(this);
        }
    }
    
    public double getEnergy() {
        return this.collectedEnergy;
    }
    
    public void setEnergy(final double energy) {
        this.collectedEnergy = Math.max(0.0, Math.min(energy, 5.0E9));
    }
    
    public void receiveDrops(final List<ItemStack> drops) {
    Label_0007:
        for (final ItemStack drop : drops) {
            for (int i = 0; i < this.inventory.size(); ++i) {
                if (((ItemStack)this.inventory.get(i)).func_190926_b()) {
                    this.inventory.set(i, (Object)drop);
                    continue Label_0007;
                }
                final ItemStack slot = (ItemStack)this.inventory.get(i);
                if (StackUtils.equalsWildcardWithNBT(slot, drop)) {
                    final int change = Math.min(drop.func_190916_E(), slot.func_77976_d() - slot.func_190916_E());
                    slot.func_190917_f(change);
                    drop.func_190918_g(change);
                    if (drop.func_190916_E() <= 0) {
                        continue Label_0007;
                    }
                }
            }
            Block.func_180635_a(this.field_145850_b, this.field_174879_c, drop);
        }
    }
    
    @Override
    public boolean func_180462_a(final int i, @Nonnull final ItemStack itemStack, @Nonnull final EnumFacing side) {
        return false;
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return TileEntityLaserTractorBeam.availableSlotIDs;
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.on);
        data.add((Object)this.collectedEnergy);
        data.add((Object)this.lastFired);
        return data;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.on = dataStream.readBoolean();
            this.collectedEnergy = dataStream.readDouble();
            this.lastFired = dataStream.readDouble();
        }
    }
    
    @Override
    public TileComponentSecurity getSecurity() {
        return this.securityComponent;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == Capabilities.LASER_RECEPTOR_CAPABILITY || super.hasCapability(capability, side);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability == Capabilities.LASER_RECEPTOR_CAPABILITY) {
            return (T)Capabilities.LASER_RECEPTOR_CAPABILITY.cast((Object)this);
        }
        return super.getCapability(capability, side);
    }
    
    @Override
    public int getRedstoneLevel() {
        return Container.func_94526_b((IInventory)this);
    }
    
    static {
        TileEntityLaserTractorBeam.availableSlotIDs = InventoryUtils.getIntRange(0, 26);
    }
}
