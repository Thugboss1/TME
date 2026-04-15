// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.blocks;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import java.util.Iterator;
import forestry.core.config.Config;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import forestry.api.core.Tabs;
import net.minecraft.block.material.Material;
import com.google.common.base.Predicate;
import net.minecraft.block.properties.PropertyEnum;
import forestry.apiculture.items.EnumHoneyComb;
import forestry.api.core.IStateMapperRegister;
import forestry.core.blocks.IColoredBlock;
import forestry.core.blocks.IBlockWithMeta;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.Block;

public abstract class BlockHoneyComb extends Block implements IItemModelRegister, IBlockWithMeta, IColoredBlock, IStateMapperRegister
{
    public final int minMeta;
    
    public static final BlockHoneyComb[] create() {
        final BlockHoneyComb[] blocks = new BlockHoneyComb[2];
        for (int i = 0; i < blocks.length; ++i) {
            final HoneyCombPredicate filter = new HoneyCombPredicate(i, 16);
            final PropertyEnum<EnumHoneyComb> variant = (PropertyEnum<EnumHoneyComb>)PropertyEnum.func_177708_a("type", (Class)EnumHoneyComb.class, (Predicate)filter);
            blocks[i] = new BlockHoneyComb(filter.minMeta) {
                @Override
                protected PropertyEnum<EnumHoneyComb> getVariant() {
                    return variant;
                }
            };
        }
        return blocks;
    }
    
    public BlockHoneyComb(final int minMeta) {
        super(Material.field_151580_n);
        this.func_149711_c(1.0f);
        this.func_149647_a(Tabs.tabApiculture);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)this.getVariant(), (Comparable)this.getVariant().func_177700_c().iterator().next()));
        this.minMeta = minMeta;
    }
    
    protected abstract PropertyEnum<EnumHoneyComb> getVariant();
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)this.getVariant() });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumHoneyComb)state.func_177229_b((IProperty)this.getVariant())).ordinal() - this.minMeta;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)this.getVariant(), (Comparable)EnumHoneyComb.get(this.minMeta + meta));
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final EnumHoneyComb honeyComb : this.getVariant().func_177700_c()) {
            if (!honeyComb.isSecret() || Config.isDebug) {
                list.add((Object)this.get(honeyComb));
            }
        }
    }
    
    public String func_149739_a() {
        return "tile.for.bee_combs";
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (final EnumHoneyComb comb : this.getVariant().func_177700_c()) {
            manager.registerItemModel(item, comb.ordinal() - this.minMeta, "block_bee_combs");
        }
    }
    
    public ItemStack get(final EnumHoneyComb honeyComb) {
        return new ItemStack((Block)this, 1, honeyComb.ordinal() - this.minMeta);
    }
    
    public String getNameFromMeta(final int meta) {
        final EnumHoneyComb honeyComb = EnumHoneyComb.get(this.minMeta + meta);
        return honeyComb.name;
    }
    
    @SideOnly(Side.CLIENT)
    public int colorMultiplier(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos, final int tintIndex) {
        final int meta = this.func_176201_c(state);
        final EnumHoneyComb honeyComb = EnumHoneyComb.get(this.minMeta + meta);
        if (tintIndex == 1) {
            return honeyComb.primaryColor;
        }
        return honeyComb.secondaryColor;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerStateMapper() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new HoneyCombStateMapper());
    }
    
    private static class HoneyCombPredicate implements Predicate<EnumHoneyComb>
    {
        private final int minMeta;
        private final int maxMeta;
        
        public HoneyCombPredicate(final int blockNumber, final int variantsPerBlock) {
            this.minMeta = blockNumber * variantsPerBlock;
            this.maxMeta = this.minMeta + variantsPerBlock - 1;
        }
        
        public boolean apply(@Nullable final EnumHoneyComb honeyComb) {
            return honeyComb != null && honeyComb.ordinal() >= this.minMeta && honeyComb.ordinal() <= this.maxMeta;
        }
    }
    
    @SideOnly(Side.CLIENT)
    private static class HoneyCombStateMapper extends StateMapperBase
    {
        protected ModelResourceLocation func_178132_a(final IBlockState state) {
            return new ModelResourceLocation("forestry:bee_combs", "normal");
        }
    }
}
