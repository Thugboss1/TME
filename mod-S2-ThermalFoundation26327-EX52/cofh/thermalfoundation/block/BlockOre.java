// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.block;

import net.minecraft.util.IStringSerializable;
import cofh.core.util.helpers.RecipeHelper;
import cofh.thermalfoundation.item.ItemMaterial;
import cofh.thermalfoundation.init.TFProps;
import cofh.core.block.ItemBlockCore;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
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

public class BlockOre extends BlockCore implements IInitializer, IModelRegister
{
    public static final PropertyEnum<Type> VARIANT;
    public static ItemStack oreCopper;
    public static ItemStack oreTin;
    public static ItemStack oreSilver;
    public static ItemStack oreLead;
    public static ItemStack oreAluminum;
    public static ItemStack oreNickel;
    public static ItemStack orePlatinum;
    public static ItemStack oreIridium;
    public static ItemStack oreMithril;
    
    public BlockOre() {
        super(Material.field_151576_e, "thermalfoundation");
        this.func_149663_c("ore");
        this.func_149647_a(ThermalFoundation.tabCommon);
        this.func_149711_c(3.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockOre.VARIANT, (Comparable)Type.COPPER));
        this.setHarvestLevel("pickaxe", 2);
        this.setHarvestLevel("pickaxe", 1, this.func_176203_a(Type.COPPER.getMetadata()));
        this.setHarvestLevel("pickaxe", 1, this.func_176203_a(Type.TIN.getMetadata()));
        this.setHarvestLevel("pickaxe", 1, this.func_176203_a(Type.ALUMINUM.getMetadata()));
        this.setHarvestLevel("pickaxe", 3, this.func_176203_a(Type.PLATINUM.getMetadata()));
        this.setHarvestLevel("pickaxe", 3, this.func_176203_a(Type.IRIDIUM.getMetadata()));
        this.setHarvestLevel("pickaxe", 3, this.func_176203_a(Type.MITHRIL.getMetadata()));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockOre.VARIANT });
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        for (int i = 0; i < Type.values().length; ++i) {
            items.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public String getUnlocalizedName(final ItemStack stack) {
        return "tile.thermalfoundation.ore." + Type.values()[ItemHelper.getItemDamage(stack)].func_176610_l() + ".name";
    }
    
    public EnumRarity getRarity(final ItemStack stack) {
        return Type.values()[ItemHelper.getItemDamage(stack)].getRarity();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockOre.VARIANT, (Comparable)Type.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockOre.VARIANT)).getMetadata();
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockOre.VARIANT)).getMetadata();
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return ((Type)state.func_177229_b((IProperty)BlockOre.VARIANT)).getLight();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        for (int i = 0; i < Type.values().length; ++i) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), i, new ModelResourceLocation(this.modName + ":" + this.name, "type=" + Type.values()[i].func_176610_l()));
        }
    }
    
    public boolean preInit() {
        this.setRegistryName("ore");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        final ItemBlockCore itemBlock = new ItemBlockCore((BlockCore)this);
        itemBlock.setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
        BlockOre.oreCopper = new ItemStack((Block)this, 1, Type.COPPER.getMetadata());
        BlockOre.oreTin = new ItemStack((Block)this, 1, Type.TIN.getMetadata());
        BlockOre.oreSilver = new ItemStack((Block)this, 1, Type.SILVER.getMetadata());
        BlockOre.oreLead = new ItemStack((Block)this, 1, Type.LEAD.getMetadata());
        BlockOre.oreAluminum = new ItemStack((Block)this, 1, Type.ALUMINUM.getMetadata());
        BlockOre.oreNickel = new ItemStack((Block)this, 1, Type.NICKEL.getMetadata());
        BlockOre.orePlatinum = new ItemStack((Block)this, 1, Type.PLATINUM.getMetadata());
        BlockOre.oreIridium = new ItemStack((Block)this, 1, Type.IRIDIUM.getMetadata());
        BlockOre.oreMithril = new ItemStack((Block)this, 1, Type.MITHRIL.getMetadata());
        ItemHelper.registerWithHandlers("oreCopper", BlockOre.oreCopper);
        ItemHelper.registerWithHandlers("oreTin", BlockOre.oreTin);
        ItemHelper.registerWithHandlers("oreSilver", BlockOre.oreSilver);
        ItemHelper.registerWithHandlers("oreLead", BlockOre.oreLead);
        ItemHelper.registerWithHandlers("oreAluminum", BlockOre.oreAluminum);
        ItemHelper.registerWithHandlers("oreNickel", BlockOre.oreNickel);
        ItemHelper.registerWithHandlers("orePlatinum", BlockOre.orePlatinum);
        ItemHelper.registerWithHandlers("oreIridium", BlockOre.oreIridium);
        ItemHelper.registerWithHandlers("oreMithril", BlockOre.oreMithril);
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        for (int i = 0; i < Type.values().length; ++i) {
            TFProps.blockList.add(new ItemStack((Block)this, 1, i));
        }
        return true;
    }
    
    public boolean initialize() {
        RecipeHelper.addSmelting(BlockOre.oreCopper, ItemMaterial.ingotCopper, 0.6f);
        RecipeHelper.addSmelting(BlockOre.oreTin, ItemMaterial.ingotTin, 0.7f);
        RecipeHelper.addSmelting(BlockOre.oreSilver, ItemMaterial.ingotSilver, 0.9f);
        RecipeHelper.addSmelting(BlockOre.oreLead, ItemMaterial.ingotLead, 0.8f);
        RecipeHelper.addSmelting(BlockOre.oreAluminum, ItemMaterial.ingotAluminum, 0.6f);
        RecipeHelper.addSmelting(BlockOre.oreNickel, ItemMaterial.ingotNickel, 1.0f);
        RecipeHelper.addSmelting(BlockOre.orePlatinum, ItemMaterial.ingotPlatinum, 1.0f);
        RecipeHelper.addSmelting(BlockOre.oreIridium, ItemMaterial.ingotIridium, 1.2f);
        RecipeHelper.addSmelting(BlockOre.oreMithril, ItemMaterial.ingotMithril, 1.5f);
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
        LEAD(3, "lead"), 
        ALUMINUM(4, "aluminum"), 
        NICKEL(5, "nickel"), 
        PLATINUM(6, "platinum", 4, EnumRarity.UNCOMMON), 
        IRIDIUM(7, "iridium", 4, EnumRarity.UNCOMMON), 
        MITHRIL(8, "mithril", 8, EnumRarity.RARE);
        
        private final int metadata;
        private final String name;
        private final int light;
        private final EnumRarity rarity;
        
        private Type(final int metadata, final String name, final int light, final EnumRarity rarity) {
            this.metadata = metadata;
            this.name = name;
            this.light = light;
            this.rarity = rarity;
        }
        
        private Type(final int metadata, final String name, final int light) {
            this(metadata, name, light, EnumRarity.COMMON);
        }
        
        private Type(final int metadata, final String name) {
            this(metadata, name, 0, EnumRarity.COMMON);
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
        
        public EnumRarity getRarity() {
            return this.rarity;
        }
    }
}
