// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks;

import binnie.core.util.I18N;
import binnie.design.blocks.DesignBlock;
import binnie.design.DesignHelper;
import binnie.extratrees.carpentry.GlassType;
import binnie.design.api.IDesign;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import java.util.Random;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.event.ForgeEventFactory;
import java.util.ArrayList;
import binnie.core.block.TileEntityMetadata;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.block.Block;
import net.minecraft.stats.StatList;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import binnie.design.api.IDesignSystem;
import net.minecraft.block.material.Material;
import binnie.extratrees.carpentry.DesignSystem;
import binnie.design.blocks.BlockDesign;

public class BlockStainedDesign extends BlockDesign
{
    public BlockStainedDesign() {
        super(DesignSystem.Glass, Material.field_151592_s);
        this.func_149672_a(SoundType.field_185853_f);
        this.setRegistryName("stainedGlass");
        this.func_149711_c(0.3f);
    }
    
    public void func_180657_a(final World worldIn, final EntityPlayer player, final BlockPos pos, final IBlockState state, @Nullable final TileEntity te, final ItemStack stack) {
        player.func_71029_a(StatList.func_188055_a((Block)this));
        player.func_71020_j(0.005f);
        if (EnchantmentHelper.func_77506_a(Enchantments.field_185306_r, stack) > 0 && te instanceof TileEntityMetadata) {
            final List<ItemStack> items = new ArrayList<ItemStack>();
            final TileEntityMetadata tile = (TileEntityMetadata)te;
            final int damage = this.getDroppedMeta(state, tile.getTileMetadata());
            final ItemStack itemstack = TileEntityMetadata.getItemStack((Block)this, damage);
            if (!itemstack.func_190926_b()) {
                items.add(itemstack);
            }
            ForgeEventFactory.fireBlockHarvesting((List)items, worldIn, pos, state, 0, 1.0f, true, player);
            for (final ItemStack item : items) {
                func_180635_a(worldIn, pos, item);
            }
        }
    }
    
    @Override
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
    }
    
    public int func_149745_a(final Random random) {
        return 0;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Override
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.TRANSLUCENT;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public int getRenderPasses() {
        return 2;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        final IBlockState iblockstate = blockAccess.func_180495_p(pos.func_177972_a(side));
        final Block block = iblockstate.func_177230_c();
        return block != this;
    }
    
    @Override
    public ItemStack getCreativeStack(final IDesign design) {
        return DesignHelper.getItemStack(this, GlassType.get(0), GlassType.get(1), design);
    }
    
    @Override
    public String getBlockName(final DesignBlock design) {
        return I18N.localise("extratrees.block.stainedglass.name", design.getDesign().getName());
    }
}
