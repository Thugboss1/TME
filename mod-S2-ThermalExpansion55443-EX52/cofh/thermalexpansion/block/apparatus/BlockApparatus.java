// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.apparatus;

import net.minecraft.util.IStringSerializable;
import cofh.thermalexpansion.ThermalExpansion;
import cofh.core.block.BlockCore;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.client.renderer.block.model.IBakedModel;
import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.model.bakery.CCBakeryModel;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import codechicken.lib.texture.TextureUtils;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import codechicken.lib.model.bakery.ModelBakery;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import cofh.core.util.helpers.ReconfigurableHelper;
import cofh.core.util.helpers.BlockHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import cofh.thermalexpansion.init.TEProps;
import codechicken.lib.model.bakery.ModelErrorStateProperty;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemStack;
import net.minecraft.block.properties.PropertyEnum;
import codechicken.lib.texture.IWorldBlockTextureProvider;
import cofh.core.render.IModelRegister;
import cofh.thermalexpansion.block.BlockTEBase;

public class BlockApparatus extends BlockTEBase implements IModelRegister, IWorldBlockTextureProvider
{
    public static final PropertyEnum<Type> VARIANT;
    public static boolean[] enable;
    public static ItemStack apparatusBreaker;
    public static ItemStack apparatusCollector;
    public static ItemBlockApparatus itemBlock;
    
    public BlockApparatus() {
        super(Material.field_151573_f);
        this.func_149663_c("apparatus");
        this.func_149711_c(15.0f);
        this.func_149752_b(25.0f);
        this.func_180632_j(this.func_176194_O().func_177621_b().func_177226_a((IProperty)BlockApparatus.VARIANT, (Comparable)Type.BREAKER));
    }
    
    protected BlockStateContainer func_180661_e() {
        final BlockStateContainer.Builder builder = new BlockStateContainer.Builder((Block)this);
        builder.add(new IProperty[] { (IProperty)BlockApparatus.VARIANT });
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE });
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)TEProps.TILE_APPARATUS });
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)TEProps.BAKERY_WORLD });
        return builder.build();
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        for (int i = 0; i < Type.values().length; ++i) {
            if (BlockApparatus.enable[i]) {
                items.add((Object)BlockApparatus.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, i)));
            }
        }
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockApparatus.VARIANT, (Comparable)Type.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockApparatus.VARIANT)).getMetadata();
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockApparatus.VARIANT)).getMetadata();
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        final int meta = state.func_177230_c().func_176201_c(state);
        if (meta >= Type.values().length) {
            return null;
        }
        switch (Type.values()[meta]) {
            case BREAKER: {
                return (TileEntity)new TileBreaker();
            }
            case COLLECTOR: {
                return (TileEntity)new TileCollector();
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase living, final ItemStack stack) {
        if (stack.func_77978_p() != null) {
            final TileApparatusBase tile = (TileApparatusBase)world.func_175625_s(pos);
            tile.readAugmentsFromNBT(stack.func_77978_p());
            tile.updateAugmentStatus();
            tile.setEnergyStored(stack.func_77978_p().func_74762_e("Energy"));
            final int facing = BlockHelper.determineXZPlaceFacing(living);
            final int storedFacing = ReconfigurableHelper.getFacing(stack);
            final byte[] sideCache = ReconfigurableHelper.getSideCache(stack, tile.getDefaultSides());
            tile.sideCache[0] = sideCache[0];
            tile.sideCache[1] = sideCache[1];
            tile.sideCache[facing] = sideCache[storedFacing];
            tile.sideCache[BlockHelper.getLeftSide(facing)] = sideCache[BlockHelper.getLeftSide(storedFacing)];
            tile.sideCache[BlockHelper.getRightSide(facing)] = sideCache[BlockHelper.getRightSide(storedFacing)];
            tile.sideCache[BlockHelper.getOppositeSide(facing)] = sideCache[BlockHelper.getOppositeSide(storedFacing)];
        }
        super.func_180633_a(world, pos, state, living, stack);
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return true;
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.SOLID || layer == BlockRenderLayer.CUTOUT;
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return ModelBakery.handleExtendedState((IExtendedBlockState)super.getExtendedState(state, world, pos), world, pos);
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getTexture(final EnumFacing side, final ItemStack stack) {
        return (side != EnumFacing.NORTH) ? TETextures.APPARATUS_SIDE : TETextures.APPARATUS_FACE[stack.func_77960_j() % Type.values().length];
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getTexture(final EnumFacing side, final IBlockState state, final BlockRenderLayer layer, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileApparatusBase) {
            final TileApparatusBase tile = (TileApparatusBase)tileEntity;
            return tile.getTexture(side.ordinal(), (layer != BlockRenderLayer.SOLID) ? 1 : 0);
        }
        return TextureUtils.getMissingSprite();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final StateMap.Builder stateMap = new StateMap.Builder();
        stateMap.func_178442_a(new IProperty[] { (IProperty)BlockApparatus.VARIANT });
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)stateMap.func_178441_a());
        final ModelResourceLocation location = new ModelResourceLocation(this.getRegistryName(), "normal");
        for (final Type type : Type.values()) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), type.getMetadata(), location);
        }
        ModelRegistryHelper.register(location, (IBakedModel)new CCBakeryModel());
    }
    
    public boolean preInit() {
        this.setRegistryName("apparatus");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        (BlockApparatus.itemBlock = new ItemBlockApparatus((BlockCore)this)).setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)BlockApparatus.itemBlock);
        ThermalExpansion.proxy.addIModelRegister((IModelRegister)this);
        TileApparatusBase.config();
        TileBreaker.initialize();
        TileCollector.initialize();
        return true;
    }
    
    public boolean initialize() {
        BlockApparatus.apparatusBreaker = BlockApparatus.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.BREAKER.getMetadata()));
        BlockApparatus.apparatusCollector = BlockApparatus.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.COLLECTOR.getMetadata()));
        this.addRecipes();
        return true;
    }
    
    private void addRecipes() {
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("type", (Class)Type.class);
        BlockApparatus.enable = new boolean[Type.values().length];
    }
    
    public enum Type implements IStringSerializable
    {
        BREAKER(0, "breaker"), 
        COLLECTOR(1, "collector");
        
        private final int metadata;
        private final String name;
        
        private Type(final int metadata, final String name, final int light) {
            this.metadata = metadata;
            this.name = name;
        }
        
        private Type(final int metadata, final String name) {
            this(metadata, name, 0);
        }
        
        public int getMetadata() {
            return this.metadata;
        }
        
        public String func_176610_l() {
            return this.name;
        }
    }
}
