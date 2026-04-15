// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import java.util.Random;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.alchemyArray.AlchemyArrayEffectUpdraft;
import net.minecraft.init.Items;
import WayofTime.bloodmagic.alchemyArray.AlchemyArrayEffectMovement;
import WayofTime.bloodmagic.tile.TileInventory;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.tile.TileAlchemyArray;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.Block;

public class BlockAlchemyArray extends Block
{
    protected static final AxisAlignedBB ARRAY_AABB;
    
    public BlockAlchemyArray() {
        super(Material.field_151580_n);
        this.func_149663_c("bloodmagic.alchemyArray");
        this.func_149711_c(0.1f);
    }
    
    public void func_185477_a(final IBlockState state, final World worldIn, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean p_185477_7_) {
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileAlchemyArray) {
            ((TileAlchemyArray)tile).onEntityCollidedWithBlock(state, entity);
        }
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockAlchemyArray.ARRAY_AABB;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176214_u(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileAlchemyArray array = (TileAlchemyArray)world.func_175625_s(pos);
        if (array == null) {
            return false;
        }
        if (player.func_70093_af() && array.rotateCooldown == 0) {
            array.setRotation(array.getRotation().func_176746_e());
            array.rotateCooldown = 5;
            world.func_184138_a(pos, state, state, 3);
            return false;
        }
        final ItemStack playerItem = player.func_184586_b(hand);
        if (!playerItem.func_190926_b()) {
            if (array.func_70301_a(0).func_190926_b()) {
                Utils.insertItemToTile(array, player, 0);
            }
            else {
                if (array.func_70301_a(0).func_190926_b()) {
                    return true;
                }
                Utils.insertItemToTile(array, player, 1);
                array.attemptCraft();
            }
            if ((array.arrayEffect instanceof AlchemyArrayEffectMovement && (playerItem.func_77973_b() == Items.field_151137_ax || playerItem.func_77973_b() == Items.field_151008_G)) || (array.arrayEffect instanceof AlchemyArrayEffectUpdraft && (playerItem.func_77973_b() == Items.field_151008_G || playerItem.func_77973_b() == Items.field_151114_aO))) {
                int i = 0;
                while (i < array.func_70302_i_()) {
                    final ItemStack stack = array.func_70301_a(i);
                    if (ItemStack.func_179545_c(stack, playerItem)) {
                        if (stack.func_190916_E() < 127) {
                            stack.func_190920_e(stack.func_190916_E() + 1);
                            playerItem.func_190918_g(1);
                            break;
                        }
                        break;
                    }
                    else {
                        ++i;
                    }
                }
                world.func_184138_a(pos, state, state, 3);
                return true;
            }
        }
        world.func_184138_a(pos, state, state, 3);
        return true;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack(RegistrarBloodMagicItems.ARCANE_ASHES);
    }
    
    public int func_149745_a(final Random random) {
        return 0;
    }
    
    public void func_180663_b(final World world, final BlockPos blockPos, final IBlockState blockState) {
        final TileAlchemyArray alchemyArray = (TileAlchemyArray)world.func_175625_s(blockPos);
        if (alchemyArray != null) {
            alchemyArray.dropItems();
        }
        super.func_180663_b(world, blockPos, blockState);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileAlchemyArray();
    }
    
    static {
        ARRAY_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.1, 1.0);
    }
}
