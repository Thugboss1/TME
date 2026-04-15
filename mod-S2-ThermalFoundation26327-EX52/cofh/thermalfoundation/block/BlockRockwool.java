// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.block;

import net.minecraft.util.IStringSerializable;
import net.minecraft.init.Items;
import cofh.core.util.helpers.RecipeHelper;
import cofh.thermalfoundation.item.ItemMaterial;
import net.minecraftforge.oredict.OreDictionary;
import cofh.core.block.ItemBlockCore;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.block.state.IBlockState;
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

public class BlockRockwool extends BlockCore implements IInitializer, IModelRegister
{
    public static final PropertyEnum<Type> VARIANT;
    public static ItemStack rockwoolBlack;
    public static ItemStack rockwoolRed;
    public static ItemStack rockwoolGreen;
    public static ItemStack rockwoolBrown;
    public static ItemStack rockwoolBlue;
    public static ItemStack rockwoolPurple;
    public static ItemStack rockwoolCyan;
    public static ItemStack rockwoolSilver;
    public static ItemStack rockwoolGray;
    public static ItemStack rockwoolPink;
    public static ItemStack rockwoolLime;
    public static ItemStack rockwoolYellow;
    public static ItemStack rockwoolLightBlue;
    public static ItemStack rockwoolMagenta;
    public static ItemStack rockwoolOrange;
    public static ItemStack rockwoolWhite;
    
    public BlockRockwool() {
        super(Material.field_151576_e, "thermalfoundation");
        this.func_149663_c("rockwool");
        this.func_149647_a(ThermalFoundation.tabCommon);
        this.func_149711_c(0.8f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185854_g);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockRockwool.VARIANT, (Comparable)Type.GRAY));
        this.setHarvestLevel("pickaxe", 1);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockRockwool.VARIANT });
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        for (int i = 0; i < Type.values().length; ++i) {
            items.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public String getUnlocalizedName(final ItemStack stack) {
        return "tile.thermalfoundation.rockwool." + Type.values()[ItemHelper.getItemDamage(stack)].func_176610_l() + ".name";
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockRockwool.VARIANT, (Comparable)Type.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockRockwool.VARIANT)).getMetadata();
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockRockwool.VARIANT)).getMetadata();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        for (int i = 0; i < Type.values().length; ++i) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), i, new ModelResourceLocation(this.modName + ":" + this.name, "type=" + Type.values()[i].func_176610_l()));
        }
    }
    
    public boolean preInit() {
        this.setRegistryName("rockwool");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        final ItemBlockCore itemBlock = new ItemBlockCore((BlockCore)this);
        itemBlock.setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
        BlockRockwool.rockwoolBlack = new ItemStack((Block)this, 1, Type.BLACK.getMetadata());
        BlockRockwool.rockwoolRed = new ItemStack((Block)this, 1, Type.RED.getMetadata());
        BlockRockwool.rockwoolGreen = new ItemStack((Block)this, 1, Type.GREEN.getMetadata());
        BlockRockwool.rockwoolBrown = new ItemStack((Block)this, 1, Type.BROWN.getMetadata());
        BlockRockwool.rockwoolBlue = new ItemStack((Block)this, 1, Type.BLUE.getMetadata());
        BlockRockwool.rockwoolPurple = new ItemStack((Block)this, 1, Type.PURPLE.getMetadata());
        BlockRockwool.rockwoolCyan = new ItemStack((Block)this, 1, Type.CYAN.getMetadata());
        BlockRockwool.rockwoolSilver = new ItemStack((Block)this, 1, Type.SILVER.getMetadata());
        BlockRockwool.rockwoolGray = new ItemStack((Block)this, 1, Type.GRAY.getMetadata());
        BlockRockwool.rockwoolPink = new ItemStack((Block)this, 1, Type.PINK.getMetadata());
        BlockRockwool.rockwoolLime = new ItemStack((Block)this, 1, Type.LIME.getMetadata());
        BlockRockwool.rockwoolYellow = new ItemStack((Block)this, 1, Type.YELLOW.getMetadata());
        BlockRockwool.rockwoolLightBlue = new ItemStack((Block)this, 1, Type.LIGHT_BLUE.getMetadata());
        BlockRockwool.rockwoolMagenta = new ItemStack((Block)this, 1, Type.MAGENTA.getMetadata());
        BlockRockwool.rockwoolOrange = new ItemStack((Block)this, 1, Type.ORANGE.getMetadata());
        BlockRockwool.rockwoolWhite = new ItemStack((Block)this, 1, Type.WHITE.getMetadata());
        OreDictionary.registerOre("blockRockwool", new ItemStack((Block)this, 1, 32767));
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    public boolean initialize() {
        RecipeHelper.addSmelting(ItemMaterial.crystalSlag, BlockRockwool.rockwoolSilver, 0.1f);
        for (int i = 0; i < 16; ++i) {
            RecipeHelper.addShapelessRecipe(new ItemStack((Block)this, 1, i), new Object[] { new ItemStack((Block)this, 1, 32767), new ItemStack(Items.field_151100_aR, 1, i) });
        }
        return true;
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("type", (Class)Type.class);
    }
    
    public enum Type implements IStringSerializable
    {
        BLACK(0, "black"), 
        RED(1, "red"), 
        GREEN(2, "green"), 
        BROWN(3, "brown"), 
        BLUE(4, "blue"), 
        PURPLE(5, "purple"), 
        CYAN(6, "cyan"), 
        SILVER(7, "silver"), 
        GRAY(8, "gray"), 
        PINK(9, "pink"), 
        LIME(10, "lime"), 
        YELLOW(11, "yellow"), 
        LIGHT_BLUE(12, "light_blue"), 
        MAGENTA(13, "magenta"), 
        ORANGE(14, "orange"), 
        WHITE(15, "white");
        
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
