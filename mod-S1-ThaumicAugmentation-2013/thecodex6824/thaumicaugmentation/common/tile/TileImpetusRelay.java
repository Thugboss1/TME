// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import thecodex6824.thaumicaugmentation.api.impetus.node.CapabilityImpetusNode;
import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import net.minecraft.util.math.BlockPos;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import thecodex6824.thaumicaugmentation.api.impetus.node.NodeHelper;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import thecodex6824.thaumicaugmentation.api.block.property.IDirectionalBlock;
import net.minecraft.util.math.Vec3d;
import thecodex6824.thaumicaugmentation.api.impetus.node.prefab.ImpetusNode;
import thecodex6824.thaumicaugmentation.common.tile.trait.IBreakCallback;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileImpetusRelay extends TileEntity implements ITickable, IBreakCallback
{
    protected ImpetusNode node;
    protected int ticks;
    
    public TileImpetusRelay() {
        this.node = new ImpetusNode(3, 3) {
            @Override
            public Vec3d getBeamEndpoint() {
                final Vec3d position = new Vec3d((double)TileImpetusRelay.this.field_174879_c.func_177958_n(), (double)TileImpetusRelay.this.field_174879_c.func_177956_o(), (double)TileImpetusRelay.this.field_174879_c.func_177952_p());
                final IBlockState state = TileImpetusRelay.this.field_145850_b.func_180495_p(TileImpetusRelay.this.field_174879_c);
                if (!state.func_177227_a().contains(IDirectionalBlock.DIRECTION)) {
                    return position.func_72441_c(0.5, 0.4375, 0.5);
                }
                switch ((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION)) {
                    case DOWN: {
                        return position.func_72441_c(0.5, 0.5625, 0.5);
                    }
                    case EAST: {
                        return position.func_72441_c(0.4375, 0.5, 0.5);
                    }
                    case NORTH: {
                        return position.func_72441_c(0.5, 0.5, 0.5625);
                    }
                    case SOUTH: {
                        return position.func_72441_c(0.5, 0.5, 0.4375);
                    }
                    case WEST: {
                        return position.func_72441_c(0.5625, 0.5, 0.5);
                    }
                    default: {
                        return position.func_72441_c(0.5, 0.4375, 0.5);
                    }
                }
            }
        };
        this.ticks = ThreadLocalRandom.current().nextInt(20);
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && this.ticks++ % 20 == 0) {
            NodeHelper.validateOutputs(this.field_145850_b, this.node);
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
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        tag.func_74782_a("node", (NBTBase)this.node.serializeNBT());
        return super.func_189515_b(tag);
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.node.deserializeNBT(nbt.func_74775_l("node"));
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = super.func_189517_E_();
        tag.func_74782_a("node", (NBTBase)this.node.serializeNBT());
        return tag;
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        super.handleUpdateTag(tag);
        this.node.init(this.field_145850_b);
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
