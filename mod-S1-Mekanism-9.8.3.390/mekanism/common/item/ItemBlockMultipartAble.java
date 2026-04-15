// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import mcmultipart.api.slot.IPartSlot;
import mcmultipart.api.multipart.IMultipart;
import java.util.Optional;
import mcmultipart.api.container.IMultipartContainer;
import mcmultipart.api.multipart.MultipartHelper;
import net.minecraft.block.SoundType;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.Entity;
import mekanism.common.integration.multipart.MultipartMekanism;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.IBlockAccess;
import mekanism.common.Mekanism;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public abstract class ItemBlockMultipartAble extends ItemBlock
{
    public ItemBlockMultipartAble(final Block block) {
        super(block);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, @Nonnull BlockPos pos, @Nonnull final EnumHand hand, @Nonnull final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        IBlockState iblockstate = worldIn.func_180495_p(pos);
        final Block block = iblockstate.func_177230_c();
        final ItemStack itemstack = player.func_184586_b(hand);
        if (itemstack.func_190926_b()) {
            return EnumActionResult.FAIL;
        }
        if (Mekanism.hooks.MCMPLoaded) {
            if (!block.func_176200_f((IBlockAccess)worldIn, pos) && !this.hasFreeMultiPartSpot(itemstack, worldIn, pos, iblockstate, facing)) {
                pos = pos.func_177972_a(facing);
                iblockstate = worldIn.func_180495_p(pos);
            }
        }
        else if (!block.func_176200_f((IBlockAccess)worldIn, pos)) {
            pos = pos.func_177972_a(facing);
        }
        if (player.func_175151_a(pos, facing, itemstack) && this.mayPlace(itemstack, worldIn, pos, iblockstate, hand, facing)) {
            final int i = this.func_77647_b(itemstack.func_77960_j());
            IBlockState iblockstate2 = this.field_150939_a.getStateForPlacement(worldIn, pos, facing, hitX, hitY, hitZ, i, (EntityLivingBase)player, hand);
            boolean flag;
            if (Mekanism.hooks.MCMPLoaded) {
                flag = MultipartMekanism.placeMultipartBlock(this.field_150939_a, itemstack, player, worldIn, pos, facing, hitX, hitY, hitZ, iblockstate2);
            }
            else {
                flag = this.placeBlockAt(itemstack, player, worldIn, pos, facing, hitX, hitY, hitZ, iblockstate2);
            }
            if (flag) {
                iblockstate2 = worldIn.func_180495_p(pos);
                final SoundType soundtype = iblockstate2.func_177230_c().getSoundType(iblockstate2, worldIn, pos, (Entity)player);
                worldIn.func_184133_a(player, pos, soundtype.func_185841_e(), SoundCategory.BLOCKS, (soundtype.func_185843_a() + 1.0f) / 2.0f, soundtype.func_185847_b() * 0.8f);
                itemstack.func_190918_g(1);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    private boolean mayPlace(final ItemStack itemstack, final World worldIn, final BlockPos pos, final IBlockState state, final EnumHand hand, final EnumFacing facing) {
        if (!Mekanism.hooks.MCMPLoaded) {
            return worldIn.func_190527_a(this.field_150939_a, pos, false, facing, (Entity)null);
        }
        return worldIn.func_190527_a(this.field_150939_a, pos, false, facing, (Entity)null) || this.hasFreeMultiPartSpot(itemstack, worldIn, pos, state, facing);
    }
    
    private boolean hasFreeMultiPartSpot(final ItemStack itemstack, final World worldIn, final BlockPos pos, final IBlockState state, final EnumFacing facing) {
        final Optional<IMultipartContainer> container;
        if (!Mekanism.hooks.MCMPLoaded || !(container = MultipartHelper.getContainer((IBlockAccess)worldIn, pos)).isPresent()) {
            return false;
        }
        final IMultipart multipart = this.getMultiPart();
        final IPartSlot slot = multipart.getSlotForPlacement(worldIn, pos, state, facing, 0.0f, 0.0f, 0.0f, (EntityLivingBase)null);
        return container.get().canAddPart(slot, this.field_150939_a.getStateForPlacement(worldIn, pos, facing, 0.0f, 0.0f, 0.0f, itemstack.func_77960_j(), (EntityLivingBase)null, EnumHand.MAIN_HAND));
    }
    
    @net.minecraftforge.fml.common.Optional.Method(modid = "mcmultipart")
    protected abstract IMultipart getMultiPart();
    
    public boolean func_179222_a(final World worldIn, @Nonnull final BlockPos pos, @Nonnull final EnumFacing side, @Nonnull final EntityPlayer player, final ItemStack stack) {
        return super.func_179222_a(worldIn, pos, side, player, stack) || (Mekanism.hooks.MCMPLoaded && MultipartHelper.getContainer((IBlockAccess)worldIn, pos).isPresent());
    }
    
    public boolean placeBlockAt(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer player, final World world, @Nonnull final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, @Nonnull final IBlockState newState) {
        return world.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)world, pos) && super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState);
    }
}
