// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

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
import net.minecraft.world.IBlockAccess;
import java.util.Iterator;
import forestry.api.arboriculture.TreeManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import java.util.Collection;
import net.minecraft.block.state.IBlockState;
import forestry.api.arboriculture.WoodBlockKind;
import forestry.api.core.Tabs;
import net.minecraft.block.properties.IProperty;
import forestry.api.core.IItemModelRegister;
import forestry.api.core.IStateMapperRegister;
import forestry.arboriculture.IWoodTyped;
import net.minecraft.block.BlockLog;
import forestry.api.arboriculture.IWoodType;

public abstract class BlockForestryLog<T extends Enum<T> & IWoodType> extends BlockLog implements IWoodTyped, IStateMapperRegister, IItemModelRegister
{
    protected static final int VARIANTS_PER_BLOCK = 4;
    private final boolean fireproof;
    private final int blockNumber;
    
    protected BlockForestryLog(final boolean fireproof, final int blockNumber) {
        this.fireproof = fireproof;
        this.blockNumber = blockNumber;
        final PropertyWoodType<T> variant = this.getVariant();
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)variant, (Comparable)variant.getFirstType()).func_177226_a((IProperty)BlockForestryLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Y));
        this.setHarvestLevel("axe", 0);
        this.func_149647_a(Tabs.tabArboriculture);
    }
    
    public final WoodBlockKind getBlockKind() {
        return WoodBlockKind.LOG;
    }
    
    public final boolean isFireproof() {
        return this.fireproof;
    }
    
    public final int getBlockNumber() {
        return this.blockNumber;
    }
    
    private static BlockLog.EnumAxis getAxis(final int meta) {
        switch (meta & 0xC) {
            case 0: {
                return BlockLog.EnumAxis.Y;
            }
            case 4: {
                return BlockLog.EnumAxis.X;
            }
            case 8: {
                return BlockLog.EnumAxis.Z;
            }
            default: {
                return BlockLog.EnumAxis.NONE;
            }
        }
    }
    
    public final IBlockState func_176203_a(final int meta) {
        final T woodType = this.getWoodType(meta);
        final BlockLog.EnumAxis axis = getAxis(meta);
        return this.func_176223_P().func_177226_a((IProperty)this.getVariant(), (Comparable)woodType).func_177226_a((IProperty)BlockForestryLog.field_176299_a, (Comparable)axis);
    }
    
    public final int func_176201_c(final IBlockState state) {
        int i = this.func_180651_a(state);
        switch ((BlockLog.EnumAxis)state.func_177229_b((IProperty)BlockForestryLog.field_176299_a)) {
            case X: {
                i |= 0x4;
                break;
            }
            case Z: {
                i |= 0x8;
                break;
            }
            case NONE: {
                i |= 0xC;
                break;
            }
        }
        return i;
    }
    
    public abstract PropertyWoodType<T> getVariant();
    
    public abstract T getWoodType(final int p0);
    
    public final Collection<T> getWoodTypes() {
        return this.getVariant().func_177700_c();
    }
    
    protected final BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)this.getVariant(), (IProperty)BlockForestryLog.field_176299_a });
    }
    
    public final int func_180651_a(final IBlockState state) {
        return ((IWoodType)state.func_177229_b((IProperty)this.getVariant())).getMetadata() - this.blockNumber * 4;
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        final BlockLog.EnumAxis axis = BlockLog.EnumAxis.func_176870_a(facing.func_176740_k());
        final T woodType = this.getWoodType(meta);
        return this.func_176223_P().func_177226_a((IProperty)this.getVariant(), (Comparable)woodType).func_177226_a((IProperty)BlockForestryLog.field_176299_a, (Comparable)axis);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final T woodType : this.getVariant().func_177700_c()) {
            list.add((Object)TreeManager.woodAccess.getStack(woodType, this.getBlockKind(), this.fireproof));
        }
    }
    
    public final float func_176195_g(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final int meta = this.func_176201_c(blockState);
        final T woodType = this.getWoodType(meta);
        return woodType.getHardness();
    }
    
    protected ItemStack func_180643_i(final IBlockState state) {
        final ItemStack silkTouchDrop = super.func_180643_i(state);
        final int damage = this.func_180651_a(state);
        silkTouchDrop.func_77964_b(damage);
        return silkTouchDrop;
    }
    
    public final int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        if (this.fireproof) {
            return 0;
        }
        if (face == EnumFacing.DOWN) {
            return 20;
        }
        if (face != EnumFacing.UP) {
            return 10;
        }
        return 5;
    }
    
    public final int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        if (this.fireproof) {
            return 0;
        }
        return 5;
    }
    
    @SideOnly(Side.CLIENT)
    public final void registerModel(final Item item, final IModelManager manager) {
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { WoodHelper.getDefaultResourceLocations(this) });
        ProxyArboricultureClient.registerWoodMeshDefinition(item, new WoodHelper.WoodMeshDefinition(this));
    }
    
    @SideOnly(Side.CLIENT)
    public final void registerStateMapper() {
        ProxyArboricultureClient.registerWoodStateMapper((Block)this, new WoodTypeStateMapper(this, this.getVariant()));
    }
}
