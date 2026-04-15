// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import java.util.Map;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import thecodex6824.thaumicaugmentation.common.tile.TileAltar;
import net.minecraft.tileentity.TileEntity;
import thecodex6824.thaumicaugmentation.common.util.BitUtil;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemMultiTexture;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import thecodex6824.thaumicaugmentation.api.block.property.IAltarBlock;
import thecodex6824.thaumicaugmentation.api.block.property.IObeliskType;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockCapstone extends BlockTABase implements IItemBlockProvider, IObeliskType, IAltarBlock
{
    public BlockCapstone() {
        super(Material.field_151576_e);
        this.func_149711_c(-1.0f);
        this.func_149752_b(6000000.0f);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)ObeliskType.ELDRITCH).func_177226_a((IProperty)IAltarBlock.ALTAR, (Comparable)false));
    }
    
    @Override
    public ItemBlock createItemBlock() {
        return (ItemBlock)new ItemMultiTexture(this, null, new String[] { "capstone_eldritch", "capstone_ancient", "altar_eldritch", "altar_ancient" }) {
            @SideOnly(Side.CLIENT)
            public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
                if (!TAConfig.disableCreativeOnlyText.getValue()) {
                    tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.creative_only", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)).func_150254_d());
                }
            }
        };
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)IObeliskType.OBELISK_TYPE, (IProperty)IAltarBlock.ALTAR });
    }
    
    public int func_176201_c(final IBlockState state) {
        int meta = ((ObeliskType)state.func_177229_b((IProperty)IObeliskType.OBELISK_TYPE)).getMeta();
        meta |= (state.func_177229_b((IProperty)IAltarBlock.ALTAR) ? 2 : 0);
        return meta;
    }
    
    public IBlockState func_176203_a(final int meta) {
        final IBlockState state = this.func_176223_P().func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)ObeliskType.fromMeta(BitUtil.getBits(meta, 0, 1)));
        return state.func_177226_a((IProperty)IAltarBlock.ALTAR, (Comparable)BitUtil.isBitSet(meta, 1));
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return (boolean)state.func_177229_b((IProperty)IAltarBlock.ALTAR);
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        if (state.func_177229_b((IProperty)IAltarBlock.ALTAR)) {
            return new TileAltar();
        }
        return null;
    }
    
    public int getLightOpacity(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return 0;
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149637_q(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
    }
    
    @SideOnly(Side.CLIENT)
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (tab == TAItems.CREATIVE_TAB || tab == CreativeTabs.field_78027_g) {
            for (int i = 0; i < 4; ++i) {
                items.add((Object)new ItemStack((Block)this, 1, i));
            }
        }
    }
    
    protected <T extends Comparable<T>> String getPropName(final IProperty<T> prop, final Comparable<?> comp) {
        return prop.func_177702_a((Comparable)comp);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        for (int i = 0; i < 4; ++i) {
            final IBlockState state = this.func_176203_a(i);
            final StringBuilder builder = new StringBuilder();
            for (final Map.Entry<IProperty<?>, Comparable<?>> entry : state.func_177228_b().entrySet()) {
                if (builder.length() != 0) {
                    builder.append(",");
                }
                final IProperty<?> property = entry.getKey();
                builder.append(property.func_177701_a());
                builder.append("=");
                builder.append(this.getPropName(property, entry.getValue()));
            }
            if (builder.length() == 0) {
                builder.append("normal");
            }
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), i, new ModelResourceLocation(this.getRegistryName().toString(), builder.toString()));
        }
    }
}
