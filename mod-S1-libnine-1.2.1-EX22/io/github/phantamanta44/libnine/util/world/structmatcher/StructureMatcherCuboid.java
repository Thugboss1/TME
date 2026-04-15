// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.world.structmatcher;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Iterator;
import io.github.phantamanta44.libnine.util.tuple.IPair;
import java.util.Collection;
import java.util.ArrayList;
import io.github.phantamanta44.libnine.util.math.MathUtils;
import net.minecraft.util.math.Vec3i;
import java.util.List;
import io.github.phantamanta44.libnine.util.world.WorldBlockPos;
import javax.annotation.Nullable;

public class StructureMatcherCuboid implements IStructureMatcher
{
    private final CorePosition corePos;
    private final IStructureMatcher wallMatcher;
    private final IStructureMatcher bodyMatcher;
    private int volumeMin;
    private int volumeMax;
    @Nullable
    private IStructureMatcher floorMatcher;
    @Nullable
    private IStructureMatcher ceilMatcher;
    @Nullable
    private IStructureMatcher wallEdgeMatcher;
    @Nullable
    private IStructureMatcher floorEdgeMatcher;
    @Nullable
    private IStructureMatcher ceilEdgeMatcher;
    @Nullable
    private CuboidMatcher postTest;
    
    public StructureMatcherCuboid(final CorePosition corePos, final IStructureMatcher wallMatcher, final IStructureMatcher bodyMatcher) {
        this.volumeMin = -1;
        this.volumeMax = -1;
        this.corePos = corePos;
        this.wallMatcher = wallMatcher;
        this.bodyMatcher = bodyMatcher;
    }
    
    public void setMinVolume(final int volume) {
        this.volumeMin = volume;
    }
    
    public void setMaxVolume(final int volume) {
        this.volumeMax = volume;
    }
    
    public void setFloorMatcher(final IStructureMatcher matcher) {
        this.floorMatcher = matcher;
    }
    
    public void setCeilMatcher(final IStructureMatcher matcher) {
        this.ceilMatcher = matcher;
    }
    
    public void setWallEdgeMatcher(final IStructureMatcher matcher) {
        this.wallEdgeMatcher = matcher;
    }
    
    public void setFloorEdgeMatcher(final IStructureMatcher matcher) {
        this.floorEdgeMatcher = matcher;
    }
    
    public void setCeilEdgeMatcher(final IStructureMatcher matcher) {
        this.ceilEdgeMatcher = matcher;
    }
    
    public void setPostTest(final CuboidMatcher matcher) {
        this.postTest = matcher;
    }
    
    @Override
    public boolean testStructure(final WorldBlockPos basePos, final List<Vec3i> components) {
        final IPair<Vec3i, Vec3i> minMax = MathUtils.computeCuboid(components);
        final Vec3i min = minMax.getA();
        final Vec3i max = minMax.getB();
        final int minX = min.func_177958_n();
        final int minY = min.func_177956_o();
        final int minZ = min.func_177952_p();
        final int maxX = max.func_177958_n();
        final int maxY = max.func_177956_o();
        final int maxZ = max.func_177952_p();
        final int dx = maxX - minX + 1;
        final int dy = maxY - minY + 1;
        final int dz = maxZ - minZ + 1;
        final int volume = (dx - 2) * (dy - 2) * (dz - 2);
        if ((this.volumeMin > 0 && volume < this.volumeMin) || (this.volumeMax > 0 && volume > this.volumeMax) || !this.corePos.isCorePositionValid(min, max)) {
            return false;
        }
        final List<Vec3i> floor = new ArrayList<Vec3i>();
        final List<Vec3i> walls = new ArrayList<Vec3i>();
        final List<Vec3i> ceil = new ArrayList<Vec3i>();
        final List<Vec3i> body = new ArrayList<Vec3i>();
        for (final Vec3i pos : components) {
            final int x = pos.func_177958_n();
            final int y = pos.func_177956_o();
            final int z = pos.func_177952_p();
            if (y == minY) {
                floor.add(pos);
            }
            else if (y == maxY) {
                ceil.add(pos);
            }
            else if (x == minX || x == maxX || z == minZ || z == maxZ) {
                walls.add(pos);
            }
            else {
                body.add(pos);
            }
        }
        final int surfaceXZ = dx * dz;
        if (floor.size() != surfaceXZ || ceil.size() != surfaceXZ || walls.size() != (dy - 2) * (dx * 2 + dz * 2 - 4)) {
            return false;
        }
        if (this.floorMatcher != null) {
            if (testFailsXZ(basePos, floor, minX, minZ, maxX, maxZ, this.floorMatcher, this.floorEdgeMatcher)) {
                return false;
            }
        }
        else {
            walls.addAll(floor);
        }
        if (this.ceilMatcher != null) {
            if (testFailsXZ(basePos, ceil, minX, minZ, maxX, maxZ, this.ceilMatcher, this.ceilEdgeMatcher)) {
                return false;
            }
        }
        else {
            walls.addAll(ceil);
        }
        if (this.wallEdgeMatcher != null) {
            final Iterator<Vec3i> iter = walls.iterator();
            final List<Vec3i> wallEdge = new ArrayList<Vec3i>();
            while (iter.hasNext()) {
                final Vec3i pos2 = iter.next();
                if (pos2.func_177958_n() == minX || pos2.func_177958_n() == maxX) {
                    if (pos2.func_177956_o() != minY && pos2.func_177956_o() != maxY && pos2.func_177952_p() != minZ && pos2.func_177952_p() != maxZ) {
                        continue;
                    }
                    wallEdge.add(pos2);
                    iter.remove();
                }
                else {
                    if ((pos2.func_177956_o() != minY && pos2.func_177956_o() != maxY) || (pos2.func_177952_p() != minZ && pos2.func_177952_p() != maxZ)) {
                        continue;
                    }
                    wallEdge.add(pos2);
                    iter.remove();
                }
            }
            if (!this.wallEdgeMatcher.testStructure(basePos, wallEdge)) {
                return false;
            }
        }
        return this.wallMatcher.testStructure(basePos, walls) && this.bodyMatcher.testStructure(basePos, body) && (this.postTest == null || this.postTest.testCuboid(basePos.getWorld(), basePos.getPos().func_177971_a(min), basePos.getPos().func_177971_a(max)));
    }
    
    private static boolean testFailsXZ(final WorldBlockPos basePos, final List<Vec3i> plane, final int minX, final int minZ, final int maxX, final int maxZ, final IStructureMatcher matcher, @Nullable final IStructureMatcher edgeMatcher) {
        if (edgeMatcher != null) {
            final Iterator<Vec3i> iter = plane.iterator();
            final List<Vec3i> edge = new ArrayList<Vec3i>();
            while (iter.hasNext()) {
                final Vec3i pos = iter.next();
                if (pos.func_177958_n() == minX || pos.func_177958_n() == maxX || pos.func_177952_p() == minZ || pos.func_177952_p() == maxZ) {
                    edge.add(pos);
                    iter.remove();
                }
            }
            if (!edgeMatcher.testStructure(basePos, edge)) {
                return true;
            }
        }
        return !matcher.testStructure(basePos, plane);
    }
    
    public enum CorePosition
    {
        ANYWHERE {
            @Override
            public boolean isCorePositionValid(final Vec3i min, final Vec3i max) {
                return min.func_177958_n() == 0 || min.func_177956_o() == 0 || min.func_177952_p() == 0 || max.func_177958_n() == 0 || max.func_177956_o() == 0 || max.func_177952_p() == 0;
            }
        }, 
        IN_FACE {
            @Override
            public boolean isCorePositionValid(final Vec3i min, final Vec3i max) {
                if (min.func_177958_n() == 0 || max.func_177958_n() == 0) {
                    return min.func_177956_o() != 0 && max.func_177956_o() != 0 && min.func_177952_p() != 0 && max.func_177952_p() != 0;
                }
                if (min.func_177956_o() == 0 || max.func_177956_o() == 0) {
                    return min.func_177952_p() != 0 && max.func_177952_p() != 0;
                }
                return min.func_177952_p() == 0 || max.func_177952_p() == 0;
            }
        }, 
        IN_WALL_OR_EDGE {
            @Override
            public boolean isCorePositionValid(final Vec3i min, final Vec3i max) {
                return (min.func_177958_n() == 0 || max.func_177958_n() == 0 || min.func_177952_p() == 0 || max.func_177952_p() == 0) && min.func_177956_o() != 0 && max.func_177956_o() != 0;
            }
        }, 
        IN_WALL {
            @Override
            public boolean isCorePositionValid(final Vec3i min, final Vec3i max) {
                if (min.func_177956_o() == 0 || max.func_177956_o() == 0) {
                    return false;
                }
                if (min.func_177958_n() == 0 || min.func_177956_o() == 0) {
                    return min.func_177952_p() != 0 && max.func_177952_p() != 0;
                }
                return min.func_177952_p() == 0 || max.func_177952_p() == 0;
            }
        }, 
        IN_FLOOR_OR_EDGE {
            @Override
            public boolean isCorePositionValid(final Vec3i min, final Vec3i max) {
                return min.func_177956_o() == 0;
            }
        }, 
        IN_FLOOR {
            @Override
            public boolean isCorePositionValid(final Vec3i min, final Vec3i max) {
                return min.func_177956_o() == 0 && min.func_177958_n() != 0 && max.func_177958_n() != 0 && min.func_177952_p() != 0 && max.func_177952_p() != 0;
            }
        }, 
        IN_CEIL_OR_EDGE {
            @Override
            public boolean isCorePositionValid(final Vec3i min, final Vec3i max) {
                return max.func_177956_o() == 0;
            }
        }, 
        IN_CEIL {
            @Override
            public boolean isCorePositionValid(final Vec3i min, final Vec3i max) {
                return max.func_177956_o() == 0 && min.func_177958_n() != 0 && max.func_177958_n() != 0 && min.func_177952_p() != 0 && max.func_177952_p() != 0;
            }
        };
        
        public abstract boolean isCorePositionValid(final Vec3i p0, final Vec3i p1);
    }
    
    @FunctionalInterface
    public interface CuboidMatcher
    {
        boolean testCuboid(final World p0, final BlockPos p1, final BlockPos p2);
    }
}
