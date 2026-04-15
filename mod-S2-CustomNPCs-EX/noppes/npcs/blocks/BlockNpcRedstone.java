// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.blocks;

import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.util.EnumBlockRenderType;
import noppes.npcs.blocks.tiles.TileRedstoneBlock;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.CustomNpcsPermissions;
import noppes.npcs.CustomItems;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import noppes.npcs.util.IPermission;

public class BlockNpcRedstone extends BlockInterface implements IPermission
{
    public static final PropertyBool ACTIVE;
    
    public BlockNpcRedstone() {
        super(Material.field_151576_e);
    }
    
    public boolean func_180639_a(final World par1World, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (par1World.field_72995_K) {
            return false;
        }
        final ItemStack currentItem = player.field_71071_by.func_70448_g();
        if (currentItem != null && currentItem.func_77973_b() == CustomItems.wand && CustomNpcsPermissions.hasPermission(player, CustomNpcsPermissions.EDIT_BLOCKS)) {
            NoppesUtilServer.sendOpenGui(player, EnumGuiType.RedstoneBlock, null, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            return true;
        }
        return false;
    }
    
    public void func_176213_c(final World par1World, final BlockPos pos, final IBlockState state) {
        par1World.func_175685_c(pos, (Block)this, false);
        par1World.func_175685_c(pos.func_177977_b(), (Block)this, false);
        par1World.func_175685_c(pos.func_177984_a(), (Block)this, false);
        par1World.func_175685_c(pos.func_177976_e(), (Block)this, false);
        par1World.func_175685_c(pos.func_177974_f(), (Block)this, false);
        par1World.func_175685_c(pos.func_177968_d(), (Block)this, false);
        par1World.func_175685_c(pos.func_177978_c(), (Block)this, false);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entityliving, final ItemStack item) {
        if (entityliving instanceof EntityPlayer && !world.field_72995_K) {
            NoppesUtilServer.sendOpenGui((EntityPlayer)entityliving, EnumGuiType.RedstoneBlock, null, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
    }
    
    public void func_176206_d(final World par1World, final BlockPos pos, final IBlockState state) {
        this.func_176213_c(par1World, pos, state);
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos, final EnumFacing side) {
        return this.isActivated(state);
    }
    
    public int func_176211_b(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return this.isActivated(state);
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((boolean)state.func_177229_b((IProperty)BlockNpcRedstone.ACTIVE)) ? 1 : 0;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockNpcRedstone.ACTIVE, (Comparable)false);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockNpcRedstone.ACTIVE });
    }
    
    public int isActivated(final IBlockState state) {
        return state.func_177229_b((IProperty)BlockNpcRedstone.ACTIVE) ? 15 : 0;
    }
    
    public TileEntity func_149915_a(final World var1, final int var2) {
        return new TileRedstoneBlock();
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    @Override
    public boolean isAllowed(final EnumPacketServer e) {
        return e == EnumPacketServer.SaveTileEntity;
    }
    
    static {
        ACTIVE = PropertyBool.func_177716_a("active");
    }
}
