// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.item;

import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.block.SoundType;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockSlab;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import slimeknights.mantle.block.EnumBlockSlab;
import net.minecraft.util.IStringSerializable;
import slimeknights.mantle.block.EnumBlock;

public class ItemBlockSlab<T extends Enum<T> & EnumBlock.IEnumMeta & IStringSerializable> extends ItemBlockMeta
{
    public EnumBlockSlab<T> slab;
    
    public ItemBlockSlab(final EnumBlockSlab<T> block) {
        super((Block)block);
        this.slab = block;
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(@Nonnull final EntityPlayer player, final World world, @Nonnull final BlockPos pos, final EnumHand hand, @Nonnull final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (stack.func_190916_E() == 0 || !player.func_175151_a(pos.func_177972_a(facing), facing, stack)) {
            return EnumActionResult.FAIL;
        }
        if (this.tryPlace(player, stack, world, pos, facing)) {
            return EnumActionResult.SUCCESS;
        }
        if (this.tryPlace(player, stack, world, pos.func_177972_a(facing), null)) {
            return EnumActionResult.SUCCESS;
        }
        return super.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_179222_a(final World world, @Nonnull BlockPos pos, @Nonnull final EnumFacing side, final EntityPlayer player, @Nonnull final ItemStack stack) {
        final BlockPos oldPos = pos;
        final Comparable<?> type = this.slab.func_185674_a(stack);
        IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() == this.slab) {
            final boolean flag = state.func_177229_b((IProperty)BlockSlab.field_176554_a) == BlockSlab.EnumBlockHalf.TOP;
            if (((side == EnumFacing.UP && !flag) || (side == EnumFacing.DOWN && flag)) && type == state.func_177229_b((IProperty)this.slab.prop) && this.slab.getFullBlock(state) != null) {
                return true;
            }
        }
        pos = pos.func_177972_a(side);
        state = world.func_180495_p(pos);
        return (state.func_177230_c() == this.slab && type == state.func_177229_b((IProperty)this.slab.prop)) || super.func_179222_a(world, oldPos, side, player, stack);
    }
    
    private boolean tryPlace(final EntityPlayer player, final ItemStack stack, final World worldIn, final BlockPos pos, final EnumFacing facing) {
        final IBlockState state = worldIn.func_180495_p(pos);
        final Comparable<?> type = this.slab.func_185674_a(stack);
        if (state.func_177230_c() == this.slab) {
            final BlockSlab.EnumBlockHalf half = (BlockSlab.EnumBlockHalf)state.func_177229_b((IProperty)BlockSlab.field_176554_a);
            if (type == state.func_177229_b((IProperty)this.slab.prop) && (facing == null || (facing == EnumFacing.UP && half == BlockSlab.EnumBlockHalf.BOTTOM) || (facing == EnumFacing.DOWN && half == BlockSlab.EnumBlockHalf.TOP))) {
                final IBlockState fullBlock = this.slab.getFullBlock(state);
                if (fullBlock != null) {
                    final AxisAlignedBB axisalignedbb = fullBlock.func_185890_d((IBlockAccess)worldIn, pos);
                    if (axisalignedbb != Block.field_185506_k && worldIn.func_72855_b(axisalignedbb.func_186670_a(pos)) && worldIn.func_180501_a(pos, fullBlock, 11)) {
                        final SoundType soundtype = fullBlock.func_177230_c().func_185467_w();
                        worldIn.func_184133_a(player, pos, soundtype.func_185841_e(), SoundCategory.BLOCKS, (soundtype.func_185843_a() + 1.0f) / 2.0f, soundtype.func_185847_b() * 0.8f);
                        stack.func_190918_g(1);
                    }
                    return true;
                }
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerItemModels() {
        final Item item = (Item)this;
        final ResourceLocation loc = ForgeRegistries.BLOCKS.getKey((IForgeRegistryEntry)this.field_150939_a);
        for (final T o : this.mappingProperty.func_177700_c()) {
            final int meta = this.field_150939_a.func_176201_c(this.field_150939_a.func_176223_P().func_177226_a(this.mappingProperty, (Comparable)o));
            final String name = this.mappingProperty.func_177702_a((Comparable)o);
            ModelLoader.setCustomModelResourceLocation(item, meta, new ModelResourceLocation(loc, "half=bottom," + this.mappingProperty.func_177701_a() + "=" + name));
        }
    }
}
