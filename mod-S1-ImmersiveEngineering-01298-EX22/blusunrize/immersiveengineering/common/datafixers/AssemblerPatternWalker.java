// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.datafixers;

import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.datafix.IFixType;
import net.minecraft.util.datafix.FixTypes;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.util.datafix.IDataFixer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityAssembler;
import net.minecraft.util.datafix.walkers.Filtered;

public class AssemblerPatternWalker extends Filtered
{
    public AssemblerPatternWalker() {
        super((Class)TileEntityAssembler.class);
    }
    
    @Nonnull
    public NBTTagCompound func_188271_b(@Nonnull final IDataFixer fixer, @Nonnull final NBTTagCompound compound, final int versionIn) {
        for (int pattern = 0; pattern < 3; ++pattern) {
            final NBTTagList patternNBT = compound.func_150295_c("pattern" + pattern, 10);
            for (int slot = 0; slot < patternNBT.func_74745_c(); ++slot) {
                final NBTTagCompound in = patternNBT.func_150305_b(slot);
                patternNBT.func_150304_a(slot, (NBTBase)fixer.func_188251_a((IFixType)FixTypes.ITEM_INSTANCE, in, versionIn));
            }
        }
        return compound;
    }
}
