// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import net.minecraft.world.IBlockAccess;
import forestry.api.arboriculture.IWoodStateMapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.arboriculture.IWoodItemMeshDefinition;
import forestry.arboriculture.proxy.ProxyArboricultureClient;
import net.minecraft.client.renderer.block.model.ModelBakery;
import forestry.arboriculture.WoodHelper;
import net.minecraft.util.ResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import java.util.Iterator;
import forestry.api.arboriculture.TreeManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockStateContainer;
import java.util.Collection;
import net.minecraft.block.state.IBlockState;
import forestry.api.arboriculture.WoodBlockKind;
import forestry.api.core.Tabs;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import forestry.api.core.IItemModelRegister;
import forestry.api.core.IStateMapperRegister;
import forestry.arboriculture.IWoodTyped;
import net.minecraft.block.Block;
import forestry.api.arboriculture.IWoodType;

public abstract class BlockForestryPlanks<T extends Enum<T> & IWoodType> extends Block implements IWoodTyped, IStateMapperRegister, IItemModelRegister
{
    protected static final int VARIANTS_PER_BLOCK = 16;
    private final boolean fireproof;
    private final int blockNumber;
    
    protected BlockForestryPlanks(final boolean fireproof, final int blockNumber) {
        super(Material.field_151575_d);
        this.fireproof = fireproof;
        this.blockNumber = blockNumber;
        final PropertyWoodType<T> variant = this.getVariant();
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)variant, (Comparable)variant.getFirstType()));
        this.func_149752_b(5.0f);
        this.setHarvestLevel("axe", 0);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_149647_a(Tabs.tabArboriculture);
    }
    
    public boolean isFireproof() {
        return this.fireproof;
    }
    
    public abstract PropertyWoodType<T> getVariant();
    
    public abstract T getWoodType(final int p0);
    
    public int getBlockNumber() {
        return this.blockNumber;
    }
    
    public WoodBlockKind getBlockKind() {
        return WoodBlockKind.PLANKS;
    }
    
    public IBlockState func_176203_a(final int meta) {
        final T woodType = this.getWoodType(meta);
        return this.func_176223_P().func_177226_a((IProperty)this.getVariant(), (Comparable)woodType);
    }
    
    public Collection<T> getWoodTypes() {
        return this.getVariant().func_177700_c();
    }
    
    public int func_176201_c(final IBlockState state) {
        return this.func_180651_a(state);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)this.getVariant() });
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((IWoodType)state.func_177229_b((IProperty)this.getVariant())).getMetadata() - this.blockNumber * 16;
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        final T woodType = this.getWoodType(meta);
        return this.func_176223_P().func_177226_a((IProperty)this.getVariant(), (Comparable)woodType);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final T woodType : this.getVariant().func_177700_c()) {
            list.add((Object)TreeManager.woodAccess.getStack(woodType, this.getBlockKind(), this.fireproof));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { WoodHelper.getDefaultResourceLocations(this) });
        ProxyArboricultureClient.registerWoodMeshDefinition(item, new WoodHelper.WoodMeshDefinition(this));
    }
    
    @SideOnly(Side.CLIENT)
    public final void registerStateMapper() {
        ProxyArboricultureClient.registerWoodStateMapper(this, new WoodTypeStateMapper(this, this.getVariant()));
    }
    
    public float func_176195_g(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final int meta = this.func_176201_c(blockState);
        final T woodType = this.getWoodType(meta);
        return woodType.getHardness();
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        if (this.fireproof) {
            return 0;
        }
        return 20;
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        if (this.fireproof) {
            return 0;
        }
        return 5;
    }
}
