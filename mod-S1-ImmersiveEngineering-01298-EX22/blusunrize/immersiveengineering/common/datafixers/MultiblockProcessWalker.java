// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.datafixers;

import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.datafix.DataFixesManager;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.util.datafix.IDataFixer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.datafix.walkers.Filtered;

public class MultiblockProcessWalker extends Filtered
{
    public static final String PROCESS_INPUT_ITEM = "process_inputItem";
    
    public MultiblockProcessWalker(final Class<? extends TileEntity> p_i47309_1_) {
        super((Class)p_i47309_1_);
    }
    
    @Nonnull
    public NBTTagCompound func_188271_b(@Nonnull final IDataFixer fixer, @Nonnull final NBTTagCompound compound, final int versionIn) {
        final NBTTagList queue = compound.func_150295_c("processQueue", 10);
        for (int i = 0; i < queue.func_74745_c(); ++i) {
            final NBTTagCompound process = queue.func_150305_b(i);
            if (process.func_150297_b("process_inputItem", 10)) {
                DataFixesManager.func_188277_a(fixer, process, versionIn, "process_inputItem");
            }
        }
        return compound;
    }
}
