// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.walls;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.state.BlockStateContainer;
import javax.annotation.Nonnull;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.common.core.BotaniaCreativeTab;
import net.minecraft.block.Block;
import vazkii.botania.client.render.IModelRegister;
import vazkii.botania.api.lexicon.ILexiconable;
import net.minecraft.block.BlockWall;

public abstract class BlockModWall extends BlockWall implements ILexiconable, IModelRegister
{
    public BlockModWall(final Block block, final int meta) {
        super(block);
        final String name = block.func_149739_a().replaceAll("tile.", "") + meta + "Wall";
        this.setRegistryName(name);
        this.func_149663_c(name);
        this.func_180632_j(this.pickDefaultState());
        this.func_149647_a((CreativeTabs)BotaniaCreativeTab.INSTANCE);
    }
    
    @Nonnull
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return super.func_176221_a(state, world, pos).func_177226_a((IProperty)BlockModWall.field_176255_P, (Comparable)BlockWall.EnumType.NORMAL);
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockModWall.field_176255_P, (IProperty)BlockModWall.field_176256_a, (IProperty)BlockModWall.field_176254_b, (IProperty)BlockModWall.field_176258_N, (IProperty)BlockModWall.field_176259_O, (IProperty)BlockModWall.field_176257_M });
    }
    
    protected IBlockState pickDefaultState() {
        return this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockModWall.field_176256_a, (Comparable)false).func_177226_a((IProperty)BlockModWall.field_176254_b, (Comparable)false).func_177226_a((IProperty)BlockModWall.field_176258_N, (Comparable)false).func_177226_a((IProperty)BlockModWall.field_176259_O, (Comparable)false).func_177226_a((IProperty)BlockModWall.field_176257_M, (Comparable)false).func_177226_a((IProperty)BlockModWall.field_176255_P, (Comparable)BlockWall.EnumType.NORMAL);
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P();
    }
    
    public boolean canPlaceTorchOnTop(final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos) {
        return true;
    }
    
    public void func_149666_a(final CreativeTabs tabs, @Nonnull final NonNullList<ItemStack> list) {
        list.add((Object)new ItemStack((Block)this));
    }
    
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.decorativeBlocks;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BlockWall.field_176255_P }).func_178441_a());
    }
}
