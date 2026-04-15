// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.block.states;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import java.util.ArrayList;
import mekanism.generators.common.tile.turbine.TileEntitySaturatingCondenser;
import mekanism.generators.common.tile.turbine.TileEntityTurbineVent;
import mekanism.generators.common.tile.turbine.TileEntityTurbineValve;
import mekanism.generators.common.tile.turbine.TileEntityTurbineCasing;
import mekanism.generators.common.tile.turbine.TileEntityElectromagneticCoil;
import mekanism.generators.common.tile.turbine.TileEntityRotationalComplex;
import mekanism.generators.common.tile.turbine.TileEntityTurbineRotor;
import mekanism.generators.common.tile.TileEntityWindGenerator;
import mekanism.generators.common.tile.TileEntityAdvancedSolarGenerator;
import mekanism.generators.common.tile.TileEntityBioGenerator;
import mekanism.generators.common.tile.TileEntityGasGenerator;
import mekanism.generators.common.tile.TileEntitySolarGenerator;
import mekanism.generators.common.tile.TileEntityHeatGenerator;
import mekanism.common.block.states.BlockStateUtils;
import mekanism.common.util.LangUtils;
import java.util.Locale;
import mekanism.common.config.MekanismConfig;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import java.util.function.Predicate;
import net.minecraft.tileentity.TileEntity;
import java.util.function.Supplier;
import java.util.List;
import mekanism.common.base.IBlockType;
import net.minecraft.util.IStringSerializable;
import mekanism.generators.common.GeneratorsBlocks;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.IUnlistedProperty;
import mekanism.common.block.states.BlockStateFacing;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import mekanism.generators.common.block.BlockGenerator;
import net.minecraft.block.properties.PropertyBool;
import net.minecraftforge.common.property.ExtendedBlockState;

public class BlockStateGenerator extends ExtendedBlockState
{
    public static final PropertyBool activeProperty;
    
    public BlockStateGenerator(final BlockGenerator block, final PropertyEnum<?> typeProperty) {
        super((Block)block, new IProperty[] { (IProperty)BlockStateFacing.facingProperty, (IProperty)typeProperty, (IProperty)BlockStateGenerator.activeProperty }, new IUnlistedProperty[0]);
    }
    
    static {
        activeProperty = PropertyBool.func_177716_a("active");
    }
    
    public enum GeneratorBlock
    {
        GENERATOR_BLOCK_1;
        
        PropertyEnum<GeneratorType> generatorTypeProperty;
        
        public PropertyEnum<GeneratorType> getProperty() {
            if (this.generatorTypeProperty == null) {
                this.generatorTypeProperty = (PropertyEnum<GeneratorType>)PropertyEnum.func_177708_a("type", (Class)GeneratorType.class, input -> input != null && input.blockType == this);
            }
            return this.generatorTypeProperty;
        }
        
        public Block getBlock() {
            if (this == GeneratorBlock.GENERATOR_BLOCK_1) {
                return GeneratorsBlocks.Generator;
            }
            return null;
        }
    }
    
    public enum GeneratorType implements IStringSerializable, IBlockType
    {
        HEAT_GENERATOR(GeneratorBlock.GENERATOR_BLOCK_1, 0, "HeatGenerator", 0, 160000.0, (Supplier<TileEntity>)TileEntityHeatGenerator::new, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, false, true), 
        SOLAR_GENERATOR(GeneratorBlock.GENERATOR_BLOCK_1, 1, "SolarGenerator", 1, 96000.0, (Supplier<TileEntity>)TileEntitySolarGenerator::new, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, false), 
        GAS_GENERATOR(GeneratorBlock.GENERATOR_BLOCK_1, 3, "GasGenerator", 3, -1.0, (Supplier<TileEntity>)TileEntityGasGenerator::new, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, false, true), 
        BIO_GENERATOR(GeneratorBlock.GENERATOR_BLOCK_1, 4, "BioGenerator", 4, 160000.0, (Supplier<TileEntity>)TileEntityBioGenerator::new, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, false, true), 
        ADVANCED_SOLAR_GENERATOR(GeneratorBlock.GENERATOR_BLOCK_1, 5, "AdvancedSolarGenerator", 1, 200000.0, (Supplier<TileEntity>)TileEntityAdvancedSolarGenerator::new, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, false), 
        WIND_GENERATOR(GeneratorBlock.GENERATOR_BLOCK_1, 6, "WindGenerator", 5, 200000.0, (Supplier<TileEntity>)TileEntityWindGenerator::new, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, false), 
        TURBINE_ROTOR(GeneratorBlock.GENERATOR_BLOCK_1, 7, "TurbineRotor", -1, -1.0, (Supplier<TileEntity>)TileEntityTurbineRotor::new, false, (Predicate<EnumFacing>)BlockStateUtils.NO_ROTATION, false), 
        ROTATIONAL_COMPLEX(GeneratorBlock.GENERATOR_BLOCK_1, 8, "RotationalComplex", -1, -1.0, (Supplier<TileEntity>)TileEntityRotationalComplex::new, false, (Predicate<EnumFacing>)BlockStateUtils.NO_ROTATION, false), 
        ELECTROMAGNETIC_COIL(GeneratorBlock.GENERATOR_BLOCK_1, 9, "ElectromagneticCoil", -1, -1.0, (Supplier<TileEntity>)TileEntityElectromagneticCoil::new, false, (Predicate<EnumFacing>)BlockStateUtils.NO_ROTATION, false), 
        TURBINE_CASING(GeneratorBlock.GENERATOR_BLOCK_1, 10, "TurbineCasing", -1, -1.0, (Supplier<TileEntity>)TileEntityTurbineCasing::new, false, (Predicate<EnumFacing>)BlockStateUtils.NO_ROTATION, false), 
        TURBINE_VALVE(GeneratorBlock.GENERATOR_BLOCK_1, 11, "TurbineValve", -1, -1.0, (Supplier<TileEntity>)TileEntityTurbineValve::new, false, (Predicate<EnumFacing>)BlockStateUtils.NO_ROTATION, false, true), 
        TURBINE_VENT(GeneratorBlock.GENERATOR_BLOCK_1, 12, "TurbineVent", -1, -1.0, (Supplier<TileEntity>)TileEntityTurbineVent::new, false, (Predicate<EnumFacing>)BlockStateUtils.NO_ROTATION, false), 
        SATURATING_CONDENSER(GeneratorBlock.GENERATOR_BLOCK_1, 13, "SaturatingCondenser", -1, -1.0, (Supplier<TileEntity>)TileEntitySaturatingCondenser::new, false, (Predicate<EnumFacing>)BlockStateUtils.NO_ROTATION, false);
        
        private static final List<GeneratorType> GENERATORS_FOR_CONFIG;
        public GeneratorBlock blockType;
        public int meta;
        public String blockName;
        public int guiId;
        public double maxEnergy;
        public Supplier<TileEntity> tileEntitySupplier;
        public boolean hasModel;
        public Predicate<EnumFacing> facingPredicate;
        public boolean activable;
        public boolean hasRedstoneOutput;
        
        private GeneratorType(final GeneratorBlock block, final int m, final String name, final int gui, final double energy, final Supplier<TileEntity> tileClass, final boolean model, final Predicate<EnumFacing> predicate, final boolean hasActiveTexture) {
            this(block, m, name, gui, energy, tileClass, model, predicate, hasActiveTexture, false);
        }
        
        private GeneratorType(final GeneratorBlock block, final int m, final String name, final int gui, final double energy, final Supplier<TileEntity> tileClass, final boolean model, final Predicate<EnumFacing> predicate, final boolean hasActiveTexture, final boolean hasRedstoneOutput) {
            this.blockType = block;
            this.meta = m;
            this.blockName = name;
            this.guiId = gui;
            this.maxEnergy = energy;
            this.tileEntitySupplier = tileClass;
            this.hasModel = model;
            this.facingPredicate = predicate;
            this.activable = hasActiveTexture;
            this.hasRedstoneOutput = hasRedstoneOutput;
        }
        
        public static List<GeneratorType> getGeneratorsForConfig() {
            return GeneratorType.GENERATORS_FOR_CONFIG;
        }
        
        public static GeneratorType get(final IBlockState state) {
            if (state.func_177230_c() instanceof BlockGenerator) {
                return (GeneratorType)state.func_177229_b((IProperty)((BlockGenerator)state.func_177230_c()).getTypeProperty());
            }
            return null;
        }
        
        public static GeneratorType get(final Block block, final int meta) {
            if (block instanceof BlockGenerator) {
                return get(((BlockGenerator)block).getGeneratorBlock(), meta);
            }
            return null;
        }
        
        public static GeneratorType get(final GeneratorBlock block, final int meta) {
            for (final GeneratorType type : values()) {
                if (type.meta == meta && type.blockType == block) {
                    return type;
                }
            }
            return null;
        }
        
        public static GeneratorType get(final ItemStack stack) {
            return get(Block.func_149634_a(stack.func_77973_b()), stack.func_77952_i());
        }
        
        public String getBlockName() {
            return this.blockName;
        }
        
        public boolean isEnabled() {
            return this.meta > GeneratorType.WIND_GENERATOR.meta || MekanismConfig.current().generators.generatorsManager.isEnabled((Enum)this);
        }
        
        public TileEntity create() {
            return (this.tileEntitySupplier != null) ? this.tileEntitySupplier.get() : null;
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ROOT);
        }
        
        public String getDescription() {
            return LangUtils.localize("tooltip." + this.blockName);
        }
        
        public ItemStack getStack() {
            return new ItemStack(GeneratorsBlocks.Generator, 1, this.meta);
        }
        
        public boolean canRotateTo(final EnumFacing side) {
            return this.facingPredicate.test(side);
        }
        
        public boolean hasRotations() {
            return !this.facingPredicate.equals(BlockStateUtils.NO_ROTATION);
        }
        
        public boolean hasActiveTexture() {
            return this.activable;
        }
        
        static {
            GENERATORS_FOR_CONFIG = new ArrayList<GeneratorType>();
            for (final GeneratorType type : values()) {
                if (type.ordinal() <= 5) {
                    GeneratorType.GENERATORS_FOR_CONFIG.add(type);
                }
            }
        }
    }
    
    public static class GeneratorBlockStateMapper extends StateMapperBase
    {
        @Nonnull
        protected ModelResourceLocation func_178132_a(@Nonnull final IBlockState state) {
            final BlockGenerator block = (BlockGenerator)state.func_177230_c();
            final GeneratorType type = (GeneratorType)state.func_177229_b((IProperty)block.getTypeProperty());
            final StringBuilder builder = new StringBuilder();
            final String nameOverride = null;
            if (type.hasActiveTexture()) {
                builder.append(BlockStateGenerator.activeProperty.func_177701_a());
                builder.append("=");
                builder.append(state.func_177229_b((IProperty)BlockStateGenerator.activeProperty));
            }
            if (type.hasRotations()) {
                EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockStateFacing.facingProperty);
                if (!type.canRotateTo(facing)) {
                    facing = EnumFacing.NORTH;
                }
                if (builder.length() > 0) {
                    builder.append(",");
                }
                builder.append(BlockStateFacing.facingProperty.func_177701_a());
                builder.append("=");
                builder.append(facing.func_176610_l());
            }
            if (builder.length() == 0) {
                builder.append("normal");
            }
            final ResourceLocation baseLocation = new ResourceLocation("mekanismgenerators", (nameOverride != null) ? nameOverride : type.func_176610_l());
            return new ModelResourceLocation(baseLocation, builder.toString());
        }
    }
}
