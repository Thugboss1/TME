// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.walls;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.block.BlockWall;
import net.minecraft.client.renderer.block.statemap.StateMap;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.api.state.enums.BiomeStoneVariant;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import vazkii.botania.common.block.ModFluffBlocks;

public class BlockBiomeStoneWall extends BlockModWall
{
    public BlockBiomeStoneWall() {
        super(ModFluffBlocks.biomeStoneA, 0);
        this.func_149711_c(1.5f);
        this.func_149752_b(10.0f);
    }
    
    @Nonnull
    @Override
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBiomeStoneWall.field_176255_P, (IProperty)BlockBiomeStoneWall.field_176256_a, (IProperty)BlockBiomeStoneWall.field_176254_b, (IProperty)BlockBiomeStoneWall.field_176258_N, (IProperty)BlockBiomeStoneWall.field_176259_O, (IProperty)BlockBiomeStoneWall.field_176257_M, (IProperty)BotaniaStateProps.BIOMESTONEWALL_VARIANT });
    }
    
    @Override
    protected IBlockState pickDefaultState() {
        return super.pickDefaultState().func_177226_a((IProperty)BotaniaStateProps.BIOMESTONEWALL_VARIANT, (Comparable)BiomeStoneVariant.FOREST_COBBLE);
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        return ((BiomeStoneVariant)state.func_177229_b((IProperty)BotaniaStateProps.BIOMESTONEWALL_VARIANT)).ordinal() - 8;
    }
    
    @Nonnull
    @Override
    public IBlockState func_176203_a(int meta) {
        if (meta < 0 || meta >= BotaniaStateProps.BIOMESTONEWALL_VARIANT.func_177700_c().size()) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.BIOMESTONEWALL_VARIANT, (Comparable)BiomeStoneVariant.values()[meta + 8]);
    }
    
    @Override
    public void func_149666_a(final CreativeTabs tabs, @Nonnull final NonNullList<ItemStack> list) {
        for (int i = 0; i < 8; ++i) {
            list.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.marimorphosis;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178440_a((IProperty)BotaniaStateProps.BIOMESTONEWALL_VARIANT).func_178442_a(new IProperty[] { (IProperty)BlockWall.field_176255_P }).func_178439_a("_wall").func_178441_a());
        ModelHandler.registerCustomItemblock((Block)this, 8, i -> BiomeStoneVariant.values()[i + 8].func_176610_l() + "_wall");
    }
}
