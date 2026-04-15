// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import forestry.api.arboriculture.IWoodStateMapper;
import java.util.Collection;
import forestry.api.arboriculture.WoodBlockKind;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.arboriculture.IWoodItemMeshDefinition;
import forestry.arboriculture.proxy.ProxyArboricultureClient;
import net.minecraft.client.renderer.block.model.ModelBakery;
import forestry.arboriculture.WoodHelper;
import net.minecraft.util.ResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import forestry.api.arboriculture.TreeManager;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import forestry.api.core.Tabs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import forestry.api.core.IStateMapperRegister;
import forestry.api.core.IItemModelRegister;
import forestry.arboriculture.IWoodTyped;
import net.minecraft.block.BlockSlab;
import forestry.api.arboriculture.IWoodType;

public abstract class BlockForestrySlab<T extends Enum<T> & IWoodType> extends BlockSlab implements IWoodTyped, IItemModelRegister, IStateMapperRegister
{
    protected static final int VARIANTS_PER_BLOCK = 8;
    private final boolean fireproof;
    private final int blockNumber;
    
    protected BlockForestrySlab(final boolean fireproof, final int blockNumber) {
        super(Material.field_151575_d);
        this.fireproof = fireproof;
        this.blockNumber = blockNumber;
        IBlockState iblockstate = this.field_176227_L.func_177621_b();
        if (!this.func_176552_j()) {
            iblockstate = iblockstate.func_177226_a((IProperty)BlockForestrySlab.field_176554_a, (Comparable)BlockSlab.EnumBlockHalf.BOTTOM);
        }
        final PropertyWoodType<T> variant = this.getVariant();
        this.func_180632_j(iblockstate.func_177226_a((IProperty)variant, (Comparable)variant.getFirstType()));
        this.func_149647_a(Tabs.tabArboriculture);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.setHarvestLevel("axe", 0);
        this.field_149783_u = true;
    }
    
    public boolean isFireproof() {
        return this.fireproof;
    }
    
    public abstract PropertyWoodType<T> getVariant();
    
    public int getBlockNumber() {
        return this.blockNumber;
    }
    
    protected BlockStateContainer func_180661_e() {
        return this.func_176552_j() ? new BlockStateContainer((Block)this, new IProperty[] { (IProperty)this.getVariant() }) : new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockForestrySlab.field_176554_a, (IProperty)this.getVariant() });
    }
    
    public IBlockState func_176203_a(final int meta) {
        final T woodType = this.getWoodType(meta);
        IBlockState iblockstate = this.func_176223_P().func_177226_a((IProperty)this.getVariant(), (Comparable)woodType);
        if (!this.func_176552_j()) {
            iblockstate = iblockstate.func_177226_a((IProperty)BlockForestrySlab.field_176554_a, (Comparable)(((meta & 0x8) == 0x0) ? BlockSlab.EnumBlockHalf.BOTTOM : BlockSlab.EnumBlockHalf.TOP));
        }
        return iblockstate;
    }
    
    public abstract T getWoodType(final int p0);
    
    public int func_176201_c(final IBlockState state) {
        int meta = this.func_180651_a(state);
        if (!this.func_176552_j() && state.func_177229_b((IProperty)BlockForestrySlab.field_176554_a) == BlockSlab.EnumBlockHalf.TOP) {
            meta |= 0x8;
        }
        return meta;
    }
    
    public int func_180651_a(final IBlockState state) {
        final T woodType = (T)state.func_177229_b((IProperty)this.getVariant());
        return woodType.getMetadata() - this.blockNumber * 8;
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        final T woodType = (T)state.func_177229_b((IProperty)this.getVariant());
        final ItemStack slab = TreeManager.woodAccess.getStack(woodType, this.getBlockKind(), this.isFireproof());
        return slab.func_77973_b();
    }
    
    public ItemStack func_185473_a(final World worldIn, final BlockPos pos, final IBlockState state) {
        final T woodType = (T)state.func_177229_b((IProperty)this.getVariant());
        final ItemStack slab = TreeManager.woodAccess.getStack(woodType, this.getBlockKind(), this.isFireproof());
        return new ItemStack(slab.func_77973_b(), 1, this.func_176201_c(state));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { WoodHelper.getDefaultResourceLocations(this) });
        ProxyArboricultureClient.registerWoodMeshDefinition(item, new WoodHelper.WoodMeshDefinition(this));
    }
    
    public String func_150002_b(final int meta) {
        final T woodType = this.getWoodType(meta);
        return WoodHelper.getDisplayName(this, woodType);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (!this.func_176552_j()) {
            for (final T woodType : this.getVariant().func_177700_c()) {
                list.add((Object)TreeManager.woodAccess.getStack(woodType, this.getBlockKind(), this.fireproof));
            }
        }
    }
    
    public float func_176195_g(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final int meta = this.func_176201_c(blockState);
        final T woodType = this.getWoodType(meta);
        return woodType.getHardness();
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return this.fireproof ? 0 : 20;
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return this.fireproof ? 0 : 5;
    }
    
    public WoodBlockKind getBlockKind() {
        return WoodBlockKind.SLAB;
    }
    
    public IProperty func_176551_l() {
        return (IProperty)this.getVariant();
    }
    
    public Comparable<?> func_185674_a(final ItemStack stack) {
        return this.getWoodType(stack.func_77960_j());
    }
    
    public Collection<T> getWoodTypes() {
        return this.getVariant().func_177700_c();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerStateMapper() {
        final String blockPath = this.func_176552_j() ? "double_slab" : this.getBlockKind().toString();
        ProxyArboricultureClient.registerWoodStateMapper((Block)this, new WoodTypeStateMapper(this, blockPath, this.getVariant()));
    }
}
