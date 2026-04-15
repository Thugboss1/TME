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

public class BlockStorage extends BlockCore implements IInitializer, IModelRegister
{
    public static final PropertyEnum<Type> VARIANT;
    public static ItemStack blockCopper;
    public static ItemStack blockTin;
    public static ItemStack blockSilver;
    public static ItemStack blockLead;
    public static ItemStack blockAluminum;
    public static ItemStack blockNickel;
    public static ItemStack blockPlatinum;
    public static ItemStack blockIridium;
    public static ItemStack blockMithril;
    
    public BlockStorage() {
        super(Material.field_151573_f, "thermalfoundation");
        this.func_149663_c("storage");
        this.func_149647_a(ThermalFoundation.tabCommon);
        this.func_149711_c(5.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_180632_j(this.func_176194_O().func_177621_b().func_177226_a((IProperty)BlockStorage.VARIANT, (Comparable)Type.COPPER));
        this.setHarvestLevel("pickaxe", 2);
        this.setHarvestLevel("pickaxe", 1, this.func_176203_a(Type.COPPER.getMetadata()));
        this.setHarvestLevel("pickaxe", 1, this.func_176203_a(Type.TIN.getMetadata()));
        this.setHarvestLevel("pickaxe", 3, this.func_176203_a(Type.PLATINUM.getMetadata()));
        this.setHarvestLevel("pickaxe", 3, this.func_176203_a(Type.IRIDIUM.getMetadata()));
        this.setHarvestLevel("pickaxe", 3, this.func_176203_a(Type.MITHRIL.getMetadata()));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockStorage.VARIANT });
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
        return this.func_176223_P().func_177226_a((IProperty)BlockStorage.VARIANT, (Comparable)Type.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockStorage.VARIANT)).getMetadata();
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockStorage.VARIANT)).getMetadata();
    }
    
    public boolean canCreatureSpawn(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLiving.SpawnPlacementType type) {
        return false;
    }
    
    public boolean isBeaconBase(final IBlockAccess worldObj, final BlockPos pos, final BlockPos beacon) {
        return true;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return ((Type)state.func_177229_b((IProperty)BlockStorage.VARIANT)).getLight();
    }
    
    public float func_176195_g(final IBlockState state, final World world, final BlockPos pos) {
        return ((Type)state.func_177229_b((IProperty)BlockStorage.VARIANT)).getHardness();
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        final IBlockState state = world.func_180495_p(pos);
        return ((Type)state.func_177229_b((IProperty)BlockStorage.VARIANT)).getResistance();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        for (int i = 0; i < Type.values().length; ++i) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), i, new ModelResourceLocation(this.modName + ":" + this.name, "type=" + Type.values()[i].func_176610_l()));
        }
    }
    
    public boolean preInit() {
        this.setRegistryName("storage");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        final ItemBlockCore itemBlock = new ItemBlockCore((BlockCore)this);
        itemBlock.setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
        BlockStorage.blockCopper = new ItemStack((Block)this, 1, Type.COPPER.getMetadata());
        BlockStorage.blockTin = new ItemStack((Block)this, 1, Type.TIN.getMetadata());
        BlockStorage.blockSilver = new ItemStack((Block)this, 1, Type.SILVER.getMetadata());
        BlockStorage.blockLead = new ItemStack((Block)this, 1, Type.LEAD.getMetadata());
        BlockStorage.blockAluminum = new ItemStack((Block)this, 1, Type.ALUMINUM.getMetadata());
        BlockStorage.blockNickel = new ItemStack((Block)this, 1, Type.NICKEL.getMetadata());
        BlockStorage.blockPlatinum = new ItemStack((Block)this, 1, Type.PLATINUM.getMetadata());
        BlockStorage.blockIridium = new ItemStack((Block)this, 1, Type.IRIDIUM.getMetadata());
        BlockStorage.blockMithril = new ItemStack((Block)this, 1, Type.MITHRIL.getMetadata());
        ItemHelper.registerWithHandlers("blockCopper", BlockStorage.blockCopper);
        ItemHelper.registerWithHandlers("blockTin", BlockStorage.blockTin);
        ItemHelper.registerWithHandlers("blockSilver", BlockStorage.blockSilver);
        ItemHelper.registerWithHandlers("blockLead", BlockStorage.blockLead);
        ItemHelper.registerWithHandlers("blockAluminum", BlockStorage.blockAluminum);
        ItemHelper.registerWithHandlers("blockNickel", BlockStorage.blockNickel);
        ItemHelper.registerWithHandlers("blockPlatinum", BlockStorage.blockPlatinum);
        ItemHelper.registerWithHandlers("blockIridium", BlockStorage.blockIridium);
        ItemHelper.registerWithHandlers("blockMithril", BlockStorage.blockMithril);
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        for (int i = 0; i < Type.values().length; ++i) {
            TFProps.blockList.add(new ItemStack((Block)this, 1, i));
        }
        return true;
    }
    
    public boolean initialize() {
        RecipeHelper.addStorageRecipe(BlockStorage.blockCopper, "ingotCopper");
        RecipeHelper.addStorageRecipe(BlockStorage.blockTin, "ingotTin");
        RecipeHelper.addStorageRecipe(BlockStorage.blockSilver, "ingotSilver");
        RecipeHelper.addStorageRecipe(BlockStorage.blockLead, "ingotLead");
        RecipeHelper.addStorageRecipe(BlockStorage.blockAluminum, "ingotAluminum");
        RecipeHelper.addStorageRecipe(BlockStorage.blockNickel, "ingotNickel");
        RecipeHelper.addStorageRecipe(BlockStorage.blockPlatinum, "ingotPlatinum");
        RecipeHelper.addStorageRecipe(BlockStorage.blockIridium, "ingotIridium");
        RecipeHelper.addStorageRecipe(BlockStorage.blockMithril, "ingotMithril");
        return true;
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("type", (Class)Type.class);
    }
    
    public enum Type implements IStringSerializable
    {
        COPPER(0, "copper"), 
        TIN(1, "tin"), 
        SILVER(2, "silver", 4), 
        LEAD(3, "lead", 4.0f, 12.0f), 
        ALUMINUM(4, "aluminum", 4.0f, 6.0f), 
        NICKEL(5, "nickel", 10.0f, 6.0f), 
        PLATINUM(6, "platinum", 4, 5.0f, 10.0f, EnumRarity.UNCOMMON), 
        IRIDIUM(7, "iridium", 4, 10.0f, 15.0f, EnumRarity.UNCOMMON), 
        MITHRIL(8, "mithril", 8, 30.0f, 120.0f, EnumRarity.RARE);
        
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
