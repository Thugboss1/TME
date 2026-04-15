// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.block;

import net.minecraft.util.IStringSerializable;
import cofh.thermalfoundation.init.TFProps;
import cofh.core.energy.FurnaceFuelHandler;
import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.init.Items;
import cofh.core.block.ItemBlockCore;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.EnumRarity;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemStack;
import net.minecraft.block.properties.PropertyEnum;
import cofh.core.render.IModelRegister;
import cofh.core.util.core.IInitializer;
import cofh.core.block.BlockCore;

public class BlockStorageResource extends BlockCore implements IInitializer, IModelRegister
{
    public static final PropertyEnum<Type> VARIANT;
    public static ItemStack blockCharcoal;
    public static ItemStack blockCoke;
    
    public BlockStorageResource() {
        super(Material.field_151576_e, MapColor.field_151646_E, "thermalfoundation");
        this.func_149663_c("storage");
        this.func_149647_a(ThermalFoundation.tabCommon);
        this.func_149711_c(5.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_180632_j(this.func_176194_O().func_177621_b().func_177226_a((IProperty)BlockStorageResource.VARIANT, (Comparable)Type.CHARCOAL));
        this.setHarvestLevel("pickaxe", 0);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockStorageResource.VARIANT });
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        for (int i = 0; i < Type.values().length; ++i) {
            items.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public String getUnlocalizedName(final ItemStack stack) {
        return "tile.thermalfoundation.storage." + Type.values()[ItemHelper.getItemDamage(stack)].func_176610_l() + ".name";
    }
    
    public EnumRarity getRarity(final ItemStack stack) {
        return Type.values()[ItemHelper.getItemDamage(stack)].getRarity();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockStorageResource.VARIANT, (Comparable)Type.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockStorageResource.VARIANT)).getMetadata();
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockStorageResource.VARIANT)).getMetadata();
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return ((Type)state.func_177229_b((IProperty)BlockStorageResource.VARIANT)).getLight();
    }
    
    public float func_176195_g(final IBlockState state, final World world, final BlockPos pos) {
        return ((Type)state.func_177229_b((IProperty)BlockStorageResource.VARIANT)).getHardness();
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        final IBlockState state = world.func_180495_p(pos);
        return ((Type)state.func_177229_b((IProperty)BlockStorageResource.VARIANT)).getResistance();
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 5;
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 5;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        for (int i = 0; i < Type.values().length; ++i) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), i, new ModelResourceLocation(this.modName + ":" + this.name + "_resource", "type=" + Type.values()[i].func_176610_l()));
        }
    }
    
    public boolean preInit() {
        this.setRegistryName("storage_resource");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        final ItemBlockCore itemBlock = new ItemBlockCore((BlockCore)this);
        itemBlock.setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
        BlockStorageResource.blockCharcoal = new ItemStack((Block)this, 1, Type.CHARCOAL.getMetadata());
        BlockStorageResource.blockCoke = new ItemStack((Block)this, 1, Type.COKE.getMetadata());
        ItemHelper.registerWithHandlers("blockCharcoal", BlockStorageResource.blockCharcoal);
        ItemHelper.registerWithHandlers("blockFuelCoke", BlockStorageResource.blockCoke);
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    public boolean initialize() {
        RecipeHelper.addStorageRecipe(BlockStorageResource.blockCharcoal, new ItemStack(Items.field_151044_h, 1, 1));
        RecipeHelper.addStorageRecipe(BlockStorageResource.blockCoke, "fuelCoke");
        FurnaceFuelHandler.registerFuel(BlockStorageResource.blockCharcoal, 16000);
        FurnaceFuelHandler.registerFuel(BlockStorageResource.blockCoke, TFProps.fuelCokeFuel * 10);
        return true;
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("type", (Class)Type.class);
    }
    
    public enum Type implements IStringSerializable
    {
        CHARCOAL(0, "charcoal"), 
        COKE(1, "coke");
        
        private final int metadata;
        private final String name;
        private final int light;
        private final float hardness;
        private final float resistance;
        private final EnumRarity rarity;
        
        private Type(final int metadata, final String name, final int light, final float hardness, final float resistance, final EnumRarity rarity) {
            this.metadata = metadata;
            this.name = name;
            this.light = light;
            this.hardness = hardness;
            this.resistance = resistance;
            this.rarity = rarity;
        }
        
        private Type(final int metadata, final String name, final int light, final float hardness, final float resistance) {
            this(metadata, name, light, hardness, resistance, EnumRarity.COMMON);
        }
        
        private Type(final int metadata, final String name, final float hardness, final float resistance) {
            this(metadata, name, 0, hardness, resistance, EnumRarity.COMMON);
        }
        
        private Type(final int metadata, final String name, final int light) {
            this(metadata, name, light, 5.0f, 6.0f, EnumRarity.COMMON);
        }
        
        private Type(final int metadata, final String name) {
            this(metadata, name, 0, 5.0f, 6.0f, EnumRarity.COMMON);
        }
        
        public int getMetadata() {
            return this.metadata;
        }
        
        public String func_176610_l() {
            return this.name;
        }
        
        public int getLight() {
            return this.light;
        }
        
        public float getHardness() {
            return this.hardness;
        }
        
        public float getResistance() {
            return this.resistance;
        }
        
        public EnumRarity getRarity() {
            return this.rarity;
        }
    }
}
