// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data.structure;

import net.minecraft.world.WorldType;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.biome.Biome;
import net.minecraft.init.Blocks;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.IBlockAccess;

@SideOnly(Side.CLIENT)
public class StructureBlockAccess implements IBlockAccess
{
    private final StructureInfo data;
    private final IBlockState[][][] structure;
    
    public StructureBlockAccess(final StructureInfo data) {
        this.data = data;
        this.structure = data.data;
    }
    
    @Nullable
    public TileEntity func_175625_s(final BlockPos pos) {
        return null;
    }
    
    public int func_175626_b(final BlockPos pos, final int lightValue) {
        return 15728880;
    }
    
    public IBlockState func_180495_p(final BlockPos pos) {
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        if (y >= 0 && y < this.structure.length && x >= 0 && x < this.structure[y].length && z >= 0 && z < this.structure[y][x].length) {
            final int index = y * (this.data.structureLength * this.data.structureWidth) + x * this.data.structureWidth + z;
            if (index <= this.data.getLimiter()) {
                return (this.structure[y][x][z] != null) ? this.structure[y][x][z] : Blocks.field_150350_a.func_176223_P();
            }
        }
        return Blocks.field_150350_a.func_176223_P();
    }
    
    public boolean func_175623_d(final BlockPos pos) {
        return this.func_180495_p(pos).func_177230_c() == Blocks.field_150350_a;
    }
    
    public Biome func_180494_b(final BlockPos pos) {
        return null;
    }
    
    public int func_175627_a(final BlockPos pos, final EnumFacing direction) {
        return 0;
    }
    
    public WorldType func_175624_G() {
        return null;
    }
    
    public boolean isSideSolid(final BlockPos pos, final EnumFacing side, final boolean _default) {
        return false;
    }
}
