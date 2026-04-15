// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;

public class Coord4D
{
    public int x;
    public int y;
    public int z;
    public int dimensionId;
    
    public Coord4D(final Entity entity) {
        this.x = (int)entity.field_70165_t;
        this.y = (int)entity.field_70163_u;
        this.z = (int)entity.field_70161_v;
        this.dimensionId = entity.field_70170_p.field_73011_w.getDimension();
    }
    
    public Coord4D(final double x, final double y, final double z, final int dimension) {
        this.x = MathHelper.func_76128_c(x);
        this.y = MathHelper.func_76128_c(y);
        this.z = MathHelper.func_76128_c(z);
        this.dimensionId = dimension;
    }
    
    public Coord4D(final BlockPos pos, final World world) {
        this(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), world.field_73011_w.getDimension());
    }
    
    public Coord4D(final RayTraceResult mop, final World world) {
        this(mop.func_178782_a(), world);
    }
    
    public static Coord4D get(final TileEntity tileEntity) {
        return new Coord4D(tileEntity.func_174877_v(), tileEntity.func_145831_w());
    }
    
    public static Coord4D read(final NBTTagCompound tag) {
        return new Coord4D(tag.func_74762_e("x"), tag.func_74762_e("y"), tag.func_74762_e("z"), tag.func_74762_e("id"));
    }
    
    public static Coord4D read(final ByteBuf dataStream) {
        return new Coord4D(dataStream.readInt(), dataStream.readInt(), dataStream.readInt(), dataStream.readInt());
    }
    
    public IBlockState getBlockState(final IBlockAccess world) {
        return world.func_180495_p(this.getPos());
    }
    
    public int getBlockMeta(final IBlockAccess world) {
        final IBlockState state = this.getBlockState(world);
        return (state == null) ? 0 : state.func_177230_c().func_176201_c(state);
    }
    
    public BlockPos getPos() {
        return new BlockPos(this.x, this.y, this.z);
    }
    
    public TileEntity getTileEntity(final IBlockAccess world) {
        if (world instanceof World && !this.exists((World)world)) {
            return null;
        }
        return world.func_175625_s(this.getPos());
    }
    
    public Block getBlock(final IBlockAccess world) {
        if (world instanceof World && !this.exists((World)world)) {
            return null;
        }
        return this.getBlockState(world).func_177230_c();
    }
    
    public NBTTagCompound write(final NBTTagCompound nbtTags) {
        nbtTags.func_74768_a("x", this.x);
        nbtTags.func_74768_a("y", this.y);
        nbtTags.func_74768_a("z", this.z);
        nbtTags.func_74768_a("dimensionId", this.dimensionId);
        return nbtTags;
    }
    
    public void write(final TileNetworkList data) {
        data.add((Object)this.x);
        data.add((Object)this.y);
        data.add((Object)this.z);
        data.add((Object)this.dimensionId);
    }
    
    @Deprecated
    public void write(final ArrayList<Object> data) {
        data.add(this.x);
        data.add(this.y);
        data.add(this.z);
        data.add(this.dimensionId);
    }
    
    public void write(final ByteBuf dataStream) {
        dataStream.writeInt(this.x);
        dataStream.writeInt(this.y);
        dataStream.writeInt(this.z);
        dataStream.writeInt(this.dimensionId);
    }
    
    public Coord4D translate(final int x, final int y, final int z) {
        return new Coord4D(this.x + x, this.y + y, this.z + z, this.dimensionId);
    }
    
    public Coord4D translate(final Coord4D coord) {
        return this.translate(coord.x, coord.y, coord.z);
    }
    
    public Coord4D offset(final EnumFacing side) {
        return this.offset(side, 1);
    }
    
    public Coord4D offset(final EnumFacing side, final int amount) {
        if (side == null || amount == 0) {
            return this;
        }
        return new Coord4D(this.x + side.func_82601_c() * amount, this.y + side.func_96559_d() * amount, this.z + side.func_82599_e() * amount, this.dimensionId);
    }
    
    public ItemStack getStack(final IBlockAccess world) {
        final IBlockState state = this.getBlockState(world);
        if (state == null || state.func_177230_c().isAir(state, world, (BlockPos)null)) {
            return ItemStack.field_190927_a;
        }
        return new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state));
    }
    
    public Coord4D difference(final Coord4D other) {
        return new Coord4D(this.x - other.x, this.y - other.y, this.z - other.z, this.dimensionId);
    }
    
    public EnumFacing sideDifference(final Coord4D other) {
        final Coord4D diff = this.difference(other);
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            if (side.func_82601_c() == diff.x && side.func_96559_d() == diff.y && side.func_82599_e() == diff.z) {
                return side;
            }
        }
        return null;
    }
    
    public int distanceTo(final Coord4D obj) {
        final int subX = this.x - obj.x;
        final int subY = this.y - obj.y;
        final int subZ = this.z - obj.z;
        return (int)MathHelper.func_76129_c((float)(subX * subX + subY * subY + subZ * subZ));
    }
    
    public boolean sideVisible(final EnumFacing side, final IBlockAccess world) {
        return world.func_175623_d(this.step(side).getPos());
    }
    
    public NetworkRegistry.TargetPoint getTargetPoint(final double range) {
        return new NetworkRegistry.TargetPoint(this.dimensionId, (double)this.x, (double)this.y, (double)this.z, range);
    }
    
    public Coord4D step(final EnumFacing side) {
        return this.translate(side.func_82601_c(), side.func_96559_d(), side.func_82599_e());
    }
    
    public boolean exists(final World world) {
        return world.func_175667_e(new BlockPos(this.x, this.y, this.z));
    }
    
    public Chunk getChunk(final World world) {
        return world.func_175726_f(this.getPos());
    }
    
    public Chunk3D getChunk3D() {
        return new Chunk3D(this);
    }
    
    public boolean isAirBlock(final IBlockAccess world) {
        return world.func_175623_d(this.getPos());
    }
    
    public boolean isReplaceable(final World world) {
        return this.getBlock((IBlockAccess)world).func_176200_f((IBlockAccess)world, this.getPos());
    }
    
    public AxisAlignedBB getBoundingBox() {
        return new AxisAlignedBB((double)this.x, (double)this.y, (double)this.z, (double)(this.x + 1), (double)(this.y + 1), (double)(this.z + 1));
    }
    
    public Coord4D clone() {
        return new Coord4D(this.x, this.y, this.z, this.dimensionId);
    }
    
    @Override
    public String toString() {
        return "[Coord4D: " + this.x + ", " + this.y + ", " + this.z + ", dim=" + this.dimensionId + "]";
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof Coord4D && ((Coord4D)obj).x == this.x && ((Coord4D)obj).y == this.y && ((Coord4D)obj).z == this.z && ((Coord4D)obj).dimensionId == this.dimensionId;
    }
    
    @Override
    public int hashCode() {
        int code = 1;
        code = 31 * code + this.x;
        code = 31 * code + this.y;
        code = 31 * code + this.z;
        code = 31 * code + this.dimensionId;
        return code;
    }
}
