// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.state;

import net.minecraft.block.BlockRailPowered;
import com.google.common.base.Predicates;
import net.minecraft.block.BlockRotatedPillar;
import com.google.common.base.Predicate;
import vazkii.botania.api.state.enums.StorageVariant;
import vazkii.botania.api.state.enums.SpreaderVariant;
import vazkii.botania.api.state.enums.PylonVariant;
import vazkii.botania.api.state.enums.PoolVariant;
import vazkii.botania.api.state.enums.PlatformVariant;
import vazkii.botania.api.state.enums.CratePattern;
import vazkii.botania.api.state.enums.CrateVariant;
import vazkii.botania.api.state.enums.LivingRockVariant;
import vazkii.botania.api.state.enums.LuminizerVariant;
import net.minecraft.block.BlockRailBase;
import vazkii.botania.api.state.enums.DrumVariant;
import vazkii.botania.api.state.enums.LivingWoodVariant;
import vazkii.botania.api.state.enums.CustomBrickVariant;
import vazkii.botania.api.state.enums.BiomeBrickVariant;
import vazkii.botania.api.state.enums.BiomeStoneVariant;
import vazkii.botania.api.state.enums.AltGrassVariant;
import vazkii.botania.api.state.enums.AltarVariant;
import vazkii.botania.api.state.enums.AlfPortalState;
import vazkii.botania.api.state.enums.QuartzVariant;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.api.item.IFloatingFlower;

public final class BotaniaStateProps
{
    public static final PropertyObject<String> SUBTILE_ID;
    public static final PropertyObject<IFloatingFlower.IslandType> ISLAND_TYPE;
    public static final PropertyObject<IBlockState> HELD_STATE;
    public static final PropertyObject<IBlockAccess> HELD_WORLD;
    public static final PropertyObject<BlockPos> HELD_POS;
    public static final PropertyEnum<EnumDyeColor> COLOR;
    public static final PropertyEnum<EnumFacing> CARDINALS;
    public static final PropertyEnum<EnumFacing> FACING;
    public static final PropertyBool POWERED;
    public static final PropertyEnum<EnumFacing.Axis> AXIS_FACING;
    public static final PropertyEnum<QuartzVariant> QUARTZ_VARIANT;
    public static final PropertyEnum<AlfPortalState> ALFPORTAL_STATE;
    public static final PropertyEnum<AltarVariant> ALTAR_VARIANT;
    public static final PropertyEnum<AltGrassVariant> ALTGRASS_VARIANT;
    public static final PropertyEnum<BiomeStoneVariant> BIOMESTONE_VARIANT;
    public static final PropertyEnum<BiomeBrickVariant> BIOMEBRICK_VARIANT;
    public static final PropertyEnum<BiomeStoneVariant> BIOMESTONEWALL_VARIANT;
    public static final PropertyEnum<CustomBrickVariant> CUSTOMBRICK_VARIANT;
    public static final PropertyEnum<LivingWoodVariant> LIVINGWOOD_VARIANT;
    public static final PropertyEnum<EnumFacing.Axis> ENCHANTER_DIRECTION;
    public static final PropertyEnum<DrumVariant> DRUM_VARIANT;
    public static final PropertyEnum<BlockRailBase.EnumRailDirection> RAIL_DIRECTION;
    public static final PropertyEnum<LuminizerVariant> LUMINIZER_VARIANT;
    public static final PropertyEnum<LivingRockVariant> LIVINGROCK_VARIANT;
    public static final PropertyEnum<EnumDyeColor> DOUBLEFLOWER_VARIANT_1;
    public static final PropertyEnum<EnumDyeColor> DOUBLEFLOWER_VARIANT_2;
    public static final PropertyEnum<CrateVariant> CRATE_VARIANT;
    public static final PropertyEnum<CratePattern> CRATE_PATTERN;
    public static final PropertyEnum<EnumDyeColor> PAVEMENT_COLOR;
    public static final PropertyEnum<PlatformVariant> PLATFORM_VARIANT;
    public static final PropertyEnum<PoolVariant> POOL_VARIANT;
    public static final PropertyBool HAS_LENS;
    public static final PropertyEnum<PylonVariant> PYLON_VARIANT;
    public static final PropertyEnum<SpreaderVariant> SPREADER_VARIANT;
    public static final PropertyEnum<StorageVariant> STORAGE_VARIANT;
    
    private BotaniaStateProps() {
    }
    
    static {
        SUBTILE_ID = new PropertyObject<String>("subtile_id", String.class);
        ISLAND_TYPE = new PropertyObject<IFloatingFlower.IslandType>("islandtype", IFloatingFlower.IslandType.class);
        HELD_STATE = new PropertyObject<IBlockState>("held_state", IBlockState.class);
        HELD_WORLD = new PropertyObject<IBlockAccess>("held_world", IBlockAccess.class);
        HELD_POS = new PropertyObject<BlockPos>("held_pos", BlockPos.class);
        COLOR = PropertyEnum.func_177709_a("color", (Class)EnumDyeColor.class);
        CARDINALS = PropertyEnum.func_177708_a("facing", (Class)EnumFacing.class, (Predicate)EnumFacing.Plane.HORIZONTAL);
        FACING = PropertyEnum.func_177709_a("facing", (Class)EnumFacing.class);
        POWERED = PropertyBool.func_177716_a("powered");
        AXIS_FACING = BlockRotatedPillar.field_176298_M;
        QUARTZ_VARIANT = PropertyEnum.func_177709_a("variant", (Class)QuartzVariant.class);
        ALFPORTAL_STATE = PropertyEnum.func_177709_a("state", (Class)AlfPortalState.class);
        ALTAR_VARIANT = PropertyEnum.func_177709_a("variant", (Class)AltarVariant.class);
        ALTGRASS_VARIANT = PropertyEnum.func_177709_a("variant", (Class)AltGrassVariant.class);
        BIOMESTONE_VARIANT = PropertyEnum.func_177709_a("variant", (Class)BiomeStoneVariant.class);
        BIOMEBRICK_VARIANT = PropertyEnum.func_177709_a("variant", (Class)BiomeBrickVariant.class);
        BIOMESTONEWALL_VARIANT = PropertyEnum.func_177708_a("bswall_variant", (Class)BiomeStoneVariant.class, (Predicate)new Predicate<BiomeStoneVariant>() {
            public boolean apply(final BiomeStoneVariant input) {
                return input.func_176610_l().contains("cobble");
            }
        });
        CUSTOMBRICK_VARIANT = PropertyEnum.func_177709_a("variant", (Class)CustomBrickVariant.class);
        LIVINGWOOD_VARIANT = PropertyEnum.func_177709_a("variant", (Class)LivingWoodVariant.class);
        ENCHANTER_DIRECTION = PropertyEnum.func_177708_a("facing", (Class)EnumFacing.Axis.class, Predicates.not(Predicates.equalTo((Object)EnumFacing.Axis.Y)));
        DRUM_VARIANT = PropertyEnum.func_177709_a("variant", (Class)DrumVariant.class);
        RAIL_DIRECTION = BlockRailPowered.field_176568_b;
        LUMINIZER_VARIANT = PropertyEnum.func_177709_a("variant", (Class)LuminizerVariant.class);
        LIVINGROCK_VARIANT = PropertyEnum.func_177709_a("variant", (Class)LivingRockVariant.class);
        DOUBLEFLOWER_VARIANT_1 = PropertyEnum.func_177708_a("df_variant", (Class)EnumDyeColor.class, (Predicate)new Predicate<EnumDyeColor>() {
            public boolean apply(final EnumDyeColor input) {
                return input.ordinal() >= 0 && input.ordinal() <= 7;
            }
        });
        DOUBLEFLOWER_VARIANT_2 = PropertyEnum.func_177708_a("df_variant", (Class)EnumDyeColor.class, (Predicate)new Predicate<EnumDyeColor>() {
            public boolean apply(final EnumDyeColor input) {
                return input.ordinal() >= 8 && input.ordinal() <= 15;
            }
        });
        CRATE_VARIANT = PropertyEnum.func_177709_a("variant", (Class)CrateVariant.class);
        CRATE_PATTERN = PropertyEnum.func_177709_a("pattern", (Class)CratePattern.class);
        PAVEMENT_COLOR = PropertyEnum.func_177708_a("color", (Class)EnumDyeColor.class, (Predicate)new Predicate<EnumDyeColor>() {
            public boolean apply(final EnumDyeColor color) {
                return color == EnumDyeColor.WHITE || color == EnumDyeColor.BLACK || color == EnumDyeColor.BLUE || color == EnumDyeColor.RED || color == EnumDyeColor.YELLOW || color == EnumDyeColor.GREEN;
            }
        });
        PLATFORM_VARIANT = PropertyEnum.func_177709_a("variant", (Class)PlatformVariant.class);
        POOL_VARIANT = PropertyEnum.func_177709_a("variant", (Class)PoolVariant.class);
        HAS_LENS = PropertyBool.func_177716_a("has_lens");
        PYLON_VARIANT = PropertyEnum.func_177709_a("variant", (Class)PylonVariant.class);
        SPREADER_VARIANT = PropertyEnum.func_177709_a("variant", (Class)SpreaderVariant.class);
        STORAGE_VARIANT = PropertyEnum.func_177709_a("variant", (Class)StorageVariant.class);
    }
}
