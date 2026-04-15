// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.common.block.tile.TileCell;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import javax.annotation.Nonnull;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockCell extends BlockMod implements ILexiconable
{
    public BlockCell() {
        super(Material.field_151572_C, "cellBlock");
        this.func_149672_a(SoundType.field_185854_g);
    }
    
    @Nonnull
    public Item func_180660_a(final IBlockState state, @Nonnull final Random rand, final int fortune) {
        return Items.field_190931_a;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileCell();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.dandelifeon;
    }
}
