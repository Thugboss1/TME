// 
// Decompiled by Procyon v0.6.0
// 

package forestry.greenhouse.blocks;

import forestry.core.utils.Translator;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import forestry.core.blocks.IBlockWithMeta;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.Block;

public class BlockGreenhouse extends Block implements IItemModelRegister, IBlockWithMeta
{
    public static final PropertyEnum<BlockGreenhouseType> TYPE;
    
    public BlockGreenhouse() {
        super(Material.field_151576_e);
        this.func_149711_c(1.0f);
        this.setHarvestLevel("pickaxe", 0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockGreenhouse.TYPE, (Comparable)BlockGreenhouseType.PLAIN));
    }
    
    public String getNameFromMeta(final int meta) {
        final BlockGreenhouseType type = BlockGreenhouseType.VALUES[meta];
        return type.func_176610_l();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (int i = 0; i < BlockGreenhouseType.VALUES.length; ++i) {
            if (i != 1) {
                if (i != 2) {
                    ModelLoader.setCustomModelResourceLocation(item, i, new ModelResourceLocation("forestry:greenhouse/" + BlockGreenhouseType.VALUES[i].func_176610_l(), "inventory"));
                }
            }
        }
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockGreenhouse.TYPE, (Comparable)BlockGreenhouseType.VALUES[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((BlockGreenhouseType)state.func_177229_b((IProperty)BlockGreenhouse.TYPE)).ordinal();
    }
    
    public int func_180651_a(final IBlockState state) {
        int meta = this.func_176201_c(state);
        if (meta == 1 || meta == 2) {
            meta = 0;
        }
        return meta;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.SOLID;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        for (int i = 0; i < BlockGreenhouseType.VALUES.length; ++i) {
            if (i != 1) {
                if (i != 2) {
                    items.add((Object)new ItemStack((Block)this, 1, i));
                }
            }
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockGreenhouse.TYPE });
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.add(TextFormatting.RED.toString() + Translator.translateToLocal("tile.for.greenhouse.deprecated1"));
        tooltip.add(TextFormatting.RED.toString() + Translator.translateToLocal("tile.for.greenhouse.deprecated2"));
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("type", (Class)BlockGreenhouseType.class);
    }
}
