// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.block;

import net.minecraft.util.IStringSerializable;
import cofh.core.util.helpers.RecipeHelper;
import cofh.thermalfoundation.init.TFProps;
import cofh.core.block.ItemBlockCore;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.EntityLiving;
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
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemStack;
import net.minecraft.block.properties.PropertyEnum;
import cofh.core.render.IModelRegister;
import cofh.core.util.core.IInitializer;
import cofh.core.block.BlockCore;

public class BlockStorageAlloy extends BlockCore implements IInitializer, IModelRegister
{
    public static final PropertyEnum<Type> VARIANT;
    public static ItemStack blockSteel;
    public static ItemStack blockElectrum;
    public static ItemStack blockInvar;
    public static ItemStack blockBronze;
    public static ItemStack blockConstantan;
    public static ItemStack blockSignalum;
    public static ItemStack blockLumium;
    public static ItemStack blockEnderium;
    
    public BlockStorageAlloy() {
        super(Material.field_151573_f, "thermalfoundation");
        this.func_149663_c("storage");
        this.func_149647_a(ThermalFoundation.tabCommon);
        this.func_149711_c(5.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_180632_j(this.func_176194_O().func_177621_b().func_177226_a((IProperty)BlockStorageAlloy.VARIANT, (Comparable)Type.STEEL));
        this.setHarvestLevel("pickaxe", 2);
        this.setHarvestLevel("pickaxe", 3, this.func_176203_a(Type.ENDERIUM.getMetadata()));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockStorageAlloy.VARIANT });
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
        return this.func_176223_P().func_177226_a((IProperty)BlockStorageAlloy.VARIANT, (Comparable)Type.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockStorageAlloy.VARIANT)).getMetadata();
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockStorageAlloy.VARIANT)).getMetadata();
    }
    
    public boolean canCreatureSpawn(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLiving.SpawnPlacementType type) {
        return false;
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return this.func_176201_c(state) == Type.SIGNALUM.getMetadata();
    }
    
    public boolean isBeaconBase(final IBlockAccess worldObj, final BlockPos pos, final BlockPos beacon) {
        return true;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return ((Type)state.func_177229_b((IProperty)BlockStorageAlloy.VARIANT)).getLight();
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return (this.func_176201_c(state) == Type.SIGNALUM.getMetadata()) ? 15 : 0;
    }
    
    public float func_176195_g(final IBlockState state, final World world, final BlockPos pos) {
        return ((Type)state.func_177229_b((IProperty)BlockStorageAlloy.VARIANT)).getHardness();
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        final IBlockState state = world.func_180495_p(pos);
        return ((Type)state.func_177229_b((IProperty)BlockStorageAlloy.VARIANT)).getResistance();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        for (int i = 0; i < Type.values().length; ++i) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), i, new ModelResourceLocation(this.modName + ":" + this.name + "_alloy", "type=" + Type.values()[i].func_176610_l()));
        }
    }
    
    public boolean preInit() {
        this.setRegistryName("storage_alloy");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        final ItemBlockCore itemBlock = new ItemBlockCore((BlockCore)this);
        itemBlock.setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
        BlockStorageAlloy.blockSteel = new ItemStack((Block)this, 1, Type.STEEL.getMetadata());
        BlockStorageAlloy.blockElectrum = new ItemStack((Block)this, 1, Type.ELECTRUM.getMetadata());
        BlockStorageAlloy.blockInvar = new ItemStack((Block)this, 1, Type.INVAR.getMetadata());
        BlockStorageAlloy.blockBronze = new ItemStack((Block)this, 1, Type.BRONZE.getMetadata());
        BlockStorageAlloy.blockConstantan = new ItemStack((Block)this, 1, Type.CONSTANTAN.getMetadata());
        BlockStorageAlloy.blockSignalum = new ItemStack((Block)this, 1, Type.SIGNALUM.getMetadata());
        BlockStorageAlloy.blockLumium = new ItemStack((Block)this, 1, Type.LUMIUM.getMetadata());
        BlockStorageAlloy.blockEnderium = new ItemStack((Block)this, 1, Type.ENDERIUM.getMetadata());
        ItemHelper.registerWithHandlers("blockSteel", BlockStorageAlloy.blockSteel);
        ItemHelper.registerWithHandlers("blockElectrum", BlockStorageAlloy.blockElectrum);
        ItemHelper.registerWithHandlers("blockInvar", BlockStorageAlloy.blockInvar);
        ItemHelper.registerWithHandlers("blockBronze", BlockStorageAlloy.blockBronze);
        ItemHelper.registerWithHandlers("blockConstantan", BlockStorageAlloy.blockConstantan);
        ItemHelper.registerWithHandlers("blockSignalum", BlockStorageAlloy.blockSignalum);
        ItemHelper.registerWithHandlers("blockLumium", BlockStorageAlloy.blockLumium);
        ItemHelper.registerWithHandlers("blockEnderium", BlockStorageAlloy.blockEnderium);
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        for (int i = 0; i < Type.values().length; ++i) {
            TFProps.blockList.add(new ItemStack((Block)this, 1, i));
        }
        return true;
    }
    
    public boolean initialize() {
        RecipeHelper.addStorageRecipe(BlockStorageAlloy.blockSteel, "ingotSteel");
        RecipeHelper.addStorageRecipe(BlockStorageAlloy.blockElectrum, "ingotElectrum");
        RecipeHelper.addStorageRecipe(BlockStorageAlloy.blockInvar, "ingotInvar");
        RecipeHelper.addStorageRecipe(BlockStorageAlloy.blockBronze, "ingotBronze");
        RecipeHelper.addStorageRecipe(BlockStorageAlloy.blockConstantan, "ingotConstantan");
        RecipeHelper.addStorageRecipe(BlockStorageAlloy.blockSignalum, "ingotSignalum");
        RecipeHelper.addStorageRecipe(BlockStorageAlloy.blockLumium, "ingotLumium");
        RecipeHelper.addStorageRecipe(BlockStorageAlloy.blockEnderium, "ingotEnderium");
        return true;
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("type", (Class)Type.class);
    }
    
    public enum Type implements IStringSerializable
    {
        STEEL(0, "steel"), 
        ELECTRUM(1, "electrum", 4.0f, 6.0f), 
        INVAR(2, "invar", 20.0f, 12.0f), 
        BRONZE(3, "bronze"), 
        CONSTANTAN(4, "constantan"), 
        SIGNALUM(5, "signalum", 7, 5.0f, 6.0f, EnumRarity.UNCOMMON), 
        LUMIUM(6, "lumium", 15, 5.0f, 9.0f, EnumRarity.UNCOMMON), 
        ENDERIUM(7, "enderium", 4, 40.0f, 120.0f, EnumRarity.RARE);
        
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
