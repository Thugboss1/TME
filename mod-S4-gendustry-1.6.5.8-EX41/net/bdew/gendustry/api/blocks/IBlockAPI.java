// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.api.blocks;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IBlockAPI
{
    boolean isIndustrialApiary(final World p0, final BlockPos p1);
    
    IIndustrialApiary getIndustrialApiary(final World p0, final BlockPos p1);
    
    boolean isMutatron(final World p0, final BlockPos p1);
    
    IMutatron getMutatron(final World p0, final BlockPos p1);
    
    boolean isAdvancedMutatron(final World p0, final BlockPos p1);
    
    IAdvancedMutatron getAdvancedMutatron(final World p0, final BlockPos p1);
    
    boolean isWorkerMachine(final World p0, final BlockPos p1);
    
    IWorkerMachine getWorkerMachine(final World p0, final BlockPos p1);
}
