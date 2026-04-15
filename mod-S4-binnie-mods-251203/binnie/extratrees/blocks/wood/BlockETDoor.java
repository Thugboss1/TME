// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks.wood;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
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
import forestry.arboriculture.blocks.PropertyWoodType;
import forestry.arboriculture.blocks.WoodTypeStateMapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.arboriculture.IWoodItemMeshDefinition;
import forestry.arboriculture.proxy.ProxyArboricultureClient;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.api.core.Tabs;
import net.minecraft.block.material.Material;
import binnie.extratrees.wood.EnumETLog;
import forestry.core.blocks.IColoredBlock;
import forestry.api.core.IStateMapperRegister;
import forestry.api.core.IItemModelRegister;
import forestry.arboriculture.IWoodTyped;
import net.minecraft.block.BlockDoor;

public class BlockETDoor extends BlockDoor implements IWoodTyped, IItemModelRegister, IStateMapperRegister, IColoredBlock
{
    private final EnumETLog woodType;
    
    public BlockETDoor(final EnumETLog woodType) {
        super(Material.field_151575_d);
        this.woodType = woodType;
        this.setHarvestLevel("axe", 0);
        this.func_149647_a(Tabs.tabArboriculture);
        final String name = "doors." + woodType;
        this.func_149663_c(name);
        this.setRegistryName(name);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("extratrees", "door") });
        ProxyArboricultureClient.registerWoodMeshDefinition(item, (IWoodItemMeshDefinition)new WoodMeshDefinition());
    }
    
    @SideOnly(Side.CLIENT)
    public void registerStateMapper() {
        ProxyArboricultureClient.registerWoodStateMapper((Block)this, (IWoodStateMapper)new WoodTypeStateMapper((IWoodTyped)this, (PropertyWoodType)null).addPropertyToRemove((IProperty)BlockETDoor.field_176522_N));
    }
    
    public WoodBlockKind getBlockKind() {
        return WoodBlockKind.DOOR;
    }
    
    public boolean isFireproof() {
        return false;
    }
    
    public EnumETLog getWoodType(final int meta) {
        return this.woodType;
    }
    
    public Collection<EnumETLog> getWoodTypes() {
        return Collections.singleton(this.woodType);
    }
    
    public float func_176195_g(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final int meta = this.func_176201_c(blockState);
        final EnumETLog woodType = this.getWoodType(meta);
        return woodType.getHardness();
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return (state.func_177229_b((IProperty)BlockETDoor.field_176523_O) == BlockDoor.EnumDoorHalf.UPPER) ? Items.field_190931_a : this.getItem();
    }
    
    public ItemStack func_185473_a(final World worldIn, final BlockPos pos, final IBlockState state) {
        return new ItemStack(this.getItem());
    }
    
    private Item getItem() {
        return TreeManager.woodAccess.getStack((IWoodType)this.woodType, this.getBlockKind(), false).func_77973_b();
    }
    
    @SideOnly(Side.CLIENT)
    public int colorMultiplier(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
        return this.woodType.getPlank().getColour();
    }
    
    @SideOnly(Side.CLIENT)
    public static class WoodMeshDefinition implements IWoodItemMeshDefinition
    {
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            return new ModelResourceLocation("extratrees:door", "inventory");
        }
        
        public ResourceLocation getDefaultModelLocation(final ItemStack stack) {
            return new ResourceLocation("extratrees:item/door");
        }
    }
}
