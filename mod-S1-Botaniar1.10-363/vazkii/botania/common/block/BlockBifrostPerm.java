// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import vazkii.botania.common.Botania;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockBifrostPerm extends BlockMod implements ILexiconable
{
    public BlockBifrostPerm() {
        this("bifrostPerm");
        this.func_149711_c(0.3f);
    }
    
    public BlockBifrostPerm(final String name) {
        super(Material.field_151592_s, name);
        this.func_149713_g(0);
        this.func_149715_a(1.0f);
        this.func_149672_a(SoundType.field_185853_f);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176225_a(final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, final EnumFacing side) {
        return world.func_180495_p(pos.func_177972_a(side)).func_177230_c() != this && super.func_176225_a(state, world, pos, side);
    }
    
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        if (rand.nextBoolean()) {
            Botania.proxy.sparkleFX(pos.func_177958_n() + Math.random(), pos.func_177956_o() + Math.random(), pos.func_177952_p() + Math.random(), (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.45f + 0.2f * (float)Math.random(), 6);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Nonnull
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.rainbowRod;
    }
}
