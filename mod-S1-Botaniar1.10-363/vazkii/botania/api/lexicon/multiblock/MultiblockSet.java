// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.lexicon.multiblock;

import net.minecraft.entity.Entity;
import java.util.Collections;
import net.minecraft.util.EnumFacing;
import java.util.Map;

public class MultiblockSet
{
    private final Map<EnumFacing, Multiblock> mbs;
    
    public MultiblockSet(final Multiblock mb) {
        this.mbs = Collections.unmodifiableMap((Map<? extends EnumFacing, ? extends Multiblock>)mb.createRotations());
    }
    
    public Multiblock getForEntity(final Entity e) {
        return this.getForFacing(e.func_174811_aO());
    }
    
    public Multiblock getForFacing(final EnumFacing facing) {
        return this.mbs.get(facing);
    }
}
