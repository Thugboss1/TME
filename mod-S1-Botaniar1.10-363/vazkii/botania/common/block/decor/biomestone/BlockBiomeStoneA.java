// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.biomestone;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.BiomeStoneVariant;
import vazkii.botania.api.state.BotaniaStateProps;

public class BlockBiomeStoneA extends BlockBiomeStone
{
    public BlockBiomeStoneA() {
        super("biomeStoneA");
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.BIOMESTONE_VARIANT, (Comparable)BiomeStoneVariant.FOREST));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.BIOMESTONE_VARIANT });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((BiomeStoneVariant)state.func_177229_b((IProperty)BotaniaStateProps.BIOMESTONE_VARIANT)).ordinal();
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta >= BiomeStoneVariant.values().length) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.BIOMESTONE_VARIANT, (Comparable)BiomeStoneVariant.values()[meta]);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final int cobbleMeta = this.func_176201_c(state) | 0x8;
        drops.add((Object)new ItemStack((Block)this, 1, cobbleMeta));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerBlockToState(this, BiomeStoneVariant.values().length);
    }
}
