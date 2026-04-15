// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.block;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.item.Item;
import net.minecraft.world.IWorldNameable;
import net.minecraft.init.Items;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.stats.StatList;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import thelm.packagedauto.tile.TileBase;
import net.minecraft.world.World;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import thelm.packagedauto.client.IModelRegister;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.Block;

public abstract class BlockBase extends Block implements ITileEntityProvider, IModelRegister
{
    public BlockBase(final Material material) {
        super(material);
    }
    
    public BlockBase(final Material material, final MapColor mapColor) {
        super(material, mapColor);
    }
    
    public abstract TileBase createNewTileEntity(final World p0, final int p1);
    
    public void func_180657_a(final World worldIn, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity te, final ItemStack stack) {
        if (te instanceof TileBase && ((TileBase)te).func_145818_k_()) {
            player.func_71029_a(StatList.func_188055_a((Block)this));
            player.func_71020_j(0.005f);
            if (worldIn.field_72995_K) {
                return;
            }
            final int i = EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, stack);
            final Item item = this.func_180660_a(state, worldIn.field_73012_v, i);
            if (item == Items.field_190931_a) {
                return;
            }
            final ItemStack itemstack = new ItemStack(item, this.func_149745_a(worldIn.field_73012_v));
            itemstack.func_151001_c(((IWorldNameable)te).func_70005_c_());
            func_180635_a(worldIn, pos, itemstack);
        }
        else {
            super.func_180657_a(worldIn, player, pos, state, te, stack);
        }
    }
    
    public boolean func_189539_a(final IBlockState state, final World worldIn, final BlockPos pos, final int id, final int param) {
        super.func_189539_a(state, worldIn, pos, id, param);
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        return tileentity != null && tileentity.func_145842_c(id, param);
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (playerIn.func_70093_af()) {
            return false;
        }
        if (!worldIn.field_72995_K) {
            playerIn.openGui((Object)"packagedauto", facing.func_176745_a(), worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            return true;
        }
        return true;
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        super.func_180633_a(worldIn, pos, state, placer, stack);
        if (!worldIn.field_72995_K) {
            final TileEntity tileentity = worldIn.func_175625_s(pos);
            if (tileentity instanceof TileBase) {
                if (stack.func_82837_s()) {
                    ((TileBase)tileentity).setCustomName(stack.func_82833_r());
                }
                if (placer instanceof EntityPlayer) {
                    ((TileBase)tileentity).setOwner((EntityPlayer)placer);
                }
            }
        }
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        if (tileentity instanceof TileBase) {
            InventoryHelper.func_180175_a(worldIn, pos, (IInventory)((TileBase)tileentity).getInventory());
            worldIn.func_175666_e(pos, (Block)this);
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        if (tileentity instanceof TileBase) {
            return ((TileBase)tileentity).getComparatorSignal();
        }
        return 0;
    }
}
