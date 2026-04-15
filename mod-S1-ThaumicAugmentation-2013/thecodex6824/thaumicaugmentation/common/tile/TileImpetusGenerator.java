// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import net.minecraftforge.energy.EnergyStorage;
import thecodex6824.thaumicaugmentation.api.impetus.node.CapabilityImpetusNode;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.network.NetworkManager;
import javax.annotation.Nullable;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.api.aspects.Aspect;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import thecodex6824.thaumicaugmentation.api.impetus.node.ConsumeResult;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;
import java.util.Map;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import java.util.Deque;
import java.util.Collection;
import thecodex6824.thaumicaugmentation.api.impetus.node.NodeHelper;
import thecodex6824.thaumicaugmentation.api.block.property.IEnabledBlock;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import thecodex6824.thaumicaugmentation.api.block.property.IDirectionalBlock;
import net.minecraft.util.math.Vec3d;
import thecodex6824.thaumicaugmentation.api.impetus.node.prefab.SimpleImpetusConsumer;
import thecodex6824.thaumicaugmentation.common.tile.trait.IBreakCallback;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileImpetusGenerator extends TileEntity implements ITickable, IBreakCallback
{
    protected SimpleImpetusConsumer node;
    protected CustomEnergyStorage forgeEnergy;
    protected int ticks;
    
    public TileImpetusGenerator() {
        this.node = new SimpleImpetusConsumer(1, 0) {
            @Override
            public Vec3d getBeamEndpoint() {
                final Vec3d position = new Vec3d((double)TileImpetusGenerator.this.field_174879_c.func_177958_n(), (double)TileImpetusGenerator.this.field_174879_c.func_177956_o(), (double)TileImpetusGenerator.this.field_174879_c.func_177952_p());
                final IBlockState state = TileImpetusGenerator.this.field_145850_b.func_180495_p(TileImpetusGenerator.this.field_174879_c);
                if (!state.func_177227_a().contains(IDirectionalBlock.DIRECTION)) {
                    return position.func_72441_c(0.5, 0.4375, 0.5);
                }
                switch ((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)) {
                    case DOWN: {
                        return position.func_72441_c(0.5, 0.9, 0.5);
                    }
                    case EAST: {
                        return position.func_72441_c(0.1, 0.5, 0.5);
                    }
                    case NORTH: {
                        return position.func_72441_c(0.5, 0.5, 0.9);
                    }
                    case SOUTH: {
                        return position.func_72441_c(0.5, 0.5, 0.1);
                    }
                    case WEST: {
                        return position.func_72441_c(0.9, 0.5, 0.5);
                    }
                    default: {
                        return position.func_72441_c(0.5, 0.1, 0.5);
                    }
                }
            }
        };
        this.forgeEnergy = new CustomEnergyStorage(3000, 1500, 30, 0);
        this.ticks = ThreadLocalRandom.current().nextInt(20);
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && this.ticks++ % 10 == 0) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            if ((boolean)state.func_177229_b((IProperty)IEnabledBlock.ENABLED) && this.forgeEnergy.getEnergyStored() < this.forgeEnergy.getMaxEnergyStored() - 1500) {
                final ConsumeResult result = this.node.consume(1L, false);
                if (result.energyConsumed == 1L) {
                    this.forgeEnergy.receiveEnergy(1500, false);
                    this.func_70296_d();
                    this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 6);
                    this.field_145850_b.func_175641_c(this.field_174879_c, this.func_145838_q(), 1, 0);
                    NodeHelper.syncAllImpetusTransactions(result.paths.keySet());
                    for (final Map.Entry<Deque<IImpetusNode>, Long> entry : result.paths.entrySet()) {
                        NodeHelper.damageEntitiesFromTransaction(entry.getKey(), entry.getValue());
                    }
                }
            }
        }
        if (!this.field_145850_b.field_72995_K) {
            final EnumFacing facing = (EnumFacing)this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)IDirectionalBlock.DIRECTION);
            final TileEntity neighbor = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(facing));
            if (neighbor != null) {
                final IEnergyStorage other = (IEnergyStorage)neighbor.getCapability(CapabilityEnergy.ENERGY, facing.func_176734_d());
                if (other != null && other.canReceive()) {
                    int extract = Math.min(this.forgeEnergy.getEnergyStored(), 50);
                    extract = other.receiveEnergy(extract, false);
                    if (extract > 0) {
                        this.forgeEnergy.extractEnergy(extract, false);
                        this.func_70296_d();
                        this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 6);
                        this.field_145850_b.func_175641_c(this.field_174879_c, this.func_145838_q(), 1, 0);
                    }
                }
            }
        }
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
    
    public boolean func_145842_c(final int id, final int type) {
        ThaumicAugmentation.proxy.getRenderHelper().renderSpark(this.field_145850_b, this.field_174879_c.func_177958_n() + this.field_145850_b.field_73012_v.nextFloat(), this.field_174879_c.func_177956_o() + this.field_145850_b.field_73012_v.nextFloat(), this.field_174879_c.func_177952_p() + this.field_145850_b.field_73012_v.nextFloat(), 1.5f, Aspect.ELDRITCH.getColor(), false);
        return true;
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        tag.func_74782_a("node", (NBTBase)this.node.serializeNBT());
        tag.func_74768_a("energy", this.forgeEnergy.getEnergyStored());
        return super.func_189515_b(tag);
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.node.deserializeNBT(nbt.func_74775_l("node"));
        this.forgeEnergy.setEnergy(nbt.func_74762_e("energy"));
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = super.func_189517_E_();
        tag.func_74782_a("node", (NBTBase)this.node.serializeNBT());
        tag.func_74768_a("energy", this.forgeEnergy.getEnergyStored());
        return tag;
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        super.handleUpdateTag(tag);
        this.node.init(this.field_145850_b);
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74768_a("energy", this.forgeEnergy.getEnergyStored());
        return new SPacketUpdateTileEntity(this.field_174879_c, 1, compound);
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.forgeEnergy.setEnergy(pkt.func_148857_g().func_74762_e("energy"));
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityImpetusNode.IMPETUS_NODE || (capability == CapabilityEnergy.ENERGY && facing == this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)IDirectionalBlock.DIRECTION)) || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityImpetusNode.IMPETUS_NODE) {
            return (T)CapabilityImpetusNode.IMPETUS_NODE.cast((Object)this.node);
        }
        if (capability == CapabilityEnergy.ENERGY && facing == this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)IDirectionalBlock.DIRECTION)) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)this.forgeEnergy);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    protected static class CustomEnergyStorage extends EnergyStorage
    {
        public CustomEnergyStorage(final int capacity, final int in, final int out, final int initial) {
            super(capacity, in, out, initial);
        }
        
        public void setEnergy(final int newEnergy) {
            this.energy = newEnergy;
        }
    }
}
