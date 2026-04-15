// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.corporea;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.block.tile.corporea.TileCorporeaRetainer;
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
import vazkii.botania.common.block.BlockMod;

public class BlockCorporeaRetainer extends BlockMod implements ILexiconable
{
    public BlockCorporeaRetainer() {
        super(Material.field_151573_f, "corporeaRetainer");
        this.func_149711_c(5.5f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)false));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.POWERED });
    }
    
    public int func_176201_c(final IBlockState state) {
        return state.func_177229_b((IProperty)BotaniaStateProps.POWERED) ? 8 : 0;
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)(meta == 8));
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        final boolean power = world.func_175687_A(pos) > 0 || world.func_175687_A(pos.func_177984_a()) > 0;
        final boolean powered = (boolean)state.func_177229_b((IProperty)BotaniaStateProps.POWERED);
        if (power && !powered) {
            ((TileCorporeaRetainer)world.func_175625_s(pos)).fulfilRequest();
            world.func_180501_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)true), 4);
        }
        else if (!power && powered) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)false), 4);
        }
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        return ((TileCorporeaRetainer)world.func_175625_s(pos)).getComparatorValue();
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileCorporeaRetainer();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.corporeaRetainer;
    }
}
