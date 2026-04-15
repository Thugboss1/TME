// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.block;

import net.minecraft.util.EnumBlockRenderType;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalBlocks;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.util.math.Vec3i;
import net.minecraft.entity.Entity;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalItems;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import arcaratus.bloodarsenal.util.IComplexVariantProvider;
import net.minecraft.block.BlockTripWire;

public class BlockBloodBurnedString extends BlockTripWire implements IComplexVariantProvider, IBABlock
{
    public BlockBloodBurnedString(final String name) {
        this.func_149663_c("bloodarsenal." + name);
        this.setRegistryName(name);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockBloodBurnedString.field_185747_B;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }
    
    @Nullable
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return RegistrarBloodArsenalItems.BLOOD_BURNED_STRING;
    }
    
    public ItemStack func_185473_a(final World worldIn, final BlockPos pos, final IBlockState state) {
        return new ItemStack(RegistrarBloodArsenalItems.BLOOD_BURNED_STRING);
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return state.func_177226_a((IProperty)BlockBloodBurnedString.field_176296_O, (Comparable)isConnectedTo(worldIn, pos, EnumFacing.NORTH)).func_177226_a((IProperty)BlockBloodBurnedString.field_176291_P, (Comparable)isConnectedTo(worldIn, pos, EnumFacing.EAST)).func_177226_a((IProperty)BlockBloodBurnedString.field_176289_Q, (Comparable)isConnectedTo(worldIn, pos, EnumFacing.SOUTH)).func_177226_a((IProperty)BlockBloodBurnedString.field_176292_R, (Comparable)isConnectedTo(worldIn, pos, EnumFacing.WEST));
    }
    
    public void func_176213_c(final World worldIn, final BlockPos pos, final IBlockState state) {
        worldIn.func_180501_a(pos, state, 3);
    }
    
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        if (!worldIn.field_72995_K) {
            if (!(boolean)state.func_177229_b((IProperty)BlockBloodBurnedString.field_176293_a)) {
                this.updateState(worldIn, pos);
            }
            final Random rand = new Random();
            if (rand.nextInt(5) == 4) {
                entityIn.func_70015_d(3);
            }
        }
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        if (!worldIn.field_72995_K && (boolean)worldIn.func_180495_p(pos).func_177229_b((IProperty)BlockBloodBurnedString.field_176293_a)) {
            this.updateState(worldIn, pos);
        }
    }
    
    private void updateState(final World worldIn, final BlockPos pos) {
        IBlockState iblockstate = worldIn.func_180495_p(pos);
        final boolean flag = (boolean)iblockstate.func_177229_b((IProperty)BlockBloodBurnedString.field_176293_a);
        boolean flag2 = false;
        final List<? extends Entity> list = worldIn.func_72839_b((Entity)null, iblockstate.func_185900_c((IBlockAccess)worldIn, pos).func_186670_a(pos));
        if (!list.isEmpty()) {
            for (final Entity entity : list) {
                if (!entity.func_145773_az()) {
                    flag2 = true;
                    break;
                }
            }
        }
        if (flag2 != flag) {
            iblockstate = iblockstate.func_177226_a((IProperty)BlockBloodBurnedString.field_176293_a, (Comparable)flag2);
            worldIn.func_180501_a(pos, iblockstate, 3);
        }
        if (flag2) {
            worldIn.func_175684_a(new BlockPos((Vec3i)pos), (Block)this, this.func_149738_a(worldIn));
        }
    }
    
    private static boolean isConnectedTo(final IBlockAccess worldIn, final BlockPos pos, final EnumFacing direction) {
        return worldIn.func_180495_p(pos.func_177972_a(direction)).func_177230_c() == RegistrarBloodArsenalBlocks.BLOCK_BLOOD_BURNED_STRING;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public IProperty[] getIgnoredProperties() {
        return new IProperty[] { (IProperty)BlockBloodBurnedString.field_176295_N, (IProperty)BlockBloodBurnedString.field_176293_a };
    }
}
