// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.block;

import net.minecraft.util.IStringSerializable;
import cofh.thermalfoundation.item.ItemMaterial;
import cofh.thermalfoundation.init.TFFluids;
import cofh.core.block.ItemBlockCore;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import net.minecraftforge.fml.client.FMLClientHandler;
import cofh.core.render.particle.EntityDropParticleFX;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import java.util.Random;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3i;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.init.Blocks;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.entity.player.EntityPlayer;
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
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemStack;
import cofh.core.fluid.BlockFluidCore;
import net.minecraft.block.properties.PropertyEnum;
import cofh.core.render.IModelRegister;
import cofh.core.util.core.IInitializer;
import cofh.core.block.BlockCore;

public class BlockOreFluid extends BlockCore implements IInitializer, IModelRegister
{
    public static final PropertyEnum<Type> VARIANT;
    private static boolean enableBreakFluid;
    private static BlockFluidCore[] fluidBlocks;
    private static ItemStack[] drops;
    public static ItemStack oreClathrateOilSand;
    public static ItemStack oreClathrateOilRedSand;
    public static ItemStack oreClathrateOilShale;
    public static ItemStack oreClathrateRedstone;
    public static ItemStack oreClathrateGlowstone;
    public static ItemStack oreClathrateEnder;
    
    public BlockOreFluid() {
        super(Material.field_151576_e, "thermalfoundation");
        this.func_149663_c("ore");
        this.func_149647_a(ThermalFoundation.tabCommon);
        this.func_149711_c(3.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockOreFluid.VARIANT, (Comparable)Type.CRUDE_OIL_SAND));
        this.setHarvestLevel("pickaxe", 1);
        this.setHarvestLevel("shovel", 1, this.func_176223_P().func_177226_a((IProperty)BlockOreFluid.VARIANT, (Comparable)Type.CRUDE_OIL_SAND));
        this.setHarvestLevel("shovel", 1, this.func_176223_P().func_177226_a((IProperty)BlockOreFluid.VARIANT, (Comparable)Type.CRUDE_OIL_RED_SAND));
        this.setHarvestLevel("shovel", 1, this.func_176223_P().func_177226_a((IProperty)BlockOreFluid.VARIANT, (Comparable)Type.CRUDE_OIL_GRAVEL));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockOreFluid.VARIANT });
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
        return this.func_176223_P().func_177226_a((IProperty)BlockOreFluid.VARIANT, (Comparable)Type.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockOreFluid.VARIANT)).getMetadata();
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockOreFluid.VARIANT)).getMetadata();
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return ((Type)state.func_177229_b((IProperty)BlockOreFluid.VARIANT)).getLight();
    }
    
    public void func_176208_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        if (!BlockOreFluid.enableBreakFluid) {
            return;
        }
        final BlockPos north = pos.func_177982_a(0, 0, -1);
        final BlockPos south = pos.func_177982_a(0, 0, 1);
        final BlockPos west = pos.func_177982_a(-1, 0, 0);
        final BlockPos east = pos.func_177982_a(1, 0, 0);
        if (world.func_175623_d(north)) {
            world.func_180501_a(north, BlockOreFluid.fluidBlocks[((Type)state.func_177229_b((IProperty)BlockOreFluid.VARIANT)).getMetadata()].func_176223_P().func_177226_a((IProperty)BlockFluidCore.LEVEL, (Comparable)1), 3);
        }
        if (world.func_175623_d(south)) {
            world.func_180501_a(south, BlockOreFluid.fluidBlocks[((Type)state.func_177229_b((IProperty)BlockOreFluid.VARIANT)).getMetadata()].func_176223_P().func_177226_a((IProperty)BlockFluidCore.LEVEL, (Comparable)1), 3);
        }
        if (world.func_175623_d(west)) {
            world.func_180501_a(west, BlockOreFluid.fluidBlocks[((Type)state.func_177229_b((IProperty)BlockOreFluid.VARIANT)).getMetadata()].func_176223_P().func_177226_a((IProperty)BlockFluidCore.LEVEL, (Comparable)1), 3);
        }
        if (world.func_175623_d(east)) {
            world.func_180501_a(east, BlockOreFluid.fluidBlocks[((Type)state.func_177229_b((IProperty)BlockOreFluid.VARIANT)).getMetadata()].func_176223_P().func_177226_a((IProperty)BlockFluidCore.LEVEL, (Comparable)1), 3);
        }
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        final ItemStack stack = player.func_184614_ca();
        if (!BlockOreFluid.enableBreakFluid || player.field_71075_bZ.field_75098_d || (willHarvest && EnchantmentHelper.func_77506_a(Enchantments.field_185306_r, stack) > 0)) {
            return world.func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), 3);
        }
        if (ServerHelper.isServerWorld(world)) {
            this.func_176208_a(world, pos, state, player);
        }
        return world.func_180501_a(new BlockPos((Vec3i)pos), BlockOreFluid.fluidBlocks[((Type)state.func_177229_b((IProperty)BlockOreFluid.VARIANT)).getMetadata()].func_176223_P().func_177226_a((IProperty)BlockFluidCore.LEVEL, (Comparable)1), 3);
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return this.func_176201_c(state) == Type.REDSTONE.getMetadata();
    }
    
    public boolean canSilkHarvest(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        return true;
    }
    
    public boolean isFlammable(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return ((Type)world.func_180495_p(pos).func_177229_b((IProperty)BlockOreFluid.VARIANT)).getFlammability();
    }
    
    public int getExpDrop(final IBlockState state, final IBlockAccess world, final BlockPos pos, final int fortune) {
        final int metadata = this.func_176201_c(state);
        if (metadata >= Type.values().length) {
            return 0;
        }
        final Random rand = (world instanceof World) ? ((World)world).field_73012_v : new Random();
        switch (Type.values()[metadata]) {
            case CRUDE_OIL_SAND:
            case CRUDE_OIL_RED_SAND:
            case CRUDE_OIL_GRAVEL: {
                return MathHelper.func_76136_a(rand, 0, 2);
            }
            case REDSTONE: {
                return MathHelper.func_76136_a(rand, 1, 5);
            }
            case GLOWSTONE: {
                return MathHelper.func_76136_a(rand, 2, 5);
            }
            case ENDER: {
                return MathHelper.func_76136_a(rand, 3, 7);
            }
            default: {
                return 0;
            }
        }
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return ((Type)world.func_180495_p(pos).func_177229_b((IProperty)BlockOreFluid.VARIANT)).getFlammability() ? 15 : 0;
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return ((Type)world.func_180495_p(pos).func_177229_b((IProperty)BlockOreFluid.VARIANT)).getFlammability() ? 1 : 0;
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return (this.func_176201_c(state) == Type.REDSTONE.getMetadata()) ? 7 : 0;
    }
    
    public int quantityDropped(final IBlockState state, final int fortune, final Random rand) {
        return 1 + rand.nextInt(fortune + 1);
    }
    
    public float func_176195_g(final IBlockState state, final World world, final BlockPos pos) {
        return ((Type)state.func_177229_b((IProperty)BlockOreFluid.VARIANT)).getHardness();
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        final IBlockState state = world.func_180495_p(pos);
        return ((Type)state.func_177229_b((IProperty)BlockOreFluid.VARIANT)).getResistance();
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        drops.add((Object)ItemHelper.cloneStack(BlockOreFluid.drops[this.func_180651_a(state)], this.quantityDropped(state, fortune, (world instanceof World) ? ((World)world).field_73012_v : BlockOreFluid.RANDOM)));
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        final double px = pos.func_177958_n() + rand.nextFloat();
        double py = pos.func_177956_o() - 0.05;
        final double pz = pos.func_177952_p() + rand.nextFloat();
        final BlockFluidCore fluid = BlockOreFluid.fluidBlocks[((Type)state.func_177229_b((IProperty)BlockOreFluid.VARIANT)).getMetadata()];
        final int density = fluid.getDensitySafe();
        final int densityDir = fluid.getDensityDirSafe();
        if (density < 0) {
            py = pos.func_177956_o() + 1.1;
        }
        if (rand.nextInt(20) == 0 && !world.isSideSolid(pos.func_177982_a(0, densityDir, 0), (densityDir == -1) ? EnumFacing.UP : EnumFacing.DOWN) && !world.func_180495_p(pos.func_177982_a(0, densityDir, 0)).func_185904_a().func_76230_c()) {
            final Particle fx = (Particle)new EntityDropParticleFX(world, px, py, pz, fluid.getParticleRed(), fluid.getParticleGreen(), fluid.getParticleBlue(), densityDir);
            FMLClientHandler.instance().getClient().field_71452_i.func_78873_a(fx);
        }
    }
    
    public SoundType getSoundType(final IBlockState state, final World world, final BlockPos pos, @Nullable final Entity entity) {
        switch (((Type)state.func_177229_b((IProperty)BlockOreFluid.VARIANT)).getMetadata()) {
            case 0:
            case 5: {
                return SoundType.field_185855_h;
            }
            case 1: {
                return SoundType.field_185849_b;
            }
            default: {
                return SoundType.field_185851_d;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        for (int i = 0; i < Type.values().length; ++i) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), i, new ModelResourceLocation(this.modName + ":" + this.name + "_fluid", "type=" + Type.values()[i].func_176610_l()));
        }
    }
    
    public boolean preInit() {
        this.setRegistryName("ore_fluid");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        final ItemBlockCore itemBlock = new ItemBlockCore((BlockCore)this);
        itemBlock.setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
        this.config();
        BlockOreFluid.oreClathrateOilSand = new ItemStack((Block)this, 1, Type.CRUDE_OIL_SAND.getMetadata());
        BlockOreFluid.oreClathrateOilShale = new ItemStack((Block)this, 1, Type.CRUDE_OIL_GRAVEL.getMetadata());
        BlockOreFluid.oreClathrateRedstone = new ItemStack((Block)this, 1, Type.REDSTONE.getMetadata());
        BlockOreFluid.oreClathrateGlowstone = new ItemStack((Block)this, 1, Type.GLOWSTONE.getMetadata());
        BlockOreFluid.oreClathrateEnder = new ItemStack((Block)this, 1, Type.ENDER.getMetadata());
        BlockOreFluid.oreClathrateOilRedSand = new ItemStack((Block)this, 1, Type.CRUDE_OIL_RED_SAND.getMetadata());
        ItemHelper.registerWithHandlers("oreClathrateOilSand", BlockOreFluid.oreClathrateOilSand);
        ItemHelper.registerWithHandlers("oreClathrateOilShale", BlockOreFluid.oreClathrateOilShale);
        ItemHelper.registerWithHandlers("oreClathrateRedstone", BlockOreFluid.oreClathrateRedstone);
        ItemHelper.registerWithHandlers("oreClathrateGlowstone", BlockOreFluid.oreClathrateGlowstone);
        ItemHelper.registerWithHandlers("oreClathrateEnder", BlockOreFluid.oreClathrateEnder);
        ItemHelper.registerWithHandlers("oreClathrateOilSand", BlockOreFluid.oreClathrateOilRedSand);
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    public boolean initialize() {
        BlockOreFluid.fluidBlocks[Type.CRUDE_OIL_SAND.getMetadata()] = TFFluids.blockFluidCrudeOil;
        BlockOreFluid.fluidBlocks[Type.CRUDE_OIL_GRAVEL.getMetadata()] = TFFluids.blockFluidCrudeOil;
        BlockOreFluid.fluidBlocks[Type.REDSTONE.getMetadata()] = TFFluids.blockFluidRedstone;
        BlockOreFluid.fluidBlocks[Type.GLOWSTONE.getMetadata()] = TFFluids.blockFluidGlowstone;
        BlockOreFluid.fluidBlocks[Type.ENDER.getMetadata()] = TFFluids.blockFluidEnder;
        BlockOreFluid.fluidBlocks[Type.CRUDE_OIL_RED_SAND.getMetadata()] = TFFluids.blockFluidCrudeOil;
        BlockOreFluid.drops[Type.CRUDE_OIL_SAND.getMetadata()] = ItemMaterial.crystalCrudeOil;
        BlockOreFluid.drops[Type.CRUDE_OIL_GRAVEL.getMetadata()] = ItemMaterial.crystalCrudeOil;
        BlockOreFluid.drops[Type.REDSTONE.getMetadata()] = ItemMaterial.crystalRedstone;
        BlockOreFluid.drops[Type.GLOWSTONE.getMetadata()] = ItemMaterial.crystalGlowstone;
        BlockOreFluid.drops[Type.ENDER.getMetadata()] = ItemMaterial.crystalEnder;
        BlockOreFluid.drops[Type.CRUDE_OIL_RED_SAND.getMetadata()] = ItemMaterial.crystalCrudeOil;
        return true;
    }
    
    public void config() {
        final String category = "Block.OreFluid";
        final String comment = "If TRUE, Clathrates will create fluid when broken.";
        BlockOreFluid.enableBreakFluid = ThermalFoundation.CONFIG.get(category, "FluidOnBreaking", BlockOreFluid.enableBreakFluid, comment);
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("type", (Class)Type.class);
        BlockOreFluid.enableBreakFluid = true;
        BlockOreFluid.fluidBlocks = new BlockFluidCore[Type.values().length];
        BlockOreFluid.drops = new ItemStack[Type.values().length];
    }
    
    public enum Type implements IStringSerializable
    {
        CRUDE_OIL_SAND(0, "crude_oil_sand", 0, 0.5f, 2.0f, true, EnumRarity.COMMON), 
        CRUDE_OIL_GRAVEL(1, "crude_oil_gravel", 0, 0.6f, 2.5f, true, EnumRarity.COMMON), 
        REDSTONE(2, "redstone", 7, 5.0f, 3.0f, false, EnumRarity.UNCOMMON), 
        GLOWSTONE(3, "glowstone", 15, 0.4f, 2.0f, false, EnumRarity.UNCOMMON), 
        ENDER(4, "ender", 3, 3.0f, 9.0f, false, EnumRarity.RARE), 
        CRUDE_OIL_RED_SAND(5, "crude_oil_red_sand", 0, 0.5f, 2.0f, true, EnumRarity.COMMON);
        
        private final int metadata;
        private final String name;
        private final int light;
        private final float hardness;
        private final float resistance;
        private final boolean flammable;
        private final EnumRarity rarity;
        
        private Type(final int metadata, final String name, final int light, final float hardness, final float resistance, final boolean flammable, final EnumRarity rarity) {
            this.metadata = metadata;
            this.name = name;
            this.light = light;
            this.hardness = hardness;
            this.resistance = resistance;
            this.flammable = flammable;
            this.rarity = rarity;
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
        
        public boolean getFlammability() {
            return this.flammable;
        }
        
        public EnumRarity getRarity() {
            return this.rarity;
        }
    }
}
