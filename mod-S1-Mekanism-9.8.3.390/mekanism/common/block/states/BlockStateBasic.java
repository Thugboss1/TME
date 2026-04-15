// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block.states;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import mekanism.common.tile.TileEntitySecurityDesk;
import mekanism.common.tile.TileEntityBoilerValve;
import mekanism.common.tile.TileEntityBoilerCasing;
import mekanism.common.tile.TileEntityPressureDisperser;
import mekanism.common.tile.TileEntitySuperheatingElement;
import mekanism.common.tile.TileEntityInductionProvider;
import mekanism.common.tile.TileEntityInductionCell;
import mekanism.common.tile.TileEntityInductionPort;
import mekanism.common.tile.TileEntityInductionCasing;
import mekanism.common.tile.TileEntityThermalEvaporationBlock;
import mekanism.common.tile.TileEntityThermalEvaporationValve;
import mekanism.common.tile.TileEntityThermalEvaporationController;
import mekanism.common.tile.TileEntityDynamicValve;
import mekanism.common.tile.TileEntityStructuralGlass;
import mekanism.common.tile.TileEntityDynamicTank;
import mekanism.common.tile.TileEntityBin;
import mekanism.common.util.LangUtils;
import java.util.Locale;
import mekanism.common.Mekanism;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import java.util.function.Predicate;
import net.minecraft.tileentity.TileEntity;
import java.util.function.Supplier;
import javax.annotation.Nonnull;
import net.minecraft.util.IStringSerializable;
import java.util.Objects;
import mekanism.common.MekanismBlocks;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import mekanism.common.block.BlockBasic;
import mekanism.common.tier.BaseTier;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyBool;
import net.minecraftforge.common.property.ExtendedBlockState;

public class BlockStateBasic extends ExtendedBlockState
{
    public static final PropertyBool activeProperty;
    public static final PropertyEnum<BaseTier> tierProperty;
    
    public BlockStateBasic(final BlockBasic block, final PropertyEnum<BasicBlockType> typeProperty) {
        super((Block)block, new IProperty[] { (IProperty)BlockStateFacing.facingProperty, (IProperty)typeProperty, (IProperty)BlockStateBasic.activeProperty, (IProperty)BlockStateBasic.tierProperty }, new IUnlistedProperty[0]);
    }
    
    static {
        activeProperty = PropertyBool.func_177716_a("active");
        tierProperty = PropertyEnum.func_177709_a("tier", (Class)BaseTier.class);
    }
    
    public enum BasicBlock
    {
        BASIC_BLOCK_1, 
        BASIC_BLOCK_2;
        
        private PropertyEnum<BasicBlockType> predicatedProperty;
        
        public PropertyEnum<BasicBlockType> getProperty() {
            if (this.predicatedProperty == null) {
                this.predicatedProperty = (PropertyEnum<BasicBlockType>)PropertyEnum.func_177708_a("type", (Class)BasicBlockType.class, it -> Objects.requireNonNull(it).blockType == this);
            }
            return this.predicatedProperty;
        }
        
        public Block getBlock() {
            switch (this) {
                case BASIC_BLOCK_1: {
                    return MekanismBlocks.BasicBlock;
                }
                case BASIC_BLOCK_2: {
                    return MekanismBlocks.BasicBlock2;
                }
                default: {
                    throw new IllegalStateException();
                }
            }
        }
    }
    
    public enum BasicBlockType implements IStringSerializable
    {
        OSMIUM_BLOCK(BasicBlock.BASIC_BLOCK_1, 0, "OsmiumBlock", (Supplier<TileEntity>)null, false, BlockStateUtils.NO_ROTATION, false, false, true), 
        BRONZE_BLOCK(BasicBlock.BASIC_BLOCK_1, 1, "BronzeBlock", (Supplier<TileEntity>)null, false, BlockStateUtils.NO_ROTATION, false, false, true), 
        REFINED_OBSIDIAN(BasicBlock.BASIC_BLOCK_1, 2, "RefinedObsidian", (Supplier<TileEntity>)null, false, BlockStateUtils.NO_ROTATION, false, false, true), 
        COAL_BLOCK(BasicBlock.BASIC_BLOCK_1, 3, "CharcoalBlock", (Supplier<TileEntity>)null, false, BlockStateUtils.NO_ROTATION, false, false, false), 
        REFINED_GLOWSTONE(BasicBlock.BASIC_BLOCK_1, 4, "RefinedGlowstone", (Supplier<TileEntity>)null, false, BlockStateUtils.NO_ROTATION, false, false, true), 
        STEEL_BLOCK(BasicBlock.BASIC_BLOCK_1, 5, "SteelBlock", (Supplier<TileEntity>)null, false, BlockStateUtils.NO_ROTATION, false, false, true), 
        BIN(BasicBlock.BASIC_BLOCK_1, 6, "Bin", (Supplier<TileEntity>)TileEntityBin::new, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true, true, false, true), 
        TELEPORTER_FRAME(BasicBlock.BASIC_BLOCK_1, 7, "TeleporterFrame", (Supplier<TileEntity>)null, true, BlockStateUtils.NO_ROTATION, false, false, false), 
        STEEL_CASING(BasicBlock.BASIC_BLOCK_1, 8, "SteelCasing", (Supplier<TileEntity>)null, true, BlockStateUtils.NO_ROTATION, false, false, false), 
        DYNAMIC_TANK(BasicBlock.BASIC_BLOCK_1, 9, "DynamicTank", (Supplier<TileEntity>)TileEntityDynamicTank::new, true, BlockStateUtils.NO_ROTATION, false, false, false), 
        STRUCTURAL_GLASS(BasicBlock.BASIC_BLOCK_1, 10, "StructuralGlass", (Supplier<TileEntity>)TileEntityStructuralGlass::new, true, BlockStateUtils.NO_ROTATION, false, false, false, false, false, false), 
        DYNAMIC_VALVE(BasicBlock.BASIC_BLOCK_1, 11, "DynamicValve", (Supplier<TileEntity>)TileEntityDynamicValve::new, true, BlockStateUtils.NO_ROTATION, false, false, false, true), 
        COPPER_BLOCK(BasicBlock.BASIC_BLOCK_1, 12, "CopperBlock", (Supplier<TileEntity>)null, false, BlockStateUtils.NO_ROTATION, false, false, true), 
        TIN_BLOCK(BasicBlock.BASIC_BLOCK_1, 13, "TinBlock", (Supplier<TileEntity>)null, false, BlockStateUtils.NO_ROTATION, false, false, true), 
        THERMAL_EVAPORATION_CONTROLLER(BasicBlock.BASIC_BLOCK_1, 14, "ThermalEvaporationController", (Supplier<TileEntity>)TileEntityThermalEvaporationController::new, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true, false, false), 
        THERMAL_EVAPORATION_VALVE(BasicBlock.BASIC_BLOCK_1, 15, "ThermalEvaporationValve", (Supplier<TileEntity>)TileEntityThermalEvaporationValve::new, true, BlockStateUtils.NO_ROTATION, false, false, false, true), 
        THERMAL_EVAPORATION_BLOCK(BasicBlock.BASIC_BLOCK_2, 0, "ThermalEvaporationBlock", (Supplier<TileEntity>)TileEntityThermalEvaporationBlock::new, true, BlockStateUtils.NO_ROTATION, false, false, false), 
        INDUCTION_CASING(BasicBlock.BASIC_BLOCK_2, 1, "InductionCasing", (Supplier<TileEntity>)TileEntityInductionCasing::new, true, BlockStateUtils.NO_ROTATION, false, false, false), 
        INDUCTION_PORT(BasicBlock.BASIC_BLOCK_2, 2, "InductionPort", (Supplier<TileEntity>)TileEntityInductionPort::new, true, BlockStateUtils.NO_ROTATION, true, false, false, true), 
        INDUCTION_CELL(BasicBlock.BASIC_BLOCK_2, 3, "InductionCell", (Supplier<TileEntity>)TileEntityInductionCell::new, true, BlockStateUtils.NO_ROTATION, false, true, false), 
        INDUCTION_PROVIDER(BasicBlock.BASIC_BLOCK_2, 4, "InductionProvider", (Supplier<TileEntity>)TileEntityInductionProvider::new, true, BlockStateUtils.NO_ROTATION, false, true, false), 
        SUPERHEATING_ELEMENT(BasicBlock.BASIC_BLOCK_2, 5, "SuperheatingElement", (Supplier<TileEntity>)TileEntitySuperheatingElement::new, true, BlockStateUtils.NO_ROTATION, false, false, false), 
        PRESSURE_DISPERSER(BasicBlock.BASIC_BLOCK_2, 6, "PressureDisperser", (Supplier<TileEntity>)TileEntityPressureDisperser::new, true, BlockStateUtils.NO_ROTATION, false, false, false), 
        BOILER_CASING(BasicBlock.BASIC_BLOCK_2, 7, "BoilerCasing", (Supplier<TileEntity>)TileEntityBoilerCasing::new, true, BlockStateUtils.NO_ROTATION, false, false, false), 
        BOILER_VALVE(BasicBlock.BASIC_BLOCK_2, 8, "BoilerValve", (Supplier<TileEntity>)TileEntityBoilerValve::new, true, BlockStateUtils.NO_ROTATION, false, false, false, true), 
        SECURITY_DESK(BasicBlock.BASIC_BLOCK_2, 9, "SecurityDesk", (Supplier<TileEntity>)TileEntitySecurityDesk::new, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, false, false, false, false, false, false);
        
        @Nonnull
        public BasicBlock blockType;
        public int meta;
        public String name;
        public Supplier<TileEntity> tileEntitySupplier;
        public boolean hasDescription;
        public Predicate<EnumFacing> facingPredicate;
        public boolean activable;
        public boolean tiers;
        public boolean isBeaconBase;
        public boolean hasRedstoneOutput;
        public boolean isFullBlock;
        public boolean isOpaqueCube;
        
        private BasicBlockType(final BasicBlock block, final int metadata, final String nameIn, final Supplier<TileEntity> tileClass, final boolean hasDesc, final Predicate<EnumFacing> facingAllowed, final boolean activeState, final boolean hasTiers, final boolean beaconBase) {
            this(block, metadata, nameIn, tileClass, hasDesc, facingAllowed, activeState, hasTiers, beaconBase, false);
        }
        
        private BasicBlockType(final BasicBlock block, final int metadata, final String nameIn, final Supplier<TileEntity> tileClass, final boolean hasDesc, final Predicate<EnumFacing> facingAllowed, final boolean activeState, final boolean hasTiers, final boolean beaconBase, final boolean hasRedstoneOutput) {
            this(block, metadata, nameIn, tileClass, hasDesc, facingAllowed, activeState, hasTiers, beaconBase, hasRedstoneOutput, true);
        }
        
        private BasicBlockType(final BasicBlock block, final int metadata, final String nameIn, final Supplier<TileEntity> tileClass, final boolean hasDesc, final Predicate<EnumFacing> facingAllowed, final boolean activeState, final boolean hasTiers, final boolean beaconBase, final boolean hasRedstoneOutput, final boolean fullBlock) {
            this(block, metadata, nameIn, tileClass, hasDesc, facingAllowed, activeState, hasTiers, beaconBase, hasRedstoneOutput, fullBlock, true);
        }
        
        private BasicBlockType(final BasicBlock block, final int metadata, final String nameIn, final Supplier<TileEntity> tileClass, final boolean hasDesc, final Predicate<EnumFacing> facingAllowed, final boolean activeState, final boolean hasTiers, final boolean beaconBase, final boolean hasRedstoneOutput, final boolean fullBlock, final boolean opaque) {
            this.blockType = block;
            this.meta = metadata;
            this.name = nameIn;
            this.tileEntitySupplier = tileClass;
            this.hasDescription = hasDesc;
            this.facingPredicate = facingAllowed;
            this.activable = activeState;
            this.tiers = hasTiers;
            this.isBeaconBase = beaconBase;
            this.hasRedstoneOutput = hasRedstoneOutput;
            this.isFullBlock = fullBlock;
            this.isOpaqueCube = opaque;
        }
        
        @Nullable
        public static BasicBlockType get(final IBlockState state) {
            if (state.func_177230_c() instanceof BlockBasic) {
                return (BasicBlockType)state.func_177229_b((IProperty)((BlockBasic)state.func_177230_c()).getTypeProperty());
            }
            return null;
        }
        
        @Nullable
        public static BasicBlockType get(final ItemStack stack) {
            return get(Block.func_149634_a(stack.func_77973_b()), stack.func_77952_i());
        }
        
        @Nullable
        public static BasicBlockType get(final Block block, final int meta) {
            if (block instanceof BlockBasic) {
                return get(((BlockBasic)block).getBasicBlock(), meta);
            }
            return null;
        }
        
        @Nullable
        public static BasicBlockType get(final BasicBlock blockType, final int metadata) {
            final int index = blockType.ordinal() << 4 | metadata;
            if (index < values().length) {
                final BasicBlockType firstTry = values()[index];
                if (firstTry.blockType == blockType && firstTry.meta == metadata) {
                    return firstTry;
                }
            }
            for (final BasicBlockType type : values()) {
                if (type.blockType == blockType && type.meta == metadata) {
                    return type;
                }
            }
            Mekanism.logger.error("Invalid BasicBlock. type: {}, meta: {}", (Object)blockType.ordinal(), (Object)metadata);
            return null;
        }
        
        public TileEntity create() {
            return (this.tileEntitySupplier != null) ? this.tileEntitySupplier.get() : null;
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ROOT);
        }
        
        public String getDescription() {
            return LangUtils.localize("tooltip." + this.name);
        }
        
        public ItemStack getStack(final int amount) {
            return new ItemStack(this.blockType.getBlock(), amount, this.meta);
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
    }
    
    public static class BasicBlockStateMapper extends StateMapperBase
    {
        @Nonnull
        protected ModelResourceLocation func_178132_a(@Nonnull final IBlockState state) {
            final BlockBasic block = (BlockBasic)state.func_177230_c();
            final BasicBlockType type = (BasicBlockType)state.func_177229_b((IProperty)block.getTypeProperty());
            final StringBuilder builder = new StringBuilder();
            String nameOverride = null;
            if (type.hasActiveTexture()) {
                builder.append(BlockStateBasic.activeProperty.func_177701_a());
                builder.append("=");
                builder.append(state.func_177229_b((IProperty)BlockStateBasic.activeProperty));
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
            if (type.tiers) {
                BaseTier tier = (BaseTier)state.func_177229_b((IProperty)BlockStateBasic.tierProperty);
                if (tier == BaseTier.CREATIVE && type != BasicBlockType.BIN) {
                    tier = BaseTier.ULTIMATE;
                }
                nameOverride = type.func_176610_l() + "_" + tier.func_176610_l();
            }
            if (builder.length() == 0) {
                builder.append("normal");
            }
            final ResourceLocation baseLocation = new ResourceLocation("mekanism", (nameOverride != null) ? nameOverride : type.func_176610_l());
            return new ModelResourceLocation(baseLocation, builder.toString());
        }
    }
}
