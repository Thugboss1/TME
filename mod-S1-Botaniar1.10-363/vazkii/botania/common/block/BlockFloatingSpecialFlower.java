// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import java.util.Iterator;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import vazkii.botania.common.block.tile.TileSpecialFlower;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.property.IExtendedBlockState;
import vazkii.botania.common.block.tile.TileFloatingSpecialFlower;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.ChunkCache;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import vazkii.botania.api.wand.IWandHUD;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.wand.IWandable;
import vazkii.botania.api.subtile.ISpecialFlower;
import vazkii.botania.common.block.decor.BlockFloatingFlower;

public class BlockFloatingSpecialFlower extends BlockFloatingFlower implements ISpecialFlower, IWandable, ILexiconable, IWandHUD
{
    public BlockFloatingSpecialFlower() {
        super("floatingSpecialFlower");
    }
    
    @Nonnull
    @Override
    public BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.COLOR }, new IUnlistedProperty[] { (IUnlistedProperty)BotaniaStateProps.SUBTILE_ID, (IUnlistedProperty)BotaniaStateProps.ISLAND_TYPE });
    }
    
    @Nonnull
    @Override
    public IBlockState getExtendedState(@Nonnull IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = super.getExtendedState(state, world, pos);
        final TileEntity te = (world instanceof ChunkCache) ? ((ChunkCache)world).func_190300_a(pos, Chunk.EnumCreateEntityType.CHECK) : world.func_175625_s(pos);
        if (te instanceof TileFloatingSpecialFlower) {
            state = (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)BotaniaStateProps.SUBTILE_ID, (Object)((TileFloatingSpecialFlower)te).subTileName);
        }
        return state;
    }
    
    public int getLightValue(@Nonnull final IBlockState state, final IBlockAccess world, @Nonnull final BlockPos pos) {
        if (world.func_180495_p(pos).func_177230_c() != this) {
            return world.func_180495_p(pos).getLightValue(world, pos);
        }
        final TileEntity tile = world.func_175625_s(pos);
        return (tile instanceof TileSpecialFlower) ? ((TileSpecialFlower)tile).getLightValue() : this.field_149784_t;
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
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
    }
    
    @Override
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> stacks) {
        for (final String s : BotaniaAPI.subtilesForCreativeMenu) {
            stacks.add((Object)ItemBlockSpecialFlower.ofType(new ItemStack((Block)this), s));
            if (BotaniaAPI.miniFlowers.containsKey((Object)s)) {
                stacks.add((Object)ItemBlockSpecialFlower.ofType(new ItemStack((Block)this), (String)BotaniaAPI.miniFlowers.get((Object)s)));
            }
        }
    }
    
    @Nonnull
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        final String name = ((TileSpecialFlower)world.func_175625_s(pos)).subTileName;
        return ItemBlockSpecialFlower.ofType(new ItemStack(state.func_177230_c()), name);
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
            list.add((Object)ItemBlockSpecialFlower.ofType(new ItemStack(state.func_177230_c()), name));
            ((TileSpecialFlower)tile).getDrops((List<ItemStack>)list);
        }
    }
    
    @Override
    public boolean onUsedByWand(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side) {
        return ((TileSpecialFlower)world.func_175625_s(pos)).onWanded(stack, player);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack stack) {
        ((TileSpecialFlower)world.func_175625_s(pos)).onBlockPlacedBy(world, pos, state, entity, stack);
    }
    
    @Override
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        return ((TileSpecialFlower)world.func_175625_s(pos)).onBlockActivated(world, pos, state, player, hand, side, hitX, hitY, hitZ) || super.func_180639_a(world, pos, state, player, hand, side, hitX, hitY, hitZ);
    }
    
    public void func_176213_c(final World world, final BlockPos pos, final IBlockState state) {
        ((TileSpecialFlower)world.func_175625_s(pos)).onBlockAdded(world, pos, state);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderHUD(final Minecraft mc, final ScaledResolution res, final World world, final BlockPos pos) {
        ((TileSpecialFlower)world.func_175625_s(pos)).renderHUD(mc, res);
    }
    
    @Nonnull
    @Override
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileFloatingSpecialFlower();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return ((TileSpecialFlower)world.func_175625_s(pos)).getEntry();
    }
}
