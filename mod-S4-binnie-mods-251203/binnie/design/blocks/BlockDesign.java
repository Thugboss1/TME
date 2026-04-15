// 
// Decompiled by Procyon v0.6.0
// 

package binnie.design.blocks;

import forestry.api.core.ITextureManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.common.property.ExtendedBlockState;
import forestry.core.blocks.properties.UnlistedBlockAccess;
import forestry.core.blocks.properties.UnlistedBlockPos;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.client.renderer.ItemMeshDefinition;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import binnie.core.models.ModelManager;
import net.minecraft.client.renderer.block.model.IBakedModel;
import forestry.core.models.BlockModelEntry;
import binnie.core.models.ModelMutlipass;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import binnie.core.models.DefaultStateMapper;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.Block;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.IBlockState;
import binnie.design.DesignHelper;
import java.util.Iterator;
import binnie.design.Design;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import binnie.design.api.IDesign;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import binnie.core.util.TileUtil;
import binnie.core.block.TileEntityMetadata;
import net.minecraft.world.IBlockAccess;
import binnie.design.api.IToolHammer;
import net.minecraft.util.EnumHand;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.block.material.Material;
import binnie.design.api.IDesignSystem;
import net.minecraft.util.EnumFacing;
import forestry.api.core.IStateMapperRegister;
import forestry.api.core.IItemModelRegister;
import forestry.api.core.ISpriteRegister;
import forestry.core.blocks.IColoredBlock;
import binnie.core.block.IMultipassBlock;
import binnie.core.block.BlockMetadata;

public abstract class BlockDesign extends BlockMetadata implements IMultipassBlock<Key>, IColoredBlock, ISpriteRegister, IItemModelRegister, IStateMapperRegister
{
    public static final EnumFacing[] RENDER_DIRECTIONS;
    public static final EnumFacing[] RENDER_DIRECTIONS_ITEM;
    private final IDesignSystem designSystem;
    
    public BlockDesign(final IDesignSystem system, final Material material) {
        super(material);
        this.designSystem = system;
    }
    
    public static int getMetadata(final int plank1, final int plank2, final int design) {
        return plank1 + (plank2 << 9) + (design << 18);
    }
    
    @SubscribeEvent
    public void onClick(final PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != EnumHand.MAIN_HAND) {
            return;
        }
        final World world = event.getWorld();
        final EntityPlayer player = event.getEntityPlayer();
        final BlockPos pos = event.getPos();
        if (!(world.func_180495_p(pos).func_177230_c() instanceof BlockDesign)) {
            return;
        }
        final BlockDesign blockC = (BlockDesign)world.func_180495_p(pos).func_177230_c();
        final ItemStack item = player.func_184614_ca();
        if (item.func_190926_b()) {
            return;
        }
        if (!(item.func_77973_b() instanceof IToolHammer)) {
            return;
        }
        if (!((IToolHammer)item.func_77973_b()).isActive(item)) {
            return;
        }
        final DesignBlock block = blockC.getCarpentryBlock((IBlockAccess)world, pos);
        final TileEntityMetadata tile = TileUtil.getTile((IBlockAccess)world, pos, TileEntityMetadata.class);
        if (tile != null && event.getFace() != null) {
            block.rotate(event.getFace(), item, player, world, pos);
            final int meta = block.getBlockMetadata(blockC.getDesignSystem());
            tile.setTileMetadata(meta, true);
        }
    }
    
    public abstract ItemStack getCreativeStack(final IDesign p0);
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> itemList) {
        for (final IDesign design : Design.getDesignManager().getSortedDesigns()) {
            itemList.add((Object)this.getCreativeStack(design));
        }
    }
    
    public IDesignSystem getDesignSystem() {
        return this.designSystem;
    }
    
    @Override
    public String getDisplayName(final ItemStack itemStack) {
        final DesignBlock block = DesignHelper.getDesignBlock(this.getDesignSystem(), TileEntityMetadata.getItemDamage(itemStack));
        return this.getBlockName(block);
    }
    
    public abstract String getBlockName(final DesignBlock p0);
    
    public DesignBlock getCarpentryBlock(final IBlockAccess world, final BlockPos pos) {
        return DesignHelper.getDesignBlock(this.getDesignSystem(), TileEntityMetadata.getTileMetadata(world, pos));
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT_MIPPED;
    }
    
    @SideOnly(Side.CLIENT)
    public int colorMultiplier(final IBlockState state, @Nullable final IBlockAccess world, @Nullable final BlockPos pos, final int tintIndex) {
        if (world == null || pos == null) {
            return 0;
        }
        final DesignBlock block = this.getCarpentryBlock(world, pos);
        if (tintIndex > 0) {
            return block.getSecondaryColour();
        }
        return block.getPrimaryColour();
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, @Nullable final World player, final List<String> tooltip, final ITooltipFlag advanced) {
        final DesignBlock block = DesignHelper.getDesignBlock(this.getDesignSystem(), TileEntityMetadata.getItemDamage(stack));
        if (block.getPrimaryMaterial() != block.getSecondaryMaterial()) {
            tooltip.add(block.getPrimaryMaterial().getDesignMaterialName() + " and " + block.getSecondaryMaterial().getDesignMaterialName());
        }
        else {
            tooltip.add(block.getPrimaryMaterial().getDesignMaterialName());
        }
    }
    
    public int primaryColor(final int damage) {
        final DesignBlock block = DesignHelper.getDesignBlock(this.getDesignSystem(), damage);
        return block.getPrimaryColour();
    }
    
    public int secondaryColor(final int damage) {
        final DesignBlock block = DesignHelper.getDesignBlock(this.getDesignSystem(), damage);
        return block.getSecondaryColour();
    }
    
    public ItemStack getItemStack(final int plank1, final int plank2, final int design) {
        return TileEntityMetadata.getItemStack((Block)this, getMetadata(plank1, plank2, design));
    }
    
    @Override
    public int getDroppedMeta(final IBlockState state, final int tileMetadata) {
        final DesignBlock block = DesignHelper.getDesignBlock(this.getDesignSystem(), tileMetadata);
        return block.getItemMetadata(this.getDesignSystem());
    }
    
    @SideOnly(Side.CLIENT)
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerStateMapper() {
        final ResourceLocation registryName = this.getRegistryName();
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new DefaultStateMapper(registryName));
        ModelManager.registerCustomBlockModel(new BlockModelEntry(new ModelResourceLocation(registryName, "normal"), new ModelResourceLocation(registryName, "inventory"), (IBakedModel)new ModelMutlipass((Class<Block>)BlockDesign.class), (Block)this));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, (ItemMeshDefinition)new DesignMeshDefinition());
    }
    
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[0], new IUnlistedProperty[] { (IUnlistedProperty)UnlistedBlockPos.POS, (IUnlistedProperty)UnlistedBlockAccess.BLOCKACCESS });
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)UnlistedBlockPos.POS, (Object)pos).withProperty((IUnlistedProperty)UnlistedBlockAccess.BLOCKACCESS, (Object)world);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public int getRenderPasses() {
        return 2;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Key getInventoryKey(final ItemStack stack) {
        return new Key(TileEntityMetadata.getItemDamage(stack), true);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Key getWorldKey(final IBlockState state) {
        final IExtendedBlockState extendedState = (IExtendedBlockState)state;
        final IBlockAccess world = (IBlockAccess)extendedState.getValue((IUnlistedProperty)UnlistedBlockAccess.BLOCKACCESS);
        final BlockPos pos = (BlockPos)extendedState.getValue((IUnlistedProperty)UnlistedBlockPos.POS);
        return new Key(TileEntityMetadata.getTileMetadata(world, pos), false);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getSprite(final Key key, @Nullable final EnumFacing facing, final int pass) {
        EnumFacing[] renderDirections = BlockDesign.RENDER_DIRECTIONS;
        if (key.item) {
            renderDirections = BlockDesign.RENDER_DIRECTIONS_ITEM;
        }
        final DesignBlock block = DesignHelper.getDesignBlock(this.getDesignSystem(), key.metadata);
        if (facing == null) {
            return block.getPrimarySprite(this.getDesignSystem(), renderDirections[0]);
        }
        if (pass > 0) {
            return block.getSecondarySprite(this.getDesignSystem(), renderDirections[facing.ordinal()]);
        }
        return block.getPrimarySprite(this.getDesignSystem(), renderDirections[facing.ordinal()]);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerSprites(final ITextureManager manager) {
        for (final IDesignSystem system : Design.getDesignManager().getDesignSystems()) {
            system.registerSprites();
        }
    }
    
    static {
        RENDER_DIRECTIONS = new EnumFacing[] { EnumFacing.DOWN, EnumFacing.UP, EnumFacing.EAST, EnumFacing.WEST, EnumFacing.NORTH, EnumFacing.SOUTH };
        RENDER_DIRECTIONS_ITEM = new EnumFacing[] { EnumFacing.DOWN, EnumFacing.UP, EnumFacing.WEST, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.NORTH };
    }
    
    public static class Key
    {
        private final int metadata;
        private final boolean item;
        
        public Key(final int metadata, final boolean item) {
            this.metadata = metadata;
            this.item = item;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (!(obj instanceof Key)) {
                return false;
            }
            final Key k = (Key)obj;
            return k.item == this.item && k.metadata == this.metadata;
        }
        
        @Override
        public int hashCode() {
            return 1 + this.metadata * 31 + Boolean.hashCode(this.item) * 31;
        }
    }
    
    private class DesignMeshDefinition implements ItemMeshDefinition
    {
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            return new ModelResourceLocation(BlockDesign.this.getRegistryName(), "inventory");
        }
    }
}
