// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks.decor;

import net.minecraft.client.renderer.ItemMeshDefinition;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import binnie.core.models.ModelManager;
import net.minecraft.client.renderer.block.model.IBakedModel;
import forestry.core.models.BlockModelEntry;
import binnie.extratrees.models.ModelMultiFence;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import binnie.core.models.DefaultStateMapper;
import binnie.core.util.I18N;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Iterator;
import binnie.extratrees.wood.planks.IPlankType;
import binnie.extratrees.wood.planks.VanillaPlanks;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import forestry.core.blocks.properties.UnlistedBlockAccess;
import forestry.core.blocks.properties.UnlistedBlockPos;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumFacing;
import binnie.core.block.TileEntityMetadata;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.block.BlockMetadata;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import binnie.extratrees.wood.WoodManager;
import net.minecraft.block.SoundType;
import forestry.api.core.Tabs;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import forestry.api.core.IItemModelRegister;
import forestry.api.core.IStateMapperRegister;
import binnie.core.block.IBlockMetadata;
import net.minecraft.block.BlockFence;

public class BlockMultiFence extends BlockFence implements IBlockMetadata, IStateMapperRegister, IItemModelRegister, IBlockFence
{
    public BlockMultiFence() {
        super(Material.field_151575_d, MapColor.field_151663_o);
        this.func_149647_a(Tabs.tabArboriculture);
        this.setRegistryName("multifence");
        this.func_149752_b(5.0f);
        this.func_149711_c(2.0f);
        this.func_149672_a(SoundType.field_185848_a);
    }
    
    public FenceDescription getDescription(final int meta) {
        return WoodManager.getFenceDescription(meta);
    }
    
    public boolean func_189539_a(final IBlockState state, final World world, final BlockPos pos, final int id, final int param) {
        final TileEntity tileentity = world.func_175625_s(pos);
        return tileentity != null && tileentity.func_145842_c(id, param);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        BlockMetadata.getDrops(drops, this, world, pos);
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return BlockMetadata.breakBlock(this, player, world, pos);
    }
    
    public TileEntity func_149915_a(final World var1, final int i) {
        return new TileEntityMetadata();
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public int getPlacedMeta(final ItemStack stack, final World world, final BlockPos pos, final EnumFacing clickedBlock) {
        return TileEntityMetadata.getItemDamage(stack);
    }
    
    public int getDroppedMeta(final IBlockState state, final int tileMeta) {
        return tileMeta;
    }
    
    public boolean canPlaceTorchOnTop(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        super.func_180663_b(world, pos, state);
        world.func_175713_t(pos);
    }
    
    public boolean isWood(final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 20;
    }
    
    public boolean isFlammable(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return true;
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 5;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return BlockMetadata.getPickBlock(world, pos);
    }
    
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[] { (IProperty)BlockMultiFence.field_176526_a, (IProperty)BlockMultiFence.field_176525_b, (IProperty)BlockMultiFence.field_176528_N, (IProperty)BlockMultiFence.field_176527_M }, new IUnlistedProperty[] { (IUnlistedProperty)UnlistedBlockPos.POS, (IUnlistedProperty)UnlistedBlockAccess.BLOCKACCESS });
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)UnlistedBlockPos.POS, (Object)pos).withProperty((IUnlistedProperty)UnlistedBlockAccess.BLOCKACCESS, (Object)world);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> itemList) {
        for (final FenceType type : FenceType.getValues()) {
            itemList.add((Object)WoodManager.getFence(VanillaPlanks.SPRUCE, VanillaPlanks.BIRCH, type, 1));
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Nullable
    public TextureAtlasSprite getSprite(final int meta, final boolean secondary) {
        final FenceDescription desc = this.getDescription(meta);
        if (desc != null) {
            final IPlankType type = secondary ? desc.getSecondaryPlankType() : desc.getPlankType();
            return type.getSprite();
        }
        return null;
    }
    
    public String getDisplayName(final ItemStack itemStack) {
        final int meta = TileEntityMetadata.getItemDamage(itemStack);
        final IPlankType typeFirst = this.getDescription(meta).getPlankType();
        final IPlankType typeSecond = this.getDescription(meta).getSecondaryPlankType();
        final boolean twoTypes = typeFirst != typeSecond;
        final FenceType fenceType = this.getDescription(meta).getFenceType();
        return I18N.localise("extratrees.block.multifence" + (twoTypes ? "2" : "") + ".grammar", fenceType.getPrefix(), typeFirst.getDesignMaterialName(), typeSecond.getDesignMaterialName());
    }
    
    @SideOnly(Side.CLIENT)
    public void registerStateMapper() {
        final ResourceLocation registryName = this.getRegistryName();
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new DefaultStateMapper(registryName));
        ModelManager.registerCustomBlockModel(new BlockModelEntry(new ModelResourceLocation(registryName, "normal"), new ModelResourceLocation(registryName, "inventory"), (IBakedModel)new ModelMultiFence(), (Block)this));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, (ItemMeshDefinition)new FenceMeshDefinition());
    }
    
    private class FenceMeshDefinition implements ItemMeshDefinition
    {
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            return new ModelResourceLocation(BlockMultiFence.this.getRegistryName(), "inventory");
        }
    }
}
