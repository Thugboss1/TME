// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraft.entity.EntityLivingBase;
import thecodex6824.thaumicaugmentation.api.block.property.IWardOpenedBlock;
import thecodex6824.thaumicaugmentation.api.block.property.IHorizontallyDirectionalBlock;
import thecodex6824.thaumicaugmentation.api.block.property.door.IArcaneDoorOpen;
import net.minecraft.block.BlockDoor;
import thecodex6824.thaumicaugmentation.api.block.property.door.IArcaneDoorHinge;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.door.IArcaneDoorHalf;
import net.minecraft.block.SoundType;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemArcaneDoor extends ItemTABase
{
    public ItemArcaneDoor() {
        super(new String[] { "greatwood", "thaumium", "silverwood" });
    }
    
    public IRarity getForgeRarity(final ItemStack stack) {
        return TAMaterials.RARITY_ARCANE;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final IBlockState iblockstate = world.func_180495_p(pos);
        final Block block = iblockstate.func_177230_c();
        if (!block.func_176200_f((IBlockAccess)world, pos)) {
            pos = pos.func_177972_a(facing);
        }
        final ItemStack itemstack = player.func_184586_b(hand);
        Block toPlace = null;
        if (itemstack.func_77960_j() == 0) {
            toPlace = TABlocks.ARCANE_DOOR_GREATWOOD;
        }
        else if (itemstack.func_77960_j() == 1) {
            toPlace = TABlocks.ARCANE_DOOR_THAUMIUM;
        }
        else {
            toPlace = TABlocks.ARCANE_DOOR_SILVERWOOD;
        }
        if (player.func_175151_a(pos, facing, itemstack) && toPlace.func_176196_c(world, pos)) {
            final EnumFacing enumfacing = player.func_174811_aO();
            final int i = enumfacing.func_82601_c();
            final int j = enumfacing.func_82599_e();
            final boolean flag = (i < 0 && hitZ < 0.5f) || (i > 0 && hitZ > 0.5f) || (j < 0 && hitX > 0.5f) || (j > 0 && hitX < 0.5f);
            placeDoor(player, itemstack, world, pos, enumfacing, toPlace, flag);
            final SoundType soundtype = world.func_180495_p(pos).func_177230_c().getSoundType(world.func_180495_p(pos), world, pos, (Entity)player);
            world.func_184133_a(player, pos, soundtype.func_185841_e(), SoundCategory.BLOCKS, (soundtype.func_185843_a() + 1.0f) / 2.0f, soundtype.func_185847_b() * 0.8f);
            itemstack.func_190918_g(1);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    protected static void placeDoor(final EntityPlayer player, final ItemStack stack, final World worldIn, final BlockPos pos, final EnumFacing facing, final Block door, boolean isRightHinge) {
        final BlockPos blockpos = pos.func_177972_a(facing.func_176746_e());
        final BlockPos blockpos2 = pos.func_177972_a(facing.func_176735_f());
        final int i = (worldIn.func_180495_p(blockpos2).func_185915_l() + worldIn.func_180495_p(blockpos2.func_177984_a()).func_185915_l()) ? 1 : 0;
        final int j = (worldIn.func_180495_p(blockpos).func_185915_l() + worldIn.func_180495_p(blockpos.func_177984_a()).func_185915_l()) ? 1 : 0;
        final boolean flag = worldIn.func_180495_p(blockpos2).func_177230_c() == door || worldIn.func_180495_p(blockpos2.func_177984_a()).func_177230_c() == door;
        final boolean flag2 = worldIn.func_180495_p(blockpos).func_177230_c() == door || worldIn.func_180495_p(blockpos.func_177984_a()).func_177230_c() == door;
        if ((!flag || flag2) && j <= i) {
            if ((flag2 && !flag) || j < i) {
                isRightHinge = false;
            }
        }
        else {
            isRightHinge = true;
        }
        final BlockPos blockpos3 = pos.func_177984_a();
        worldIn.func_180501_a(pos, door.func_176223_P().func_177226_a((IProperty)IArcaneDoorHalf.DOOR_HALF, (Comparable)IArcaneDoorHalf.ArcaneDoorHalf.LOWER).func_177226_a((IProperty)IArcaneDoorHinge.HINGE_SIDE, (Comparable)(isRightHinge ? BlockDoor.EnumHingePosition.RIGHT : BlockDoor.EnumHingePosition.LEFT)).func_177226_a((IProperty)IArcaneDoorOpen.DOOR_OPEN, (Comparable)false), 2);
        worldIn.func_180501_a(blockpos3, door.func_176223_P().func_177226_a((IProperty)IArcaneDoorHalf.DOOR_HALF, (Comparable)IArcaneDoorHalf.ArcaneDoorHalf.UPPER).func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)facing).func_177226_a((IProperty)IWardOpenedBlock.WARD_OPENED, (Comparable)false), 2);
        worldIn.func_180495_p(pos).func_177230_c().func_180633_a(worldIn, pos, worldIn.func_180495_p(pos), (EntityLivingBase)player, stack);
        worldIn.func_175685_c(pos, door, false);
        worldIn.func_175685_c(blockpos3, door, false);
    }
}
