// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalcultivation.block;

import net.minecraft.util.IStringSerializable;
import net.minecraftforge.common.MinecraftForge;
import cofh.core.block.ItemBlockCore;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.player.UseHoeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.common.EnumPlantType;
import net.minecraftforge.common.IPlantable;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.EnumRarity;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.SoundType;
import cofh.thermalcultivation.ThermalCultivation;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemStack;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.util.math.AxisAlignedBB;
import cofh.core.render.IModelRegister;
import cofh.core.util.core.IInitializer;
import cofh.core.block.BlockCore;

public class BlockSoil extends BlockCore implements IInitializer, IModelRegister
{
    protected static final AxisAlignedBB FARMLAND_AABB;
    public static final PropertyEnum<Type> VARIANT;
    public static final PropertyBool TILLED;
    public static ItemStack soilBasic;
    public static ItemStack soilRich;
    public static ItemStack soilFlux;
    public static ItemStack soilMana;
    
    public BlockSoil() {
        super(Material.field_151578_c, "thermalcultivation");
        this.func_149663_c("soil");
        this.func_149647_a(ThermalCultivation.tabCommon);
        this.func_149672_a(SoundType.field_185849_b);
        this.func_149675_a(true);
        this.func_149713_g(255);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockSoil.VARIANT, (IProperty)BlockSoil.TILLED });
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
    }
    
    public String getUnlocalizedName(final ItemStack stack) {
        return "tile.thermalcultivation.soil." + Type.values()[ItemHelper.getItemDamage(stack)].func_176610_l() + ".name";
    }
    
    public EnumRarity getRarity(final ItemStack stack) {
        return Type.values()[ItemHelper.getItemDamage(stack)].getRarity();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockSoil.VARIANT, (Comparable)Type.values()[meta & 0x7]).func_177226_a((IProperty)BlockSoil.TILLED, (Comparable)(meta > 7));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockSoil.VARIANT)).getMetadata() + (state.func_177229_b((IProperty)BlockSoil.TILLED) ? 8 : 0);
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockSoil.VARIANT)).getMetadata();
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        if (world.func_180495_p(pos.func_177984_a()).func_185904_a().func_76220_a()) {
            this.turnToDirt(world, pos);
        }
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        if (!this.hasCrop(world, pos)) {
            return;
        }
        switch ((Type)state.func_177229_b((IProperty)BlockSoil.VARIANT)) {
            case RICH: {
                if (world.field_73012_v.nextInt(100) < 25) {
                    break;
                }
            }
            case FLUX: {
                if (world.field_73012_v.nextInt(100) < 25) {
                    break;
                }
                final BlockPos up = pos.func_177984_a();
                world.func_180497_b(up, world.func_180495_p(up).func_177230_c(), 0, 1);
                break;
            }
        }
    }
    
    public boolean canSustainPlant(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing direction, final IPlantable plantable) {
        final IBlockState plant = plantable.getPlant(world, pos.func_177972_a(direction));
        final EnumPlantType plantType = plantable.getPlantType(world, pos.func_177972_a(direction));
        switch (plantType) {
            case Plains:
            case Desert:
            case Beach: {
                return true;
            }
            case Crop: {
                return (boolean)state.func_177229_b((IProperty)BlockSoil.TILLED);
            }
            default: {
                return false;
            }
        }
    }
    
    public boolean isFertile(final World world, final BlockPos pos) {
        return (boolean)world.func_180495_p(pos).func_177229_b((IProperty)BlockSoil.TILLED);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return !(boolean)state.func_177229_b((IProperty)BlockSoil.TILLED);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return !(boolean)state.func_177229_b((IProperty)BlockSoil.TILLED);
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return ((Type)state.func_177229_b((IProperty)BlockSoil.VARIANT)).getLight();
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return state.func_177229_b((IProperty)BlockSoil.TILLED) ? BlockSoil.FARMLAND_AABB : BlockSoil.field_185505_j;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
    }
    
    protected boolean hasCrop(final World world, final BlockPos pos) {
        final Block block = world.func_180495_p(pos.func_177984_a()).func_177230_c();
        return block instanceof IPlantable && this.canSustainPlant(world.func_180495_p(pos), (IBlockAccess)world, pos, EnumFacing.UP, (IPlantable)block);
    }
    
    protected void turnToDirt(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos).func_177226_a((IProperty)BlockSoil.TILLED, (Comparable)false);
        world.func_175656_a(pos, state);
    }
    
    @SubscribeEvent
    public void handleUseHoeEvent(final UseHoeEvent event) {
        final World world = event.getWorld();
        final IBlockState state = world.func_180495_p(event.getPos());
        if (state.func_177230_c() == this) {
            if (!(boolean)state.func_177229_b((IProperty)BlockSoil.TILLED)) {
                world.func_175656_a(event.getPos(), state.func_177226_a((IProperty)BlockSoil.TILLED, (Comparable)true));
                event.setResult(Event.Result.ALLOW);
            }
            else {
                event.setCanceled(true);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        for (int i = 0; i < Type.values().length; ++i) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), i, new ModelResourceLocation(this.modName + ":" + this.name, "tilled=false,type=" + Type.values()[i].func_176610_l()));
        }
    }
    
    public boolean preInit() {
        this.setRegistryName("soil");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        final ItemBlockCore itemBlock = new ItemBlockCore((BlockCore)this);
        itemBlock.setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
        BlockSoil.soilBasic = new ItemStack((Block)this, 1, Type.BASIC.getMetadata());
        BlockSoil.soilRich = new ItemStack((Block)this, 1, Type.RICH.getMetadata());
        BlockSoil.soilFlux = new ItemStack((Block)this, 1, Type.FLUX.getMetadata());
        MinecraftForge.EVENT_BUS.register((Object)this);
        ThermalCultivation.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    public boolean initialize() {
        return true;
    }
    
    static {
        FARMLAND_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.9375, 1.0);
        VARIANT = PropertyEnum.func_177709_a("type", (Class)Type.class);
        TILLED = PropertyBool.func_177716_a("tilled");
    }
    
    public enum Type implements IStringSerializable
    {
        BASIC(0, "basic"), 
        RICH(1, "rich"), 
        FLUX(2, "flux", 7, EnumRarity.UNCOMMON);
        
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
