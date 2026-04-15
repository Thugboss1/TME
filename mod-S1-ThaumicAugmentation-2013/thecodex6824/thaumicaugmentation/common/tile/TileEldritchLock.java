// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import net.minecraft.network.NetworkManager;
import javax.annotation.Nullable;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import thecodex6824.thaumicaugmentation.api.block.property.IEldritchLockType;
import java.util.List;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import thecodex6824.thaumicaugmentation.common.network.PacketParticleEffect;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.util.math.Vec3d;
import java.util.ArrayList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IHorizontallyDirectionalBlock;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import java.util.concurrent.ThreadLocalRandom;
import thaumcraft.api.casters.IInteractWithCaster;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileEldritchLock extends TileEntity implements ITickable, IInteractWithCaster
{
    protected int ticks;
    protected int openTicks;
    
    public TileEldritchLock() {
        this.openTicks = Integer.MIN_VALUE;
        this.ticks = ThreadLocalRandom.current().nextInt(20);
    }
    
    public boolean isClosed() {
        return this.openTicks == Integer.MIN_VALUE;
    }
    
    public int getOpenTicks() {
        return this.openTicks;
    }
    
    public void open() {
        this.openTicks = 140;
        this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
    }
    
    protected void checkAndPlaceBarriers(final EnumFacing face) {
        final boolean xAxis = face.func_176740_k() == EnumFacing.Axis.X;
        final BlockPos.MutableBlockPos check = new BlockPos.MutableBlockPos();
        for (int c = -2; c < 3; ++c) {
            check.func_181079_c(this.field_174879_c.func_177958_n() + (xAxis ? 0 : c), 0, this.field_174879_c.func_177952_p() + (xAxis ? c : 0));
            for (int y = -2; y < 3; ++y) {
                check.func_185336_p(this.field_174879_c.func_177956_o() + y);
                final IBlockState state = this.field_145850_b.func_180495_p((BlockPos)check);
                if (state.func_177230_c().isAir(state, (IBlockAccess)this.field_145850_b, (BlockPos)check) && this.field_145850_b.func_175667_e((BlockPos)check)) {
                    this.field_145850_b.func_180501_a((BlockPos)check, TABlocks.RIFT_BARRIER.func_176223_P().func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)face), 3);
                    final TileEntity placed = this.field_145850_b.func_175625_s((BlockPos)check);
                    if (placed instanceof TileRiftBarrier) {
                        ((TileRiftBarrier)placed).setLock(this.field_174879_c);
                    }
                }
            }
        }
    }
    
    protected void destroyBarriers(final EnumFacing face) {
        final boolean xAxis = face.func_176740_k() == EnumFacing.Axis.X;
        final BlockPos.MutableBlockPos check = new BlockPos.MutableBlockPos();
        final ArrayList<Vec3d> particles = new ArrayList<Vec3d>();
        for (int c = -3; c < 4; ++c) {
            check.func_181079_c(this.field_174879_c.func_177958_n() + (xAxis ? 0 : c), 0, this.field_174879_c.func_177952_p() + (xAxis ? c : 0));
            for (int y = -3; y < 4; ++y) {
                check.func_185336_p(this.field_174879_c.func_177956_o() + y);
                if (this.field_145850_b.func_175667_e((BlockPos)check)) {
                    final IBlockState state = this.field_145850_b.func_180495_p((BlockPos)check);
                    if (Math.abs(c) <= 2 && Math.abs(y) <= 2 && state.func_177230_c() == TABlocks.RIFT_BARRIER) {
                        this.field_145850_b.func_175698_g((BlockPos)check);
                        particles.add(new Vec3d((double)check.func_177958_n(), (double)check.func_177956_o(), (double)check.func_177952_p()));
                    }
                    else if (state.func_177230_c() == BlocksTC.stoneAncientDoorway) {
                        this.field_145850_b.func_180501_a((BlockPos)check, BlocksTC.stoneEldritchTile.func_176223_P(), 2);
                    }
                }
            }
        }
        List<Vec3d> list = particles;
        if (list.size() * 3 > PacketParticleEffect.maxPacketData) {
            list = list.subList(0, PacketParticleEffect.maxPacketData / 3);
        }
        final double[] coords = new double[list.size() * 3];
        for (int i = 0; i < list.size(); ++i) {
            final Vec3d vec = list.get(i);
            coords[i * 3] = vec.field_72450_a;
            coords[i * 3 + 1] = vec.field_72448_b;
            coords[i * 3 + 2] = vec.field_72449_c;
        }
        TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.FLUX_BATCH, coords), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), 64.0));
    }
    
    protected boolean shouldPlayRetractSound() {
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        final IEldritchLockType.LockType type = (IEldritchLockType.LockType)(state.func_177227_a().contains(IEldritchLockType.LOCK_TYPE) ? state.func_177229_b((IProperty)IEldritchLockType.LOCK_TYPE) : IEldritchLockType.LockType.BOSS);
        switch (type) {
            case LABYRINTH: {
                return this.openTicks > 20 && this.openTicks % 20 == 0;
            }
            case PRISON: {
                return this.openTicks > 15 && (this.openTicks + 5) % 10 == 0;
            }
            case LIBRARY: {
                return this.openTicks > 15 && (this.openTicks + 5) % 10 == 0;
            }
            case BOSS: {
                return this.openTicks > 20 && this.openTicks % 5 == 0;
            }
            default: {
                return false;
            }
        }
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && this.ticks++ % 20 == 0 && (this.openTicks == Integer.MIN_VALUE || this.openTicks > 20)) {
            final EnumFacing dir = (EnumFacing)this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION);
            this.checkAndPlaceBarriers(dir);
        }
        if (this.openTicks != Integer.MIN_VALUE) {
            --this.openTicks;
            if (!this.field_145850_b.field_72995_K) {
                if (this.openTicks < 101 && this.shouldPlayRetractSound()) {
                    this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundsTC.grind, SoundCategory.BLOCKS, 1.0f, 0.9f);
                }
                else if (this.openTicks <= 0) {
                    final EnumFacing dir = (EnumFacing)this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION);
                    this.destroyBarriers(dir);
                    this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundsTC.ice, SoundCategory.BLOCKS, 1.0f, 1.0f);
                    TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.FLUX, new double[] { this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p() }), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), 64.0));
                    this.field_145850_b.func_175698_g(this.field_174879_c);
                }
            }
        }
    }
    
    public boolean onCasterRightClick(final World paramWorld, final ItemStack paramItemStack, final EntityPlayer paramEntityPlayer, final BlockPos paramBlockPos, final EnumFacing paramEnumFacing, final EnumHand paramEnumHand) {
        return true;
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    public double func_145833_n() {
        return 16384.0;
    }
    
    public AxisAlignedBB getRenderBoundingBox() {
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (state.func_177227_a().contains(IHorizontallyDirectionalBlock.DIRECTION)) {
            final EnumFacing face = (EnumFacing)state.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION);
            return new AxisAlignedBB(this.field_174879_c).func_72314_b((double)(Math.abs(face.func_82601_c()) * 2), 2.0, (double)(face.func_82599_e() * 2));
        }
        return super.getRenderBoundingBox();
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = super.func_189517_E_();
        tag.func_74768_a("openTicks", this.openTicks);
        return tag;
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("openTicks", this.openTicks);
        return new SPacketUpdateTileEntity(this.field_174879_c, 1, tag);
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.openTicks = pkt.func_148857_g().func_74762_e("openTicks");
        this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        compound.func_74768_a("openTicks", this.openTicks);
        return super.func_189515_b(compound);
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.openTicks = compound.func_74762_e("openTicks");
    }
}
