// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.util.EnumFacing;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.common.block.tile.TilePlatform;
import net.minecraft.world.Explosion;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.block.tile.TileCamo;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.ChunkCache;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.PlatformVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.mana.IManaCollisionGhost;
import vazkii.botania.api.wand.IWandable;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockPlatform extends BlockCamo implements ILexiconable, IWandable, IManaCollisionGhost
{
    public BlockPlatform() {
        super(Material.field_151575_d, "platform");
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.PLATFORM_VARIANT, (Comparable)PlatformVariant.ABSTRUSE));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.PLATFORM_VARIANT }, new IUnlistedProperty[] { (IUnlistedProperty)BotaniaStateProps.HELD_STATE, (IUnlistedProperty)BotaniaStateProps.HELD_WORLD, (IUnlistedProperty)BotaniaStateProps.HELD_POS });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((PlatformVariant)state.func_177229_b((IProperty)BotaniaStateProps.PLATFORM_VARIANT)).ordinal();
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta > PlatformVariant.values().length) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.PLATFORM_VARIANT, (Comparable)PlatformVariant.values()[meta]);
    }
    
    @Nonnull
    public IBlockState getExtendedState(@Nonnull IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)BotaniaStateProps.HELD_WORLD, (Object)world).withProperty((IUnlistedProperty)BotaniaStateProps.HELD_POS, (Object)pos);
        final TileEntity te = (world instanceof ChunkCache) ? ((ChunkCache)world).func_190300_a(pos, Chunk.EnumCreateEntityType.CHECK) : world.func_175625_s(pos);
        if (te instanceof TileCamo) {
            final TileCamo tile = (TileCamo)te;
            return (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)BotaniaStateProps.HELD_STATE, (Object)tile.camoState);
        }
        return state;
    }
    
    public boolean canRenderInLayer(final IBlockState state, @Nonnull final BlockRenderLayer layer) {
        return true;
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> stacks) {
        for (int i = 0; i < PlatformVariant.values().length; ++i) {
            stacks.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public void func_185477_a(final IBlockState state, @Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final AxisAlignedBB par5AxisAlignedBB, @Nonnull final List<AxisAlignedBB> stacks, final Entity par7Entity, final boolean isActualState) {
        final PlatformVariant variant = (PlatformVariant)state.func_177229_b((IProperty)BotaniaStateProps.PLATFORM_VARIANT);
        if (variant == PlatformVariant.INFRANGIBLE || (variant == PlatformVariant.ABSTRUSE && par7Entity != null && par7Entity.field_70163_u > pos.func_177956_o() + 0.9 && (!(par7Entity instanceof EntityPlayer) || !par7Entity.func_70093_af()))) {
            super.func_185477_a(state, world, pos, par5AxisAlignedBB, (List)stacks, par7Entity, isActualState);
        }
    }
    
    public float func_176195_g(final IBlockState state, final World world, final BlockPos pos) {
        final PlatformVariant variant = (PlatformVariant)world.func_180495_p(pos).func_177229_b((IProperty)BotaniaStateProps.PLATFORM_VARIANT);
        return (variant == PlatformVariant.INFRANGIBLE) ? -1.0f : super.func_176195_g(state, world, pos);
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        return state.func_177229_b((IProperty)BotaniaStateProps.PLATFORM_VARIANT) != PlatformVariant.INFRANGIBLE;
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, @Nonnull final Entity exploder, final Explosion explosion) {
        return (world.func_180495_p(pos).func_177229_b((IProperty)BotaniaStateProps.PLATFORM_VARIANT) != PlatformVariant.INFRANGIBLE) ? super.getExplosionResistance(world, pos, exploder, explosion) : Float.MAX_VALUE;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TilePlatform();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        final PlatformVariant variant = (PlatformVariant)world.func_180495_p(pos).func_177229_b((IProperty)BotaniaStateProps.PLATFORM_VARIANT);
        return (variant == PlatformVariant.ABSTRUSE) ? LexiconData.platform : ((variant == PlatformVariant.INFRANGIBLE) ? null : LexiconData.spectralPlatform);
    }
    
    @Override
    public boolean onUsedByWand(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side) {
        final TilePlatform tile = (TilePlatform)world.func_175625_s(pos);
        return tile.onWanded(player);
    }
    
    @Override
    public boolean isGhost(final IBlockState state, final World world, final BlockPos pos) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerBlockToState(this, 3);
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BotaniaStateProps.PLATFORM_VARIANT }).func_178441_a());
    }
}
