// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.blocks.shulker;

import cpw.mods.ironchest.common.core.IronChestBlocks;
import net.minecraft.nbt.NBTBase;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.block.material.EnumPushReaction;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.tileentity.TileEntity;
import cpw.mods.ironchest.IronChest;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityIronShulkerBox;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.state.IBlockState;
import cpw.mods.ironchest.common.core.IronChestCreativeTabs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.Block;

public class BlockIronShulkerBox extends Block
{
    public static final PropertyEnum<IronShulkerBoxType> VARIANT_PROP;
    private final EnumDyeColor color;
    private EnumFacing facingDirection;
    
    public BlockIronShulkerBox(final EnumDyeColor colorIn, final String nameIn) {
        super(Material.field_151573_f);
        this.color = colorIn;
        this.setRegistryName(nameIn);
        this.func_149663_c("IronShulkerBox" + colorIn.func_176610_l());
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockIronShulkerBox.VARIANT_PROP, (Comparable)IronShulkerBoxType.IRON));
        this.func_149711_c(3.0f);
        this.func_149647_a(IronChestCreativeTabs.tabIronChests);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_176214_u(final IBlockState state) {
        return true;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_190946_v(final IBlockState state) {
        return true;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing heldItem, final float side, final float hitX, final float hitY) {
        if (worldIn.field_72995_K) {
            return true;
        }
        if (playerIn.func_175149_v()) {
            return true;
        }
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        if (tileentity instanceof TileEntityIronShulkerBox) {
            final EnumFacing enumfacing = ((TileEntityIronShulkerBox)tileentity).getFacing();
            boolean flag;
            if (((TileEntityIronShulkerBox)tileentity).getAnimationStatus() == TileEntityIronShulkerBox.AnimationStatus.CLOSED) {
                final AxisAlignedBB axisalignedbb = BlockIronShulkerBox.field_185505_j.func_72321_a((double)(0.5f * enumfacing.func_82601_c()), (double)(0.5f * enumfacing.func_96559_d()), (double)(0.5f * enumfacing.func_82599_e())).func_191195_a((double)enumfacing.func_82601_c(), (double)enumfacing.func_96559_d(), (double)enumfacing.func_82599_e());
                flag = !worldIn.func_184143_b(axisalignedbb.func_186670_a(pos.func_177972_a(enumfacing)));
            }
            else {
                flag = true;
            }
            if (flag) {
                playerIn.openGui((Object)IronChest.instance, ((TileEntityIronShulkerBox)tileentity).getType().ordinal(), worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            }
            return true;
        }
        return false;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)((IronShulkerBoxType)state.func_177229_b((IProperty)BlockIronShulkerBox.VARIANT_PROP)).makeEntity(this.color);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final IronShulkerBoxType type : IronShulkerBoxType.VALUES) {
            if (type.isValidForCreativeMode()) {
                list.add((Object)new ItemStack((Block)this, 1, type.ordinal()));
            }
        }
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockIronShulkerBox.VARIANT_PROP, (Comparable)IronShulkerBoxType.VALUES[meta]);
    }
    
    public int func_176201_c(final IBlockState blockState) {
        return ((IronShulkerBoxType)blockState.func_177229_b((IProperty)BlockIronShulkerBox.VARIANT_PROP)).ordinal();
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockIronShulkerBox.VARIANT_PROP });
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        this.facingDirection = facing;
        return super.func_180642_a(worldIn, pos, facing, hitX, hitY, hitZ, meta, placer);
    }
    
    public void func_176213_c(final World world, final BlockPos pos, final IBlockState state) {
        super.func_176213_c(world, pos, state);
        world.func_184138_a(pos, state, state, 3);
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        if (stack.func_82837_s()) {
            final TileEntity tileentity = worldIn.func_175625_s(pos);
            if (tileentity instanceof TileEntityIronShulkerBox) {
                ((TileEntityIronShulkerBox)tileentity).func_190575_a(stack.func_82833_r());
                ((TileEntityIronShulkerBox)tileentity).setFacing(this.facingDirection);
                worldIn.func_184138_a(pos, state, state, 3);
            }
        }
        else {
            final TileEntity tileentity = worldIn.func_175625_s(pos);
            if (tileentity instanceof TileEntityIronShulkerBox) {
                final TileEntityIronShulkerBox teic = (TileEntityIronShulkerBox)tileentity;
                teic.setFacing(this.facingDirection);
                worldIn.func_184138_a(pos, state, state, 3);
            }
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((IronShulkerBoxType)state.func_177229_b((IProperty)BlockIronShulkerBox.VARIANT_PROP)).ordinal();
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return willHarvest || super.removedByPlayer(state, world, pos, player, false);
    }
    
    public void func_180657_a(final World worldIn, final EntityPlayer player, final BlockPos pos, final IBlockState state, @Nullable final TileEntity te, final ItemStack stack) {
        super.func_180657_a(worldIn, player, pos, state, te, stack);
        worldIn.func_175698_g(pos);
    }
    
    public void func_176208_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        final TileEntityIronShulkerBox tileentityironshulkerbox = (TileEntityIronShulkerBox)worldIn.func_175625_s(pos);
        tileentityironshulkerbox.setDestroyedByCreativePlayer(player.field_71075_bZ.field_75098_d);
        tileentityironshulkerbox.func_184281_d(player);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final TileEntity tileentity = world.func_175625_s(pos);
        if (tileentity instanceof TileEntityIronShulkerBox) {
            final ItemStack itemstack = ((TileEntityIronShulkerBox)tileentity).getDrop(state, false);
            if (!itemstack.func_190926_b()) {
                drops.add((Object)itemstack);
            }
        }
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        if (tileentity instanceof TileEntityIronShulkerBox) {
            final ItemStack itemstack = ((TileEntityIronShulkerBox)tileentity).getDrop(state, true);
            if (!itemstack.func_190926_b()) {
                func_180635_a(worldIn, pos, itemstack);
            }
            worldIn.func_175666_e(pos, state.func_177230_c());
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityIronShulkerBox) {
            final TileEntityIronShulkerBox teic = (TileEntityIronShulkerBox)te;
            if (teic.getType().isExplosionResistant()) {
                return 10000.0f;
            }
        }
        return super.getExplosionResistance(world, pos, exploder, explosion);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag advanced) {
        super.func_190948_a(stack, worldIn, (List)tooltip, advanced);
        final NBTTagCompound nbttagcompound = stack.func_77978_p();
        if (nbttagcompound != null && nbttagcompound.func_150297_b("BlockEntityTag", 10)) {
            final NBTTagCompound nbttagcompound2 = nbttagcompound.func_74775_l("BlockEntityTag");
            if (nbttagcompound2.func_150297_b("LootTable", 8)) {
                tooltip.add("???????");
            }
            if (nbttagcompound2.func_150297_b("Items", 9)) {
                if (nbttagcompound2.func_150297_b("ShulkerBoxSize", 3)) {
                    final NonNullList<ItemStack> nonnulllist = (NonNullList<ItemStack>)NonNullList.func_191197_a(nbttagcompound2.func_74762_e("ShulkerBoxSize"), (Object)ItemStack.field_190927_a);
                    ItemStackHelper.func_191283_b(nbttagcompound2, (NonNullList)nonnulllist);
                    int i = 0;
                    int j = 0;
                    for (final ItemStack itemstack : nonnulllist) {
                        if (!itemstack.func_190926_b()) {
                            ++j;
                            if (i > 4) {
                                continue;
                            }
                            ++i;
                            tooltip.add(String.format("%s x%d", itemstack.func_82833_r(), itemstack.func_190916_E()));
                        }
                    }
                    if (j - i > 0) {
                        tooltip.add(String.format(TextFormatting.ITALIC + I18n.func_74838_a("container.shulkerBox.more"), j - i));
                    }
                }
                else {
                    final NonNullList<ItemStack> nonnulllist = (NonNullList<ItemStack>)NonNullList.func_191197_a(27, (Object)ItemStack.field_190927_a);
                    ItemStackHelper.func_191283_b(nbttagcompound2, (NonNullList)nonnulllist);
                    int i = 0;
                    int j = 0;
                    for (final ItemStack itemstack : nonnulllist) {
                        if (!itemstack.func_190926_b()) {
                            ++j;
                            if (i > 4) {
                                continue;
                            }
                            ++i;
                            tooltip.add(String.format("%s x%d", itemstack.func_82833_r(), itemstack.func_190916_E()));
                        }
                    }
                    if (j - i > 0) {
                        tooltip.add(String.format(TextFormatting.ITALIC + I18n.func_74838_a("container.shulkerBox.more"), j - i));
                    }
                }
            }
        }
    }
    
    public EnumPushReaction func_149656_h(final IBlockState state) {
        return EnumPushReaction.DESTROY;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final TileEntity tileentity = source.func_175625_s(pos);
        return (tileentity instanceof TileEntityIronShulkerBox) ? ((TileEntityIronShulkerBox)tileentity).getBoundingBox() : BlockIronShulkerBox.field_185505_j;
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        return Container.func_94526_b((IInventory)worldIn.func_175625_s(pos));
    }
    
    public ItemStack func_185473_a(final World worldIn, final BlockPos pos, final IBlockState state) {
        final ItemStack itemstack = super.func_185473_a(worldIn, pos, state);
        final TileEntityIronShulkerBox tileentityironshulkerbox = (TileEntityIronShulkerBox)worldIn.func_175625_s(pos);
        final NBTTagCompound nbttagcompound = tileentityironshulkerbox.saveToNbt(new NBTTagCompound());
        if (!nbttagcompound.func_82582_d()) {
            itemstack.func_77983_a("BlockEntityTag", (NBTBase)nbttagcompound);
        }
        return itemstack;
    }
    
    public static Block getBlockByColor(final EnumDyeColor colorIn) {
        switch (colorIn) {
            case WHITE: {
                return IronChestBlocks.ironShulkerBoxWhiteBlock;
            }
            case ORANGE: {
                return IronChestBlocks.ironShulkerBoxOrangeBlock;
            }
            case MAGENTA: {
                return IronChestBlocks.ironShulkerBoxMagentaBlock;
            }
            case LIGHT_BLUE: {
                return IronChestBlocks.ironShulkerBoxLightBlueBlock;
            }
            case YELLOW: {
                return IronChestBlocks.ironShulkerBoxYellowBlock;
            }
            case LIME: {
                return IronChestBlocks.ironShulkerBoxLimeBlock;
            }
            case PINK: {
                return IronChestBlocks.ironShulkerBoxPinkBlock;
            }
            case GRAY: {
                return IronChestBlocks.ironShulkerBoxGrayBlock;
            }
            case SILVER: {
                return IronChestBlocks.ironShulkerBoxSilverBlock;
            }
            case CYAN: {
                return IronChestBlocks.ironShulkerBoxCyanBlock;
            }
            default: {
                return IronChestBlocks.ironShulkerBoxPurpleBlock;
            }
            case BLUE: {
                return IronChestBlocks.ironShulkerBoxBlueBlock;
            }
            case BROWN: {
                return IronChestBlocks.ironShulkerBoxBrownBlock;
            }
            case GREEN: {
                return IronChestBlocks.ironShulkerBoxGreenBlock;
            }
            case RED: {
                return IronChestBlocks.ironShulkerBoxRedBlock;
            }
            case BLACK: {
                return IronChestBlocks.ironShulkerBoxBlackBlock;
            }
        }
    }
    
    public static ItemStack getColoredItemStack(final EnumDyeColor colorIn, final int damageIn) {
        return new ItemStack(getBlockByColor(colorIn), 1, damageIn);
    }
    
    @SideOnly(Side.CLIENT)
    public static EnumDyeColor getColorFromBlock(final Block blockIn) {
        return (blockIn instanceof BlockIronShulkerBox) ? ((BlockIronShulkerBox)blockIn).getColor() : EnumDyeColor.PURPLE;
    }
    
    @SideOnly(Side.CLIENT)
    public EnumDyeColor getColor() {
        return this.color;
    }
    
    @Deprecated
    public boolean func_189539_a(final IBlockState state, final World worldIn, final BlockPos pos, final int id, final int param) {
        super.func_189539_a(state, worldIn, pos, id, param);
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        return tileentity != null && tileentity.func_145842_c(id, param);
    }
    
    static {
        VARIANT_PROP = PropertyEnum.func_177709_a("variant", (Class)IronShulkerBoxType.class);
    }
}
