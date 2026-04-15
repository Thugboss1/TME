// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor;

import net.minecraft.block.state.BlockFaceShape;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumParticleTypes;
import vazkii.botania.common.block.tile.TileTinyPotato;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import vazkii.botania.common.core.helper.InventoryHelper;
import vazkii.botania.common.block.tile.TileSimpleInventory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.common.block.BlockMod;

public class BlockTinyPotato extends BlockMod implements ILexiconable
{
    private static final AxisAlignedBB AABB;
    
    public BlockTinyPotato() {
        super(Material.field_151580_n, "tinyPotato");
        this.func_149711_c(0.25f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.CARDINALS, (Comparable)EnumFacing.SOUTH));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.CARDINALS });
    }
    
    public int func_176201_c(final IBlockState state) {
        switch ((EnumFacing)state.func_177229_b((IProperty)BotaniaStateProps.CARDINALS)) {
            case NORTH: {
                return 0;
            }
            case WEST: {
                return 3;
            }
            case EAST: {
                return 1;
            }
            default: {
                return 2;
            }
        }
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        EnumFacing side = null;
        switch (meta) {
            case 3: {
                side = EnumFacing.WEST;
                break;
            }
            case 0: {
                side = EnumFacing.NORTH;
                break;
            }
            case 1: {
                side = EnumFacing.EAST;
                break;
            }
            default: {
                side = EnumFacing.SOUTH;
                break;
            }
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.CARDINALS, (Comparable)side);
    }
    
    public void func_180663_b(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        final TileSimpleInventory inv = (TileSimpleInventory)world.func_175625_s(pos);
        InventoryHelper.dropInventory(inv, world, state, pos);
        super.func_180663_b(world, pos, state);
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockTinyPotato.AABB;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing par6, final float par7, final float par8, final float par9) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileTinyPotato) {
            ((TileTinyPotato)tile).interact(player, hand, player.func_184586_b(hand), par6);
            world.func_175688_a(EnumParticleTypes.HEART, pos.func_177958_n() + BlockTinyPotato.AABB.field_72340_a + Math.random() * (BlockTinyPotato.AABB.field_72336_d - BlockTinyPotato.AABB.field_72340_a), pos.func_177956_o() + BlockTinyPotato.AABB.field_72337_e, pos.func_177952_p() + BlockTinyPotato.AABB.field_72339_c + Math.random() * (BlockTinyPotato.AABB.field_72334_f - BlockTinyPotato.AABB.field_72339_c), 0.0, 0.0, 0.0, new int[0]);
        }
        return true;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase par5EntityLiving, final ItemStack par6ItemStack) {
        world.func_175656_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.CARDINALS, (Comparable)par5EntityLiving.func_174811_aO().func_176734_d()));
        if (par6ItemStack.func_82837_s()) {
            ((TileTinyPotato)world.func_175625_s(pos)).name = par6ItemStack.func_82833_r();
        }
    }
    
    public boolean removedByPlayer(@Nonnull final IBlockState state, final World world, @Nonnull final BlockPos pos, @Nonnull final EntityPlayer player, final boolean willHarvest) {
        if (willHarvest) {
            this.func_176208_a(world, pos, state, player);
            return true;
        }
        return super.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public void func_180657_a(@Nonnull final World world, final EntityPlayer player, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final TileEntity te, final ItemStack stack) {
        super.func_180657_a(world, player, pos, state, te, stack);
        world.func_175698_g(pos);
    }
    
    public void getDrops(final NonNullList<ItemStack> list, final IBlockAccess world, final BlockPos pos, @Nonnull final IBlockState state, final int fortune) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null) {
            final ItemStack stack = new ItemStack((Block)this);
            final String name = ((TileTinyPotato)tile).name;
            if (!name.isEmpty()) {
                stack.func_151001_c(name);
            }
            list.add((Object)stack);
        }
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileTinyPotato();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.tinyPotato;
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    static {
        AABB = new AxisAlignedBB(0.375, 0.0, 0.375, 0.625, 0.375, 0.625);
    }
}
