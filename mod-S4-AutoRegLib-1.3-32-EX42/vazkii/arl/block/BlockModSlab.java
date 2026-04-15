// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.block;

import vazkii.arl.recipe.RecipeHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.EnumRarity;
import net.minecraftforge.registries.IForgeRegistryEntry;
import vazkii.arl.util.ProxyRegistry;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.Block;
import vazkii.arl.item.ItemModBlockSlab;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import java.util.HashMap;
import net.minecraft.block.properties.PropertyEnum;
import vazkii.arl.interf.IModBlock;
import net.minecraft.block.BlockSlab;

public abstract class BlockModSlab extends BlockSlab implements IModBlock
{
    static boolean tempDoubleSlab;
    protected boolean doubleSlab;
    private final String[] variants;
    private final String bareName;
    public static final PropertyEnum prop;
    public static HashMap<BlockModSlab, BlockModSlab> halfSlabs;
    public static HashMap<BlockModSlab, BlockModSlab> fullSlabs;
    
    public BlockModSlab(String name, final Material materialIn, final boolean doubleSlab) {
        super(hacky(materialIn, doubleSlab));
        this.doubleSlab = doubleSlab;
        if (doubleSlab) {
            name += "_double";
        }
        this.variants = new String[] { name };
        this.func_149663_c(this.bareName = name);
        if (!doubleSlab) {
            this.field_149783_u = true;
            this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockModSlab.field_176554_a, (Comparable)BlockSlab.EnumBlockHalf.BOTTOM).func_177226_a((IProperty)BlockModSlab.prop, (Comparable)DummyEnum.BLARG));
        }
        if (doubleSlab) {
            this.func_149647_a(CreativeTabs.field_78030_b);
        }
    }
    
    public static Material hacky(final Material m, final boolean doubleSlab) {
        BlockModSlab.tempDoubleSlab = doubleSlab;
        return m;
    }
    
    public ItemBlock createItemBlock(final ResourceLocation res) {
        if (!this.func_176552_j()) {
            return (ItemBlock)new ItemModBlockSlab((Block)this, res);
        }
        return null;
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return BlockModSlab.tempDoubleSlab ? new BlockStateContainer((Block)this, new IProperty[] { this.getVariantProp() }) : new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockModSlab.field_176554_a, this.getVariantProp() });
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        if (this.doubleSlab) {
            return this.func_176223_P();
        }
        return this.func_176223_P().func_177226_a((IProperty)BlockModSlab.field_176554_a, (Comparable)((meta == 8) ? BlockSlab.EnumBlockHalf.TOP : BlockSlab.EnumBlockHalf.BOTTOM));
    }
    
    public int func_176201_c(final IBlockState state) {
        if (this.doubleSlab) {
            return 0;
        }
        return (state.func_177229_b((IProperty)BlockModSlab.field_176554_a) == BlockSlab.EnumBlockHalf.TOP) ? 8 : 0;
    }
    
    public BlockSlab getFullBlock() {
        return BlockModSlab.fullSlabs.get(this);
    }
    
    public BlockSlab getSingleBlock() {
        return BlockModSlab.halfSlabs.get(this);
    }
    
    @Nonnull
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this.getSingleBlock());
    }
    
    @Nonnull
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Item.func_150898_a((Block)this.getSingleBlock());
    }
    
    public int quantityDropped(final IBlockState state, final int fortune, @Nonnull final Random random) {
        return super.quantityDropped(state, fortune, random);
    }
    
    public void register() {
        this.setRegistryName(this.getPrefix() + this.bareName);
        ProxyRegistry.register((net.minecraftforge.registries.IForgeRegistryEntry<IForgeRegistryEntry>)this);
        ProxyRegistry.register((net.minecraftforge.registries.IForgeRegistryEntry<IForgeRegistryEntry>)this.createItemBlock(this.getRegistryName()));
    }
    
    public String getBareName() {
        return this.bareName;
    }
    
    public String[] getVariants() {
        return this.variants;
    }
    
    public EnumRarity getBlockRarity(final ItemStack stack) {
        return EnumRarity.COMMON;
    }
    
    public IProperty[] getIgnoredProperties() {
        return this.doubleSlab ? new IProperty[] { (IProperty)BlockModSlab.prop, (IProperty)BlockModSlab.field_176554_a } : new IProperty[] { (IProperty)BlockModSlab.prop };
    }
    
    @Nonnull
    public String func_150002_b(final int meta) {
        return this.func_149739_a();
    }
    
    public boolean func_176552_j() {
        return this.doubleSlab;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return this.func_176552_j();
    }
    
    public boolean isSideSolid(final IBlockState base_state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, final EnumFacing side) {
        final IBlockState state = this.func_176221_a(base_state, world, pos);
        return this.func_176552_j() || (state.func_177229_b((IProperty)BlockSlab.field_176554_a) == BlockSlab.EnumBlockHalf.TOP && side == EnumFacing.UP) || (state.func_177229_b((IProperty)BlockSlab.field_176554_a) == BlockSlab.EnumBlockHalf.BOTTOM && side == EnumFacing.DOWN);
    }
    
    public IProperty<?> getVariantProp() {
        return (IProperty<?>)BlockModSlab.prop;
    }
    
    @Nonnull
    public IProperty<?> func_176551_l() {
        return (IProperty<?>)BlockModSlab.prop;
    }
    
    public Class getVariantEnum() {
        return DummyEnum.class;
    }
    
    @Nonnull
    public Comparable<?> func_185674_a(@Nonnull final ItemStack stack) {
        return DummyEnum.BLARG;
    }
    
    public static void initSlab(final Block base, final int meta, final BlockModSlab half, final BlockModSlab full) {
        BlockModSlab.fullSlabs.put(half, full);
        BlockModSlab.fullSlabs.put(full, full);
        BlockModSlab.halfSlabs.put(half, half);
        BlockModSlab.halfSlabs.put(full, half);
        half.register();
        full.register();
        RecipeHandler.addOreDictRecipe(ProxyRegistry.newStack((Block)half, 6), "BBB", 'B', ProxyRegistry.newStack(base, 1, meta));
    }
    
    static {
        prop = PropertyEnum.func_177709_a("prop", (Class)DummyEnum.class);
        BlockModSlab.halfSlabs = new HashMap<BlockModSlab, BlockModSlab>();
        BlockModSlab.fullSlabs = new HashMap<BlockModSlab, BlockModSlab>();
    }
    
    public enum DummyEnum implements BlockMetaVariants.EnumBase
    {
        BLARG;
    }
}
