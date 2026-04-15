// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.world.structmatcher;

import net.minecraft.util.math.Vec3i;
import java.util.List;
import io.github.phantamanta44.libnine.util.world.WorldBlockPos;

public interface IStructureMatcher
{
    boolean testStructure(final WorldBlockPos p0, final List<Vec3i> p1);
}
