// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.item.EnumDyeColor;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.common.block.BlockMod;

public class BlockPetalBlock extends BlockMod implements ILexiconable
{
    public BlockPetalBlock() {
        super(Material.field_151585_k, "petalBlock");
        this.func_149711_c(0.4f);
        this.func_149672_a(SoundType.field_185850_c);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.COLOR, (Comparable)EnumDyeColor.WHITE));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.COLOR });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumDyeColor)state.func_177229_b((IProperty)BotaniaStateProps.COLOR)).func_176765_a();
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta >= EnumDyeColor.values().length) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.COLOR, (Comparable)EnumDyeColor.func_176764_b(meta));
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (int i = 0; i < 16; ++i) {
            list.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.flowers;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BotaniaStateProps.COLOR }).func_178441_a());
        ModelHandler.registerBlockToState(this, EnumDyeColor.values().length);
    }
}
