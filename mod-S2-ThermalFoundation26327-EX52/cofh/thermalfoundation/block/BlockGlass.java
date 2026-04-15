// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.block;

import net.minecraft.util.IStringSerializable;
import net.minecraftforge.oredict.OreDictionary;
import cofh.core.block.ItemBlockCore;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import cofh.core.util.CoreUtils;
import net.minecraft.entity.item.EntityItem;
import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.math.RayTraceResult;
import cofh.core.util.helpers.ServerHelper;
import cofh.core.util.helpers.WrenchHelper;
import cofh.core.util.RayTracer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import java.util.Random;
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
import cofh.api.block.IDismantleable;
import cofh.core.block.BlockCore;

public class BlockGlass extends BlockCore implements IDismantleable, IInitializer, IModelRegister
{
    public static final PropertyEnum<Type> VARIANT;
    public static ItemStack glassCopper;
    public static ItemStack glassTin;
    public static ItemStack glassSilver;
    public static ItemStack glassLead;
    public static ItemStack glassAluminum;
    public static ItemStack glassNickel;
    public static ItemStack glassPlatinum;
    public static ItemStack glassIridium;
    public static ItemStack glassMithril;
    
    public BlockGlass() {
        super(Material.field_151592_s, "thermalfoundation");
        this.func_149663_c("glass");
        this.func_149647_a(ThermalFoundation.tabCommon);
        this.func_149711_c(3.0f);
        this.func_149752_b(200.0f);
        this.func_149672_a(SoundType.field_185853_f);
        this.func_180632_j(this.func_176194_O().func_177621_b().func_177226_a((IProperty)BlockGlass.VARIANT, (Comparable)Type.COPPER));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockGlass.VARIANT });
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        for (int i = 0; i < Type.values().length; ++i) {
            items.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public String getUnlocalizedName(final ItemStack stack) {
        final int meta = ItemHelper.getItemDamage(stack);
        if (meta >= Type.values().length) {
            return "tile.thermalfoundation.glass.lead.name";
        }
        return "tile.thermalfoundation.glass." + Type.values()[meta].func_176610_l() + ".name";
    }
    
    public EnumRarity getRarity(final ItemStack stack) {
        return Type.values()[ItemHelper.getItemDamage(stack)].getRarity();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockGlass.VARIANT, (Comparable)Type.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockGlass.VARIANT)).getMetadata();
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockGlass.VARIANT)).getMetadata();
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return ((Type)state.func_177229_b((IProperty)BlockGlass.VARIANT)).getLight();
    }
    
    public int func_149745_a(final Random rand) {
        return 0;
    }
    
    public boolean canCreatureSpawn(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLiving.SpawnPlacementType type) {
        return false;
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        return false;
    }
    
    public boolean canPlaceTorchOnTop(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public boolean canSilkHarvest(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        return true;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            final RayTraceResult traceResult = RayTracer.retrace(player);
            if (traceResult == null) {
                return false;
            }
            if (WrenchHelper.isHoldingUsableWrench(player, traceResult)) {
                if (ServerHelper.isServerWorld(world)) {
                    this.dismantleBlock(world, pos, state, player, false);
                    WrenchHelper.usedWrench(player, traceResult);
                }
                return true;
            }
        }
        return false;
    }
    
    public boolean func_176225_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        final IBlockState offset = blockAccess.func_180495_p(pos.func_177972_a(side));
        return offset.func_177230_c() != this && super.func_176225_a(blockState, blockAccess, pos, side);
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public float[] getBeaconColorMultiplier(final IBlockState state, final World world, final BlockPos pos, final BlockPos beaconPos) {
        return ((Type)state.func_177229_b((IProperty)BlockGlass.VARIANT)).beaconMult;
    }
    
    public ArrayList<ItemStack> dismantleBlock(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final boolean returnDrops) {
        final int metadata = this.func_176201_c(world.func_180495_p(pos));
        final ItemStack dropBlock = new ItemStack((Block)this, 1, this.func_180651_a(state));
        world.func_175698_g(pos);
        if (!returnDrops) {
            final float f = 0.3f;
            final double x2 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5;
            final double y2 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5;
            final double z2 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5;
            final EntityItem dropEntity = new EntityItem(world, pos.func_177958_n() + x2, pos.func_177956_o() + y2, pos.func_177952_p() + z2, dropBlock);
            dropEntity.func_174867_a(10);
            world.func_72838_d((Entity)dropEntity);
            CoreUtils.dismantleLog(player.func_70005_c_(), (Block)this, metadata, pos);
        }
        final ArrayList<ItemStack> ret = new ArrayList<ItemStack>();
        ret.add(dropBlock);
        return ret;
    }
    
    public boolean canDismantle(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        for (int i = 0; i < Type.values().length; ++i) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), i, new ModelResourceLocation(this.modName + ":" + this.name, "type=" + Type.values()[i].func_176610_l()));
        }
    }
    
    public boolean preInit() {
        this.setRegistryName("glass");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        final ItemBlockCore itemBlock = new ItemBlockCore((BlockCore)this);
        itemBlock.setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
        BlockGlass.glassCopper = new ItemStack((Block)this, 1, Type.COPPER.getMetadata());
        BlockGlass.glassTin = new ItemStack((Block)this, 1, Type.TIN.getMetadata());
        BlockGlass.glassSilver = new ItemStack((Block)this, 1, Type.SILVER.getMetadata());
        BlockGlass.glassLead = new ItemStack((Block)this, 1, Type.LEAD.getMetadata());
        BlockGlass.glassAluminum = new ItemStack((Block)this, 1, Type.ALUMINUM.getMetadata());
        BlockGlass.glassNickel = new ItemStack((Block)this, 1, Type.NICKEL.getMetadata());
        BlockGlass.glassPlatinum = new ItemStack((Block)this, 1, Type.PLATINUM.getMetadata());
        BlockGlass.glassIridium = new ItemStack((Block)this, 1, Type.IRIDIUM.getMetadata());
        BlockGlass.glassMithril = new ItemStack((Block)this, 1, Type.MITHRIL.getMetadata());
        OreDictionary.registerOre("blockGlassHardened", new ItemStack((Block)this, 1, 32767));
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    public boolean initialize() {
        return true;
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("type", (Class)Type.class);
    }
    
    public enum Type implements IStringSerializable
    {
        COPPER(0, "copper", new float[] { 0.792f, 0.478f, 0.137f }), 
        TIN(1, "tin", new float[] { 0.565f, 0.639f, 0.686f }), 
        SILVER(2, "silver", 4, new float[] { 0.663f, 0.761f, 0.784f }), 
        LEAD(3, "lead", new float[] { 0.427f, 0.471f, 0.604f }), 
        ALUMINUM(4, "aluminum", new float[] { 0.694f, 0.702f, 0.741f }), 
        NICKEL(5, "nickel", new float[] { 0.816f, 0.792f, 0.608f }), 
        PLATINUM(6, "platinum", 4, new float[] { 0.537f, 0.808f, 0.91f }, EnumRarity.UNCOMMON), 
        IRIDIUM(7, "iridium", 4, new float[] { 0.8f, 0.804f, 0.89f }, EnumRarity.UNCOMMON), 
        MITHRIL(8, "mithril", 8, new float[] { 0.416f, 0.612f, 0.722f }, EnumRarity.RARE);
        
        private final int metadata;
        private final String name;
        private final int light;
        private final float[] beaconMult;
        private final EnumRarity rarity;
        
        private Type(final int metadata, final String name, final int light, final float[] beaconMult, final EnumRarity rarity) {
            this.metadata = metadata;
            this.name = name;
            this.light = light;
            this.beaconMult = beaconMult;
            this.rarity = rarity;
        }
        
        private Type(final int metadata, final String name, final int light, final float[] beaconMult) {
            this(metadata, name, light, beaconMult, EnumRarity.COMMON);
        }
        
        private Type(final int metadata, final String name, final float[] beaconMult) {
            this(metadata, name, 0, beaconMult, EnumRarity.COMMON);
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
