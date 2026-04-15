// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import java.util.Collection;
import java.util.Arrays;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import vazkii.botania.common.item.ModItems;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.List;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import java.util.Iterator;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import vazkii.botania.api.subtile.SubTileEntity;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.common.block.tile.TileSpecialFlower;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.ChunkCache;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.common.core.BotaniaCreativeTab;
import net.minecraft.block.SoundType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.properties.IProperty;
import net.minecraft.item.EnumDyeColor;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.client.render.IModelRegister;
import vazkii.botania.api.wand.IWandHUD;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.wand.IWandable;
import vazkii.botania.api.subtile.ISpecialFlower;
import net.minecraft.block.BlockFlower;

public class BlockSpecialFlower extends BlockFlower implements ISpecialFlower, IWandable, ILexiconable, IWandHUD, IModelRegister
{
    private static final AxisAlignedBB AABB;
    
    protected BlockSpecialFlower() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.COLOR, (Comparable)EnumDyeColor.WHITE).func_177226_a((IProperty)this.field_176496_a, (Comparable)BlockFlower.EnumFlowerType.POPPY));
        this.setRegistryName(new ResourceLocation("botania", "specialFlower"));
        this.func_149663_c("specialFlower");
        this.func_149711_c(0.1f);
        this.func_149672_a(SoundType.field_185850_c);
        this.func_149675_a(false);
        this.func_149647_a((CreativeTabs)BotaniaCreativeTab.INSTANCE);
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos) {
        return BlockSpecialFlower.AABB.func_191194_a(state.func_191059_e(world, pos));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[] { this.func_176494_l(), (IProperty)BotaniaStateProps.COLOR }, new IUnlistedProperty[] { (IUnlistedProperty)BotaniaStateProps.SUBTILE_ID });
    }
    
    @Nonnull
    public IExtendedBlockState getExtendedState(@Nonnull final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity te = (world instanceof ChunkCache) ? ((ChunkCache)world).func_190300_a(pos, Chunk.EnumCreateEntityType.CHECK) : world.func_175625_s(pos);
        if (te instanceof TileSpecialFlower && ((TileSpecialFlower)te).getSubTile() != null) {
            final Class<? extends SubTileEntity> clazz = ((TileSpecialFlower)te).getSubTile().getClass();
            final String id = BotaniaAPI.getSubTileStringMapping(clazz);
            return ((IExtendedBlockState)state).withProperty((IUnlistedProperty)BotaniaStateProps.SUBTILE_ID, (Object)id);
        }
        return (IExtendedBlockState)state;
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumDyeColor)state.func_177229_b((IProperty)BotaniaStateProps.COLOR)).func_176765_a();
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta > 15) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.COLOR, (Comparable)EnumDyeColor.func_176764_b(meta));
    }
    
    public int getLightValue(@Nonnull final IBlockState state, final IBlockAccess world, @Nonnull final BlockPos pos) {
        if (world.func_180495_p(pos).func_177230_c() != this) {
            return world.func_180495_p(pos).getLightValue(world, pos);
        }
        return (world.func_175625_s(pos) == null) ? 0 : ((TileSpecialFlower)world.func_175625_s(pos)).getLightValue();
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        return ((TileSpecialFlower)world.func_175625_s(pos)).getComparatorInputOverride();
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return ((TileSpecialFlower)world.func_175625_s(pos)).getPowerLevel(side);
    }
    
    public int func_176211_b(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return this.func_180656_a(state, world, pos, side);
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public void func_149666_a(final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        for (final String s : BotaniaAPI.subtilesForCreativeMenu) {
            stacks.add((Object)ItemBlockSpecialFlower.ofType(s));
            if (BotaniaAPI.miniFlowers.containsKey((Object)s)) {
                stacks.add((Object)ItemBlockSpecialFlower.ofType((String)BotaniaAPI.miniFlowers.get((Object)s)));
            }
        }
    }
    
    @Nonnull
    public BlockFlower.EnumFlowerColor func_176495_j() {
        return BlockFlower.EnumFlowerColor.RED;
    }
    
    @Nonnull
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        final String name = ((TileSpecialFlower)world.func_175625_s(pos)).subTileName;
        return ItemBlockSpecialFlower.ofType(name);
    }
    
    public boolean func_176196_c(final World world, final BlockPos pos) {
        return world.func_180495_p(pos.func_177977_b()).func_177230_c() == ModBlocks.redStringRelay || world.func_180495_p(pos.func_177977_b()).func_177230_c() == Blocks.field_150391_bh || super.func_176196_c(world, pos);
    }
    
    protected boolean func_185514_i(final IBlockState state) {
        return state.func_177230_c() == ModBlocks.redStringRelay || state.func_177230_c() == Blocks.field_150391_bh || super.func_185514_i(state);
    }
    
    public void func_176208_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        ((TileSpecialFlower)world.func_175625_s(pos)).onBlockHarvested(world, pos, state, player);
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
            final String name = ((TileSpecialFlower)tile).subTileName;
            list.add((Object)ItemBlockSpecialFlower.ofType(name));
            ((TileSpecialFlower)tile).getDrops((List<ItemStack>)list);
        }
    }
    
    public boolean func_189539_a(final IBlockState state, final World world, final BlockPos pos, final int par5, final int par6) {
        super.func_189539_a(state, world, pos, par5, par6);
        final TileEntity tileentity = world.func_175625_s(pos);
        return tileentity != null && tileentity.func_145842_c(par5, par6);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileSpecialFlower();
    }
    
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return ((TileSpecialFlower)world.func_175625_s(pos)).getEntry();
    }
    
    public boolean onUsedByWand(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side) {
        return ((TileSpecialFlower)world.func_175625_s(pos)).onWanded(stack, player);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack stack) {
        ((TileSpecialFlower)world.func_175625_s(pos)).onBlockPlacedBy(world, pos, state, entity, stack);
    }
    
    public void func_176213_c(final World world, final BlockPos pos, final IBlockState state) {
        ((TileSpecialFlower)world.func_175625_s(pos)).onBlockAdded(world, pos, state);
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!stack.func_190926_b() && stack.func_77973_b() == ModItems.dye) {
            final EnumDyeColor newColor = EnumDyeColor.func_176764_b(stack.func_77952_i());
            final EnumDyeColor oldColor = (EnumDyeColor)state.func_177229_b((IProperty)BotaniaStateProps.COLOR);
            if (newColor != oldColor) {
                world.func_180501_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.COLOR, (Comparable)newColor), 3);
            }
            return true;
        }
        return ((TileSpecialFlower)world.func_175625_s(pos)).onBlockActivated(world, pos, state, player, hand, side, hitX, hitY, hitZ);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderHUD(final Minecraft mc, final ScaledResolution res, final World world, final BlockPos pos) {
        ((TileSpecialFlower)world.func_175625_s(pos)).renderHUD(mc, res);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BotaniaStateProps.COLOR }).func_178442_a(new IProperty[] { this.func_176494_l() }).func_178441_a());
        ModelHandler.registerBlockToState((Block)this, 0, this.func_176223_P());
    }
    
    static {
        BotaniaAPI.subtilesForCreativeMenu.addAll(Arrays.asList("puredaisy", "manastar", "endoflame", "hydroangeas", "thermalily", "arcanerose", "munchdew", "entropinnyum", "kekimurus", "gourmaryllis", "narslimmus", "spectrolus", "rafflowsia", "shulk_me_not", "dandelifeon", "jadedAmaranthus", "bellethorn", "dreadthorn", "heiseiDream", "tigerseye", "marimorphosis", "orechid", "orechidIgnem", "fallenKanade", "exoflame", "agricarnation", "hopperhock", "rannuncarpus", "tangleberrie", "jiyuulia", "hyacidus", "medumone", "pollidisiac", "clayconia", "loonium", "daffomill", "vinculotus", "spectranthemum", "bubbell", "solegnolia", "bergamute"));
        AABB = new AxisAlignedBB(0.3, 0.0, 0.3, 0.8, 1.0, 0.8);
    }
}
