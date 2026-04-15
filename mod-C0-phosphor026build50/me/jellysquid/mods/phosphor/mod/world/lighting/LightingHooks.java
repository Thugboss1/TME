// 
// Decompiled by Procyon v0.6.0
// 

package me.jellysquid.mods.phosphor.mod.world.lighting;

import me.jellysquid.mods.phosphor.api.ILightingEngineProvider;
import me.jellysquid.mods.phosphor.api.ILightingEngine;
import me.jellysquid.mods.phosphor.api.IChunkLighting;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import me.jellysquid.mods.phosphor.mod.PhosphorMod;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import me.jellysquid.mods.phosphor.api.IChunkLightingData;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.EnumSkyBlock;

public class LightingHooks
{
    private static final EnumSkyBlock[] ENUM_SKY_BLOCK_VALUES;
    private static final EnumFacing.AxisDirection[] ENUM_AXIS_DIRECTION_VALUES;
    private static final int FLAG_COUNT = 32;
    public static final String neighborLightChecksKey = "NeighborLightChecks";
    
    public static void relightSkylightColumn(final World world, final Chunk chunk, final int x, final int z, final int height1, final int height2) {
        final int yMin = Math.min(height1, height2);
        final int yMax = Math.max(height1, height2) - 1;
        final ExtendedBlockStorage[] sections = chunk.func_76587_i();
        final int xBase = (chunk.field_76635_g << 4) + x;
        final int zBase = (chunk.field_76647_h << 4) + z;
        scheduleRelightChecksForColumn(world, EnumSkyBlock.SKY, xBase, zBase, yMin, yMax);
        if (sections[yMin >> 4] == Chunk.field_186036_a && yMin > 0) {
            world.func_180500_c(EnumSkyBlock.SKY, new BlockPos(xBase, yMin - 1, zBase));
        }
        short emptySections = 0;
        for (int sec = yMax >> 4; sec >= yMin >> 4; --sec) {
            if (sections[sec] == Chunk.field_186036_a) {
                emptySections |= (short)(1 << sec);
            }
        }
        if (emptySections != 0) {
            for (final EnumFacing dir : EnumFacing.field_176754_o) {
                final int xOffset = dir.func_82601_c();
                final int zOffset = dir.func_82599_e();
                final boolean neighborColumnExists = ((x + xOffset | z + zOffset) & 0x10) == 0x0 || world.func_72863_F().func_186026_b(chunk.field_76635_g + xOffset, chunk.field_76647_h + zOffset) != null;
                if (neighborColumnExists) {
                    for (int sec2 = yMax >> 4; sec2 >= yMin >> 4; --sec2) {
                        if ((emptySections & 1 << sec2) != 0x0) {
                            scheduleRelightChecksForColumn(world, EnumSkyBlock.SKY, xBase + xOffset, zBase + zOffset, sec2 << 4, (sec2 << 4) + 15);
                        }
                    }
                }
                else {
                    flagChunkBoundaryForUpdate(chunk, emptySections, EnumSkyBlock.SKY, dir, getAxisDirection(dir, x, z), EnumBoundaryFacing.OUT);
                }
            }
        }
    }
    
    public static void scheduleRelightChecksForArea(final World world, final EnumSkyBlock lightType, final int xMin, final int yMin, final int zMin, final int xMax, final int yMax, final int zMax) {
        for (int x = xMin; x <= xMax; ++x) {
            for (int z = zMin; z <= zMax; ++z) {
                scheduleRelightChecksForColumn(world, lightType, x, z, yMin, yMax);
            }
        }
    }
    
    private static void scheduleRelightChecksForColumn(final World world, final EnumSkyBlock lightType, final int x, final int z, final int yMin, final int yMax) {
        final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int y = yMin; y <= yMax; ++y) {
            world.func_180500_c(lightType, (BlockPos)pos.func_181079_c(x, y, z));
        }
    }
    
    public static void flagSecBoundaryForUpdate(final Chunk chunk, final BlockPos pos, final EnumSkyBlock lightType, final EnumFacing dir, final EnumBoundaryFacing boundaryFacing) {
        flagChunkBoundaryForUpdate(chunk, (short)(1 << (pos.func_177956_o() >> 4)), lightType, dir, getAxisDirection(dir, pos.func_177958_n(), pos.func_177952_p()), boundaryFacing);
    }
    
    public static void flagChunkBoundaryForUpdate(final Chunk chunk, final short sectionMask, final EnumSkyBlock lightType, final EnumFacing dir, final EnumFacing.AxisDirection axisDirection, final EnumBoundaryFacing boundaryFacing) {
        initNeighborLightChecks(chunk);
        final short[] neighborLightChecks = ((IChunkLightingData)chunk).getNeighborLightChecks();
        final int flagIndex = getFlagIndex(lightType, dir, axisDirection, boundaryFacing);
        neighborLightChecks[flagIndex] |= sectionMask;
        chunk.func_76630_e();
    }
    
    public static int getFlagIndex(final EnumSkyBlock lightType, final int xOffset, final int zOffset, final EnumFacing.AxisDirection axisDirection, final EnumBoundaryFacing boundaryFacing) {
        return ((lightType == EnumSkyBlock.BLOCK) ? 0 : 16) | xOffset + 1 << 2 | zOffset + 1 << 1 | axisDirection.func_179524_a() + 1 | boundaryFacing.ordinal();
    }
    
    public static int getFlagIndex(final EnumSkyBlock lightType, final EnumFacing dir, final EnumFacing.AxisDirection axisDirection, final EnumBoundaryFacing boundaryFacing) {
        return getFlagIndex(lightType, dir.func_82601_c(), dir.func_82599_e(), axisDirection, boundaryFacing);
    }
    
    private static EnumFacing.AxisDirection getAxisDirection(final EnumFacing dir, final int x, final int z) {
        return ((((dir.func_176740_k() == EnumFacing.Axis.X) ? z : x) & 0xF) < 8) ? EnumFacing.AxisDirection.NEGATIVE : EnumFacing.AxisDirection.POSITIVE;
    }
    
    public static void scheduleRelightChecksForChunkBoundaries(final World world, final Chunk chunk) {
        for (final EnumFacing dir : EnumFacing.field_176754_o) {
            final int xOffset = dir.func_82601_c();
            final int zOffset = dir.func_82599_e();
            final Chunk nChunk = world.func_72863_F().func_186026_b(chunk.field_76635_g + xOffset, chunk.field_76647_h + zOffset);
            if (nChunk != null) {
                for (final EnumSkyBlock lightType : LightingHooks.ENUM_SKY_BLOCK_VALUES) {
                    for (final EnumFacing.AxisDirection axisDir : LightingHooks.ENUM_AXIS_DIRECTION_VALUES) {
                        mergeFlags(lightType, chunk, nChunk, dir, axisDir);
                        mergeFlags(lightType, nChunk, chunk, dir.func_176734_d(), axisDir);
                        scheduleRelightChecksForBoundary(world, chunk, nChunk, null, lightType, xOffset, zOffset, axisDir);
                        scheduleRelightChecksForBoundary(world, nChunk, chunk, null, lightType, -xOffset, -zOffset, axisDir);
                        scheduleRelightChecksForBoundary(world, nChunk, null, chunk, lightType, (zOffset != 0) ? axisDir.func_179524_a() : 0, (xOffset != 0) ? axisDir.func_179524_a() : 0, (dir.func_176743_c() == EnumFacing.AxisDirection.POSITIVE) ? EnumFacing.AxisDirection.NEGATIVE : EnumFacing.AxisDirection.POSITIVE);
                    }
                }
            }
        }
    }
    
    private static void mergeFlags(final EnumSkyBlock lightType, final Chunk inChunk, final Chunk outChunk, final EnumFacing dir, final EnumFacing.AxisDirection axisDir) {
        final IChunkLightingData outChunkLightingData = (IChunkLightingData)outChunk;
        if (outChunkLightingData.getNeighborLightChecks() == null) {
            return;
        }
        final IChunkLightingData inChunkLightingData = (IChunkLightingData)inChunk;
        initNeighborLightChecks(inChunk);
        final int inIndex = getFlagIndex(lightType, dir, axisDir, EnumBoundaryFacing.IN);
        final int outIndex = getFlagIndex(lightType, dir.func_176734_d(), axisDir, EnumBoundaryFacing.OUT);
        final short[] neighborLightChecks = inChunkLightingData.getNeighborLightChecks();
        final int n = inIndex;
        neighborLightChecks[n] |= outChunkLightingData.getNeighborLightChecks()[outIndex];
    }
    
    private static void scheduleRelightChecksForBoundary(final World world, final Chunk chunk, Chunk nChunk, Chunk sChunk, final EnumSkyBlock lightType, final int xOffset, final int zOffset, final EnumFacing.AxisDirection axisDir) {
        final IChunkLightingData chunkLightingData = (IChunkLightingData)chunk;
        if (chunkLightingData.getNeighborLightChecks() == null) {
            return;
        }
        final int flagIndex = getFlagIndex(lightType, xOffset, zOffset, axisDir, EnumBoundaryFacing.IN);
        final int flags = chunkLightingData.getNeighborLightChecks()[flagIndex];
        if (flags == 0) {
            return;
        }
        if (nChunk == null) {
            nChunk = world.func_72863_F().func_186026_b(chunk.field_76635_g + xOffset, chunk.field_76647_h + zOffset);
            if (nChunk == null) {
                return;
            }
        }
        if (sChunk == null) {
            sChunk = world.func_72863_F().func_186026_b(chunk.field_76635_g + ((zOffset != 0) ? axisDir.func_179524_a() : 0), chunk.field_76647_h + ((xOffset != 0) ? axisDir.func_179524_a() : 0));
            if (sChunk == null) {
                return;
            }
        }
        final int reverseIndex = getFlagIndex(lightType, -xOffset, -zOffset, axisDir, EnumBoundaryFacing.OUT);
        chunkLightingData.getNeighborLightChecks()[flagIndex] = 0;
        final IChunkLightingData nChunkLightingData = (IChunkLightingData)nChunk;
        if (nChunkLightingData.getNeighborLightChecks() != null) {
            nChunkLightingData.getNeighborLightChecks()[reverseIndex] = 0;
        }
        chunk.func_76630_e();
        nChunk.func_76630_e();
        int xMin = chunk.field_76635_g << 4;
        int zMin = chunk.field_76647_h << 4;
        if ((xOffset | zOffset) > 0) {
            xMin += 15 * xOffset;
            zMin += 15 * zOffset;
        }
        if (axisDir == EnumFacing.AxisDirection.POSITIVE) {
            xMin += 8 * (zOffset & 0x1);
            zMin += 8 * (xOffset & 0x1);
        }
        final int xMax = xMin + 7 * (zOffset & 0x1);
        final int zMax = zMin + 7 * (xOffset & 0x1);
        for (int y = 0; y < 16; ++y) {
            if ((flags & 1 << y) != 0x0) {
                scheduleRelightChecksForArea(world, lightType, xMin, y << 4, zMin, xMax, (y << 4) + 15, zMax);
            }
        }
    }
    
    public static void initNeighborLightChecks(final Chunk chunk) {
        final IChunkLightingData lightingData = (IChunkLightingData)chunk;
        if (lightingData.getNeighborLightChecks() == null) {
            lightingData.setNeighborLightChecks(new short[32]);
        }
    }
    
    public static void writeNeighborLightChecksToNBT(final Chunk chunk, final NBTTagCompound nbt) {
        final short[] neighborLightChecks = ((IChunkLightingData)chunk).getNeighborLightChecks();
        if (neighborLightChecks == null) {
            return;
        }
        boolean empty = true;
        final NBTTagList list = new NBTTagList();
        for (final short flags : neighborLightChecks) {
            list.func_74742_a((NBTBase)new NBTTagShort(flags));
            if (flags != 0) {
                empty = false;
            }
        }
        if (!empty) {
            nbt.func_74782_a("NeighborLightChecks", (NBTBase)list);
        }
    }
    
    public static void readNeighborLightChecksFromNBT(final Chunk chunk, final NBTTagCompound nbt) {
        if (nbt.func_150297_b("NeighborLightChecks", 9)) {
            final NBTTagList list = nbt.func_150295_c("NeighborLightChecks", 2);
            if (list.func_74745_c() == 32) {
                initNeighborLightChecks(chunk);
                final short[] neighborLightChecks = ((IChunkLightingData)chunk).getNeighborLightChecks();
                for (int i = 0; i < 32; ++i) {
                    neighborLightChecks[i] = ((NBTTagShort)list.func_179238_g(i)).func_150289_e();
                }
            }
            else {
                PhosphorMod.LOGGER.warn("Chunk field {} had invalid length, ignoring it (chunk coordinates: {} {})", (Object)"NeighborLightChecks", (Object)chunk.field_76635_g, (Object)chunk.field_76647_h);
            }
        }
    }
    
    public static void initChunkLighting(final Chunk chunk, final World world) {
        final int xBase = chunk.field_76635_g << 4;
        final int zBase = chunk.field_76647_h << 4;
        final BlockPos.PooledMutableBlockPos pos = BlockPos.PooledMutableBlockPos.func_185339_c(xBase, 0, zBase);
        if (world.func_175706_a(pos.func_177982_a(-16, 0, -16), pos.func_177982_a(31, 255, 31), false)) {
            final ExtendedBlockStorage[] extendedBlockStorage = chunk.func_76587_i();
            for (int j = 0; j < extendedBlockStorage.length; ++j) {
                final ExtendedBlockStorage storage = extendedBlockStorage[j];
                if (storage != Chunk.field_186036_a) {
                    final int yBase = j * 16;
                    for (int y = 0; y < 16; ++y) {
                        for (int z = 0; z < 16; ++z) {
                            for (int x = 0; x < 16; ++x) {
                                final int key = storage.field_177488_d.field_186021_b.func_188142_a(y << 8 | z << 4 | x);
                                if (key != 0) {
                                    final IBlockState state = storage.field_177488_d.field_186022_c.func_186039_a(key);
                                    if (state != null) {
                                        final int light = state.getLightValue((IBlockAccess)world, (BlockPos)pos);
                                        if (light > 0) {
                                            pos.func_181079_c(xBase + x, yBase + y, zBase + z);
                                            world.func_180500_c(EnumSkyBlock.BLOCK, (BlockPos)pos);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (world.field_73011_w.func_191066_m()) {
                ((IChunkLightingData)chunk).setSkylightUpdatedPublic();
            }
            ((IChunkLightingData)chunk).setLightInitialized(true);
        }
        pos.func_185344_t();
    }
    
    public static void checkChunkLighting(final Chunk chunk, final World world) {
        if (!((IChunkLightingData)chunk).isLightInitialized()) {
            initChunkLighting(chunk, world);
        }
        for (int x = -1; x <= 1; ++x) {
            for (int z = -1; z <= 1; ++z) {
                if (x != 0 || z != 0) {
                    final Chunk nChunk = world.func_72863_F().func_186026_b(chunk.field_76635_g + x, chunk.field_76647_h + z);
                    if (nChunk == null || !((IChunkLightingData)nChunk).isLightInitialized()) {
                        return;
                    }
                }
            }
        }
        chunk.func_177421_e(true);
    }
    
    public static void initSkylightForSection(final World world, final Chunk chunk, final ExtendedBlockStorage section) {
        if (world.field_73011_w.func_191066_m()) {
            for (int x = 0; x < 16; ++x) {
                for (int z = 0; z < 16; ++z) {
                    if (chunk.func_76611_b(x, z) <= section.func_76662_d()) {
                        for (int y = 0; y < 16; ++y) {
                            section.func_76657_c(x, y, z, EnumSkyBlock.SKY.field_77198_c);
                        }
                    }
                }
            }
        }
    }
    
    private static short[] getNeighborLightChecks(final Chunk chunk) {
        return ((IChunkLightingData)chunk).getNeighborLightChecks();
    }
    
    private static void setNeighborLightChecks(final Chunk chunk, final short[] table) {
        ((IChunkLightingData)chunk).setNeighborLightChecks(table);
    }
    
    public static int getCachedLightFor(final Chunk chunk, final EnumSkyBlock type, final BlockPos pos) {
        return ((IChunkLighting)chunk).getCachedLightFor(type, pos);
    }
    
    public static ILightingEngine getLightingEngine(final World world) {
        return ((ILightingEngineProvider)world).getLightingEngine();
    }
    
    static {
        ENUM_SKY_BLOCK_VALUES = EnumSkyBlock.values();
        ENUM_AXIS_DIRECTION_VALUES = EnumFacing.AxisDirection.values();
    }
    
    public enum EnumBoundaryFacing
    {
        IN, 
        OUT;
        
        public EnumBoundaryFacing getOpposite() {
            return (this == EnumBoundaryFacing.IN) ? EnumBoundaryFacing.OUT : EnumBoundaryFacing.IN;
        }
    }
}
