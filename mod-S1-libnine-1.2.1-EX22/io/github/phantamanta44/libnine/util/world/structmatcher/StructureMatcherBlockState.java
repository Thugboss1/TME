// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.world.structmatcher;

import java.util.Iterator;
import net.minecraft.util.math.Vec3i;
import java.util.List;
import io.github.phantamanta44.libnine.util.world.WorldBlockPos;
import net.minecraft.block.state.IBlockState;
import java.util.function.Predicate;

public class StructureMatcherBlockState implements IStructureMatcher
{
    private final Predicate<IBlockState> condition;
    
    public StructureMatcherBlockState(final Predicate<IBlockState> condition) {
        this.condition = condition;
    }
    
    @Override
    public boolean testStructure(final WorldBlockPos basePos, final List<Vec3i> components) {
        for (final Vec3i pos : components) {
            if (!this.condition.test(basePos.offset(pos).getBlockState())) {
                return false;
            }
        }
        return true;
    }
}
