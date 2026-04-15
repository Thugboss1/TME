// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.structure;

import net.ilexiconn.llibrary.server.structure.rule.FixedRule;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.BlockLog;
import net.minecraft.block.BlockVine;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockStairs;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.util.math.Vec3i;
import java.util.Random;
import net.minecraft.world.World;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import net.ilexiconn.llibrary.server.structure.rule.RepeatRule;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import java.util.HashMap;

public class StructureBuilder extends StructureGenerator
{
    private final HashMap<BlockPos, BlockList> blocks;
    private int offsetX;
    private int offsetY;
    private int offsetZ;
    private final List<RepeatRule> repeats;
    private final List<ComponentInfo> components;
    private ComponentInfo currentLayer;
    private EnumFacing front;
    private EnumFacing top;
    
    public StructureBuilder() {
        this.blocks = new HashMap<BlockPos, BlockList>();
        this.repeats = new ArrayList<RepeatRule>();
        this.components = new ArrayList<ComponentInfo>();
        this.front = EnumFacing.EAST;
        this.top = EnumFacing.UP;
    }
    
    @Override
    public void generate(final World world, final BlockPos pos, final Random random) {
        final BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos();
        for (final ComponentInfo layer : this.components) {
            for (final RepeatRule rule : layer.repeats) {
                rule.reset(world, random, mutablePos);
            }
        }
        final BlockPos.PooledMutableBlockPos pooledPos = BlockPos.PooledMutableBlockPos.func_185346_s();
        for (final ComponentInfo layer2 : this.components) {
            mutablePos.func_189533_g((Vec3i)pos);
            for (final RepeatRule rule2 : layer2.repeats) {
                rule2.init(world, random, mutablePos);
                while (rule2.continueRepeating(world, random, mutablePos)) {
                    for (final Map.Entry<BlockPos, BlockList> e : layer2.blocks.entrySet()) {
                        final BlockPos coords = e.getKey();
                        final int blockX = coords.func_177958_n() + mutablePos.func_177958_n();
                        final int blockY = coords.func_177956_o() + mutablePos.func_177956_o();
                        final int blockZ = coords.func_177952_p() + mutablePos.func_177952_p();
                        world.func_175656_a(pooledPos.func_181079_c(blockX, blockY, blockZ).func_185334_h(), e.getValue().getRandom(random));
                    }
                    rule2.repeat(world, random, mutablePos);
                }
            }
        }
        pooledPos.func_185344_t();
    }
    
    @Override
    public StructureBuilder rotate(final EnumFacing front, final EnumFacing top) {
        if (front == top || front.func_176734_d() == top) {
            throw new IllegalArgumentException("Invalid rotation: " + front + " & " + top);
        }
        final Vec3i frontVec = new Vec3i(front.func_82601_c(), front.func_96559_d(), front.func_82599_e());
        final Vec3i topVec = new Vec3i(-top.func_82601_c(), -top.func_96559_d(), -top.func_82599_e());
        final Vec3i perpVec = topVec.func_177955_d(frontVec);
        final StructureBuilder copy = new StructureBuilder();
        copy.front = transform(this.front, frontVec, topVec, perpVec);
        copy.top = transform(this.top, frontVec, topVec, perpVec);
        for (final ComponentInfo oldComp : this.components) {
            final ComponentInfo newComp = new ComponentInfo();
            newComp.repeats.addAll(oldComp.repeats);
            newComp.front = transform(oldComp.front, frontVec, topVec, perpVec);
            newComp.top = transform(oldComp.top, frontVec, topVec, perpVec);
            final HashMap<BlockPos, BlockList> blocks = newComp.blocks;
            final boolean inverted = top == EnumFacing.DOWN;
            for (final BlockPos coords : oldComp.blocks.keySet()) {
                final BlockPos newCoords = transform((Vec3i)coords, frontVec, topVec, perpVec);
                final BlockList newList = oldComp.blocks.get(coords).copy();
                final IBlockState[] states = newList.getStates();
                for (int i = 0; i < states.length; ++i) {
                    IBlockState state = states[i];
                    if (state.func_177230_c() instanceof BlockStairs) {
                        final EnumFacing facing = transform((EnumFacing)state.func_177229_b((IProperty)BlockStairs.field_176309_a), frontVec, topVec, perpVec);
                        EnumFacing perp = transform(EnumFacing.UP, frontVec, topVec, perpVec);
                        if (facing.func_176740_k() == EnumFacing.Axis.Y) {
                            if (state.func_177229_b((IProperty)BlockStairs.field_176308_b) == BlockStairs.EnumHalf.BOTTOM) {
                                perp = perp.func_176734_d();
                                if (facing == EnumFacing.UP) {
                                    state = state.func_177231_a((IProperty)BlockStairs.field_176308_b);
                                }
                            }
                            else if (facing == EnumFacing.DOWN) {
                                state = state.func_177231_a((IProperty)BlockStairs.field_176308_b);
                            }
                            state = state.func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)perp);
                        }
                        else {
                            state = state.func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)facing);
                        }
                        if (inverted) {
                            state = state.func_177231_a((IProperty)BlockStairs.field_176308_b);
                        }
                    }
                    else if (state.func_177230_c() instanceof BlockSlab) {
                        if (inverted) {
                            state = state.func_177231_a((IProperty)BlockSlab.field_176554_a);
                        }
                    }
                    else if (state.func_177230_c() instanceof BlockVine) {
                        EnumFacing facing = transform(((boolean)state.func_177229_b((IProperty)BlockVine.field_176273_b)) ? EnumFacing.NORTH : (state.func_177229_b((IProperty)BlockVine.field_176278_M) ? EnumFacing.EAST : (state.func_177229_b((IProperty)BlockVine.field_176279_N) ? EnumFacing.SOUTH : EnumFacing.WEST)), frontVec, topVec, perpVec);
                        if (inverted) {
                            facing = facing.func_176734_d();
                        }
                        state = state.func_177226_a((IProperty)BlockVine.field_176273_b, (Comparable)(facing == EnumFacing.NORTH));
                        state = state.func_177226_a((IProperty)BlockVine.field_176278_M, (Comparable)(facing == EnumFacing.EAST));
                        state = state.func_177226_a((IProperty)BlockVine.field_176279_N, (Comparable)(facing == EnumFacing.SOUTH));
                        state = state.func_177226_a((IProperty)BlockVine.field_176280_O, (Comparable)(facing == EnumFacing.WEST));
                    }
                    else if (state.func_177230_c() instanceof BlockLog) {
                        final BlockLog.EnumAxis axis = (BlockLog.EnumAxis)state.func_177229_b((IProperty)BlockLog.field_176299_a);
                        final EnumFacing facing2 = (axis == BlockLog.EnumAxis.X) ? EnumFacing.EAST : ((axis == BlockLog.EnumAxis.Y) ? EnumFacing.UP : EnumFacing.SOUTH);
                        final EnumFacing transformed = transform(facing2, frontVec, topVec, perpVec);
                        state = state.func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.func_176870_a(transformed.func_176740_k()));
                    }
                    else {
                        for (final IProperty prop : state.func_177227_a()) {
                            if (prop instanceof PropertyDirection) {
                                final PropertyDirection propDir = (PropertyDirection)prop;
                                final EnumFacing facing3 = (EnumFacing)state.func_177229_b((IProperty)propDir);
                                final EnumFacing newFacing = transform(facing3, frontVec, topVec, perpVec);
                                if (!propDir.func_177700_c().contains(newFacing)) {
                                    continue;
                                }
                                state = state.func_177226_a((IProperty)propDir, (Comparable)newFacing);
                            }
                        }
                    }
                    states[i] = state;
                }
                blocks.put(newCoords, newList);
            }
            copy.components.add(newComp);
        }
        return copy;
    }
    
    private static BlockPos transform(final Vec3i pos, final Vec3i vec3i, final Vec3i vec3i1, final Vec3i vec3i2) {
        return new BlockPos(vec3i1.func_177958_n() * -pos.func_177956_o() + vec3i2.func_177958_n() * pos.func_177952_p() + vec3i.func_177958_n() * pos.func_177958_n(), vec3i1.func_177956_o() * -pos.func_177956_o() + vec3i2.func_177956_o() * pos.func_177952_p() + vec3i.func_177956_o() * pos.func_177958_n(), vec3i1.func_177952_p() * -pos.func_177956_o() + vec3i2.func_177952_p() * pos.func_177952_p() + vec3i.func_177952_p() * pos.func_177958_n());
    }
    
    private static EnumFacing transform(final EnumFacing facing, final Vec3i vec3i, final Vec3i vec3i1, final Vec3i vec3i2) {
        final BlockPos vec = transform(facing.func_176730_m(), vec3i, vec3i1, vec3i2);
        return EnumFacing.func_176737_a((float)vec.func_177958_n(), (float)vec.func_177956_o(), (float)vec.func_177952_p());
    }
    
    @Override
    public StructureBuilder rotateTowards(final EnumFacing facing) {
        if (facing.func_176740_k() == EnumFacing.Axis.Y) {
            throw new IllegalArgumentException("Must be horizontal facing: " + facing);
        }
        int idx = facing.func_176736_b() - ((this.front.func_176740_k() == EnumFacing.Axis.Y) ? this.top.func_176736_b() : this.front.func_176736_b()) - 1;
        idx = (idx % EnumFacing.field_176754_o.length + EnumFacing.field_176754_o.length) % EnumFacing.field_176754_o.length;
        return this.rotate(EnumFacing.field_176754_o[idx], EnumFacing.UP);
    }
    
    public StructureBuilder startComponent() {
        this.currentLayer = new ComponentInfo();
        this.blocks.clear();
        this.repeats.clear();
        this.offsetX = 0;
        this.offsetY = 0;
        this.offsetZ = 0;
        return this;
    }
    
    public StructureBuilder setOrientation(final EnumFacing front, final EnumFacing top) {
        this.currentLayer.front = front;
        this.currentLayer.top = top;
        return this;
    }
    
    public StructureBuilder endComponent() {
        this.currentLayer.blocks.putAll(this.blocks);
        this.currentLayer.repeats.addAll(this.repeats);
        this.components.add(this.currentLayer);
        return this;
    }
    
    public StructureBuilder setOffset(final int x, final int y, final int z) {
        this.offsetX = x;
        this.offsetY = y;
        this.offsetZ = z;
        return this;
    }
    
    public StructureBuilder translate(final int x, final int y, final int z) {
        this.offsetX += x;
        this.offsetY += y;
        this.offsetZ += z;
        return this;
    }
    
    public StructureBuilder setBlock(final int x, final int y, final int z, final Block block) {
        return this.setBlock(x, y, z, block.func_176223_P());
    }
    
    public StructureBuilder setBlock(final int x, final int y, final int z, final IBlockState block) {
        return this.setBlock(x, y, z, new BlockList(block));
    }
    
    public StructureBuilder setBlock(final int x, final int y, final int z, final BlockList list) {
        this.blocks.put(new BlockPos(x + this.offsetX, y + this.offsetY, z + this.offsetZ), list);
        return this;
    }
    
    public StructureBuilder cube(final int startX, final int startY, final int startZ, final int width, final int height, final int depth, final IBlockState block) {
        return this.cube(startX, startY, startZ, width, height, depth, new BlockList(block));
    }
    
    public StructureBuilder cube(final int startX, final int startY, final int startZ, final int width, final int height, final int depth, final BlockList list) {
        if (depth > 1) {
            this.fillCube(startX, startY, startZ, width, height, 1, list);
            this.fillCube(startX, startY, startZ + depth - 1, width, height, 1, list);
        }
        if (width > 1) {
            this.fillCube(startX, startY, startZ, 1, height, depth, list);
            this.fillCube(startX + width - 1, startY, startZ, 1, height, depth, list);
        }
        if (height > 1) {
            this.fillCube(startX, startY, startZ, width, 1, depth, list);
            this.fillCube(startX, startY + height - 1, startZ, width, 1, depth, list);
        }
        return this;
    }
    
    public StructureBuilder fillCube(final int startX, final int startY, final int startZ, final int width, final int height, final int depth, final IBlockState block) {
        return this.fillCube(startX, startY, startZ, width, height, depth, new BlockList(block));
    }
    
    public StructureBuilder fillCube(final int startX, final int startY, final int startZ, final int width, final int height, final int depth, final BlockList list) {
        for (int x = startX; x < startX + width; ++x) {
            for (int y = startY; y < startY + height; ++y) {
                for (int z = startZ; z < startZ + depth; ++z) {
                    this.setBlock(x, y, z, list);
                }
            }
        }
        return this;
    }
    
    public StructureBuilder repeat(final int spacingX, final int spacingY, final int spacingZ, final int times) {
        return this.repeat(spacingX, spacingY, spacingZ, new FixedRule(times));
    }
    
    public StructureBuilder repeat(final int spacingX, final int spacingY, final int spacingZ, final RepeatRule repeatRule) {
        repeatRule.setSpacing(spacingX, spacingY, spacingZ);
        return this.addBakedRepeatRule(repeatRule);
    }
    
    public StructureBuilder addBakedRepeatRule(final RepeatRule repeatRule) {
        this.repeats.add(repeatRule);
        return this;
    }
    
    public StructureBuilder cube(final int startX, final int startY, final int startZ, final int width, final int height, final int depth, final Block block) {
        return this.cube(startX, startY, startZ, width, height, depth, block.func_176223_P());
    }
    
    public StructureBuilder fillCube(final int startX, final int startY, final int startZ, final int width, final int height, final int depth, final Block block) {
        return this.fillCube(startX, startY, startZ, width, height, depth, block.func_176223_P());
    }
    
    public StructureBuilder wireCube(final int startX, final int startY, final int startZ, final int width, final int height, final int depth, final Block block) {
        return this.wireCube(startX, startY, startZ, width, height, depth, block.func_176223_P());
    }
    
    public StructureBuilder wireCube(final int startX, final int startY, final int startZ, final int width, final int height, final int depth, final IBlockState state) {
        return this.wireCube(startX, startY, startZ, width, height, depth, new BlockList(state));
    }
    
    private StructureBuilder wireCube(final int startX, final int startY, final int startZ, final int width, final int height, final int depth, final BlockList list) {
        this.fillCube(startX, startY, startZ, 1, height, 1, list);
        this.fillCube(startX + width - 1, startY, startZ, 1, height, 1, list);
        this.fillCube(startX + width - 1, startY, startZ + depth - 1, 1, height, 1, list);
        this.fillCube(startX, startY, startZ + depth - 1, 1, height, 1, list);
        this.fillCube(startX, startY, startZ, width, 1, 1, list);
        this.fillCube(startX, startY + height, startZ, width, 1, 1, list);
        this.fillCube(startX, startY, startZ + depth - 1, width, 1, 1, list);
        this.fillCube(startX, startY + height, startZ + depth - 1, width, 1, 1, list);
        this.fillCube(startX, startY, startZ, 1, 1, depth, list);
        this.fillCube(startX, startY + height, startZ, 1, 1, depth, list);
        this.fillCube(startX + width - 1, startY, startZ, 1, 1, depth, list);
        this.fillCube(startX + width - 1, startY + height, startZ, 1, 1, depth, list);
        return this;
    }
}
