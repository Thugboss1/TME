// 
// Decompiled by Procyon v0.6.0
// 

package forestry.greenhouse.blocks;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.utils.Translator;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import forestry.api.core.IItemModelRegister;
import forestry.core.blocks.IBlockWithMeta;
import net.minecraft.block.Block;

public class BlockClimatiser extends Block implements IBlockWithMeta, IItemModelRegister
{
    public static final PropertyEnum<BlockClimatiserType> TYPE;
    
    public BlockClimatiser() {
        super(Material.field_151592_s);
        this.func_149711_c(1.0f);
        this.setHarvestLevel("pickaxe", 0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockClimatiser.TYPE, (Comparable)BlockClimatiserType.HUMIDIFIER));
    }
    
    public String getNameFromMeta(final int meta) {
        final BlockClimatiserType type = BlockClimatiserType.VALUES[meta];
        return type.func_176610_l();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockClimatiser.TYPE, (Comparable)BlockClimatiserType.VALUES[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((BlockClimatiserType)state.func_177229_b((IProperty)BlockClimatiser.TYPE)).ordinal();
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (int i = 0; i < BlockClimatiserType.VALUES.length; ++i) {
            list.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockClimatiser.TYPE });
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.add(TextFormatting.RED.toString() + Translator.translateToLocal("tile.for.greenhouse.deprecated1"));
        tooltip.add(TextFormatting.RED.toString() + Translator.translateToLocal("tile.for.greenhouse.deprecated2"));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (int i = 0; i < BlockClimatiserType.VALUES.length; ++i) {
            ModelLoader.setCustomModelResourceLocation(item, i, new ModelResourceLocation("forestry:greenhouse/" + BlockClimatiserType.VALUES[i].func_176610_l(), "inventory"));
        }
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("type", (Class)BlockClimatiserType.class);
    }
}
