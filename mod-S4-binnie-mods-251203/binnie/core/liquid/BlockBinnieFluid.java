// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.liquid;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.block.properties.IProperty;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.Fluid;
import java.awt.Color;
import forestry.api.core.IItemModelRegister;
import net.minecraftforge.fluids.BlockFluidClassic;

public class BlockBinnieFluid extends BlockFluidClassic implements IItemModelRegister
{
    private final boolean flammable;
    private final int flammability;
    private final Color color;
    
    public BlockBinnieFluid(final FluidType binnieFluid) {
        this(binnieFluid, 0, false);
    }
    
    public BlockBinnieFluid(final FluidType binnieFluid, final int flammability, final boolean flammable) {
        this(binnieFluid.getFluid(), flammability, flammable, binnieFluid.getParticleColor());
    }
    
    private BlockBinnieFluid(final Fluid fluid, final int flammability, final boolean flammable, final Color color) {
        super(fluid, Material.field_151586_h);
        this.setDensity(fluid.getDensity());
        this.flammability = flammability;
        this.flammable = flammable;
        this.color = color;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        final double d0 = pos.func_177958_n();
        final double d2 = pos.func_177956_o();
        final double d3 = pos.func_177952_p();
        if (this.field_149764_J == Material.field_151586_h) {
            final int i = (int)stateIn.func_177229_b((IProperty)BlockBinnieFluid.LEVEL);
            if (i > 0 && i < 8) {
                if (rand.nextInt(64) == 0) {
                    worldIn.func_184134_a(d0 + 0.5, d2 + 0.5, d3 + 0.5, SoundEvents.field_187917_gq, SoundCategory.BLOCKS, rand.nextFloat() * 0.25f + 0.75f, rand.nextFloat() + 0.5f, false);
                }
            }
            else if (rand.nextInt(10) == 0) {
                worldIn.func_175688_a(EnumParticleTypes.SUSPENDED, d0 + rand.nextFloat(), d2 + rand.nextFloat(), d3 + rand.nextFloat(), 0.0, 0.0, 0.0, new int[0]);
            }
        }
        if (this.field_149764_J == Material.field_151587_i && worldIn.func_180495_p(pos.func_177984_a()).func_185904_a() == Material.field_151579_a && !worldIn.func_180495_p(pos.func_177984_a()).func_185914_p()) {
            if (rand.nextInt(100) == 0) {
                final double d4 = d0 + rand.nextFloat();
                final double d5 = d2 + stateIn.func_185900_c((IBlockAccess)worldIn, pos).field_72337_e;
                final double d6 = d3 + rand.nextFloat();
                worldIn.func_175688_a(EnumParticleTypes.LAVA, d4, d5, d6, 0.0, 0.0, 0.0, new int[0]);
                worldIn.func_184134_a(d4, d5, d6, SoundEvents.field_187662_cZ, SoundCategory.BLOCKS, 0.2f + rand.nextFloat() * 0.2f, 0.9f + rand.nextFloat() * 0.15f, false);
            }
            if (rand.nextInt(200) == 0) {
                worldIn.func_184134_a(d0, d2, d3, SoundEvents.field_187656_cX, SoundCategory.BLOCKS, 0.2f + rand.nextFloat() * 0.2f, 0.9f + rand.nextFloat() * 0.15f, false);
            }
        }
        if (rand.nextInt(10) == 0 && worldIn.func_180495_p(pos.func_177977_b()).func_185896_q()) {
            final Material material = worldIn.func_180495_p(pos.func_177979_c(2)).func_185904_a();
            if (!material.func_76230_c() && !material.func_76224_d()) {
                final double d7 = d0 + rand.nextFloat();
                final double d8 = d2 - 1.05;
                final double d9 = d3 + rand.nextFloat();
                if (this.field_149764_J == Material.field_151586_h) {
                    worldIn.func_175688_a(EnumParticleTypes.DRIP_WATER, d7, d8, d9, 0.0, 0.0, 0.0, new int[0]);
                }
                else {
                    worldIn.func_175688_a(EnumParticleTypes.DRIP_LAVA, d7, d8, d9, 0.0, 0.0, 0.0, new int[0]);
                }
            }
        }
    }
    
    public boolean canDisplace(final IBlockAccess world, final BlockPos pos) {
        final IBlockState blockState = world.func_180495_p(pos);
        return !blockState.func_185904_a().func_76224_d() && super.canDisplace(world, pos);
    }
    
    public boolean displaceIfPossible(final World world, final BlockPos pos) {
        final IBlockState blockState = world.func_180495_p(pos);
        return !blockState.func_185904_a().func_76224_d() && super.displaceIfPossible(world, pos);
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return this.flammable ? 30 : 0;
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, @Nullable final EnumFacing face) {
        return this.flammability;
    }
    
    private static boolean isFlammable(final IBlockAccess world, final BlockPos pos) {
        final IBlockState blockState = world.func_180495_p(pos);
        final Block block = blockState.func_177230_c();
        return block.isFlammable(world, pos, EnumFacing.UP);
    }
    
    public boolean isFlammable(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return this.flammable;
    }
    
    public boolean isFireSource(final World world, final BlockPos pos, final EnumFacing side) {
        return this.flammable && this.flammability == 0;
    }
    
    public Color getColor() {
        return this.color;
    }
    
    public Material func_149688_o(final IBlockState state) {
        if (this.temperature > 505) {
            return Material.field_151587_i;
        }
        return super.func_149688_o(state);
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        super.func_180650_b(world, pos, state, rand);
        int x = pos.func_177958_n();
        int y = pos.func_177956_o();
        int z = pos.func_177952_p();
        if (this.func_149688_o(state) == Material.field_151587_i) {
            final int rangeUp = rand.nextInt(3);
            for (int i = 0; i < rangeUp; ++i) {
                x += rand.nextInt(3) - 1;
                ++y;
                z += rand.nextInt(3) - 1;
                final IBlockState blockState = world.func_180495_p(new BlockPos(x, y, z));
                if (blockState.func_185904_a() == Material.field_151579_a) {
                    if (isNeighborFlammable(world, x, y, z)) {
                        world.func_175656_a(new BlockPos(x, y, z), Blocks.field_150480_ab.func_176223_P());
                        return;
                    }
                }
                else if (blockState.func_185904_a().func_76230_c()) {
                    return;
                }
            }
            if (rangeUp == 0) {
                final int startX = x;
                final int startZ = z;
                for (int j = 0; j < 3; ++j) {
                    x = startX + rand.nextInt(3) - 1;
                    z = startZ + rand.nextInt(3) - 1;
                    final BlockPos posAbove = new BlockPos(pos.func_177958_n(), y + 1, z);
                    if (world.func_175623_d(posAbove) && isFlammable((IBlockAccess)world, new BlockPos(x, y, z))) {
                        world.func_175656_a(posAbove, Blocks.field_150480_ab.func_176223_P());
                    }
                }
            }
        }
        final int flammability = this.getFlammability((IBlockAccess)world, pos, null);
        if (flammability > 0) {
            final float explosionSize = 4.0f * flammability / 300.0f;
            if (explosionSize > 1.0 && isNearFire(world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p())) {
                world.func_175656_a(pos, Blocks.field_150480_ab.func_176223_P());
                world.func_72885_a((Entity)null, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), explosionSize, true, true);
            }
        }
    }
    
    private static boolean isNeighborFlammable(final World world, final int x, final int y, final int z) {
        return isFlammable((IBlockAccess)world, new BlockPos(x - 1, y, z)) || isFlammable((IBlockAccess)world, new BlockPos(x + 1, y, z)) || isFlammable((IBlockAccess)world, new BlockPos(x, y, z - 1)) || isFlammable((IBlockAccess)world, new BlockPos(x, y, z + 1)) || isFlammable((IBlockAccess)world, new BlockPos(x, y - 1, z)) || isFlammable((IBlockAccess)world, new BlockPos(x, y + 1, z));
    }
    
    private static boolean isNearFire(final World world, final int x, final int y, final int z) {
        final AxisAlignedBB boundingBox = new AxisAlignedBB((double)(x - 1), (double)(y - 1), (double)(z - 1), (double)(x + 1), (double)(y + 1), (double)(z + 1));
        return world.func_147470_e(boundingBox);
    }
}
