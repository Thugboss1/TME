// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.component.multiblock;

import net.minecraft.util.math.BlockPos;
import io.github.phantamanta44.libnine.util.world.WorldBlockPos;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.util.math.Vec3i;
import java.util.stream.StreamSupport;
import java.util.List;
import javax.annotation.Nullable;
import io.github.phantamanta44.libnine.util.world.structmatcher.IStructureMatcher;
import net.minecraft.util.ResourceLocation;

public class MultiBlockType<T extends IMultiBlockUnit<T>>
{
    private final ResourceLocation id;
    private final int maxSearchDist;
    private final Class<T> componentType;
    @Nullable
    private IStructureMatcher structureMatcher;
    
    public MultiBlockType(final ResourceLocation id, final int maxSearchDist, final Class<T> componentType) {
        this.id = id;
        this.maxSearchDist = maxSearchDist;
        this.componentType = componentType;
    }
    
    @Nullable
    public T checkComponent(@Nullable final Object obj) {
        return (T)(this.componentType.isInstance(obj) ? ((IMultiBlockUnit)obj) : null);
    }
    
    public int getMaxSearchDist() {
        return this.maxSearchDist;
    }
    
    public void setStructureMatcher(final IStructureMatcher structureMatcher) {
        this.structureMatcher = structureMatcher;
    }
    
    public boolean checkStructure(final MultiBlockCore<T> core) {
        if (this.structureMatcher == null) {
            return true;
        }
        final WorldBlockPos basePos = core.getUnit().getWorldPos();
        return this.structureMatcher.testStructure(basePos, (List<Vec3i>)StreamSupport.stream(core.spliterator(), false).map(c -> c.getUnit().getWorldPos().getPos().func_177973_b((Vec3i)basePos.getPos())).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
    
    @Override
    public int hashCode() {
        return this.id.hashCode();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof MultiBlockType && this.id.equals((Object)((MultiBlockType)obj).id);
    }
    
    @Override
    public String toString() {
        return this.id.toString();
    }
}
