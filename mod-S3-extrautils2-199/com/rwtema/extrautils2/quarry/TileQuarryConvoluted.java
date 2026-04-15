// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.quarry;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraftforge.common.util.INBTSerializable;
import com.rwtema.extrautils2.fairies.Fairy;
import com.rwtema.extrautils2.utils.helpers.BlockStates;
import net.minecraft.block.state.IBlockState;
import java.util.LinkedList;
import net.minecraft.world.IBlockAccess;
import java.util.Iterator;
import net.minecraft.util.math.MathHelper;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import java.util.Collection;
import java.util.TreeSet;
import com.google.common.collect.ComparisonChain;
import java.util.Comparator;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;
import gnu.trove.map.hash.TObjectIntHashMap;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import java.util.HashSet;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.itemhandler.XUTileItemStackHandler;
import net.minecraft.nbt.NBTTagLong;
import java.util.Set;
import net.minecraft.util.math.ChunkPos;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import net.minecraftforge.items.ItemStackHandler;
import com.rwtema.extrautils2.utils.PositionPool;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import com.rwtema.extrautils2.tile.XUTile;

public class TileQuarryConvoluted extends XUTile implements ITickable
{
    static final EnumFacing[][] sidePriority;
    final PositionPool pool;
    final Digger[] diggers;
    final Limits limits;
    int curLevel;
    boolean initialized;
    ItemStackHandler tools;
    NBTSerializable.NBTCollection<ChunkPos, Set<ChunkPos>, NBTTagLong> deadChunks;
    
    public TileQuarryConvoluted() {
        this.pool = new PositionPool();
        this.limits = this.registerNBT("limits", new Limits());
        this.curLevel = 0;
        this.tools = new XUTileItemStackHandler(9, (XUTile)this) {
            protected int getStackLimit(final int slot, final ItemStack stack) {
                return super.getStackLimit(slot, stack);
            }
        };
        this.deadChunks = this.registerNBT("captured_chunks", new NBTSerializable.NBTCollection<ChunkPos, Set<ChunkPos>, NBTTagLong>((Set<ChunkPos>)new HashSet<ChunkPos>(), chunkPos -> new NBTTagLong((long)chunkPos.field_77276_a << 32 | ((long)chunkPos.field_77275_b & 0xFFFFFFFFL)), nbtTagLong -> {
            final long c = nbtTagLong.func_150291_c();
            return new ChunkPos((int)(c >> 32), (int)c);
        }));
        this.diggers = new Digger[32];
        for (int i = 0; i < this.diggers.length; ++i) {
            this.diggers[i] = this.registerNBT("digger_i", new Digger(i));
        }
    }
    
    public Block getSludgeBlock() {
        return Blocks.field_150347_e;
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (this.limits.isBlank()) {
            this.limits.x_min = Math.min(this.field_174879_c.func_177958_n() + 1, this.field_174879_c.func_177958_n() + 96);
            this.limits.x_max = Math.max(this.field_174879_c.func_177958_n() + 1, this.field_174879_c.func_177958_n() + 96);
            this.limits.z_min = Math.min(this.field_174879_c.func_177952_p() + 1, this.field_174879_c.func_177952_p() + 96);
            this.limits.z_max = Math.max(this.field_174879_c.func_177952_p() + 1, this.field_174879_c.func_177952_p() + 96);
            this.limits.roof = this.field_174879_c.func_177956_o();
            for (final Digger digger : this.diggers) {
                digger.active.value = true;
                this.findGoodChunk(digger);
            }
        }
        if (!this.initialized) {
            for (final Digger digger : this.diggers) {
                digger.joinWorld(this.field_145850_b, new Vec3d((Vec3i)this.field_174879_c).func_72441_c(0.5, 0.5, 0.5));
            }
            this.initialized = true;
        }
        final long l = this.field_145850_b.func_82737_E() % 20L;
        if (l == 0L) {
            this.pool.clear();
        }
        for (int i = 0; i < 100; ++i) {
            for (final Digger digger2 : this.diggers) {
                if (digger2.active.value) {
                    if (digger2.atDestination()) {
                        if (this.dig(digger2)) {
                            digger2.digTime.value = 0;
                            this.findNextDest(digger2);
                            if (!digger2.dead) {
                                double curDist = digger2.target.func_177954_c(digger2.pos.x, digger2.pos.y, digger2.pos.z);
                                for (final Digger digger3 : this.diggers) {
                                    if (digger2.active.value) {
                                        final double curDistOther = digger3.target.func_177954_c(digger3.pos.x, digger3.pos.y, digger3.pos.z);
                                        final double newDist = digger2.target.func_177954_c(digger3.pos.x, digger3.pos.y, digger3.pos.z);
                                        final double newDistOther = digger3.target.func_177954_c(digger2.pos.x, digger2.pos.y, digger2.pos.z);
                                        if (newDist + newDistOther < curDist + curDistOther) {
                                            final BlockPos t = digger3.target.func_185334_h();
                                            digger3.target.func_189533_g((Vec3i)digger2.target);
                                            digger2.target.func_189533_g((Vec3i)t);
                                            curDist = digger2.target.func_177954_c(digger2.pos.x, digger2.pos.y, digger2.pos.z);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    else {
                        digger2.moveTick();
                    }
                }
                else {
                    digger2.dead = true;
                }
            }
        }
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        for (final Digger digger : this.diggers) {
            digger.dead = true;
        }
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        for (final Digger digger : this.diggers) {
            digger.dead = true;
        }
    }
    
    private void findNextDest(final Digger digger) {
        final NBTSerializable.NBTMutableBlockPos target = digger.target;
        final int y = target.func_177956_o();
        final int x = target.func_177958_n();
        final int z = target.func_177952_p();
        if (!this.findDiggableBlockInChunk(digger, y, x, z)) {
            this.deadChunks.collection.add(new ChunkPos(x >> 4, z >> 4));
            this.findGoodChunk(digger);
        }
    }
    
    private boolean findDiggableBlockInChunk(final Digger digger, int y, final int x, final int z) {
        final HashSet<BlockPos> blacklist = new HashSet<BlockPos>();
        for (final Digger digger2 : this.diggers) {
            if (digger != digger2 && digger2.active.value) {
                blacklist.add((BlockPos)digger2.target);
            }
        }
        final Chunk chunk = this.field_145850_b.func_72964_e(x >> 4, z >> 4);
        final ExtendedBlockStorage[] array = chunk.func_76587_i();
        while (y >= 0) {
            final ExtendedBlockStorage storage = array[y >> 4];
            if (storage != Chunk.field_186036_a && !storage.func_76663_a()) {
                if (this.findDiggableBlockInChunkRow(digger, x, y, z, blacklist)) {
                    return true;
                }
                --y;
            }
            else {
                y = (y >> 4 << 4) - 1;
            }
        }
        return false;
    }
    
    private void findGoodChunk(final Digger digger) {
        final TObjectIntHashMap<ChunkPos> currentlyAssigned = (TObjectIntHashMap<ChunkPos>)new TObjectIntHashMap(10, 0.5f, 0);
        final ArrayList<ChunkPos> pos = new ArrayList<ChunkPos>();
        for (int x = this.limits.x_min >> 4; x <= this.limits.x_max >> 4; ++x) {
            for (int z = this.limits.z_min >> 4; z <= this.limits.z_max >> 4; ++z) {
                final ChunkPos e = new ChunkPos(x, z);
                if (!this.deadChunks.collection.contains(e)) {
                    pos.add(e);
                }
            }
        }
        for (final Digger digger2 : this.diggers) {
            if (digger2 != digger && digger2.active.value) {
                currentlyAssigned.adjustOrPutValue((Object)new ChunkPos((BlockPos)digger2.target), 1, 1);
            }
        }
        Collections.shuffle(pos);
        final TreeSet<ChunkPos> orderedSet = new TreeSet<ChunkPos>(new Comparator<ChunkPos>() {
            @Override
            public int compare(final ChunkPos o1, final ChunkPos o2) {
                return ComparisonChain.start().compare(currentlyAssigned.get((Object)o1), currentlyAssigned.get((Object)o2)).compare(this.getSuitability(o1), this.getSuitability(o2)).result();
            }
            
            private int getSuitability(final ChunkPos o1) {
                return Math.abs(o1.field_77276_a + 8 - TileQuarryConvoluted.this.limits.centerX()) * 8 + Math.abs(o1.field_77275_b + 8 - TileQuarryConvoluted.this.limits.centerZ()) * 8;
            }
        });
        orderedSet.addAll(pos);
        for (final ChunkPos p : orderedSet) {
            final BlockPos centerBlock = CompatHelper.getCenterBlock(p, this.limits.roof);
            if (this.findDiggableBlockInChunk(digger, centerBlock.func_177956_o(), MathHelper.func_76125_a(centerBlock.func_177958_n(), this.limits.x_min, this.limits.x_max), MathHelper.func_76125_a(centerBlock.func_177952_p(), this.limits.z_min, this.limits.z_max))) {
                return;
            }
            this.deadChunks.collection.add(p);
        }
        digger.active.value = false;
        digger.dead = true;
    }
    
    private boolean findDiggableBlockInChunkRow(final Digger digger, final int x, final int y, final int z, final Set<BlockPos> blacklist) {
        final BlockPos.MutableBlockPos test = new BlockPos.MutableBlockPos();
        for (final EnumFacing facing : TileQuarryConvoluted.sidePriority[this.field_145850_b.field_73012_v.nextInt(4)]) {
            final int x2 = x + facing.func_82601_c();
            final int z2 = z + facing.func_82599_e();
            if (x2 >> 4 == x >> 4) {
                if (z2 >> 4 == z >> 4) {
                    if (this.limits.contains(x2, y, z2)) {
                        test.func_181079_c(x2, y, z2);
                        if (!blacklist.contains(test)) {
                            IBlockState state = this.field_145850_b.func_180495_p((BlockPos)test);
                            state = state.func_185899_b((IBlockAccess)this.field_145850_b, this.field_174879_c);
                            if (this.checkIsValid((BlockPos)test, state)) {
                                final float hardness = state.func_185887_b(this.field_145850_b, this.field_174879_c);
                                if (hardness >= 0.0f) {
                                    digger.setTarget((BlockPos)test);
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        final LinkedList<BlockPos> toTest = new LinkedList<BlockPos>();
        final HashSet<BlockPos> testedPositions = new HashSet<BlockPos>();
        toTest.add(this.pool.getPos(x, y, z));
        BlockPos t;
        while ((t = toTest.pollFirst()) != null) {
            testedPositions.add(t);
            for (final EnumFacing facing2 : TileQuarryConvoluted.sidePriority[this.field_145850_b.field_73012_v.nextInt(4)]) {
                final BlockPos offset = this.pool.offset(t, facing2);
                if (offset.func_177958_n() >> 4 == t.func_177958_n() >> 4) {
                    if (offset.func_177952_p() >> 4 == t.func_177952_p() >> 4) {
                        if (this.limits.contains(offset.func_177958_n(), y, offset.func_177952_p())) {
                            if (!blacklist.contains(offset)) {
                                IBlockState state2 = this.field_145850_b.func_180495_p(offset);
                                state2 = state2.func_185899_b((IBlockAccess)this.field_145850_b, this.field_174879_c);
                                if (this.checkIsValid(offset, state2)) {
                                    final float hardness2 = state2.func_185887_b(this.field_145850_b, this.field_174879_c);
                                    if (hardness2 >= 0.0f) {
                                        digger.setTarget(offset);
                                        return true;
                                    }
                                }
                            }
                            if (!testedPositions.contains(offset)) {
                                testedPositions.add(offset);
                                toTest.add(offset);
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
    
    private boolean checkIsValid(final BlockPos offset, final IBlockState state) {
        final Block block;
        return state != BlockStates.AIR && !state.func_177230_c().isAir(state, (IBlockAccess)this.field_145850_b, offset) && (block = state.func_177230_c()) != this.getSludgeBlock() && (!state.func_185904_a().func_76224_d() || (this.limits.isOnBorder(offset.func_177958_n(), offset.func_177952_p()) && this.isLiquidJustOutside(offset)));
    }
    
    private boolean isLiquidJustOutside(final BlockPos target) {
        for (final EnumFacing facing : EnumFacing.field_176754_o) {
            final BlockPos offset = this.pool.offset(target, facing);
            if (this.field_145850_b.func_180495_p(offset).func_185904_a().func_76224_d() && this.limits.isJustOutsideBorder(offset.func_177958_n(), offset.func_177952_p()) && !this.field_145850_b.func_180495_p(offset.func_177984_a()).func_185904_a().func_76224_d()) {
                return true;
            }
        }
        return false;
    }
    
    private boolean dig(final Digger digger) {
        final NBTSerializable.NBTMutableBlockPos target = digger.target;
        final IBlockState state = this.field_145850_b.func_180495_p((BlockPos)target);
        if (!this.checkIsValid((BlockPos)target, state)) {
            return true;
        }
        final int digTime = digger.digTime.value;
        final float hardness = state.func_185887_b(this.field_145850_b, (BlockPos)target);
        if (hardness < -1.0f) {
            return true;
        }
        if (state.func_185904_a().func_76224_d()) {
            if (this.limits.isOnBorder(target.func_177958_n(), target.func_177952_p())) {
                for (final EnumFacing facing : EnumFacing.field_176754_o) {
                    final BlockPos offset = this.pool.offset((BlockPos)target, facing);
                    if (this.field_145850_b.func_180495_p(offset).func_185904_a().func_76224_d() && this.limits.isJustOutsideBorder(offset.func_177958_n(), offset.func_177952_p()) && !this.field_145850_b.func_180495_p(offset.func_177984_a()).func_185904_a().func_76224_d()) {
                        this.field_145850_b.func_175656_a(offset, Blocks.field_150347_e.func_176223_P());
                    }
                }
                final BlockPos up = this.pool.offset((BlockPos)target, EnumFacing.UP);
                if (this.field_145850_b.func_180495_p(up).func_185904_a().func_76224_d()) {
                    for (final EnumFacing facing2 : EnumFacing.field_176754_o) {
                        final BlockPos offset2 = this.pool.offset(up, facing2);
                        if (this.field_145850_b.func_175623_d(offset2)) {
                            this.field_145850_b.func_175656_a(offset2, this.getSludgeBlock().func_176223_P());
                        }
                    }
                }
                else {
                    this.field_145850_b.func_175656_a((BlockPos)target, this.getSludgeBlock().func_176223_P());
                }
            }
            return true;
        }
        if (hardness * 10.0f > digTime) {
            final NBTSerializable.Int digTime2 = digger.digTime;
            ++digTime2.value;
            return false;
        }
        boolean flag = true;
        final BlockPos up2 = this.pool.offset((BlockPos)target, EnumFacing.UP);
        if (this.field_145850_b.func_180495_p(up2).func_185904_a().func_76224_d()) {
            flag = false;
            for (final EnumFacing facing3 : EnumFacing.field_176754_o) {
                final BlockPos offset3 = this.pool.offset(up2, facing3);
                if (this.field_145850_b.func_175623_d(offset3)) {
                    this.field_145850_b.func_175656_a(offset3, this.getSludgeBlock().func_176223_P());
                }
            }
        }
        if (flag) {
            for (final EnumFacing facing3 : EnumFacing.field_176754_o) {
                final BlockPos offset3 = this.pool.offset((BlockPos)target, facing3);
                if (this.field_145850_b.func_180495_p(offset3).func_185904_a().func_76224_d()) {
                    if (!this.limits.isJustOutsideBorder(offset3.func_177958_n(), offset3.func_177952_p()) || this.field_145850_b.func_180495_p(offset3.func_177984_a()).func_185904_a().func_76224_d()) {
                        flag = false;
                        break;
                    }
                    this.field_145850_b.func_175656_a(offset3, Blocks.field_150347_e.func_176223_P());
                }
            }
        }
        if (flag) {
            this.field_145850_b.func_175698_g((BlockPos)target);
        }
        else {
            this.field_145850_b.func_175656_a((BlockPos)target, this.getSludgeBlock().func_176223_P());
        }
        digger.digTime.value = 0;
        return true;
    }
    
    static {
        sidePriority = new EnumFacing[][] { { EnumFacing.NORTH, EnumFacing.WEST, EnumFacing.SOUTH, EnumFacing.EAST }, { EnumFacing.WEST, EnumFacing.SOUTH, EnumFacing.EAST, EnumFacing.NORTH }, { EnumFacing.SOUTH, EnumFacing.EAST, EnumFacing.NORTH, EnumFacing.WEST }, { EnumFacing.EAST, EnumFacing.NORTH, EnumFacing.WEST, EnumFacing.SOUTH } };
    }
    
    public class Digger extends Fairy
    {
        final int index;
        NBTSerializable.NBTBoolean active;
        NBTSerializable.NBTMutableBlockPos target;
        NBTSerializable.Int digTime;
        
        public Digger(final int index) {
            this.active = this.registerNBT("active", new NBTSerializable.NBTBoolean(false));
            this.target = this.registerNBT("target", new NBTSerializable.NBTMutableBlockPos());
            this.digTime = this.registerNBT("digging_time", new NBTSerializable.Int());
            this.index = index;
        }
        
        public void setTarget(final BlockPos targetPos) {
            this.target.func_189533_g((Vec3i)targetPos);
            final Vec3d dest = new Vec3d((Vec3i)targetPos).func_72441_c(0.5, 1.0, 0.5);
            double dx = this.pos.x - dest.field_72450_a;
            double dy = this.pos.y - dest.field_72448_b;
            double dz = this.pos.z - dest.field_72449_c;
            final double d = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (d > 1.2) {
                final double d_inv = 1.2 / d;
                dx *= d_inv;
                dy *= d_inv;
                dz *= d_inv;
            }
            dest.func_72441_c(dx, dy, dz);
            this.moveToDest(dest.func_72441_c(0.5, 1.5, 0.5), 0.05);
            this.digTime.value = 0;
        }
    }
    
    public class Limits implements INBTSerializable<NBTTagIntArray>
    {
        int x_min;
        int x_max;
        int z_min;
        int z_max;
        int roof;
        
        public void setLimits(final int x_min, final int x_max, final int z_min, final int z_max, final int roof) {
            this.x_min = Math.min(x_min, x_max);
            this.x_max = Math.max(x_min, x_max);
            this.z_min = Math.min(z_min, z_max);
            this.z_max = Math.max(z_min, z_max);
            this.roof = roof;
        }
        
        public NBTTagIntArray serializeNBT() {
            return new NBTTagIntArray(new int[] { this.x_min, this.x_max, this.z_min, this.z_max, this.roof });
        }
        
        public void deserializeNBT(final NBTTagIntArray nbt) {
            final int[] ints = nbt.func_150302_c();
            this.x_min = ints[0];
            this.x_max = ints[1];
            this.z_min = ints[2];
            this.z_max = ints[3];
            this.roof = ints[4];
        }
        
        public boolean isBlank() {
            return this.x_max == this.x_min && this.roof == 0 && this.z_max == this.z_min;
        }
        
        public boolean isJustOutsideBorder(final int x, final int z) {
            return x == this.x_min - 1 || z == this.z_min - 1 || x == this.x_max + 1 || z == this.z_max + 1;
        }
        
        public boolean isOnBorder(final int x, final int z) {
            return x == this.x_min || z == this.z_min || x == this.x_max || z == this.z_max;
        }
        
        public boolean contains(final int x, final int y, final int z) {
            return x >= this.x_min && x <= this.x_max && z >= this.z_min && z <= this.z_max && y >= 0 && y <= this.roof;
        }
        
        public int centerX() {
            return (this.x_max + this.x_min) / 2;
        }
        
        public int centerZ() {
            return (this.z_max + this.z_min) / 2;
        }
    }
}
