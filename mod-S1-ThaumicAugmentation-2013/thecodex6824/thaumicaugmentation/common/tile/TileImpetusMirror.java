// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import javax.annotation.Nullable;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.api.impetus.node.NodeHelper;
import thaumcraft.api.aura.AuraHelper;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.impetus.node.CapabilityImpetusNode;
import net.minecraftforge.common.DimensionManager;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Deque;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import thecodex6824.thaumicaugmentation.api.block.property.IDirectionalBlock;
import net.minecraft.util.math.Vec3d;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import thecodex6824.thaumicaugmentation.api.impetus.node.prefab.ImpetusNode;
import thecodex6824.thaumicaugmentation.common.tile.trait.IBreakCallback;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileImpetusMirror extends TileEntity implements ITickable, IBreakCallback
{
    protected ImpetusNode node;
    protected DimensionalBlockPos linked;
    protected int ticks;
    protected boolean needsSync;
    protected boolean open;
    protected long fluxProgress;
    
    public TileImpetusMirror() {
        this.node = new ImpetusNode(2, 2) {
            @Override
            public boolean canConnectNodeAsInput(final IImpetusNode toConnect) {
                return (this.getNumInputs() < this.getMaxInputs() - 1 && !toConnect.getLocation().equals(TileImpetusMirror.this.linked)) || (this.inputs.contains(TileImpetusMirror.this.linked) && !toConnect.getLocation().equals(TileImpetusMirror.this.linked));
            }
            
            @Override
            public boolean canConnectNodeAsOutput(final IImpetusNode toConnect) {
                return (this.getNumOutputs() < this.getMaxOutputs() - 1 && !toConnect.getLocation().equals(TileImpetusMirror.this.linked)) || (this.outputs.contains(TileImpetusMirror.this.linked) && !toConnect.getLocation().equals(TileImpetusMirror.this.linked));
            }
            
            @Override
            public boolean canRemoveNodeAsInput(final IImpetusNode toRemove) {
                return !toRemove.getLocation().equals(TileImpetusMirror.this.linked);
            }
            
            @Override
            public boolean canRemoveNodeAsOutput(final IImpetusNode toRemove) {
                return !toRemove.getLocation().equals(TileImpetusMirror.this.linked);
            }
            
            @Override
            public boolean shouldPhysicalBeamLinkTo(final IImpetusNode other) {
                return !other.getLocation().equals(TileImpetusMirror.this.linked);
            }
            
            @Override
            public boolean shouldEnforceBeamLimitsWith(final IImpetusNode other) {
                return !other.getLocation().equals(TileImpetusMirror.this.linked);
            }
            
            public void onConnected(final IImpetusNode other) {
                if (!TileImpetusMirror.this.field_145850_b.field_72995_K && !TileImpetusMirror.this.linked.isInvalid() && other.getLocation().equals(TileImpetusMirror.this.linked)) {
                    TileImpetusMirror.this.open = true;
                    TileImpetusMirror.this.needsSync = true;
                }
            }
            
            public void onDisconnected(final IImpetusNode other) {
                if (!TileImpetusMirror.this.field_145850_b.field_72995_K && !TileImpetusMirror.this.linked.isInvalid() && other.getLocation().equals(TileImpetusMirror.this.linked)) {
                    TileImpetusMirror.this.open = false;
                    TileImpetusMirror.this.needsSync = true;
                }
            }
            
            @Override
            public Vec3d getBeamEndpoint() {
                final Vec3d position = new Vec3d((double)TileImpetusMirror.this.field_174879_c.func_177958_n(), (double)TileImpetusMirror.this.field_174879_c.func_177956_o(), (double)TileImpetusMirror.this.field_174879_c.func_177952_p());
                final IBlockState state = TileImpetusMirror.this.field_145850_b.func_180495_p(TileImpetusMirror.this.field_174879_c);
                if (!state.func_177227_a().contains(IDirectionalBlock.DIRECTION)) {
                    return position.func_72441_c(0.5, 0.01875, 0.5);
                }
                switch ((EnumFacing)TileImpetusMirror.this.field_145850_b.func_180495_p(TileImpetusMirror.this.field_174879_c).func_177229_b((IProperty)IDirectionalBlock.DIRECTION)) {
                    case DOWN: {
                        return position.func_72441_c(0.5, 0.98125, 0.5);
                    }
                    case EAST: {
                        return position.func_72441_c(0.01875, 0.5, 0.5);
                    }
                    case NORTH: {
                        return position.func_72441_c(0.5, 0.5, 0.98125);
                    }
                    case SOUTH: {
                        return position.func_72441_c(0.5, 0.5, 0.01875);
                    }
                    case WEST: {
                        return position.func_72441_c(0.98125, 0.5, 0.5);
                    }
                    default: {
                        return position.func_72441_c(0.5, 0.01875, 0.5);
                    }
                }
            }
            
            @Override
            public long onTransaction(final Deque<IImpetusNode> path, long energy, final boolean simulate) {
                energy = Math.min(energy, 45L);
                final TileImpetusMirror this$0 = TileImpetusMirror.this;
                this$0.fluxProgress += energy;
                TileImpetusMirror.this.func_70296_d();
                return energy;
            }
        };
        this.linked = DimensionalBlockPos.INVALID;
        this.ticks = ThreadLocalRandom.current().nextInt(20);
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K) {
            if (this.ticks++ % 20 == 0) {
                if (!this.linked.isInvalid() && !this.node.getLocation().isInvalid() && this.node.getGraph().findNodeByPosition(this.linked) == null) {
                    final World targetWorld = (World)DimensionManager.getWorld(this.linked.getDimension());
                    if (targetWorld != null && targetWorld.func_175667_e(this.linked.getPos())) {
                        final TileEntity tile = targetWorld.func_175625_s(this.linked.getPos());
                        if (tile instanceof TileImpetusMirror) {
                            final IImpetusNode otherNode = (IImpetusNode)tile.getCapability((Capability)CapabilityImpetusNode.IMPETUS_NODE, (EnumFacing)null);
                            if (otherNode != null) {
                                final TileImpetusMirror otherMirror = (TileImpetusMirror)tile;
                                if (otherMirror.getLink().isInvalid() || !otherNode.getInputLocations().contains(otherMirror.getLink())) {
                                    otherMirror.setLink(this.node.getLocation());
                                    this.node.addInput(otherNode);
                                    this.node.addOutput(otherNode);
                                    this.func_70296_d();
                                    this.needsSync = true;
                                }
                            }
                        }
                    }
                }
                while (this.fluxProgress >= 1000L) {
                    AuraHelper.polluteAura(this.field_145850_b, this.field_174879_c, (float)(this.field_145850_b.field_73012_v.nextInt(3) + 1), true);
                    this.fluxProgress -= 1000L;
                    this.func_70296_d();
                }
            }
            if (this.needsSync) {
                NodeHelper.syncAddedImpetusNodeInput(this.node, this.linked);
                NodeHelper.syncAddedImpetusNodeOutput(this.node, this.linked);
                this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
                this.needsSync = false;
            }
            if (this.ticks % 20 == 0) {
                NodeHelper.validateOutputs(this.field_145850_b, this.node);
            }
        }
    }
    
    public void setLink(final DimensionalBlockPos linkTo) {
        if (!linkTo.equals(this.linked)) {
            boolean removed = false;
            final IImpetusNode link = this.node.getGraph().findNodeByPosition(this.linked);
            if (link != null) {
                removed = this.node.removeInput(link);
                removed |= this.node.removeOutput(link);
            }
            else {
                removed = this.node.removeInputLocation(this.linked);
                removed |= this.node.removeOutputLocation(this.linked);
            }
            if (removed && !this.field_145850_b.field_72995_K) {
                NodeHelper.syncRemovedImpetusNodeInput(this.node, this.linked);
                NodeHelper.syncRemovedImpetusNodeOutput(this.node, this.linked);
            }
            if (!linkTo.isInvalid()) {
                this.node.addInputLocation(linkTo);
                this.node.addOutputLocation(linkTo);
                this.linked = linkTo;
                this.func_70296_d();
                this.needsSync = true;
            }
        }
    }
    
    public DimensionalBlockPos getLink() {
        return this.linked;
    }
    
    public boolean shouldShowOpenMirror() {
        return this.open;
    }
    
    public void func_174878_a(final BlockPos posIn) {
        super.func_174878_a(posIn);
        if (this.field_145850_b != null) {
            this.node.setLocation(new DimensionalBlockPos(this.field_174879_c.func_185334_h(), this.field_145850_b.field_73011_w.getDimension()));
        }
    }
    
    public void func_145834_a(final World worldIn) {
        super.func_145834_a(worldIn);
        this.node.setLocation(new DimensionalBlockPos(this.field_174879_c.func_185334_h(), this.field_145850_b.field_73011_w.getDimension()));
    }
    
    public void onLoad() {
        this.node.init(this.field_145850_b);
        ThaumicAugmentation.proxy.registerRenderableImpetusNode(this.node);
    }
    
    public void onBlockBroken() {
        if (!this.field_145850_b.field_72995_K) {
            NodeHelper.syncDestroyedImpetusNode(this.node);
        }
        this.node.destroy();
        ThaumicAugmentation.proxy.deregisterRenderableImpetusNode(this.node);
    }
    
    public void onChunkUnload() {
        this.node.unload();
        ThaumicAugmentation.proxy.deregisterRenderableImpetusNode(this.node);
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        tag.func_74782_a("node", (NBTBase)this.node.serializeNBT());
        if (!this.linked.isInvalid()) {
            tag.func_74783_a("link", this.linked.toArray());
        }
        tag.func_74772_a("flux", this.fluxProgress);
        return super.func_189515_b(tag);
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.node.deserializeNBT(nbt.func_74775_l("node"));
        if (nbt.func_150297_b("link", 11)) {
            this.linked = new DimensionalBlockPos(nbt.func_74759_k("link"));
        }
        this.fluxProgress = nbt.func_74763_f("flux");
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = super.func_189517_E_();
        tag.func_74782_a("node", (NBTBase)this.node.serializeNBT());
        if (!this.linked.isInvalid()) {
            tag.func_74783_a("link", this.linked.toArray());
        }
        tag.func_74757_a("open", this.open);
        return tag;
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        super.handleUpdateTag(tag);
        this.open = tag.func_74767_n("open");
        this.node.init(this.field_145850_b);
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound tag = new NBTTagCompound();
        if (!this.linked.isInvalid()) {
            tag.func_74783_a("link", this.linked.toArray());
        }
        tag.func_74757_a("open", this.open);
        return new SPacketUpdateTileEntity(this.field_174879_c, 1, tag);
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity packet) {
        if (this.field_145850_b.field_72995_K) {
            if (packet.func_148857_g().func_150297_b("link", 11)) {
                this.linked = new DimensionalBlockPos(packet.func_148857_g().func_74759_k("link"));
                this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
            }
            this.open = packet.func_148857_g().func_74767_n("open");
        }
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityImpetusNode.IMPETUS_NODE || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityImpetusNode.IMPETUS_NODE) {
            return (T)CapabilityImpetusNode.IMPETUS_NODE.cast((Object)this.node);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
}
