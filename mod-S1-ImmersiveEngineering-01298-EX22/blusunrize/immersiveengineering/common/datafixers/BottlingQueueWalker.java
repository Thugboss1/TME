// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.datafixers;

import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.datafix.DataFixesManager;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.util.datafix.IDataFixer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBottlingMachine;
import net.minecraft.util.datafix.walkers.Filtered;

public class BottlingQueueWalker extends Filtered
{
    public BottlingQueueWalker() {
        super((Class)TileEntityBottlingMachine.class);
    }
    
    @Nonnull
    public NBTTagCompound func_188271_b(@Nonnull final IDataFixer fixer, @Nonnull final NBTTagCompound compound, final int versionIn) {
        final NBTTagList queue = compound.func_150295_c("bottlingQueue", 10);
        for (int i = 0; i < queue.func_74745_c(); ++i) {
            final NBTTagCompound process = queue.func_150305_b(i);
            DataFixesManager.func_188277_a(fixer, process, versionIn, "input");
            if (process.func_150297_b("output", 10)) {
                DataFixesManager.func_188277_a(fixer, process, versionIn, "output");
            }
        }
        return compound;
    }
}
