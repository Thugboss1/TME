// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.biomestone;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.BiomeBrickVariant;
import vazkii.botania.api.state.BotaniaStateProps;

public class BlockBiomeStoneB extends BlockBiomeStone
{
    public BlockBiomeStoneB() {
        super("biomeStoneB");
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.BIOMEBRICK_VARIANT, (Comparable)BiomeBrickVariant.FOREST));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.BIOMEBRICK_VARIANT });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((BiomeBrickVariant)state.func_177229_b((IProperty)BotaniaStateProps.BIOMEBRICK_VARIANT)).ordinal();
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta >= BiomeBrickVariant.values().length) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.BIOMEBRICK_VARIANT, (Comparable)BiomeBrickVariant.values()[meta]);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerBlockToState(this, BiomeBrickVariant.values().length);
    }
}
