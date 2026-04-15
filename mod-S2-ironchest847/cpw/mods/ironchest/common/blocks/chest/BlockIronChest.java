// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.blocks.chest;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.stats.StatList;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.world.IWorldNameable;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.tileentity.TileEntity;
import cpw.mods.ironchest.IronChest;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityIronChest;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import net.minecraft.world.ILockableContainer;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import cpw.mods.ironchest.common.core.IronChestCreativeTabs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.material.Material;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.Block;

public class BlockIronChest extends Block
{
    public static final PropertyEnum<IronChestType> VARIANT_PROP;
    protected static final AxisAlignedBB IRON_CHEST_AABB;
    private static final EnumFacing[] validRotationAxes;
    
    public BlockIronChest() {
        super(Material.field_151573_f);
        this.setRegistryName(new ResourceLocation("ironchest:iron_chest"));
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockIronChest.VARIANT_PROP, (Comparable)IronChestType.IRON));
        this.func_149711_c(3.0f);
        this.func_149663_c("IronChest");
        this.func_149647_a(IronChestCreativeTabs.tabIronChests);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockIronChest.IRON_CHEST_AABB;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    @Nullable
    public ILockableContainer getLockableContainer(final World worldIn, final BlockPos pos) {
        return this.getContainer(worldIn, pos, false);
    }
    
    @Nullable
    public ILockableContainer getContainer(final World worldIn, final BlockPos pos, final boolean allowBlocking) {
        return null;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing heldItem, final float side, final float hitX, final float hitY) {
        final TileEntity te = worldIn.func_175625_s(pos);
        if (te == null || !(te instanceof TileEntityIronChest)) {
            return true;
        }
        if (worldIn.func_180495_p(pos.func_177984_a()).doesSideBlockChestOpening((IBlockAccess)worldIn, pos.func_177984_a(), EnumFacing.DOWN)) {
            return true;
        }
        if (worldIn.field_72995_K) {
            return true;
        }
        playerIn.openGui((Object)IronChest.instance, ((TileEntityIronChest)te).getType().ordinal(), worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        return true;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)((IronChestType)state.func_177229_b((IProperty)BlockIronChest.VARIANT_PROP)).makeEntity();
    }
    
    @SideOnly(Side.CLIENT)
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final IronChestType type : IronChestType.VALUES) {
            if (type.isValidForCreativeMode()) {
                list.add((Object)new ItemStack((Block)this, 1, type.ordinal()));
            }
        }
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockIronChest.VARIANT_PROP, (Comparable)IronChestType.VALUES[meta]);
    }
    
    public int func_176201_c(final IBlockState blockState) {
        return ((IronChestType)blockState.func_177229_b((IProperty)BlockIronChest.VARIANT_PROP)).ordinal();
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockIronChest.VARIANT_PROP });
    }
    
    public void func_176213_c(final World world, final BlockPos pos, final IBlockState state) {
        super.func_176213_c(world, pos, state);
        world.func_184138_a(pos, state, state, 3);
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity te = worldIn.func_175625_s(pos);
        if (te != null && te instanceof TileEntityIronChest) {
            final TileEntityIronChest teic = (TileEntityIronChest)te;
            teic.wasPlaced(placer, stack);
            teic.setFacing(placer.func_174811_aO().func_176734_d());
            worldIn.func_184138_a(pos, state, state, 3);
            if (stack.func_82837_s()) {
                teic.func_190575_a(stack.func_82833_r());
            }
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((IronChestType)state.func_177229_b((IProperty)BlockIronChest.VARIANT_PROP)).ordinal();
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        final TileEntityIronChest tileentity = (TileEntityIronChest)worldIn.func_175625_s(pos);
        if (tileentity != null) {
            tileentity.removeAdornments();
            InventoryHelper.func_180175_a(worldIn, pos, (IInventory)tileentity);
            worldIn.func_175666_e(pos, (Block)this);
            worldIn.func_175713_t(pos);
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityIronChest) {
            final TileEntityIronChest teic = (TileEntityIronChest)te;
            if (teic.getType().isExplosionResistant()) {
                return 10000.0f;
            }
        }
        return super.getExplosionResistance(world, pos, exploder, explosion);
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        return Container.func_178144_a(worldIn.func_175625_s(pos));
    }
    
    public EnumFacing[] getValidRotations(final World worldObj, final BlockPos pos) {
        return BlockIronChest.validRotationAxes;
    }
    
    public boolean rotateBlock(final World worldObj, final BlockPos pos, final EnumFacing axis) {
        if (worldObj.field_72995_K) {
            return false;
        }
        if (axis == EnumFacing.UP || axis == EnumFacing.DOWN) {
            final TileEntity tileEntity = worldObj.func_175625_s(pos);
            if (tileEntity instanceof TileEntityIronChest) {
                final TileEntityIronChest icte = (TileEntityIronChest)tileEntity;
                icte.rotateAround();
            }
            return true;
        }
        return false;
    }
    
    @Deprecated
    public boolean func_189539_a(final IBlockState state, final World worldIn, final BlockPos pos, final int id, final int param) {
        super.func_189539_a(state, worldIn, pos, id, param);
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        return tileentity != null && tileentity.func_145842_c(id, param);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final Random rand = (world instanceof World) ? ((World)world).field_73012_v : BlockIronChest.RANDOM;
        final TileEntity tileentity = world.func_175625_s(pos);
        for (int count = this.quantityDropped(state, fortune, rand), i = 0; i < count; ++i) {
            final Item item = this.func_180660_a(state, rand, fortune);
            if (item != Items.field_190931_a) {
                final ItemStack stack = new ItemStack(item, 1, this.func_180651_a(state));
                if (tileentity instanceof IWorldNameable && ((IWorldNameable)tileentity).func_145818_k_()) {
                    stack.func_151001_c(((IWorldNameable)tileentity).func_70005_c_());
                }
                if (state.func_177229_b((IProperty)BlockIronChest.VARIANT_PROP) == IronChestType.DIRTCHEST9000) {
                    stack.func_77983_a("dirtchest", (NBTBase)new NBTTagByte((byte)1));
                }
                drops.add((Object)stack);
            }
        }
    }
    
    public void func_180657_a(final World worldIn, final EntityPlayer player, final BlockPos pos, final IBlockState state, @Nullable final TileEntity te, final ItemStack stack) {
        if (te instanceof IWorldNameable && ((IWorldNameable)te).func_145818_k_()) {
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
            final ItemStack itemstack = new ItemStack(item, 1, this.func_180651_a(state));
            if (state.func_177229_b((IProperty)BlockIronChest.VARIANT_PROP) == IronChestType.DIRTCHEST9000) {
                itemstack.func_77983_a("dirtchest", (NBTBase)new NBTTagByte((byte)1));
            }
            itemstack.func_151001_c(((IWorldNameable)te).func_70005_c_());
            func_180635_a(worldIn, pos, itemstack);
        }
        else {
            super.func_180657_a(worldIn, player, pos, state, (TileEntity)null, stack);
        }
    }
    
    static {
        VARIANT_PROP = PropertyEnum.func_177709_a("variant", (Class)IronChestType.class);
        IRON_CHEST_AABB = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.875, 0.9375);
        validRotationAxes = new EnumFacing[] { EnumFacing.UP, EnumFacing.DOWN };
    }
}
