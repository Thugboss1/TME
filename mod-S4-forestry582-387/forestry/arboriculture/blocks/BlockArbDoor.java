// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import forestry.api.arboriculture.IWoodType;
import forestry.api.arboriculture.TreeManager;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import java.util.Collections;
import java.util.Collection;
import forestry.api.arboriculture.WoodBlockKind;
import forestry.api.arboriculture.IWoodStateMapper;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.arboriculture.IWoodItemMeshDefinition;
import forestry.arboriculture.proxy.ProxyArboricultureClient;
import net.minecraft.client.renderer.block.model.ModelBakery;
import forestry.arboriculture.WoodHelper;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.api.core.Tabs;
import net.minecraft.block.material.Material;
import forestry.api.arboriculture.EnumForestryWoodType;
import forestry.api.core.IStateMapperRegister;
import forestry.api.core.IItemModelRegister;
import forestry.arboriculture.IWoodTyped;
import net.minecraft.block.BlockDoor;

public class BlockArbDoor extends BlockDoor implements IWoodTyped, IItemModelRegister, IStateMapperRegister
{
    private final EnumForestryWoodType woodType;
    
    public BlockArbDoor(final EnumForestryWoodType woodType) {
        super(Material.field_151575_d);
        this.woodType = woodType;
        this.setHarvestLevel("axe", 0);
        this.func_149647_a(Tabs.tabArboriculture);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        ModelBakery.registerItemVariants(item, WoodHelper.getResourceLocations(this));
        ProxyArboricultureClient.registerWoodMeshDefinition(item, new WoodHelper.WoodMeshDefinition(this));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerStateMapper() {
        ProxyArboricultureClient.registerWoodStateMapper((Block)this, new WoodTypeStateMapper(this, null).addPropertyToRemove((IProperty)BlockArbDoor.field_176522_N));
    }
    
    public WoodBlockKind getBlockKind() {
        return WoodBlockKind.DOOR;
    }
    
    public boolean isFireproof() {
        return false;
    }
    
    public EnumForestryWoodType getWoodType(final int meta) {
        return this.woodType;
    }
    
    public Collection<EnumForestryWoodType> getWoodTypes() {
        return Collections.singleton(this.woodType);
    }
    
    public float func_176195_g(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final int meta = this.func_176201_c(blockState);
        final EnumForestryWoodType woodType = this.getWoodType(meta);
        return woodType.getHardness();
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return (state.func_177229_b((IProperty)BlockArbDoor.field_176523_O) == BlockDoor.EnumDoorHalf.UPPER) ? Items.field_190931_a : this.getItem();
    }
    
    public ItemStack func_185473_a(final World worldIn, final BlockPos pos, final IBlockState state) {
        return new ItemStack(this.getItem());
    }
    
    private Item getItem() {
        return TreeManager.woodAccess.getStack(this.woodType, this.getBlockKind(), false).func_77973_b();
    }
}
