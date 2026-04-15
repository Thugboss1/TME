// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Collections;
import java.util.Collection;
import forestry.api.arboriculture.WoodBlockKind;
import forestry.api.arboriculture.IWoodStateMapper;
import net.minecraft.block.Block;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.arboriculture.IWoodItemMeshDefinition;
import forestry.arboriculture.proxy.ProxyArboricultureClient;
import net.minecraft.client.renderer.block.model.ModelBakery;
import forestry.arboriculture.WoodHelper;
import net.minecraft.util.ResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.api.core.Tabs;
import net.minecraft.block.state.IBlockState;
import forestry.api.core.IStateMapperRegister;
import forestry.api.core.IItemModelRegister;
import forestry.arboriculture.IWoodTyped;
import net.minecraft.block.BlockStairs;
import forestry.api.arboriculture.IWoodType;

public class BlockForestryStairs<T extends Enum<T> & IWoodType> extends BlockStairs implements IWoodTyped, IItemModelRegister, IStateMapperRegister
{
    private final boolean fireproof;
    private final T woodType;
    
    public BlockForestryStairs(final boolean fireproof, final IBlockState modelState, final T woodType) {
        super(modelState);
        this.fireproof = fireproof;
        this.woodType = woodType;
        this.func_149647_a(Tabs.tabArboriculture);
        this.setHarvestLevel("axe", 0);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { WoodHelper.getDefaultResourceLocations(this) });
        ProxyArboricultureClient.registerWoodMeshDefinition(item, new WoodHelper.WoodMeshDefinition(this));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerStateMapper() {
        ProxyArboricultureClient.registerWoodStateMapper((Block)this, new WoodTypeStateMapper(this, null));
    }
    
    public boolean isFireproof() {
        return this.fireproof;
    }
    
    public WoodBlockKind getBlockKind() {
        return WoodBlockKind.STAIRS;
    }
    
    public T getWoodType(final int meta) {
        return this.woodType;
    }
    
    public Collection<T> getWoodTypes() {
        return Collections.singleton(this.woodType);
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
