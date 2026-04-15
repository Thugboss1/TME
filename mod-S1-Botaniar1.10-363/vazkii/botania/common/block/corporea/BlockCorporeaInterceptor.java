// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.corporea;

import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.block.tile.corporea.TileCorporeaInterceptor;
import vazkii.botania.common.block.tile.corporea.TileCorporeaBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockCorporeaInterceptor extends BlockCorporeaBase implements ILexiconable
{
    public BlockCorporeaInterceptor() {
        super(Material.field_151573_f, "corporeaInterceptor");
        this.func_149711_c(5.5f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)false));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.POWERED });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((boolean)state.func_177229_b((IProperty)BotaniaStateProps.POWERED)) ? 1 : 0;
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)(meta == 1));
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        world.func_180501_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)false), 3);
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return state.func_177229_b((IProperty)BotaniaStateProps.POWERED) ? 15 : 0;
    }
    
    public int func_149738_a(final World world) {
        return 2;
    }
    
    @Nonnull
    public TileCorporeaBase createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileCorporeaInterceptor();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.corporeaInterceptor;
    }
}
