// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.blocks;

import binnie.botany.modules.ModuleFlowers;
import forestry.api.core.ForestryAPI;
import net.minecraftforge.common.IPlantable;
import binnie.botany.modules.ModuleGardening;
import binnie.botany.core.BotanyCore;
import java.util.Random;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import binnie.botany.api.IBotanyColored;
import binnie.botany.EnumHelper;
import binnie.core.util.I18N;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.item.ItemStack;
import net.minecraft.block.SoundType;
import binnie.botany.CreativeTabBotany;
import net.minecraft.block.material.Material;
import binnie.botany.api.gardening.EnumSoilType;
import net.minecraft.util.math.AxisAlignedBB;
import binnie.botany.api.gardening.EnumAcidity;
import binnie.botany.api.gardening.EnumMoisture;
import net.minecraft.block.properties.PropertyEnum;
import forestry.api.core.IItemModelRegister;
import binnie.botany.api.gardening.IBlockSoil;
import net.minecraft.block.Block;

public class BlockSoil extends Block implements IBlockSoil, IItemModelRegister
{
    public static final PropertyEnum<EnumMoisture> MOISTURE;
    public static final PropertyEnum<EnumAcidity> ACIDITY;
    public static final AxisAlignedBB SOIL_BLOCK_AABB;
    private final boolean weedKilled;
    private final EnumSoilType type;
    
    public BlockSoil(final EnumSoilType type, final String blockName, final boolean weedKilled) {
        super(Material.field_151578_c);
        this.type = type;
        this.weedKilled = weedKilled;
        this.func_149663_c("botany.soil." + type.func_176610_l());
        this.func_149647_a(CreativeTabBotany.INSTANCE);
        this.setRegistryName(blockName);
        this.func_149675_a(true);
        this.func_149713_g(255);
        this.func_149711_c(0.5f);
        this.func_149672_a(SoundType.field_185849_b);
    }
    
    public static int getMeta(final EnumAcidity acid, final EnumMoisture moisture) {
        return acid.ordinal() * 3 + moisture.ordinal();
    }
    
    public static String getPH(final ItemStack stack, final boolean withColor, final boolean byNeutralNone) {
        int index = stack.func_77952_i() / 3;
        index = ((index < EnumAcidity.values().length) ? index : (EnumAcidity.values().length - 1));
        final EnumAcidity ph = EnumAcidity.values()[index];
        if (byNeutralNone && ph == EnumAcidity.NEUTRAL) {
            return "";
        }
        return TextFormatting.GRAY + I18N.localise("botany.ph") + ": " + EnumHelper.getLocalisedName(ph, withColor);
    }
    
    public static String getMoisture(final ItemStack stack, final boolean withColor, final boolean byNormalNone) {
        final EnumMoisture moisure = EnumMoisture.values()[stack.func_77952_i() % 3];
        if (byNormalNone && moisure == EnumMoisture.NORMAL) {
            return "";
        }
        return TextFormatting.GRAY + I18N.localise("botany.moisture") + ": " + EnumHelper.getLocalisedName(moisure, withColor);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        switch (side) {
            case UP: {
                return true;
            }
            case NORTH:
            case SOUTH:
            case WEST:
            case EAST: {
                final IBlockState iblockstate = blockAccess.func_180495_p(pos.func_177972_a(side));
                final Block block = iblockstate.func_177230_c();
                return !iblockstate.func_185914_p() && block != Blocks.field_150458_ak && block != Blocks.field_185774_da && block != this;
            }
            default: {
                return super.func_176225_a(blockState, blockAccess, pos, side);
            }
        }
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public String func_149739_a() {
        return super.func_149739_a().replaceFirst("tile.", "");
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockSoil.SOIL_BLOCK_AABB;
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return BlockSoil.SOIL_BLOCK_AABB;
    }
    
    public AxisAlignedBB func_180640_a(final IBlockState state, final World worldIn, final BlockPos pos) {
        return BlockSoil.SOIL_BLOCK_AABB;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (int i = 0; i < 9; ++i) {
            list.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (final EnumAcidity acidity : EnumAcidity.values()) {
            for (final EnumMoisture moisture : EnumMoisture.values()) {
                String modelName = "";
                if (acidity != EnumAcidity.NEUTRAL) {
                    modelName += acidity.func_176610_l();
                }
                if (moisture != EnumMoisture.NORMAL) {
                    if (!modelName.isEmpty()) {
                        modelName += "_";
                    }
                    modelName += moisture.func_176610_l();
                }
                if (modelName.isEmpty()) {
                    modelName = "normal";
                }
                String identifier;
                if (this.weedKilled) {
                    identifier = this.type.func_176610_l() + "_no_weed/" + modelName;
                }
                else {
                    identifier = this.type.func_176610_l() + '/' + modelName;
                }
                manager.registerItemModel(item, moisture.ordinal() + acidity.ordinal() * 3, identifier);
            }
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockSoil.MOISTURE, (IProperty)BlockSoil.ACIDITY });
    }
    
    public int func_176201_c(final IBlockState state) {
        return getMeta((EnumAcidity)state.func_177229_b((IProperty)BlockSoil.ACIDITY), (EnumMoisture)state.func_177229_b((IProperty)BlockSoil.MOISTURE));
    }
    
    public IBlockState func_176203_a(final int meta) {
        final EnumMoisture moisture = EnumMoisture.values()[meta % 3];
        final EnumAcidity acidity = EnumAcidity.values()[meta / 3];
        return this.func_176223_P().func_177226_a((IProperty)BlockSoil.MOISTURE, (Comparable)moisture).func_177226_a((IProperty)BlockSoil.ACIDITY, (Comparable)acidity);
    }
    
    public EnumSoilType getType() {
        return this.type;
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public void func_180650_b(final World world, BlockPos pos, final IBlockState state, final Random rand) {
        EnumMoisture moisture = (EnumMoisture)state.func_177229_b((IProperty)BlockSoil.MOISTURE);
        final EnumMoisture desiredMoisture = BotanyCore.getGardening().getNaturalMoisture(world, pos);
        if (desiredMoisture.ordinal() > moisture.ordinal()) {
            moisture = ((moisture == EnumMoisture.DRY) ? EnumMoisture.NORMAL : EnumMoisture.DAMP);
        }
        else if (desiredMoisture.ordinal() < moisture.ordinal()) {
            moisture = ((moisture == EnumMoisture.DAMP) ? EnumMoisture.NORMAL : EnumMoisture.DRY);
        }
        final IBlockState blockState = state.func_177226_a((IProperty)BlockSoil.MOISTURE, (Comparable)moisture);
        if (state != blockState) {
            world.func_180501_a(pos, blockState, 2);
        }
        if (!this.weedKilled) {
            if (rand.nextInt(5 - this.getType(world, pos).ordinal()) != 0) {
                return;
            }
            pos = pos.func_177984_a();
            if (!world.func_175623_d(pos)) {
                return;
            }
            world.func_180501_a(pos, ModuleGardening.plant.func_176203_a(PlantType.WEEDS.ordinal()), 2);
        }
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        super.func_189540_a(state, worldIn, pos, blockIn, fromPos);
        if (worldIn.func_180495_p(pos.func_177984_a()).func_185904_a().func_76220_a()) {
            worldIn.func_175656_a(pos, Blocks.field_150346_d.func_176223_P());
        }
    }
    
    public EnumAcidity getPH(final World world, final BlockPos pos) {
        return (EnumAcidity)world.func_180495_p(pos).func_177229_b((IProperty)BlockSoil.ACIDITY);
    }
    
    public EnumMoisture getMoisture(final World world, final BlockPos pos) {
        return (EnumMoisture)world.func_180495_p(pos).func_177229_b((IProperty)BlockSoil.MOISTURE);
    }
    
    public EnumSoilType getType(final World world, final BlockPos pos) {
        return this.type;
    }
    
    public boolean fertilise(final World world, final BlockPos pos, final EnumSoilType maxLevel) {
        final EnumSoilType type = this.getType(world, pos);
        if (type.ordinal() >= maxLevel.ordinal()) {
            return false;
        }
        final IBlockState old = world.func_180495_p(pos);
        final IBlockState newState = BotanyCore.getGardening().getSoil(maxLevel, this.weedKilled, (EnumMoisture)old.func_177229_b((IProperty)BlockSoil.MOISTURE), (EnumAcidity)old.func_177229_b((IProperty)BlockSoil.ACIDITY));
        return world.func_180501_a(pos, newState, 2);
    }
    
    public boolean degrade(final World world, final BlockPos pos, final EnumSoilType minLevel) {
        final EnumSoilType type = this.getType(world, pos);
        if (type.ordinal() <= minLevel.ordinal()) {
            return false;
        }
        final IBlockState old = world.func_180495_p(pos);
        final IBlockState newState = BotanyCore.getGardening().getSoil(minLevel, this.weedKilled, (EnumMoisture)old.func_177229_b((IProperty)BlockSoil.MOISTURE), (EnumAcidity)old.func_177229_b((IProperty)BlockSoil.ACIDITY));
        return world.func_180501_a(pos, newState, 2);
    }
    
    public boolean setPH(final World world, final BlockPos pos, final EnumAcidity pH) {
        final IBlockState blockState = world.func_180495_p(pos);
        return world.func_175656_a(pos, blockState.func_177226_a((IProperty)BlockSoil.ACIDITY, (Comparable)pH));
    }
    
    public boolean setMoisture(final World world, final BlockPos pos, final EnumMoisture moisture) {
        final IBlockState blockState = world.func_180495_p(pos);
        return world.func_175656_a(pos, blockState.func_177226_a((IProperty)BlockSoil.MOISTURE, (Comparable)moisture));
    }
    
    public void onNeighborChange(final IBlockAccess world, final BlockPos pos, final BlockPos neighbor) {
        super.onNeighborChange(world, pos, neighbor);
        if (world.isSideSolid(pos.func_177984_a(), EnumFacing.DOWN, false)) {
            ((World)world).func_180501_a(pos, Blocks.field_150346_d.func_176223_P(), 2);
        }
    }
    
    public boolean canSustainPlant(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing direction, final IPlantable plantable) {
        final IBlockState plant = plantable.getPlant(world, pos.func_177984_a());
        if (ForestryAPI.moduleManager.isModuleEnabled("botany", "botany.flowers") && plant.func_177230_c() == ModuleFlowers.flower) {
            return true;
        }
        if (plant.func_177230_c() == ModuleGardening.plant) {
            return !this.weedKilled || !BlockPlant.isWeed(world, pos);
        }
        return world instanceof World && Blocks.field_150346_d.canSustainPlant(state, world, pos, direction, plantable);
    }
    
    public boolean resistsWeeds(final World world, final BlockPos pos) {
        return this.weedKilled;
    }
    
    public boolean isWeedKilled() {
        return this.weedKilled;
    }
    
    static {
        MOISTURE = PropertyEnum.func_177709_a("moisture", (Class)EnumMoisture.class);
        ACIDITY = PropertyEnum.func_177709_a("acidity", (Class)EnumAcidity.class);
        SOIL_BLOCK_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.9375, 1.0);
    }
}
