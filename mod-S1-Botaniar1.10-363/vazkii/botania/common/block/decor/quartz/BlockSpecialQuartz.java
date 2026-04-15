// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.quartz;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.common.block.ModFluffBlocks;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.QuartzVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.common.block.BlockMod;

public class BlockSpecialQuartz extends BlockMod implements ILexiconable
{
    public final String type;
    
    public BlockSpecialQuartz(final String type) {
        super(Material.field_151576_e, "quartzType" + type);
        this.type = type;
        this.func_149711_c(0.8f);
        this.func_149752_b(10.0f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.QUARTZ_VARIANT, (Comparable)QuartzVariant.NORMAL));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.QUARTZ_VARIANT });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((QuartzVariant)state.func_177229_b((IProperty)BotaniaStateProps.QUARTZ_VARIANT)).ordinal();
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta >= QuartzVariant.values().length) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.QUARTZ_VARIANT, (Comparable)QuartzVariant.values()[meta]);
    }
    
    public String[] getNames() {
        return new String[] { "tile.botania:block" + this.type + "Quartz", "tile.botania:chiseled" + this.type + "Quartz", "tile.botania:pillar" + this.type + "Quartz" };
    }
    
    @Nonnull
    public IBlockState func_180642_a(final World world, final BlockPos pos, final EnumFacing side, final float par6, final float par7, final float par8, final int meta, final EntityLivingBase placer) {
        if (meta == 2) {
            switch (side.func_176740_k()) {
                case Y: {
                    return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.QUARTZ_VARIANT, (Comparable)QuartzVariant.PILLAR_Y);
                }
                case Z: {
                    return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.QUARTZ_VARIANT, (Comparable)QuartzVariant.PILLAR_Z);
                }
                case X: {
                    return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.QUARTZ_VARIANT, (Comparable)QuartzVariant.PILLAR_X);
                }
            }
        }
        return this.func_176203_a(meta);
    }
    
    public int func_180651_a(IBlockState state) {
        final QuartzVariant variant = (QuartzVariant)state.func_177229_b((IProperty)BotaniaStateProps.QUARTZ_VARIANT);
        if (variant == QuartzVariant.PILLAR_X || variant == QuartzVariant.PILLAR_Z) {
            state = state.func_177226_a((IProperty)BotaniaStateProps.QUARTZ_VARIANT, (Comparable)QuartzVariant.PILLAR_Y);
        }
        return this.func_176201_c(state);
    }
    
    @Nonnull
    public ItemStack func_180643_i(@Nonnull final IBlockState state) {
        return new ItemStack((Block)this, 1, this.func_180651_a(state));
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> stacks) {
        stacks.add((Object)new ItemStack((Block)this, 1, 0));
        stacks.add((Object)new ItemStack((Block)this, 1, 1));
        stacks.add((Object)new ItemStack((Block)this, 1, 2));
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return (this == ModFluffBlocks.elfQuartz) ? LexiconData.elvenResources : LexiconData.decorativeBlocks;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerBlockToState(this, 0, this.func_176223_P());
        ModelHandler.registerBlockToState(this, 1, this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.QUARTZ_VARIANT, (Comparable)QuartzVariant.CHISELED));
        ModelHandler.registerBlockToState(this, 2, this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.QUARTZ_VARIANT, (Comparable)QuartzVariant.PILLAR_Y));
    }
}
