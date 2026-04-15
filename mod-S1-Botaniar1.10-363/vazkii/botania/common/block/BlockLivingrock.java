// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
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
import vazkii.botania.api.state.enums.LivingRockVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockLivingrock extends BlockMod implements ILexiconable
{
    public BlockLivingrock() {
        super(Material.field_151576_e, "livingrock");
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.LIVINGROCK_VARIANT, (Comparable)LivingRockVariant.DEFAULT));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.LIVINGROCK_VARIANT });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((LivingRockVariant)state.func_177229_b((IProperty)BotaniaStateProps.LIVINGROCK_VARIANT)).ordinal();
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta >= LivingRockVariant.values().length) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.LIVINGROCK_VARIANT, (Comparable)LivingRockVariant.values()[meta]);
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> stacks) {
        for (int i = 0; i < LivingRockVariant.values().length; ++i) {
            stacks.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    @Nonnull
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this, 1, this.func_176201_c(state));
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        final boolean isDefaultVariant = world.func_180495_p(pos).func_177229_b((IProperty)BotaniaStateProps.LIVINGROCK_VARIANT) == LivingRockVariant.DEFAULT;
        return isDefaultVariant ? LexiconData.pureDaisy : LexiconData.decorativeBlocks;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerBlockToState(this, LivingRockVariant.values().length);
    }
}
