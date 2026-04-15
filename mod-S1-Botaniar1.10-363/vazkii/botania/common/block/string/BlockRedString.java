// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.string;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.common.block.BlockMod;

public abstract class BlockRedString extends BlockMod implements ILexiconable
{
    public BlockRedString(final String name) {
        super(Material.field_151576_e, name);
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.FACING });
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase par5EntityLivingBase, final ItemStack par6ItemStack) {
        final EnumFacing orientation = EnumFacing.func_190914_a(pos, par5EntityLivingBase);
        world.func_180501_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.FACING, (Comparable)orientation), 3);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BotaniaStateProps.FACING)).func_176745_a();
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.FACING, (Comparable)EnumFacing.func_82600_a(meta));
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.redString;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerBlockToState(this, 0, this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.FACING, (Comparable)EnumFacing.NORTH));
    }
}
