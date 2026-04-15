// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import forestry.api.arboriculture.IWoodItemMeshDefinition;
import net.minecraft.client.renderer.block.model.ModelBakery;
import forestry.arboriculture.WoodHelper;
import net.minecraft.util.ResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import forestry.api.arboriculture.TreeManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.arboriculture.IWoodStateMapper;
import net.minecraft.block.Block;
import forestry.arboriculture.proxy.ProxyArboricultureClient;
import net.minecraft.block.properties.IProperty;
import java.util.Collections;
import java.util.Collection;
import forestry.api.arboriculture.WoodBlockKind;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import forestry.api.core.Tabs;
import net.minecraft.block.SoundType;
import net.minecraft.block.BlockPlanks;
import forestry.api.core.IStateMapperRegister;
import forestry.api.core.IItemModelRegister;
import forestry.arboriculture.IWoodTyped;
import net.minecraft.block.BlockFenceGate;
import forestry.api.arboriculture.IWoodType;

public class BlockForestryFenceGate<T extends Enum<T> & IWoodType> extends BlockFenceGate implements IWoodTyped, IItemModelRegister, IStateMapperRegister
{
    private final boolean fireproof;
    private final T woodType;
    
    public BlockForestryFenceGate(final boolean fireproof, final T woodType) {
        super(BlockPlanks.EnumType.OAK);
        this.fireproof = fireproof;
        this.woodType = woodType;
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_149647_a(Tabs.tabArboriculture);
    }
    
    public boolean isFireproof() {
        return this.fireproof;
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
    
    public WoodBlockKind getBlockKind() {
        return WoodBlockKind.FENCE_GATE;
    }
    
    public T getWoodType(final int meta) {
        return this.woodType;
    }
    
    public Collection<T> getWoodTypes() {
        return Collections.singleton(this.woodType);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerStateMapper() {
        ProxyArboricultureClient.registerWoodStateMapper((Block)this, new WoodTypeStateMapper(this, null).addPropertyToRemove((IProperty)BlockForestryFenceGate.field_176465_b));
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        list.add((Object)TreeManager.woodAccess.getStack(this.woodType, this.getBlockKind(), this.fireproof));
    }
    
    public float func_176195_g(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final int meta = this.func_176201_c(blockState);
        final T woodType = this.getWoodType(meta);
        return woodType.getHardness();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { WoodHelper.getDefaultResourceLocations(this) });
        ProxyArboricultureClient.registerWoodMeshDefinition(item, new WoodHelper.WoodMeshDefinition(this));
    }
}
