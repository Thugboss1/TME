// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.mana;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.block.tile.mana.TileManaDetector;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.internal.IManaBurst;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.mana.IManaCollisionGhost;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.common.block.BlockMod;

public class BlockManaDetector extends BlockMod implements ILexiconable, IManaCollisionGhost
{
    public BlockManaDetector() {
        super(Material.field_151576_e, "manaDetector");
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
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
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess par1iBlockAccess, final BlockPos pos, final EnumFacing side) {
        return state.func_177229_b((IProperty)BotaniaStateProps.POWERED) ? 15 : 0;
    }
    
    public void func_185477_a(final IBlockState state, @Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final AxisAlignedBB par5AxisAlignedBB, @Nonnull final List<AxisAlignedBB> stacks, final Entity par7Entity, final boolean isActualState) {
        if (par7Entity != null && !(par7Entity instanceof IManaBurst)) {
            super.func_185477_a(state, world, pos, par5AxisAlignedBB, (List)stacks, par7Entity, isActualState);
        }
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileManaDetector();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.manaDetector;
    }
    
    @Override
    public boolean isGhost(final IBlockState state, final World world, final BlockPos pos) {
        return true;
    }
}
