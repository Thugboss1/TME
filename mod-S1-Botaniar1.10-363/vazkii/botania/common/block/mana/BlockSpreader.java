// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.mana;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.world.IBlockAccess;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import vazkii.botania.common.block.tile.TileSimpleInventory;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.items.ItemHandlerHelper;
import vazkii.botania.common.item.ModItems;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import vazkii.botania.api.mana.ILens;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumBlockRenderType;
import vazkii.botania.common.block.tile.mana.TileSpreader;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.SpreaderVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.wand.IWireframeAABBProvider;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.wand.IWandHUD;
import vazkii.botania.api.wand.IWandable;
import vazkii.botania.common.block.BlockMod;

public class BlockSpreader extends BlockMod implements IWandable, IWandHUD, ILexiconable, IWireframeAABBProvider
{
    public BlockSpreader() {
        super(Material.field_151575_d, "spreader");
        this.func_149711_c(2.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.SPREADER_VARIANT, (Comparable)SpreaderVariant.MANA));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.SPREADER_VARIANT });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((SpreaderVariant)state.func_177229_b((IProperty)BotaniaStateProps.SPREADER_VARIANT)).ordinal();
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta > SpreaderVariant.values().length) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.SPREADER_VARIANT, (Comparable)SpreaderVariant.values()[meta]);
    }
    
    public void func_149666_a(final CreativeTabs par2, final NonNullList<ItemStack> par3) {
        for (int i = 0; i < 4; ++i) {
            par3.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase par5EntityLivingBase, final ItemStack par6ItemStack) {
        final EnumFacing orientation = EnumFacing.func_190914_a(pos, par5EntityLivingBase);
        final TileSpreader spreader = (TileSpreader)world.func_175625_s(pos);
        world.func_180501_a(pos, this.func_176203_a(par6ItemStack.func_77952_i()), 3);
        switch (orientation) {
            case DOWN: {
                spreader.rotationY = -90.0f;
                break;
            }
            case UP: {
                spreader.rotationY = 90.0f;
                break;
            }
            case NORTH: {
                spreader.rotationX = 270.0f;
                break;
            }
            case SOUTH: {
                spreader.rotationX = 90.0f;
                break;
            }
            case WEST: {
                break;
            }
            default: {
                spreader.rotationX = 180.0f;
                break;
            }
        }
    }
    
    public int func_180651_a(final IBlockState par1) {
        return this.func_176201_c(par1);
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
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing par6, final float par7, final float par8, final float par9) {
        final TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TileSpreader)) {
            return false;
        }
        final TileSpreader spreader = (TileSpreader)tile;
        final ItemStack lens = spreader.getItemHandler().getStackInSlot(0);
        final ItemStack heldItem = player.func_184586_b(hand);
        final boolean isHeldItemLens = !heldItem.func_190926_b() && heldItem.func_77973_b() instanceof ILens;
        final boolean wool = !heldItem.func_190926_b() && heldItem.func_77973_b() == Item.func_150898_a(Blocks.field_150325_L);
        if (!heldItem.func_190926_b() && heldItem.func_77973_b() == ModItems.twigWand) {
            return false;
        }
        if (lens.func_190926_b() && isHeldItemLens) {
            if (!player.field_71075_bZ.field_75098_d) {
                player.func_184611_a(hand, ItemStack.field_190927_a);
            }
            spreader.getItemHandler().setStackInSlot(0, heldItem.func_77946_l());
            spreader.func_70296_d();
        }
        else if (!lens.func_190926_b() && !wool) {
            ItemHandlerHelper.giveItemToPlayer(player, lens);
            spreader.getItemHandler().setStackInSlot(0, ItemStack.field_190927_a);
            spreader.func_70296_d();
        }
        if (wool && spreader.paddingColor == -1) {
            spreader.paddingColor = heldItem.func_77952_i();
            heldItem.func_190918_g(1);
            if (heldItem.func_190926_b()) {
                player.func_184611_a(hand, ItemStack.field_190927_a);
            }
        }
        else if (heldItem.func_190926_b() && spreader.paddingColor != -1 && lens.func_190926_b()) {
            final ItemStack pad = new ItemStack(Blocks.field_150325_L, 1, spreader.paddingColor);
            ItemHandlerHelper.giveItemToPlayer(player, pad);
            spreader.paddingColor = -1;
            spreader.func_70296_d();
        }
        return true;
    }
    
    public void func_180663_b(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        final TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TileSpreader)) {
            return;
        }
        final TileSpreader inv = (TileSpreader)tile;
        if (inv.paddingColor != -1) {
            InventoryHelper.func_180173_a(world, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), new ItemStack(Blocks.field_150325_L, 1, inv.paddingColor));
        }
        vazkii.botania.common.core.helper.InventoryHelper.dropInventory(inv, world, state, pos);
        super.func_180663_b(world, pos, state);
    }
    
    @Override
    public boolean onUsedByWand(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side) {
        ((TileSpreader)world.func_175625_s(pos)).onWanded(player, stack);
        return true;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileSpreader();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderHUD(final Minecraft mc, final ScaledResolution res, final World world, final BlockPos pos) {
        ((TileSpreader)world.func_175625_s(pos)).renderHUD(mc, res);
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        final SpreaderVariant variant = (SpreaderVariant)world.func_180495_p(pos).func_177229_b((IProperty)BotaniaStateProps.SPREADER_VARIANT);
        return (variant == SpreaderVariant.MANA) ? LexiconData.spreader : ((variant == SpreaderVariant.REDSTONE) ? LexiconData.redstoneSpreader : LexiconData.dreamwoodSpreader);
    }
    
    @Override
    public AxisAlignedBB getWireframeAABB(final World world, final BlockPos pos) {
        return BlockSpreader.field_185505_j.func_186670_a(pos).func_186664_h(0.0625);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerBlockToState(this, SpreaderVariant.values().length);
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
}
