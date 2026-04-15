// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.mana;

import net.minecraft.block.state.BlockFaceShape;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.internal.IManaBurst;
import vazkii.botania.common.core.helper.InventoryHelper;
import vazkii.botania.common.block.tile.TileSimpleInventory;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.ILens;
import vazkii.botania.common.block.tile.mana.TilePrism;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.mana.IManaCollisionGhost;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.mana.IManaTrigger;
import vazkii.botania.common.block.BlockMod;

public class BlockPrism extends BlockMod implements IManaTrigger, ILexiconable, IManaCollisionGhost
{
    private static final AxisAlignedBB AABB;
    
    public BlockPrism() {
        super(Material.field_151592_s, "prism");
        this.func_149711_c(0.3f);
        this.func_149672_a(SoundType.field_185853_f);
        this.func_149715_a(1.0f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)false).func_177226_a((IProperty)BotaniaStateProps.HAS_LENS, (Comparable)false));
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockPrism.AABB;
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.POWERED, (IProperty)BotaniaStateProps.HAS_LENS });
    }
    
    public int func_176201_c(final IBlockState state) {
        return (state.func_177229_b((IProperty)BotaniaStateProps.POWERED) ? 8 : 0) + (((boolean)state.func_177229_b((IProperty)BotaniaStateProps.HAS_LENS)) ? 1 : 0);
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)((meta & 0x8) > 0)).func_177226_a((IProperty)BotaniaStateProps.HAS_LENS, (Comparable)((meta & 0x1) > 0));
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos) {
        return BlockPrism.field_185506_k;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float par7, final float par8, final float par9) {
        final TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TilePrism)) {
            return false;
        }
        final TilePrism prism = (TilePrism)tile;
        final ItemStack lens = prism.getItemHandler().getStackInSlot(0);
        final ItemStack heldItem = player.func_184586_b(hand);
        final boolean isHeldItemLens = !heldItem.func_190926_b() && heldItem.func_77973_b() instanceof ILens;
        if (lens.func_190926_b() && isHeldItemLens) {
            if (!player.field_71075_bZ.field_75098_d) {
                player.func_184611_a(hand, ItemStack.field_190927_a);
            }
            prism.getItemHandler().setStackInSlot(0, heldItem.func_77946_l());
        }
        else if (!lens.func_190926_b()) {
            ItemHandlerHelper.giveItemToPlayer(player, lens);
            prism.getItemHandler().setStackInSlot(0, ItemStack.field_190927_a);
        }
        return true;
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        final boolean power = world.func_175687_A(pos) > 0 || world.func_175687_A(pos.func_177984_a()) > 0;
        final boolean powered = (boolean)state.func_177229_b((IProperty)BotaniaStateProps.POWERED);
        if (!world.field_72995_K) {
            if (power && !powered) {
                world.func_180501_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)true), 3);
            }
            else if (!power && powered) {
                world.func_180501_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)false), 3);
            }
        }
    }
    
    public void func_180663_b(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        final TileSimpleInventory inv = (TileSimpleInventory)world.func_175625_s(pos);
        InventoryHelper.dropInventory(inv, world, state, pos);
        super.func_180663_b(world, pos, state);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TilePrism();
    }
    
    @Override
    public void onBurstCollision(final IManaBurst burst, final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TilePrism) {
            ((TilePrism)tile).onBurstCollision(burst);
        }
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.prism;
    }
    
    @Override
    public boolean isGhost(final IBlockState state, final World world, final BlockPos pos) {
        return true;
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return (side.func_176740_k() == EnumFacing.Axis.Y) ? BlockFaceShape.CENTER_BIG : BlockFaceShape.MIDDLE_POLE_THICK;
    }
    
    static {
        AABB = new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 1.0, 0.75);
    }
}
