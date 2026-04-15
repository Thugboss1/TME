// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraft.item.ItemSlab;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.common.util.IModelProvider;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.block.material.MapColor;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.Item;
import java.util.Random;
import thecodex6824.thaumicaugmentation.common.util.BitUtil;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import thecodex6824.thaumicaugmentation.api.block.property.ITASlabType;
import net.minecraft.block.BlockSlab;

public abstract class BlockTASlab extends BlockSlab implements ITASlabType
{
    public BlockTASlab() {
        super(Material.field_151576_e);
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.setHarvestLevel("pickaxe", 0);
        final IBlockState state = this.func_176223_P().func_177226_a((IProperty)ITASlabType.SLAB_TYPE, (Comparable)SlabType.ANCIENT_TILE).func_177226_a((IProperty)ITASlabType.DOUBLE, (Comparable)this.func_176552_j());
        if (!this.func_176552_j()) {
            this.func_180632_j(state.func_177226_a((IProperty)BlockTASlab.field_176554_a, (Comparable)BlockSlab.EnumBlockHalf.BOTTOM));
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        if (!this.func_176552_j()) {
            return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)ITASlabType.SLAB_TYPE, (IProperty)BlockTASlab.field_176554_a, (IProperty)ITASlabType.DOUBLE });
        }
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)ITASlabType.SLAB_TYPE, (IProperty)ITASlabType.DOUBLE });
    }
    
    public IBlockState func_176203_a(final int meta) {
        if (this.func_176552_j()) {
            return this.func_176223_P().func_177226_a((IProperty)ITASlabType.SLAB_TYPE, (Comparable)SlabType.fromMeta(meta));
        }
        return this.func_176223_P().func_177226_a((IProperty)ITASlabType.SLAB_TYPE, (Comparable)SlabType.fromMeta(BitUtil.getBits(meta, 0, 3))).func_177226_a((IProperty)BlockTASlab.field_176554_a, (Comparable)(BitUtil.isBitSet(meta, 3) ? BlockSlab.EnumBlockHalf.TOP : BlockSlab.EnumBlockHalf.BOTTOM));
    }
    
    public int func_176201_c(final IBlockState state) {
        if (this.func_176552_j()) {
            return ((SlabType)state.func_177229_b((IProperty)ITASlabType.SLAB_TYPE)).getMeta();
        }
        int meta = ((SlabType)state.func_177229_b((IProperty)ITASlabType.SLAB_TYPE)).getMeta();
        meta = BitUtil.setBit(meta, 3, state.func_177229_b((IProperty)BlockTASlab.field_176554_a) == BlockSlab.EnumBlockHalf.TOP);
        return meta;
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((SlabType)state.func_177229_b((IProperty)ITASlabType.SLAB_TYPE)).getMeta();
    }
    
    public boolean func_149710_n(final IBlockState state) {
        return !this.func_176552_j();
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return ((SlabType)state.func_177229_b((IProperty)ITASlabType.SLAB_TYPE)).getDrop().func_77973_b();
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return ((SlabType)state.func_177229_b((IProperty)ITASlabType.SLAB_TYPE)).getDrop();
    }
    
    public MapColor func_180659_g(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return ((SlabType)state.func_177229_b((IProperty)ITASlabType.SLAB_TYPE)).getMapColor();
    }
    
    public Material func_149688_o(final IBlockState state) {
        return ((SlabType)state.func_177229_b((IProperty)ITASlabType.SLAB_TYPE)).getMaterial();
    }
    
    public SoundType getSoundType(final IBlockState state, final World world, final BlockPos pos, @Nullable final Entity entity) {
        return ((SlabType)state.func_177229_b((IProperty)ITASlabType.SLAB_TYPE)).getSoundType();
    }
    
    public String func_150002_b(final int meta) {
        return SlabType.fromMeta(meta).getDrop().func_77973_b().func_77658_a();
    }
    
    public Comparable<?> func_185674_a(final ItemStack stack) {
        return SlabType.fromMeta(stack.func_77960_j());
    }
    
    public IProperty<?> func_176551_l() {
        return (IProperty<?>)ITASlabType.SLAB_TYPE;
    }
    
    public static class Half extends BlockTASlab implements IModelProvider<Block>, IItemBlockProvider
    {
        public boolean func_176552_j() {
            return false;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void registerModels() {
            for (final SlabType type : SlabType.values()) {
                ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), type.getMeta(), new ModelResourceLocation(this.getRegistryName().func_110624_b() + ":" + type.func_176610_l() + "_slab", "inventory"));
            }
        }
        
        @Override
        public ItemBlock createItemBlock() {
            return (ItemBlock)new ItemSlab(TABlocks.SLAB, (BlockSlab)TABlocks.SLAB, (BlockSlab)TABlocks.SLAB_DOUBLE) {
                public String func_77667_c(final ItemStack stack) {
                    return "tile.thaumicaugmentation." + SlabType.fromMeta(stack.func_77960_j()).func_176610_l() + "_slab";
                }
            };
        }
    }
    
    public static class Double extends BlockTASlab
    {
        public boolean func_176552_j() {
            return true;
        }
    }
}
