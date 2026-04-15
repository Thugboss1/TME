// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.common.EnumPlantType;
import net.minecraftforge.common.IPlantable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockEnchantedSoil extends BlockMod implements ILexiconable
{
    public BlockEnchantedSoil() {
        super(Material.field_151577_b, "enchantedSoil");
        this.func_149711_c(0.6f);
        this.func_149672_a(SoundType.field_185850_c);
    }
    
    @Override
    protected boolean registerInCreative() {
        return false;
    }
    
    @Nonnull
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Blocks.field_150346_d.func_180660_a(state, rand, fortune);
    }
    
    public boolean canSustainPlant(@Nonnull final IBlockState state, @Nonnull final IBlockAccess world, final BlockPos pos, @Nonnull final EnumFacing direction, final IPlantable plantable) {
        return plantable.getPlantType(world, pos.func_177977_b()) == EnumPlantType.Plains;
    }
    
    public boolean canSilkHarvest(final World world, final BlockPos pos, @Nonnull final IBlockState state, final EntityPlayer player) {
        return false;
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.overgrowthSeed;
    }
}
