// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import ic2.core.block.state.IIdProvider;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.IBlockState;
import java.util.Random;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import ic2.core.ref.BlockName;

public class BlockTexGlass extends BlockMultiID<GlassType>
{
    public static BlockTexGlass create() {
        return BlockMultiID.create(BlockTexGlass.class, GlassType.class, new Object[0]);
    }
    
    private BlockTexGlass() {
        super(BlockName.glass, Material.field_151592_s);
        this.func_149711_c(5.0f);
        this.func_149752_b(180.0f);
        this.func_149672_a(SoundType.field_185853_f);
    }
    
    public int func_149745_a(final Random random) {
        return 0;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return true;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_185481_k(final IBlockState state) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public boolean canCreatureSpawn(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLiving.SpawnPlacementType type) {
        return false;
    }
    
    public boolean func_176225_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return world.func_180495_p(pos.func_177972_a(side)).func_177230_c() != this && super.func_176225_a(state, world, pos, side);
    }
    
    public enum GlassType implements IIdProvider
    {
        reinforced;
        
        @Override
        public String getName() {
            return this.name();
        }
        
        @Override
        public int getId() {
            return this.ordinal();
        }
    }
}
