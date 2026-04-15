// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.block;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import cofh.core.util.helpers.RecipeHelper;
import cofh.core.block.ItemBlockCore;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.world.Explosion;
import net.minecraft.entity.EntityLiving;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.helpers.EnergyHelper;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.DamageSource;
import cofh.core.util.helpers.DamageHelper;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.EnumRarity;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import cofh.redstonearsenal.RedstoneArsenal;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyEnum;
import cofh.core.render.IModelRegister;
import cofh.core.util.core.IInitializer;
import cofh.core.block.BlockCore;

public class BlockStorage extends BlockCore implements IInitializer, IModelRegister
{
    public static final PropertyEnum<Type> VARIANT;
    static final AxisAlignedBB COLLISION_AABB;
    public static ItemStack blockElectrumFlux;
    public static ItemStack blockCrystalFlux;
    
    public BlockStorage() {
        super(Material.field_151573_f, "redstonearsenal");
        this.func_149663_c("storage");
        this.func_149647_a(RedstoneArsenal.tabCommon);
        this.func_149711_c(25.0f);
        this.func_149752_b(120.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockStorage.VARIANT, (Comparable)Type.ELECTRUM_FLUX));
        this.setHarvestLevel("pickaxe", 2);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockStorage.VARIANT });
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        for (int i = 0; i < Type.METADATA_LOOKUP.length; ++i) {
            items.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public String getUnlocalizedName(final ItemStack stack) {
        return "tile.redstonearsenal.storage." + Type.values()[ItemHelper.getItemDamage(stack)].getNameRaw() + ".name";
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
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        entity.func_70097_a((DamageSource)DamageHelper.FLUX, 2.0f);
        if (entity instanceof EntityPlayerMP) {
            final EntityPlayerMP player = (EntityPlayerMP)entity;
            if (EnergyHelper.isPlayerHoldingEnergyContainerItem((EntityPlayer)player)) {
                EnergyHelper.insertEnergyIntoHeldContainer((EntityPlayer)player, 100, false);
            }
        }
    }
    
    public boolean canCreatureSpawn(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLiving.SpawnPlacementType type) {
        return false;
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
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
    
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return BlockStorage.COLLISION_AABB;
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
        BlockStorage.blockElectrumFlux = new ItemStack((Block)this, 1, Type.ELECTRUM_FLUX.getMetadata());
        BlockStorage.blockCrystalFlux = new ItemStack((Block)this, 1, Type.CRYSTAL_FLUX.getMetadata());
        ItemHelper.registerWithHandlers("blockElectrumFlux", BlockStorage.blockElectrumFlux);
        ItemHelper.registerWithHandlers("blockCrystalFlux", BlockStorage.blockCrystalFlux);
        RedstoneArsenal.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    public boolean initialize() {
        RecipeHelper.addStorageRecipe(BlockStorage.blockElectrumFlux, "ingotElectrumFlux");
        RecipeHelper.addStorageRecipe(BlockStorage.blockCrystalFlux, "gemCrystalFlux");
        return true;
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("type", (Class)Type.class);
        COLLISION_AABB = new AxisAlignedBB(0.00390625, 0.00390625, 0.00390625, 0.99609375, 0.99609375, 0.99609375);
    }
    
    public enum Type implements IStringSerializable
    {
        ELECTRUM_FLUX(0, "electrumFlux", BlockStorage.blockElectrumFlux, 7), 
        CRYSTAL_FLUX(1, "crystalFlux", BlockStorage.blockCrystalFlux, 7);
        
        private static final Type[] METADATA_LOOKUP;
        private final int metadata;
        private final String name;
        private final ItemStack stack;
        private final int light;
        private final float hardness;
        private final float resistance;
        private final EnumRarity rarity;
        
        private Type(final int metadata, final String name, final ItemStack stack, final int light, final float hardness, final float resistance, final EnumRarity rarity) {
            this.metadata = metadata;
            this.name = name;
            this.stack = stack;
            this.light = light;
            this.hardness = hardness;
            this.resistance = resistance;
            this.rarity = rarity;
        }
        
        private Type(final int metadata, final String name, final ItemStack stack, final int light, final float hardness, final float resistance) {
            this(metadata, name, stack, light, hardness, resistance, EnumRarity.UNCOMMON);
        }
        
        private Type(final int metadata, final String name, final ItemStack stack, final float hardness, final float resistance) {
            this(metadata, name, stack, 0, hardness, resistance, EnumRarity.UNCOMMON);
        }
        
        private Type(final int metadata, final String name, final ItemStack stack, final int light) {
            this(metadata, name, stack, light, 25.0f, 120.0f, EnumRarity.UNCOMMON);
        }
        
        private Type(final int metadata, final String name, final ItemStack stack) {
            this(metadata, name, stack, 0, 25.0f, 120.0f, EnumRarity.UNCOMMON);
        }
        
        public int getMetadata() {
            return this.metadata;
        }
        
        public String func_176610_l() {
            return this.name.toLowerCase(Locale.US);
        }
        
        public String getNameRaw() {
            return this.name;
        }
        
        public ItemStack getStack() {
            return this.stack;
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
        
        static {
            METADATA_LOOKUP = new Type[values().length];
        }
    }
}
