// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.light;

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
import cofh.thermalexpansion.render.BakeryLight;
import codechicken.lib.model.bakery.generation.IBakery;
import codechicken.lib.model.bakery.ModelBakery;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import cofh.thermalexpansion.init.TEProps;
import codechicken.lib.model.bakery.ModelErrorStateProperty;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemStack;
import net.minecraft.block.properties.PropertyEnum;
import codechicken.lib.model.bakery.IBakeryProvider;
import cofh.core.render.IModelRegister;
import cofh.thermalexpansion.block.BlockTEBase;

public class BlockLight extends BlockTEBase implements IModelRegister, IBakeryProvider
{
    public static final PropertyEnum<Type> VARIANT;
    public static boolean[] enable;
    public static ItemStack lightIlluminator;
    public static ItemStack lightLumiumLamp;
    public static ItemStack lightRadiantLamp;
    public static ItemBlockLight itemBlock;
    public static final int ILLUMINATOR = 0;
    public static final int LUMIUM_LAMP = 1;
    public static final int RADIANT_LAMP = 2;
    
    public BlockLight() {
        super(Material.field_151591_t);
        this.func_149663_c("light");
        this.func_149711_c(3.0f);
        this.func_149752_b(150.0f);
        this.func_149672_a(SoundType.field_185853_f);
        this.func_180632_j(this.func_176194_O().func_177621_b().func_177226_a((IProperty)BlockLight.VARIANT, (Comparable)Type.ILLUMINATOR));
        this.configGui = true;
    }
    
    protected BlockStateContainer func_180661_e() {
        final BlockStateContainer.Builder builder = new BlockStateContainer.Builder((Block)this);
        builder.add(new IProperty[] { (IProperty)BlockLight.VARIANT });
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE });
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)TEProps.TILE_LIGHT });
        return builder.build();
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        for (int i = 0; i < Type.values().length; ++i) {
            items.add((Object)BlockLight.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, i)));
        }
    }
    
    public String getUnlocalizedName(final ItemStack stack) {
        return "tile.thermalexpansion.light." + Type.values()[ItemHelper.getItemDamage(stack)].func_176610_l() + ".name";
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockLight.VARIANT, (Comparable)Type.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockLight.VARIANT)).getMetadata();
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockLight.VARIANT)).getMetadata();
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        if (state.func_177230_c().func_176201_c(state) >= Type.values().length) {
            return null;
        }
        return (TileEntity)new TileLightBase();
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public boolean shouldCheckWeakPower(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.SOLID || layer == BlockRenderLayer.CUTOUT || layer == BlockRenderLayer.TRANSLUCENT;
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return ModelBakery.handleExtendedState((IExtendedBlockState)super.getExtendedState(state, world, pos), world, pos);
    }
    
    public IBakery getBakery() {
        return (IBakery)BakeryLight.INSTANCE;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final StateMap.Builder stateMap = new StateMap.Builder();
        stateMap.func_178442_a(new IProperty[] { (IProperty)BlockLight.VARIANT });
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)stateMap.func_178441_a());
        final ModelResourceLocation location = new ModelResourceLocation(this.getRegistryName(), "normal");
        for (final Type type : Type.values()) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), type.getMetadata(), location);
        }
        ModelRegistryHelper.register(location, (IBakedModel)new CCBakeryModel());
        ModelBakery.registerBlockKeyGenerator((Block)this, state -> {
            final TileLightBase tile = (TileLightBase)state.getValue((IUnlistedProperty)TEProps.TILE_LIGHT);
            final StringBuilder builder = new StringBuilder(state.func_177230_c().getRegistryName().toString() + "|" + state.func_177230_c().func_176201_c((IBlockState)state));
            builder.append(",color=").append(tile.color);
            builder.append(",light=").append(tile.getInternalLight());
            return builder.toString();
        });
        ModelBakery.registerItemKeyGenerator((Item)BlockLight.itemBlock, stack -> ModelBakery.defaultItemKeyGenerator.generateKey(stack));
    }
    
    public boolean preInit() {
        this.setRegistryName("light");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        (BlockLight.itemBlock = new ItemBlockLight((BlockCore)this)).setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)BlockLight.itemBlock);
        ThermalExpansion.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    public boolean initialize() {
        BlockLight.lightIlluminator = BlockLight.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.ILLUMINATOR.getMetadata()));
        BlockLight.lightLumiumLamp = BlockLight.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.LUMIUM_LAMP.getMetadata()));
        BlockLight.lightRadiantLamp = BlockLight.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.RADIANT_LAMP.getMetadata()));
        this.addRecipes();
        return true;
    }
    
    private void addRecipes() {
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("type", (Class)Type.class);
        BlockLight.enable = new boolean[Type.values().length];
    }
    
    public enum Type implements IStringSerializable
    {
        ILLUMINATOR(0, "illuminator"), 
        LUMIUM_LAMP(1, "lumium_lamp"), 
        RADIANT_LAMP(2, "radiant_lamp");
        
        private final int metadata;
        private final String name;
        
        private Type(final int metadata, final String name) {
            this.metadata = metadata;
            this.name = name;
        }
        
        public int getMetadata() {
            return this.metadata;
        }
        
        public String func_176610_l() {
            return this.name;
        }
    }
}
