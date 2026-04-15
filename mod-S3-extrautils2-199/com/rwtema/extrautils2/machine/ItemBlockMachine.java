// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.machine;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.SoundCategory;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.entity.Entity;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.api.machine.MachineRegistry;
import com.rwtema.extrautils2.api.machine.Machine;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.backend.XUItemBlock;

public class ItemBlockMachine extends XUItemBlock
{
    BlockMachine machine;
    
    public ItemBlockMachine(final Block block) {
        super(block);
        this.machine = (BlockMachine)block;
        this.func_77627_a(true);
    }
    
    @Nullable
    public static Machine getMachineType(@Nonnull final ItemStack stack) {
        final NBTTagCompound tagCompound = stack.func_77978_p();
        return (tagCompound != null) ? MachineRegistry.getMachine(tagCompound.func_74779_i("Type")) : null;
    }
    
    @Nonnull
    @Override
    public String func_77653_i(@Nonnull final ItemStack stack) {
        final Machine type = getMachineType(stack);
        return BlockMachine.getDisplayName(type);
    }
    
    @Nonnull
    @Override
    public EnumActionResult onItemUse(final ItemStack stack, @Nonnull final EntityPlayer playerIn, final World worldIn, @Nonnull BlockPos pos, final EnumHand hand, @Nonnull final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!stack.func_77942_o()) {
            return EnumActionResult.FAIL;
        }
        final IBlockState iblockstate = worldIn.func_180495_p(pos);
        final Block block1 = iblockstate.func_177230_c();
        if (!block1.func_176200_f((IBlockAccess)worldIn, pos)) {
            pos = pos.func_177972_a(facing);
        }
        if (StackHelper.getStacksize(stack) == 0 || !playerIn.func_175151_a(pos, facing, stack) || !CompatHelper.canPlaceBlockHere(worldIn, this.field_150939_a, pos, false, facing, null, stack)) {
            return EnumActionResult.FAIL;
        }
        final int i = this.func_77647_b(stack.func_77960_j());
        final Machine machine = getMachineType(stack);
        if (machine == null) {
            return EnumActionResult.FAIL;
        }
        final Machine.EnergyMode mode = machine.energyMode;
        final IBlockState iblockstate2 = this.machine.xuBlockState.getStateFromDropMeta(i).func_177226_a((IProperty)XUBlockStateCreator.ROTATION_HORIZONTAL, (Comparable)playerIn.func_174811_aO()).func_177226_a((IProperty)BlockMachine.ACTIVE, (Comparable)false).func_177226_a((IProperty)BlockMachine.TYPE, (Comparable)mode);
        if (this.myPlaceBlockAt(stack, playerIn, worldIn, pos, facing, hitX, hitY, hitZ, iblockstate2)) {
            final SoundType soundtype = this.field_150939_a.func_185467_w();
            worldIn.func_184133_a(playerIn, pos, soundtype.func_185841_e(), SoundCategory.BLOCKS, (soundtype.func_185843_a() + 1.0f) / 2.0f, soundtype.func_185847_b() * 0.8f);
            StackHelper.decrease(stack);
        }
        return EnumActionResult.SUCCESS;
    }
    
    public boolean placeBlockAt(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer player, final World world, @Nonnull final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, @Nonnull final IBlockState newState) {
        final Machine machine = getMachineType(stack);
        if (machine == null) {
            return false;
        }
        final Machine.EnergyMode mode = machine.energyMode;
        final IBlockState iblockstate1 = this.machine.xuBlockState.defaultState.func_177226_a((IProperty)XUBlockStateCreator.ROTATION_HORIZONTAL, (Comparable)side).func_177226_a((IProperty)BlockMachine.ACTIVE, (Comparable)false).func_177226_a((IProperty)BlockMachine.TYPE, (Comparable)mode);
        return super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, iblockstate1);
    }
    
    public boolean myPlaceBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        if (!world.func_180501_a(pos, newState, 3)) {
            return false;
        }
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() == this.field_150939_a) {
            func_179224_a(world, player, pos, stack);
            this.field_150939_a.func_180633_a(world, pos, state, (EntityLivingBase)player, stack);
        }
        return true;
    }
}
