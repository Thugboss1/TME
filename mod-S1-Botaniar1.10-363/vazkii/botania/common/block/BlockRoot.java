// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.common.item.ModItems;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockRoot extends BlockMod implements ILexiconable
{
    public BlockRoot() {
        super(Material.field_151585_k, "root");
        this.func_149711_c(1.2f);
        this.func_149672_a(SoundType.field_185848_a);
    }
    
    @Nonnull
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this);
    }
    
    @Nonnull
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return ModItems.manaResource;
    }
    
    public int func_180651_a(final IBlockState state) {
        return 20;
    }
    
    public int func_149745_a(final Random r) {
        return 2 + r.nextInt(3);
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.gardenOfGlass;
    }
}
