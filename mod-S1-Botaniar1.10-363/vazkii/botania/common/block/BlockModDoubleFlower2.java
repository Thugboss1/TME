// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;

public class BlockModDoubleFlower2 extends BlockModDoubleFlower
{
    public BlockModDoubleFlower2() {
        super(true);
    }
    
    @Nonnull
    @Override
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockModDoubleFlower2.field_181084_N, (IProperty)BlockModDoubleFlower2.field_176493_a, (IProperty)BlockModDoubleFlower2.field_176492_b, (IProperty)BotaniaStateProps.DOUBLEFLOWER_VARIANT_2 });
    }
    
    @Override
    protected IBlockState pickDefaultState() {
        return this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockModDoubleFlower2.field_181084_N, (Comparable)EnumFacing.SOUTH).func_177226_a((IProperty)BlockModDoubleFlower2.field_176493_a, (Comparable)BlockDoublePlant.EnumPlantType.SUNFLOWER).func_177226_a((IProperty)BlockModDoubleFlower2.field_176492_b, (Comparable)BlockDoublePlant.EnumBlockHalf.LOWER).func_177226_a((IProperty)BotaniaStateProps.DOUBLEFLOWER_VARIANT_2, (Comparable)EnumDyeColor.SILVER);
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        int meta = ((EnumDyeColor)state.func_177229_b((IProperty)BotaniaStateProps.DOUBLEFLOWER_VARIANT_2)).func_176765_a() - 8;
        if (state.func_177229_b((IProperty)BlockModDoubleFlower2.field_176492_b) == BlockDoublePlant.EnumBlockHalf.UPPER) {
            meta |= 0x8;
        }
        return meta;
    }
    
    @Nonnull
    @Override
    public IBlockState func_176203_a(int meta) {
        final BlockDoublePlant.EnumBlockHalf half = ((meta & 0x8) > 0) ? BlockDoublePlant.EnumBlockHalf.UPPER : BlockDoublePlant.EnumBlockHalf.LOWER;
        meta &= 0xFFFFFFF7;
        return this.func_176223_P().func_177226_a((IProperty)BlockModDoubleFlower2.field_176492_b, (Comparable)half).func_177226_a((IProperty)BotaniaStateProps.DOUBLEFLOWER_VARIANT_2, (Comparable)EnumDyeColor.func_176764_b(meta + 8));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        super.registerModels();
        ModelHandler.registerCustomItemblock((Block)this, 8, i -> "double_flower_" + EnumDyeColor.func_176764_b(i + 8).func_176610_l());
    }
}
