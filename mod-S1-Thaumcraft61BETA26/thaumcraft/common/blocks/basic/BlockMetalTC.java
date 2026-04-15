// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.blocks.basic;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import thaumcraft.common.blocks.BlockTC;

public class BlockMetalTC extends BlockTC
{
    public BlockMetalTC(final String name) {
        super(Material.field_151573_f, name);
        this.func_149711_c(4.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185852_e);
    }
    
    public boolean isBeaconBase(final IBlockAccess world, final BlockPos pos, final BlockPos beacon) {
        return true;
    }
}
