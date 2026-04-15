// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.LivingWoodVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockLivingwood extends BlockMod implements ILexiconable
{
    public BlockLivingwood() {
        this("livingwood");
    }
    
    public BlockLivingwood(final String name) {
        super(Material.field_151575_d, name);
        this.func_149711_c(2.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.LIVINGWOOD_VARIANT, (Comparable)LivingWoodVariant.DEFAULT));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.LIVINGWOOD_VARIANT });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((LivingWoodVariant)state.func_177229_b((IProperty)BotaniaStateProps.LIVINGWOOD_VARIANT)).ordinal();
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta >= LivingWoodVariant.values().length) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.LIVINGWOOD_VARIANT, (Comparable)LivingWoodVariant.values()[meta]);
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> stacks) {
        for (int i = 0; i < LivingWoodVariant.values().length; ++i) {
            stacks.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    @Nonnull
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this, 1, this.func_176201_c(state));
    }
    
    public int getLightValue(@Nonnull final IBlockState state, final IBlockAccess world, @Nonnull final BlockPos pos) {
        if (world.func_180495_p(pos).func_177230_c() != this) {
            return world.func_180495_p(pos).getLightValue(world, pos);
        }
        return (state.func_177229_b((IProperty)BotaniaStateProps.LIVINGWOOD_VARIANT) == LivingWoodVariant.GLIMMERING) ? 12 : 0;
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        final boolean defaultVariant = world.func_180495_p(pos).func_177229_b((IProperty)BotaniaStateProps.LIVINGWOOD_VARIANT) == LivingWoodVariant.DEFAULT;
        return defaultVariant ? LexiconData.pureDaisy : LexiconData.decorativeBlocks;
    }
    
    public boolean canSustainLeaves(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return state.func_177229_b((IProperty)BotaniaStateProps.LIVINGWOOD_VARIANT) == LivingWoodVariant.DEFAULT;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerBlockToState(this, LivingWoodVariant.values().length);
    }
}
