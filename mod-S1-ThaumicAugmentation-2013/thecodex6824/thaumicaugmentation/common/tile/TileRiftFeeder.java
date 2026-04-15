// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import net.minecraft.network.NetworkManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import thecodex6824.thaumicaugmentation.common.network.PacketParticleEffect;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import thecodex6824.thaumicaugmentation.api.util.RiftHelper;
import thecodex6824.thaumicaugmentation.api.block.property.IEnabledBlock;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.ThaumcraftApiHelper;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IDirectionalBlock;
import javax.annotation.Nullable;
import net.minecraft.util.math.RayTraceResult;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.AxisAlignedBB;
import thaumcraft.common.entities.EntityFluxRift;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import java.util.concurrent.ThreadLocalRandom;
import thaumcraft.api.aspects.IEssentiaTransport;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileRiftFeeder extends TileEntity implements ITickable, IEssentiaTransport
{
    protected static final int MAX_ESSENTIA = 200;
    protected int storedEssentia;
    protected int ticks;
    
    public TileRiftFeeder() {
        this.ticks = ThreadLocalRandom.current().nextInt(20);
    }
    
    protected double getDistForFace(final EnumFacing face, final Entity entity) {
        return this.getDistForFace(face, entity.func_174791_d());
    }
    
    protected double getDistForFace(final EnumFacing face, final Vec3d vec) {
        if (face.func_176740_k() == EnumFacing.Axis.X) {
            return Math.abs(this.field_174879_c.func_177958_n() - vec.field_72450_a);
        }
        if (face.func_176740_k() == EnumFacing.Axis.Y) {
            return Math.abs(this.field_174879_c.func_177956_o() - vec.field_72448_b);
        }
        return Math.abs(this.field_174879_c.func_177952_p() - vec.field_72449_c);
    }
    
    @Nullable
    protected EntityFluxRift findClosestRift(final EnumFacing face) {
        final BlockPos pos1 = this.field_174879_c.func_177972_a(face).func_177963_a(1.0 - face.func_82601_c(), 1.0 - face.func_96559_d(), 1.0 - face.func_82599_e());
        final BlockPos pos2 = this.field_174879_c.func_177967_a(face, 12).func_177963_a(1.0 + face.func_82601_c(), 1.0 + face.func_96559_d(), 1.0 + face.func_82599_e());
        final List<EntityFluxRift> rifts = this.field_145850_b.func_72872_a((Class)EntityFluxRift.class, new AxisAlignedBB((double)(pos1.func_177958_n() - 1), (double)(pos1.func_177956_o() - 1), (double)(pos1.func_177952_p() - 1), (double)(pos2.func_177958_n() + 2), (double)(pos2.func_177956_o() + 2), (double)(pos2.func_177952_p() + 2)));
        if (!rifts.isEmpty()) {
            rifts.sort((rift1, rift2) -> Double.compare(this.getDistForFace(face, (Entity)rift1), this.getDistForFace(face, (Entity)rift2)));
            final RayTraceResult trace = this.field_145850_b.func_72933_a(new Vec3d((Vec3i)this.field_174879_c.func_177972_a(face)), new Vec3d((Vec3i)this.field_174879_c.func_177967_a(face, 10)));
            final EntityFluxRift chosenOne = rifts.get(0);
            if (trace == null || trace.field_72307_f == null || this.getDistForFace(face, (Entity)chosenOne) < this.getDistForFace(face, trace.field_72307_f)) {
                return chosenOne;
            }
        }
        return null;
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            for (final EnumFacing facing : EnumFacing.field_82609_l) {
                if (facing != state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)) {
                    final TileEntity tile = ThaumcraftApiHelper.getConnectableTile(this.field_145850_b, this.field_174879_c, facing);
                    if (tile != null) {
                        final IEssentiaTransport t = (IEssentiaTransport)tile;
                        if (t.canOutputTo(facing.func_176734_d()) && t.getEssentiaType(facing) == Aspect.FLUX && t.getEssentiaAmount(facing.func_176734_d()) > 0 && t.getSuctionAmount(facing.func_176734_d()) < this.getSuctionAmount(facing) && this.getSuctionAmount(facing) >= t.getMinimumSuction()) {
                            this.addEssentiaDirect(t.takeEssentia(Aspect.FLUX, 1, facing.func_176734_d()));
                        }
                    }
                }
            }
            if (++this.ticks % 5 == 0 && this.storedEssentia > 0 && (boolean)state.func_177229_b((IProperty)IEnabledBlock.ENABLED)) {
                final EntityFluxRift rift = this.findClosestRift((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION));
                if (rift != null && rift.getRiftSize() < 200 && !rift.getCollapse()) {
                    final int required = (int)Math.sqrt(rift.getRiftSize());
                    if (this.storedEssentia >= required) {
                        this.storedEssentia -= required;
                        rift.setRiftSize(rift.getRiftSize() + 1);
                        final Vec3d particlePos = RiftHelper.getRiftCenter(rift).func_72441_c(rift.field_70165_t, rift.field_70163_u, rift.field_70161_v);
                        TANetwork.INSTANCE.sendToAllAround((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.ESSENTIA_TRAIL, new double[] { this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p(), particlePos.field_72450_a, particlePos.field_72448_b, particlePos.field_72449_c, Aspect.FLUX.getColor() }), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, 48.0));
                        this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 2);
                        this.func_70296_d();
                    }
                }
            }
        }
        else if (++this.ticks % 20 == 0) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            final EntityFluxRift rift = this.findClosestRift((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION));
            if (rift != null && state.func_177227_a().contains(IDirectionalBlock.DIRECTION)) {
                final EnumFacing face = (EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION);
                final Vec3d ourPos = new Vec3d(this.field_174879_c.func_177958_n() + 0.5 + face.func_82601_c() * 0.5, this.field_174879_c.func_177956_o() + 0.5 + face.func_96559_d() * 0.5, this.field_174879_c.func_177952_p() + 0.5 + face.func_82599_e() * 0.5);
                final Vec3d sub = rift.func_174791_d().func_178788_d(ourPos);
                final Vec3d dir = sub.func_72432_b();
                final double speed = sub.func_72433_c() / 40.0;
                ThaumicAugmentation.proxy.getRenderHelper().renderParticleTrail(this.field_145850_b, ourPos.field_72450_a, ourPos.field_72448_b, ourPos.field_72449_c, dir.field_72450_a * speed, dir.field_72448_b * speed, dir.field_72449_c * speed, 0.35f, 0.0f, 0.35f);
            }
        }
    }
    
    protected void addEssentiaDirect(final int amount) {
        if (amount > 0) {
            this.storedEssentia += amount;
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 2);
            this.func_70296_d();
        }
    }
    
    public int addEssentia(final Aspect aspect, final int amount, final EnumFacing face) {
        final int taken = this.canInputFrom(face) ? Math.min(amount, 200 - this.storedEssentia) : 0;
        this.addEssentiaDirect(taken);
        return taken;
    }
    
    public boolean canInputFrom(final EnumFacing face) {
        return this.isConnectable(face);
    }
    
    public boolean canOutputTo(final EnumFacing face) {
        return false;
    }
    
    public int getEssentiaAmount(final EnumFacing face) {
        return this.isConnectable(face) ? this.storedEssentia : 0;
    }
    
    public Aspect getEssentiaType(final EnumFacing face) {
        return this.isConnectable(face) ? Aspect.FLUX : null;
    }
    
    public int getMinimumSuction() {
        return 0;
    }
    
    public int getSuctionAmount(final EnumFacing face) {
        if (this.isConnectable(face)) {
            return (this.storedEssentia < 200) ? 128 : 0;
        }
        return 0;
    }
    
    public Aspect getSuctionType(final EnumFacing face) {
        return Aspect.FLUX;
    }
    
    public boolean isConnectable(final EnumFacing face) {
        return this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)IDirectionalBlock.DIRECTION) != face;
    }
    
    public void setSuction(final Aspect aspect, final int suction) {
    }
    
    public int takeEssentia(final Aspect aspect, final int amount, final EnumFacing face) {
        return 0;
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("essentia", this.storedEssentia);
        return new SPacketUpdateTileEntity(this.field_174879_c, 1, tag);
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.storedEssentia = pkt.func_148857_g().func_74762_e("essentia");
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        compound.func_74768_a("essentia", this.storedEssentia);
        return super.func_189515_b(compound);
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.storedEssentia = compound.func_74762_e("essentia");
    }
}
