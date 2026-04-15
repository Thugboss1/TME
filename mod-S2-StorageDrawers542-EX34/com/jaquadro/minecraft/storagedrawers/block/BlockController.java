// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block;

import com.google.common.base.Predicate;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.world.IBlockAccess;
import com.jaquadro.minecraft.storagedrawers.api.security.ISecurityProvider;
import java.util.EnumSet;
import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.LockAttribute;
import com.jaquadro.minecraft.storagedrawers.core.ModItems;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityController;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.SoundType;
import com.jaquadro.minecraft.storagedrawers.core.ModCreativeTabs;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import com.jaquadro.minecraft.storagedrawers.api.storage.INetworked;
import net.minecraft.block.BlockContainer;

public class BlockController extends BlockContainer implements INetworked
{
    public static final PropertyDirection FACING;
    
    public BlockController(final String registryName, final String blockName) {
        super(Material.field_151576_e);
        this.func_149663_c(blockName);
        this.setRegistryName(registryName);
        this.field_149783_u = true;
        this.func_149647_a(ModCreativeTabs.tabStorageDrawers);
        this.func_149711_c(5.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_149713_g(255);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockController.FACING, (Comparable)EnumFacing.NORTH));
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public int func_149738_a(final World world) {
        return 100;
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Item.func_150898_a((Block)this);
    }
    
    public void func_176213_c(final World world, final BlockPos pos, final IBlockState state) {
        if (!world.field_72995_K) {
            final IBlockState blockNorth = world.func_180495_p(pos.func_177978_c());
            final IBlockState blockSouth = world.func_180495_p(pos.func_177968_d());
            final IBlockState blockWest = world.func_180495_p(pos.func_177976_e());
            final IBlockState blockEast = world.func_180495_p(pos.func_177974_f());
            EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockController.FACING);
            if (facing == EnumFacing.NORTH && blockNorth.func_185913_b() && !blockSouth.func_185913_b()) {
                facing = EnumFacing.SOUTH;
            }
            if (facing == EnumFacing.SOUTH && blockSouth.func_185913_b() && !blockNorth.func_185913_b()) {
                facing = EnumFacing.NORTH;
            }
            if (facing == EnumFacing.WEST && blockWest.func_185913_b() && !blockEast.func_185913_b()) {
                facing = EnumFacing.EAST;
            }
            if (facing == EnumFacing.EAST && blockEast.func_185913_b() && !blockWest.func_185913_b()) {
                facing = EnumFacing.WEST;
            }
            world.func_180501_a(pos, state.func_177226_a((IProperty)BlockController.FACING, (Comparable)facing), 2);
        }
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)BlockController.FACING, (Comparable)placer.func_174811_aO().func_176734_d());
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack itemStack) {
        world.func_180501_a(pos, state.func_177226_a((IProperty)BlockController.FACING, (Comparable)entity.func_174811_aO().func_176734_d()), 2);
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final EnumFacing blockDir = (EnumFacing)state.func_177229_b((IProperty)BlockController.FACING);
        final TileEntityController te = this.getTileEntitySafe(world, pos);
        final ItemStack item = player.field_71071_by.func_70448_g();
        if (!item.func_190926_b() && this.toggle(world, pos, player, item.func_77973_b())) {
            return true;
        }
        if (blockDir != side) {
            return false;
        }
        if (!world.field_72995_K) {
            if (StorageDrawers.config.cache.debugTrace && item.func_190926_b()) {
                te.printDebugInfo();
            }
            te.interactPutItemsIntoInventory(player);
        }
        return true;
    }
    
    public boolean toggle(final World world, final BlockPos pos, final EntityPlayer player, final Item item) {
        if (world.field_72995_K || item == null) {
            return false;
        }
        if (item == ModItems.drawerKey) {
            this.toggle(world, pos, player, EnumKeyType.DRAWER);
        }
        else if (item == ModItems.shroudKey) {
            this.toggle(world, pos, player, EnumKeyType.CONCEALMENT);
        }
        else if (item == ModItems.quantifyKey) {
            this.toggle(world, pos, player, EnumKeyType.QUANTIFY);
        }
        else {
            if (item != ModItems.personalKey) {
                return false;
            }
            this.toggle(world, pos, player, EnumKeyType.PERSONAL);
        }
        return true;
    }
    
    public void toggle(final World world, final BlockPos pos, final EntityPlayer player, final EnumKeyType keyType) {
        if (world.field_72995_K) {
            return;
        }
        final TileEntityController te = this.getTileEntitySafe(world, pos);
        if (te == null) {
            return;
        }
        switch (keyType) {
            case DRAWER: {
                te.toggleLock(EnumSet.allOf(LockAttribute.class), LockAttribute.LOCK_POPULATED, player.func_146103_bH());
                break;
            }
            case CONCEALMENT: {
                te.toggleShroud(player.func_146103_bH());
                break;
            }
            case QUANTIFY: {
                te.toggleQuantified(player.func_146103_bH());
                break;
            }
            case PERSONAL: {
                final String securityKey = ModItems.personalKey.getSecurityProviderKey(0);
                final ISecurityProvider provider = StorageDrawers.securityRegistry.getProvider(securityKey);
                te.toggleProtection(player.func_146103_bH(), provider);
                break;
            }
        }
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return state == null || state.func_177229_b((IProperty)BlockController.FACING) != side;
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        if (world.field_72995_K) {
            return;
        }
        final TileEntityController te = this.getTileEntitySafe(world, pos);
        if (te == null) {
            return;
        }
        te.updateCache();
        world.func_175684_a(pos, (Block)this, this.func_149738_a(world));
    }
    
    public IBlockState func_176203_a(final int meta) {
        EnumFacing facing = EnumFacing.func_82600_a(meta);
        if (facing.func_176740_k() == EnumFacing.Axis.Y) {
            facing = EnumFacing.NORTH;
        }
        return this.func_176223_P().func_177226_a((IProperty)BlockController.FACING, (Comparable)facing);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockController.FACING)).func_176745_a();
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockController.FACING });
    }
    
    public TileEntityController createNewTileEntity(final World world, final int meta) {
        return new TileEntityController();
    }
    
    public TileEntityController getTileEntity(final IBlockAccess blockAccess, final BlockPos pos) {
        final TileEntity tile = blockAccess.func_175625_s(pos);
        return (tile instanceof TileEntityController) ? ((TileEntityController)tile) : null;
    }
    
    public TileEntityController getTileEntitySafe(final World world, final BlockPos pos) {
        TileEntityController tile = this.getTileEntity((IBlockAccess)world, pos);
        if (tile == null) {
            tile = this.createNewTileEntity(world, 0);
            world.func_175690_a(pos, (TileEntity)tile);
        }
        return tile;
    }
    
    static {
        FACING = PropertyDirection.func_177712_a("facing", (Predicate)EnumFacing.Plane.HORIZONTAL);
    }
}
