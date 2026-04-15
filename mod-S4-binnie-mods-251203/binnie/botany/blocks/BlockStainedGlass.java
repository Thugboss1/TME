// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.blocks;

import binnie.core.block.BlockMetadata;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.creativetab.CreativeTabs;
import binnie.core.util.I18N;
import binnie.botany.api.IBotanyColored;
import binnie.botany.EnumHelper;
import net.minecraft.util.NonNullList;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.event.ForgeEventFactory;
import java.util.ArrayList;
import binnie.core.block.TileEntityMetadata;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.stats.StatList;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import binnie.botany.api.genetics.EnumFlowerColor;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.IBlockState;
import java.util.Random;
import net.minecraft.block.SoundType;
import binnie.botany.CreativeTabBotany;
import net.minecraft.block.material.Material;
import forestry.api.core.IItemModelRegister;
import forestry.core.blocks.IColoredBlock;
import binnie.core.block.IBlockMetadata;
import net.minecraft.block.Block;

public class BlockStainedGlass extends Block implements IBlockMetadata, IColoredBlock, IItemModelRegister
{
    public BlockStainedGlass() {
        super(Material.field_151592_s);
        this.func_149647_a(CreativeTabBotany.INSTANCE);
        this.setRegistryName("stained");
        this.func_149672_a(SoundType.field_185853_f);
        this.func_149711_c(0.3f);
    }
    
    public int func_149745_a(final Random rand) {
        return 0;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (final EnumFlowerColor color : EnumFlowerColor.values()) {
            manager.registerItemModel(item, color.getFlowerColorAllele().getID());
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        final IBlockState iblockstate = blockAccess.func_180495_p(pos.func_177972_a(side));
        final Block block = iblockstate.func_177230_c();
        return block != this;
    }
    
    public void func_180657_a(final World worldIn, final EntityPlayer player, final BlockPos pos, final IBlockState state, @Nullable final TileEntity te, final ItemStack stack) {
        player.func_71029_a(StatList.func_188055_a((Block)this));
        player.func_71020_j(0.005f);
        if (EnchantmentHelper.func_77506_a(Enchantments.field_185306_r, stack) > 0 && te instanceof TileEntityMetadata) {
            final List<ItemStack> items = new ArrayList<ItemStack>();
            final TileEntityMetadata tile = (TileEntityMetadata)te;
            final int damage = this.getDroppedMeta(state, tile.getTileMetadata());
            final ItemStack itemstack = TileEntityMetadata.getItemStack(this, damage);
            if (!itemstack.func_190926_b()) {
                items.add(itemstack);
            }
            ForgeEventFactory.fireBlockHarvesting((List)items, worldIn, pos, state, 0, 1.0f, true, player);
            for (final ItemStack item : items) {
                func_180635_a(worldIn, pos, item);
            }
        }
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
    }
    
    public TileEntity func_149915_a(final World var1, final int i) {
        return new TileEntityMetadata();
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public boolean func_189539_a(final IBlockState state, final World worldIn, final BlockPos pos, final int id, final int param) {
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        return tileentity != null && tileentity.func_145842_c(id, param);
    }
    
    public int getPlacedMeta(final ItemStack stack, final World world, final BlockPos pos, final EnumFacing clickedBlock) {
        return TileEntityMetadata.getItemDamage(stack);
    }
    
    public int getDroppedMeta(final IBlockState state, final int tileMetadata) {
        return tileMetadata;
    }
    
    public String getDisplayName(final ItemStack itemStack) {
        final EnumFlowerColor color = EnumFlowerColor.get(TileEntityMetadata.getItemDamage(itemStack));
        return I18N.localise("botany.pigmented.glass.name", EnumHelper.getLocalisedName(color, false));
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> itemList) {
        for (final EnumFlowerColor color : EnumFlowerColor.values()) {
            itemList.add((Object)TileEntityMetadata.getItemStack(this, color.ordinal()));
        }
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return BlockMetadata.getPickBlock(world, pos);
    }
    
    public int colorMultiplier(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
        if (worldIn == null || pos == null) {
            return 0;
        }
        final EnumFlowerColor color = EnumFlowerColor.get(TileEntityMetadata.getTileMetadata(worldIn, pos));
        return color.getFlowerColorAllele().getColor(false);
    }
}
