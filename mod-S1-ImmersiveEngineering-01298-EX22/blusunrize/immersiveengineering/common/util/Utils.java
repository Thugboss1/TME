// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import net.minecraft.world.WorldType;
import net.minecraft.init.Biomes;
import net.minecraft.world.biome.Biome;
import javax.annotation.Nonnull;
import net.minecraft.inventory.Container;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.conditions.LootConditionManager;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunctionManager;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.LootPool;
import java.lang.reflect.Type;
import net.minecraft.world.storage.loot.RandomValueRange;
import com.google.gson.GsonBuilder;
import com.google.common.base.Optional;
import net.minecraftforge.fluids.FluidTank;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import java.net.URL;
import com.google.gson.JsonParseException;
import net.minecraftforge.common.ForgeHooks;
import java.io.IOException;
import com.google.common.io.Resources;
import com.google.common.base.Charsets;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraft.world.storage.loot.LootTableManager;
import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.function.Consumer;
import com.google.common.collect.ImmutableSet;
import java.util.Map;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraftforge.common.property.IExtendedBlockState;
import java.util.Set;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraftforge.fluids.FluidUtil;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.item.Item;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.IFluidBlock;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemDye;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementManager;
import net.minecraft.advancements.PlayerAdvancements;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.WorldServer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityMob;
import java.util.function.Predicate;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumHandSide;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.EntityLivingBase;
import java.util.function.BiPredicate;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraft.client.resources.I18n;
import net.minecraftforge.fml.common.Loader;
import java.util.Locale;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockShulkerBox;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.material.Material;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.api.DirectionalBlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import java.util.UUID;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.init.Items;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.oredict.OreDictionary;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.item.ItemStack;
import com.google.gson.Gson;
import java.util.HashMap;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.Random;

public class Utils
{
    public static final Random RAND;
    public static final DecimalFormat NUMBERFORMAT_PREFIXED;
    public static String[] dyeNames;
    static long UUIDBase;
    static long UUIDAdd;
    static Method m_getHarvestLevel;
    private static final HashMap<String, String> MODNAME_LOOKUP;
    private static final Gson GSON_INSTANCE;
    
    public static boolean compareToOreName(final ItemStack stack, final String oreName) {
        if (!ApiUtils.isExistingOreName(oreName)) {
            return false;
        }
        final ItemStack comp = copyStackWithAmount(stack, 1);
        final List<ItemStack> s = (List<ItemStack>)OreDictionary.getOres(oreName);
        for (final ItemStack st : s) {
            if (OreDictionary.itemMatches(st, comp, false)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean compareItemNBT(final ItemStack stack1, final ItemStack stack2) {
        if (stack1.func_190926_b() != stack2.func_190926_b()) {
            return false;
        }
        final boolean empty1 = stack1.func_77978_p() == null || stack1.func_77978_p().func_82582_d();
        final boolean empty2 = stack2.func_77978_p() == null || stack2.func_77978_p().func_82582_d();
        return empty1 == empty2 && (empty1 || stack1.func_77978_p().equals((Object)stack2.func_77978_p())) && stack1.areCapsCompatible(stack2);
    }
    
    public static boolean canCombineArrays(final ItemStack[] stacks, final ItemStack[] target) {
        final HashSet<IngredientStack> inputSet = new HashSet<IngredientStack>();
        for (final ItemStack s : stacks) {
            inputSet.add(new IngredientStack(s));
        }
        for (final ItemStack t : target) {
            int size = t.func_190916_E();
            final Iterator<IngredientStack> it = inputSet.iterator();
            while (it.hasNext()) {
                final IngredientStack in = it.next();
                if (in.matchesItemStackIgnoringSize(t)) {
                    final int taken = Math.min(size, in.inputSize);
                    size -= taken;
                    final IngredientStack ingredientStack = in;
                    ingredientStack.inputSize -= taken;
                    if (in.inputSize <= 0) {
                        it.remove();
                    }
                    if (size <= 0) {
                        break;
                    }
                    continue;
                }
            }
            if (size > 0) {
                return false;
            }
        }
        return true;
    }
    
    public static ItemStack copyStackWithAmount(final ItemStack stack, final int amount) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack s2 = stack.func_77946_l();
        s2.func_190920_e(amount);
        return s2;
    }
    
    public static int getDye(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return -1;
        }
        if (stack.func_77973_b().equals(Items.field_151100_aR)) {
            return stack.func_77952_i();
        }
        for (int dye = 0; dye < Utils.dyeNames.length; ++dye) {
            if (compareToOreName(stack, "dye" + Utils.dyeNames[dye])) {
                return dye;
            }
        }
        return -1;
    }
    
    public static boolean isDye(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        if (stack.func_77973_b().equals(Items.field_151100_aR)) {
            return true;
        }
        for (int dye = 0; dye < Utils.dyeNames.length; ++dye) {
            if (compareToOreName(stack, "dye" + Utils.dyeNames[dye])) {
                return true;
            }
        }
        return false;
    }
    
    public static FluidStack copyFluidStackWithAmount(final FluidStack stack, final int amount, final boolean stripPressure) {
        if (stack == null) {
            return null;
        }
        final FluidStack fs = new FluidStack(stack, amount);
        if (stripPressure && fs.tag != null && fs.tag.func_74764_b("pressurized")) {
            fs.tag.func_82580_o("pressurized");
            if (fs.tag.func_82582_d()) {
                fs.tag = null;
            }
        }
        return fs;
    }
    
    public static UUID generateNewUUID() {
        final UUID uuid = new UUID(Utils.UUIDBase, Utils.UUIDAdd);
        ++Utils.UUIDAdd;
        return uuid;
    }
    
    public static BlockPos toCC(final Object object) {
        return ApiUtils.toBlockPos(object);
    }
    
    public static DirectionalBlockPos toDirCC(final Object object, final EnumFacing direction) {
        if (object instanceof BlockPos) {
            return new DirectionalBlockPos((BlockPos)object, direction);
        }
        if (object instanceof TileEntity) {
            return new DirectionalBlockPos(((TileEntity)object).func_174877_v(), direction);
        }
        return null;
    }
    
    public static boolean isBlockAt(final World world, final BlockPos pos, final Block b, final int meta) {
        return blockstateMatches(world.func_180495_p(pos), b, meta);
    }
    
    public static boolean blockstateMatches(final IBlockState state, final Block b, final int meta) {
        return state.func_177230_c().equals(b) && (meta < 0 || meta == 32767 || state.func_177230_c().func_176201_c(state) == meta);
    }
    
    public static boolean isOreBlockAt(final World world, final BlockPos pos, final String oreName) {
        final IBlockState state = world.func_180495_p(pos);
        final ItemStack stack = new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state));
        return compareToOreName(stack, oreName);
    }
    
    public static boolean canFenceConnectTo(final IBlockAccess world, final BlockPos pos, final EnumFacing facing, final Material material) {
        final BlockPos other = pos.func_177972_a(facing);
        final IBlockState state = world.func_180495_p(other);
        final Block block = world.func_180495_p(other).func_177230_c();
        if (block.canBeConnectedTo(world, other, facing.func_176734_d())) {
            return true;
        }
        final BlockFaceShape blockfaceshape = state.func_193401_d(world, other, facing.func_176734_d());
        final boolean flag = blockfaceshape == BlockFaceShape.MIDDLE_POLE && (state.func_185904_a() == material || block instanceof BlockFenceGate);
        return (!isExceptBlockForAttachWithFence(block) && blockfaceshape == BlockFaceShape.SOLID) || flag;
    }
    
    private static boolean isExceptionBlockForAttaching(final Block block) {
        return block instanceof BlockShulkerBox || block instanceof BlockLeaves || block instanceof BlockTrapDoor || block == Blocks.field_150461_bJ || block == Blocks.field_150383_bp || block == Blocks.field_150359_w || block == Blocks.field_150426_aN || block == Blocks.field_150432_aD || block == Blocks.field_180398_cJ || block == Blocks.field_150399_cn;
    }
    
    private static boolean isExceptBlockForAttachWithPiston(final Block block) {
        return isExceptionBlockForAttaching(block) || block == Blocks.field_150331_J || block == Blocks.field_150320_F || block == Blocks.field_150332_K;
    }
    
    private static boolean isExceptBlockForAttachWithFence(final Block block) {
        return isExceptBlockForAttachWithPiston(block) || block == Blocks.field_180401_cv || block == Blocks.field_150440_ba || block == Blocks.field_150423_aK || block == Blocks.field_150428_aP;
    }
    
    public static int generatePlayerInfluencedInt(final int median, final int deviation, final EntityPlayer player, final boolean isBad, final double luckScale) {
        int number = player.func_70681_au().nextInt(deviation);
        if (isBad) {
            number = -number;
        }
        number += (int)(luckScale * player.func_110148_a(SharedMonsterAttributes.field_188792_h).func_111126_e());
        return median + Math.min(number, deviation);
    }
    
    public static double generateLuckInfluencedDouble(final double median, final double deviation, final double luck, final Random rng, final boolean isBad, final double luckScale) {
        double number = rng.nextDouble() * deviation;
        if (isBad) {
            number = -number;
        }
        number += luckScale * luck;
        if (deviation < 0.0) {
            number = Math.max(number, deviation);
        }
        else {
            number = Math.min(number, deviation);
        }
        return median + number;
    }
    
    public static String formatDouble(final double d, final String s) {
        final DecimalFormat df = new DecimalFormat(s);
        return df.format(d);
    }
    
    public static String toScientificNotation(final int value, final String decimalPrecision, final int useKilo) {
        final float formatted = (value >= 1000000000) ? (value / 1.0E9f) : ((value >= 1000000) ? (value / 1000000.0f) : ((value >= useKilo) ? (value / 1000.0f) : ((float)value)));
        final String notation = (value >= 1000000000) ? "G" : ((value >= 1000000) ? "M" : ((value >= useKilo) ? "K" : ""));
        return formatDouble(formatted, "0." + decimalPrecision) + notation;
    }
    
    public static String toCamelCase(final String s) {
        return s.substring(0, 1).toUpperCase(Locale.ENGLISH) + s.substring(1).toLowerCase(Locale.ENGLISH);
    }
    
    public static String getHarvestLevelName(final int lvl) {
        if (Loader.isModLoaded("TConstruct")) {
            try {
                if (Utils.m_getHarvestLevel == null) {
                    final Class clazz = Class.forName("tconstruct.library.util");
                    if (clazz != null) {
                        Utils.m_getHarvestLevel = clazz.getDeclaredMethod("getHarvestLevelName", Integer.TYPE);
                    }
                }
                if (Utils.m_getHarvestLevel != null) {
                    return (String)Utils.m_getHarvestLevel.invoke(null, lvl);
                }
            }
            catch (final Exception ex) {}
        }
        return I18n.func_135052_a("desc.immersiveengineering.info.mininglvl." + Math.max(-1, Math.min(lvl, 6)), new Object[0]);
    }
    
    public static String getModVersion(final String modid) {
        for (final ModContainer container : Loader.instance().getActiveModList()) {
            if (container.getModId().equalsIgnoreCase(modid)) {
                return container.getVersion();
            }
        }
        return "";
    }
    
    public static String getModName(final String modid) {
        if (Utils.MODNAME_LOOKUP.containsKey(modid)) {
            return Utils.MODNAME_LOOKUP.get(modid);
        }
        final ModContainer modContainer = Loader.instance().getIndexedModList().get(modid);
        if (modContainer != null) {
            Utils.MODNAME_LOOKUP.put(modid, modContainer.getName());
            return modContainer.getName();
        }
        return "";
    }
    
    public static <T> int findSequenceInList(final List<T> list, final T[] sequence, final BiPredicate<T, T> predicate) {
        if (list.size() <= 0 || list.size() < sequence.length) {
            return -1;
        }
        for (int i = 0; i < list.size(); ++i) {
            if (predicate.test(sequence[0], list.get(i))) {
                boolean found = true;
                for (int j = 1; j < sequence.length && (found = predicate.test(sequence[j], list.get(i + j))); ++j) {}
                if (found) {
                    return i;
                }
            }
        }
        return -1;
    }
    
    public static boolean tilePositionMatch(final TileEntity tile0, final TileEntity tile1) {
        return tile0.func_174877_v().equals((Object)tile1.func_174877_v());
    }
    
    public static EnumFacing rotateFacingTowardsDir(final EnumFacing f, final EnumFacing dir) {
        if (dir == EnumFacing.NORTH) {
            return f;
        }
        if (dir == EnumFacing.SOUTH && f.func_176740_k() != EnumFacing.Axis.Y) {
            return f.func_176746_e().func_176746_e();
        }
        if (dir == EnumFacing.WEST && f.func_176740_k() != EnumFacing.Axis.Y) {
            return f.func_176735_f();
        }
        if (dir == EnumFacing.EAST && f.func_176740_k() != EnumFacing.Axis.Y) {
            return f.func_176746_e();
        }
        if (dir == EnumFacing.DOWN && f.func_176740_k() != EnumFacing.Axis.Y) {
            return f.func_176732_a(EnumFacing.Axis.X);
        }
        if (dir == EnumFacing.UP && f.func_176740_k() != EnumFacing.Axis.X) {
            return f.func_176732_a(EnumFacing.Axis.X).func_176734_d();
        }
        return f;
    }
    
    public static RayTraceResult getMovingObjectPositionFromPlayer(final World world, final EntityLivingBase living, final boolean bool) {
        final float f = 1.0f;
        final float f2 = living.field_70127_C + (living.field_70125_A - living.field_70127_C) * f;
        final float f3 = living.field_70126_B + (living.field_70177_z - living.field_70126_B) * f;
        final double d0 = living.field_70169_q + (living.field_70165_t - living.field_70169_q) * f;
        final double d2 = living.field_70167_r + (living.field_70163_u - living.field_70167_r) * f + (world.field_72995_K ? (living.func_70047_e() - ((living instanceof EntityPlayer) ? ((EntityPlayer)living).getDefaultEyeHeight() : 0.0f)) : living.func_70047_e());
        final double d3 = living.field_70166_s + (living.field_70161_v - living.field_70166_s) * f;
        final Vec3d vec3 = new Vec3d(d0, d2, d3);
        final float f4 = MathHelper.func_76134_b(-f3 * 0.017453292f - 3.1415927f);
        final float f5 = MathHelper.func_76126_a(-f3 * 0.017453292f - 3.1415927f);
        final float f6 = -MathHelper.func_76134_b(-f2 * 0.017453292f);
        final float f7 = MathHelper.func_76126_a(-f2 * 0.017453292f);
        final float f8 = f5 * f6;
        final float f9 = f4 * f6;
        double d4 = 5.0;
        if (living instanceof EntityPlayerMP) {
            d4 = ((EntityPlayerMP)living).field_71134_c.getBlockReachDistance();
        }
        final Vec3d vec4 = vec3.func_72441_c(f8 * d4, f7 * d4, f9 * d4);
        return world.func_147447_a(vec3, vec4, bool, !bool, false);
    }
    
    public static boolean canBlocksSeeOther(final World world, final BlockPos cc0, final BlockPos cc1, final Vec3d pos0, final Vec3d pos1) {
        final HashSet<BlockPos> inter = rayTrace(pos0, pos1, world);
        for (final BlockPos cc2 : inter) {
            if (!cc2.equals((Object)cc0) && !cc2.equals((Object)cc1)) {
                return false;
            }
        }
        return true;
    }
    
    public static Vec3d getLivingFrontPos(final EntityLivingBase entity, final double offset, final double height, final EnumHandSide hand, final boolean useSteppedYaw, final float partialTicks) {
        final double offsetX = (hand == EnumHandSide.LEFT) ? -0.3125 : ((hand == EnumHandSide.RIGHT) ? 0.3125 : 0.0);
        float yaw = entity.field_70126_B + (entity.field_70177_z - entity.field_70126_B) * partialTicks;
        if (useSteppedYaw) {
            yaw = entity.field_70760_ar + (entity.field_70761_aq - entity.field_70760_ar) * partialTicks;
        }
        final float pitch = entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTicks;
        final float yawCos = MathHelper.func_76134_b(-yaw * 0.017453292f - 3.1415927f);
        final float yawSin = MathHelper.func_76126_a(-yaw * 0.017453292f - 3.1415927f);
        final float pitchCos = -MathHelper.func_76134_b(-pitch * 0.017453292f);
        final float pitchSin = MathHelper.func_76126_a(-pitch * 0.017453292f);
        return new Vec3d(entity.field_70165_t + offsetX * yawCos + offset * pitchCos * yawSin, entity.field_70163_u + offset * pitchSin + height, entity.field_70161_v + offset * pitchCos * yawCos - offsetX * yawSin);
    }
    
    public static List<EntityLivingBase> getTargetsInCone(final World world, final Vec3d start, final Vec3d dir, final float spreadAngle, final float truncationLength) {
        final double length = dir.func_72433_c();
        final Vec3d dirNorm = dir.func_72432_b();
        final double radius = Math.tan(spreadAngle / 2.0f) * length;
        final Vec3d endLow = start.func_178787_e(dir).func_178786_a(radius, radius, radius);
        final Vec3d endHigh = start.func_178787_e(dir).func_72441_c(radius, radius, radius);
        final AxisAlignedBB box = new AxisAlignedBB(minInArray(start.field_72450_a, endLow.field_72450_a, endHigh.field_72450_a), minInArray(start.field_72448_b, endLow.field_72448_b, endHigh.field_72448_b), minInArray(start.field_72449_c, endLow.field_72449_c, endHigh.field_72449_c), maxInArray(start.field_72450_a, endLow.field_72450_a, endHigh.field_72450_a), maxInArray(start.field_72448_b, endLow.field_72448_b, endHigh.field_72448_b), maxInArray(start.field_72449_c, endLow.field_72449_c, endHigh.field_72449_c));
        final List<EntityLivingBase> list = world.func_72872_a((Class)EntityLivingBase.class, box);
        final Iterator<EntityLivingBase> iterator = list.iterator();
        while (iterator.hasNext()) {
            final EntityLivingBase e = iterator.next();
            if (!isPointInCone(start, dirNorm, radius, length, truncationLength, e.func_174791_d().func_178788_d(start))) {
                iterator.remove();
            }
        }
        return list;
    }
    
    public static boolean isPointInConeByAngle(final Vec3d start, final Vec3d normDirection, final double aperture, final double length, final Vec3d relativePoint) {
        return isPointInCone(start, normDirection, Math.tan(aperture / 2.0) * length, length, 0.0f, relativePoint);
    }
    
    public static boolean isPointInCone(final Vec3d start, final Vec3d normDirection, final double radius, final double length, final Vec3d relativePoint) {
        return isPointInCone(start, normDirection, radius, length, 0.0f, relativePoint);
    }
    
    public static boolean isPointInConeByAngle(final Vec3d start, final Vec3d normDirection, final float aperture, final double length, final float truncationLength, final Vec3d relativePoint) {
        return isPointInCone(start, normDirection, Math.tan(aperture / 2.0f) * length, length, truncationLength, relativePoint);
    }
    
    public static boolean isPointInCone(final Vec3d start, final Vec3d normDirection, final double radius, final double length, final float truncationLength, final Vec3d relativePoint) {
        final double projectedDist = relativePoint.func_72430_b(normDirection);
        if (projectedDist < truncationLength || projectedDist > length) {
            return false;
        }
        final double radiusAtDist = projectedDist / length * radius;
        final Vec3d orthVec = relativePoint.func_178788_d(normDirection.func_186678_a(projectedDist));
        return orthVec.func_189985_c() < radiusAtDist * radiusAtDist;
    }
    
    public static boolean isPointInTriangle(final Vec3d tA, final Vec3d tB, final Vec3d tC, final Vec3d point) {
        final Vec3d v0 = tC.func_178788_d(tA);
        final Vec3d v2 = tB.func_178788_d(tA);
        final Vec3d v3 = point.func_178788_d(tA);
        return isPointInTriangle(v0, v2, v3);
    }
    
    private static boolean isPointInTriangle(final Vec3d leg0, final Vec3d leg1, final Vec3d targetVec) {
        final double dot00 = leg0.func_72430_b(leg0);
        final double dot2 = leg0.func_72430_b(leg1);
        final double dot3 = leg0.func_72430_b(targetVec);
        final double dot4 = leg1.func_72430_b(leg1);
        final double dot5 = leg1.func_72430_b(targetVec);
        final double invDenom = 1.0 / (dot00 * dot4 - dot2 * dot2);
        final double u = (dot4 * dot3 - dot2 * dot5) * invDenom;
        final double v = (dot00 * dot5 - dot2 * dot3) * invDenom;
        return u >= 0.0 && v >= 0.0 && u + v < 1.0;
    }
    
    private static Vec3d getVectorForRotation(final float pitch, final float yaw) {
        final float f = MathHelper.func_76134_b(-yaw * 0.017453292f - 3.1415927f);
        final float f2 = MathHelper.func_76126_a(-yaw * 0.017453292f - 3.1415927f);
        final float f3 = -MathHelper.func_76134_b(-pitch * 0.017453292f);
        final float f4 = MathHelper.func_76126_a(-pitch * 0.017453292f);
        return new Vec3d((double)(f2 * f3), (double)f4, (double)(f * f3));
    }
    
    public static void attractEnemies(final EntityLivingBase target, final float radius) {
        attractEnemies(target, radius, null);
    }
    
    public static void attractEnemies(final EntityLivingBase target, final float radius, final Predicate<EntityMob> predicate) {
        final AxisAlignedBB aabb = new AxisAlignedBB(target.field_70165_t - radius, target.field_70163_u - radius, target.field_70161_v - radius, target.field_70165_t + radius, target.field_70163_u + radius, target.field_70161_v + radius);
        final List<EntityMob> list = target.func_130014_f_().func_72872_a((Class)EntityMob.class, aabb);
        for (final EntityMob mob : list) {
            if (predicate == null || predicate.test(mob)) {
                mob.func_70624_b(target);
                mob.func_70625_a((Entity)target, 180.0f, 0.0f);
            }
        }
    }
    
    public static boolean isHammer(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b().getToolClasses(stack).contains("IE_HAMMER");
    }
    
    public static boolean isWirecutter(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b().getToolClasses(stack).contains("IE_WIRECUTTER");
    }
    
    public static boolean canBlockDamageSource(final EntityLivingBase entity, final DamageSource damageSourceIn) {
        if (!damageSourceIn.func_76363_c() && entity.func_184585_cz()) {
            final Vec3d vec3d = damageSourceIn.func_188404_v();
            if (vec3d != null) {
                final Vec3d vec3d2 = entity.func_70676_i(1.0f);
                Vec3d vec3d3 = vec3d.func_72444_a(entity.func_174791_d()).func_72432_b();
                vec3d3 = new Vec3d(vec3d3.field_72450_a, 0.0, vec3d3.field_72449_c);
                return vec3d3.func_72430_b(vec3d2) < 0.0;
            }
        }
        return false;
    }
    
    public static Vec3d getFlowVector(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() instanceof BlockFluidBase) {
            return ((BlockFluidBase)state.func_177230_c()).getFlowVector((IBlockAccess)world, pos);
        }
        if (!(state.func_177230_c() instanceof BlockLiquid)) {
            return new Vec3d(0.0, 0.0, 0.0);
        }
        final BlockLiquid block = (BlockLiquid)state.func_177230_c();
        Vec3d vec3 = new Vec3d(0.0, 0.0, 0.0);
        final Material mat = state.func_185904_a();
        final int i = getEffectiveFlowDecay((IBlockAccess)world, pos, mat);
        for (final EnumFacing enumfacing : EnumFacing.Plane.HORIZONTAL) {
            final BlockPos blockpos = pos.func_177972_a(enumfacing);
            int j = getEffectiveFlowDecay((IBlockAccess)world, blockpos, mat);
            if (j < 0) {
                if (world.func_180495_p(blockpos).func_185904_a().func_76230_c()) {
                    continue;
                }
                j = getEffectiveFlowDecay((IBlockAccess)world, blockpos.func_177977_b(), mat);
                if (j < 0) {
                    continue;
                }
                final int k = j - (i - 8);
                vec3 = vec3.func_72441_c((double)((blockpos.func_177958_n() - pos.func_177958_n()) * k), (double)((blockpos.func_177956_o() - pos.func_177956_o()) * k), (double)((blockpos.func_177952_p() - pos.func_177952_p()) * k));
            }
            else {
                if (j < 0) {
                    continue;
                }
                final int l = j - i;
                vec3 = vec3.func_72441_c((double)((blockpos.func_177958_n() - pos.func_177958_n()) * l), (double)((blockpos.func_177956_o() - pos.func_177956_o()) * l), (double)((blockpos.func_177952_p() - pos.func_177952_p()) * l));
            }
        }
        if ((int)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) >= 8) {
            for (final EnumFacing enumfacing2 : EnumFacing.Plane.HORIZONTAL) {
                final BlockPos blockpos2 = pos.func_177972_a(enumfacing2);
                if (block.func_176212_b((IBlockAccess)world, blockpos2, enumfacing2) || block.func_176212_b((IBlockAccess)world, blockpos2.func_177984_a(), enumfacing2)) {
                    vec3 = vec3.func_72432_b().func_72441_c(0.0, -6.0, 0.0);
                    break;
                }
            }
        }
        return vec3.func_72432_b();
    }
    
    static int getEffectiveFlowDecay(final IBlockAccess world, final BlockPos pos, final Material mat) {
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_185904_a() != mat) {
            return -1;
        }
        int l = state.func_177230_c().func_176201_c(state);
        if (l >= 8) {
            l = 0;
        }
        return l;
    }
    
    public static Vec3d addVectors(final Vec3d vec0, final Vec3d vec1) {
        return vec0.func_72441_c(vec1.field_72450_a, vec1.field_72448_b, vec1.field_72449_c);
    }
    
    public static double minInArray(final double... f) {
        if (f.length < 1) {
            return 0.0;
        }
        double min = f[0];
        for (int i = 1; i < f.length; ++i) {
            min = Math.min(min, f[i]);
        }
        return min;
    }
    
    public static double maxInArray(final double... f) {
        if (f.length < 1) {
            return 0.0;
        }
        double max = f[0];
        for (int i = 1; i < f.length; ++i) {
            max = Math.max(max, f[i]);
        }
        return max;
    }
    
    public static boolean isVecInEntityHead(final EntityLivingBase entity, final Vec3d vec) {
        if (entity.field_70131_O / entity.field_70130_N < 2.0f) {
            return false;
        }
        final double d = vec.field_72448_b - (entity.field_70163_u + entity.func_70047_e());
        return Math.abs(d) < 0.25;
    }
    
    public static void unlockIEAdvancement(final EntityPlayer player, final String name) {
        if (player instanceof EntityPlayerMP) {
            final PlayerAdvancements advancements = ((EntityPlayerMP)player).func_192039_O();
            final AdvancementManager manager = ((WorldServer)player.func_130014_f_()).func_191952_z();
            final Advancement advancement = manager.func_192778_a(new ResourceLocation("immersiveengineering", name));
            if (advancement != null) {
                advancements.func_192750_a(advancement, "code_trigger");
            }
        }
    }
    
    public static NBTTagCompound getRandomFireworkExplosion(final Random rand, final int preType) {
        final NBTTagCompound tag = new NBTTagCompound();
        final NBTTagCompound expl = new NBTTagCompound();
        expl.func_74757_a("Flicker", true);
        expl.func_74757_a("Trail", true);
        final int[] colors = new int[rand.nextInt(8) + 1];
        for (int i = 0; i < colors.length; ++i) {
            int j = rand.nextInt(11) + 1;
            if (j > 2) {
                ++j;
            }
            if (j > 6) {
                j += 2;
            }
            colors[i] = ItemDye.field_150922_c[j];
        }
        expl.func_74783_a("Colors", colors);
        int type = (preType >= 0) ? preType : rand.nextInt(4);
        if (preType < 0 && type == 3) {
            type = 4;
        }
        expl.func_74774_a("Type", (byte)type);
        final NBTTagList list = new NBTTagList();
        list.func_74742_a((NBTBase)expl);
        tag.func_74782_a("Explosions", (NBTBase)list);
        return tag;
    }
    
    public static FluidStack drainFluidBlock(final World world, final BlockPos pos, final boolean doDrain) {
        final Block b = world.func_180495_p(pos).func_177230_c();
        final Fluid f = FluidRegistry.lookupFluidForBlock(b);
        if (f == null) {
            return null;
        }
        if (b instanceof IFluidBlock) {
            if (((IFluidBlock)b).canDrain(world, pos)) {
                return ((IFluidBlock)b).drain(world, pos, doDrain);
            }
            return null;
        }
        else {
            if (b.func_176201_c(world.func_180495_p(pos)) == 0) {
                if (doDrain) {
                    world.func_175698_g(pos);
                }
                return new FluidStack(f, 1000);
            }
            return null;
        }
    }
    
    public static Fluid getRelatedFluid(final World w, final BlockPos pos) {
        final Block b = w.func_180495_p(pos).func_177230_c();
        return FluidRegistry.lookupFluidForBlock(b);
    }
    
    public static boolean placeFluidBlock(final World world, final BlockPos pos, final FluidStack fluid) {
        if (fluid == null || fluid.getFluid() == null) {
            return false;
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block b = state.func_177230_c();
        Block fluidBlock = fluid.getFluid().getBlock();
        if (Blocks.field_150355_j.equals(fluidBlock)) {
            fluidBlock = (Block)Blocks.field_150358_i;
        }
        else if (Blocks.field_150353_l.equals(fluidBlock)) {
            fluidBlock = (Block)Blocks.field_150356_k;
        }
        final boolean canPlace = b == null || b.isAir(state, (IBlockAccess)world, pos) || b.func_176200_f((IBlockAccess)world, pos);
        if (fluidBlock != null && canPlace && fluid.amount >= 1000) {
            boolean placed = false;
            if (world.field_73011_w.func_177500_n() && fluid.getFluid().doesVaporize(fluid)) {
                fluid.getFluid().vaporize((EntityPlayer)null, world, pos, fluid);
                placed = true;
            }
            else if (fluidBlock instanceof BlockFluidBase) {
                final BlockFluidBase blockFluid = (BlockFluidBase)fluidBlock;
                placed = world.func_175656_a(pos, fluidBlock.func_176203_a(blockFluid.getMaxRenderHeightMeta()));
            }
            else {
                placed = world.func_175656_a(pos, fluidBlock.func_176223_P());
            }
            if (placed) {
                fluid.amount -= 1000;
            }
            return placed;
        }
        return false;
    }
    
    public static IBlockState getStateFromItemStack(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        final Block block = getBlockFromItem(stack.func_77973_b());
        if (block != null) {
            return block.func_176203_a(stack.func_77952_i());
        }
        return null;
    }
    
    public static Block getBlockFromItem(final Item item) {
        if (item == Items.field_151066_bu) {
            return (Block)Blocks.field_150383_bp;
        }
        return Block.func_149634_a(item);
    }
    
    public static boolean canInsertStackIntoInventory(final TileEntity inventory, final ItemStack stack, final EnumFacing side) {
        if (!stack.func_190926_b() && inventory != null && inventory.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side)) {
            final IItemHandler handler = (IItemHandler)inventory.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side);
            final ItemStack temp = ItemHandlerHelper.insertItem(handler, stack.func_77946_l(), true);
            return temp.func_190926_b() || temp.func_190916_E() < stack.func_190916_E();
        }
        return false;
    }
    
    public static ItemStack insertStackIntoInventory(final TileEntity inventory, final ItemStack stack, final EnumFacing side) {
        if (!stack.func_190926_b() && inventory != null && inventory.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side)) {
            final IItemHandler handler = (IItemHandler)inventory.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side);
            final ItemStack temp = ItemHandlerHelper.insertItem(handler, stack.func_77946_l(), true);
            if (temp.func_190926_b() || temp.func_190916_E() < stack.func_190916_E()) {
                return ItemHandlerHelper.insertItem(handler, stack, false);
            }
        }
        return stack;
    }
    
    public static ItemStack insertStackIntoInventory(final TileEntity inventory, final ItemStack stack, final EnumFacing side, final boolean simulate) {
        if (inventory != null && !stack.func_190926_b() && inventory.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side)) {
            final IItemHandler handler = (IItemHandler)inventory.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side);
            return ItemHandlerHelper.insertItem(handler, stack.func_77946_l(), simulate);
        }
        return stack;
    }
    
    public static void dropStackAtPos(final World world, final BlockPos pos, final ItemStack stack, final EnumFacing facing) {
        if (!stack.func_190926_b()) {
            final EntityItem ei = new EntityItem(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, stack.func_77946_l());
            ei.field_70181_x = 0.025000000372529;
            if (facing != null) {
                ei.field_70159_w = 0.075f * facing.func_82601_c();
                ei.field_70179_y = 0.075f * facing.func_82599_e();
            }
            world.func_72838_d((Entity)ei);
        }
    }
    
    public static void dropStackAtPos(final World world, final BlockPos pos, final ItemStack stack) {
        dropStackAtPos(world, pos, stack, null);
    }
    
    public static ItemStack addToEmptyInventorySlot(final IInventory inventory, final int slot, final ItemStack stack) {
        if (!inventory.func_94041_b(slot, stack)) {
            return stack;
        }
        final int stackLimit = inventory.func_70297_j_();
        inventory.func_70299_a(slot, copyStackWithAmount(stack, Math.min(stack.func_190916_E(), stackLimit)));
        return (stackLimit >= stack.func_190916_E()) ? ItemStack.field_190927_a : stack.func_77979_a(stack.func_190916_E() - stackLimit);
    }
    
    public static ItemStack addToOccupiedSlot(final IInventory inventory, final int slot, final ItemStack stack, final ItemStack existingStack) {
        final int stackLimit = Math.min(inventory.func_70297_j_(), stack.func_77976_d());
        if (stack.func_190916_E() + existingStack.func_190916_E() > stackLimit) {
            final int stackDiff = stackLimit - existingStack.func_190916_E();
            existingStack.func_190920_e(stackLimit);
            stack.func_190918_g(stackDiff);
            inventory.func_70299_a(slot, existingStack);
            return stack;
        }
        existingStack.func_190917_f(Math.min(stack.func_190916_E(), stackLimit));
        inventory.func_70299_a(slot, existingStack);
        return (stackLimit >= stack.func_190916_E()) ? ItemStack.field_190927_a : stack.func_77979_a(stack.func_190916_E() - stackLimit);
    }
    
    public static ItemStack fillFluidContainer(final IFluidHandler handler, final ItemStack containerIn, final ItemStack containerOut, @Nullable final EntityPlayer player) {
        if (containerIn == null || containerIn.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (containerIn.func_77942_o() && containerIn.func_77978_p().func_82582_d()) {
            containerIn.func_77982_d((NBTTagCompound)null);
        }
        FluidActionResult result = FluidUtil.tryFillContainer(containerIn, handler, Integer.MAX_VALUE, player, false);
        if (result.isSuccess()) {
            final ItemStack full = result.getResult();
            if (containerOut.func_190926_b() || OreDictionary.itemMatches(containerOut, full, true)) {
                if (!containerOut.func_190926_b() && containerOut.func_190916_E() + full.func_190916_E() > containerOut.func_77976_d()) {
                    return ItemStack.field_190927_a;
                }
                result = FluidUtil.tryFillContainer(containerIn, handler, Integer.MAX_VALUE, player, true);
                if (result.isSuccess()) {
                    return result.getResult();
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static ItemStack drainFluidContainer(final IFluidHandler handler, final ItemStack containerIn, final ItemStack containerOut, @Nullable final EntityPlayer player) {
        if (containerIn == null || containerIn.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (containerIn.func_77942_o() && containerIn.func_77978_p().func_82582_d()) {
            containerIn.func_77982_d((NBTTagCompound)null);
        }
        FluidActionResult result = FluidUtil.tryEmptyContainer(containerIn, handler, Integer.MAX_VALUE, player, false);
        if (result.isSuccess()) {
            final ItemStack empty = result.getResult();
            if (containerOut.func_190926_b() || OreDictionary.itemMatches(containerOut, empty, true)) {
                if (!containerOut.func_190926_b() && containerOut.func_190916_E() + empty.func_190916_E() > containerOut.func_77976_d()) {
                    return ItemStack.field_190927_a;
                }
                result = FluidUtil.tryEmptyContainer(containerIn, handler, Integer.MAX_VALUE, player, true);
                if (result.isSuccess()) {
                    return result.getResult();
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static boolean isFluidContainerFull(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        final IFluidHandlerItem handler = FluidUtil.getFluidHandler(stack);
        if (handler == null) {
            return false;
        }
        final IFluidTankProperties[] tankProperties;
        final IFluidTankProperties[] tank = tankProperties = handler.getTankProperties();
        for (final IFluidTankProperties prop : tankProperties) {
            if (prop.getContents() == null || prop.getContents().amount < prop.getCapacity()) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isFluidRelatedItemStack(final ItemStack stack) {
        return !stack.func_190926_b() && stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
    }
    
    public static IRecipe findRecipe(final InventoryCrafting crafting, final World world) {
        return CraftingManager.func_192413_b(crafting, world);
    }
    
    public static NonNullList<ItemStack> createNonNullItemStackListFromArray(final ItemStack[] stacks) {
        final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191197_a(stacks.length, (Object)ItemStack.field_190927_a);
        for (int i = 0; i < stacks.length; ++i) {
            list.set(i, (Object)stacks[i]);
        }
        return list;
    }
    
    public static NonNullList<ItemStack> createNonNullItemStackListFromItemStack(final ItemStack stack) {
        final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191197_a(1, (Object)ItemStack.field_190927_a);
        list.set(0, (Object)stack);
        return list;
    }
    
    public static float[] rotateToFacing(final float[] in, final EnumFacing facing) {
        for (int i = 0; i < in.length; ++i) {
            final int n = i;
            in[n] -= 0.5f;
        }
        final float[] ret = new float[in.length];
        for (int j = 0; j < in.length; j += 3) {
            for (int k = 0; k < 3; ++k) {
                if (k == 0) {
                    ret[j + k] = in[j + 0] * facing.func_82599_e() + in[j + 1] * facing.func_82601_c() + in[j + 2] * facing.func_96559_d();
                }
                else if (k == 1) {
                    ret[j + k] = in[j + 0] * facing.func_82601_c() + in[j + 1] * facing.func_96559_d() + in[j + 2] * facing.func_82599_e();
                }
                else {
                    ret[j + k] = in[j + 0] * facing.func_96559_d() + in[j + 1] * facing.func_82599_e() + in[j + 2] * facing.func_82601_c();
                }
            }
        }
        for (int j = 0; j < in.length; ++j) {
            final float[] array = ret;
            final int n2 = j;
            array[n2] += 0.5;
        }
        return ret;
    }
    
    public static int hashBlockstate(final IBlockState state, final Set<Object> ignoredProperties, final boolean includeExtended) {
        int val = 0;
        final int prime = 31;
        for (final IProperty<?> n : state.func_177227_a()) {
            if (!ignoredProperties.contains(n)) {
                final Object o = state.func_177229_b((IProperty)n);
                val = 31 * val + ((o == null) ? 0 : o.hashCode());
            }
        }
        if (includeExtended && state instanceof IExtendedBlockState) {
            final IExtendedBlockState ext = (IExtendedBlockState)state;
            for (final IUnlistedProperty<?> n2 : ext.getUnlistedNames()) {
                if (!ignoredProperties.contains(n2)) {
                    final Object o2 = ext.getValue((IUnlistedProperty)n2);
                    val = 31 * val + ((o2 == null) ? 0 : o2.hashCode());
                }
            }
        }
        return val;
    }
    
    public static boolean areStatesEqual(final IBlockState state, final IBlockState other, final Set<Object> ignoredProperties, final boolean includeExtended) {
        for (final IProperty<?> i : state.func_177227_a()) {
            if (!other.func_177228_b().containsKey((Object)i)) {
                return false;
            }
            if (ignoredProperties.contains(i)) {
                continue;
            }
            final Object valThis = state.func_177229_b((IProperty)i);
            final Object valOther = other.func_177229_b((IProperty)i);
            if (valThis == null && valOther == null) {
                continue;
            }
            if (valOther == null || !valOther.equals(state.func_177229_b((IProperty)i))) {
                return false;
            }
        }
        if (includeExtended) {
            if (state instanceof IExtendedBlockState ^ other instanceof IExtendedBlockState) {
                return false;
            }
            if (state instanceof IExtendedBlockState) {
                final IExtendedBlockState extState = (IExtendedBlockState)state;
                final IExtendedBlockState extOther = (IExtendedBlockState)other;
                for (final IUnlistedProperty<?> j : extState.getUnlistedNames()) {
                    if (!extOther.getUnlistedProperties().containsKey((Object)j)) {
                        return false;
                    }
                    if (ignoredProperties.contains(j)) {
                        continue;
                    }
                    final Object valThis2 = extState.getValue((IUnlistedProperty)j);
                    final Object valOther2 = extOther.getValue((IUnlistedProperty)j);
                    if (j == IEProperties.CONNECTIONS) {
                        if (!areRenderConnectionsEqual((Set<ImmersiveNetHandler.Connection>)valThis2, (Set<ImmersiveNetHandler.Connection>)valOther2)) {
                            return false;
                        }
                        continue;
                    }
                    else {
                        if (valThis2 == null && valOther2 == null) {
                            continue;
                        }
                        if (valOther2 == null || !valOther2.equals(valThis2)) {
                            return false;
                        }
                        continue;
                    }
                }
            }
        }
        return true;
    }
    
    private static boolean areRenderConnectionsEqual(final Set<ImmersiveNetHandler.Connection> setA, final Set<ImmersiveNetHandler.Connection> setB) {
        if (setA == setB) {
            return true;
        }
        if (setA == null || setB == null) {
            return false;
        }
        final Map<ImmersiveNetHandler.Connection, ImmersiveNetHandler.Connection> aAsMap = new HashMap<ImmersiveNetHandler.Connection, ImmersiveNetHandler.Connection>();
        for (final ImmersiveNetHandler.Connection c : setA) {
            aAsMap.put(c, c);
        }
        for (final ImmersiveNetHandler.Connection inB : setB) {
            if (!aAsMap.containsKey(inB)) {
                return false;
            }
            final ImmersiveNetHandler.Connection inA = aAsMap.remove(inB);
            if (!epsilonEquals(inA.catA, inB.catA) || !epsilonEquals(inA.catOffsetX, inB.catOffsetX) || !epsilonEquals(inA.catOffsetY, inB.catOffsetY)) {
                return false;
            }
        }
        return aAsMap.isEmpty();
    }
    
    private static boolean epsilonEquals(final double a, final double b) {
        return Math.abs(a - b) < 1.0E-5;
    }
    
    public static boolean areArraysEqualIncludingBlockstates(final Object[] a, final Object[] a2) {
        if (a == a2) {
            return true;
        }
        if (a == null || a2 == null) {
            return false;
        }
        final int length = a.length;
        if (a2.length != length) {
            return false;
        }
        for (int i = 0; i < length; ++i) {
            final Object o1 = a[i];
            final Object o2 = a2[i];
            if (!(o1 instanceof IBlockState) || !(o2 instanceof IBlockState)) {
                if (o1 == null) {
                    if (o2 == null) {
                        continue;
                    }
                }
                else if (o1.equals(o2)) {
                    continue;
                }
                return false;
            }
            if (!areStatesEqual((IBlockState)o1, (IBlockState)o2, (Set<Object>)ImmutableSet.of(), false)) {
                return false;
            }
        }
        return true;
    }
    
    public static double getCoeffForMinDistance(final Vec3d point, final Vec3d line, final Vec3d across) {
        if (across.field_72450_a == 0.0 && across.field_72449_c == 0.0) {
            return (point.field_72448_b - line.field_72448_b) / across.field_72448_b;
        }
        final Vec3d delta = point.func_178788_d(line);
        return delta.func_72430_b(across) / across.func_189985_c();
    }
    
    public static boolean isVecInBlock(final Vec3d vec3d, final BlockPos pos, final BlockPos offset) {
        return vec3d.field_72450_a >= pos.func_177958_n() - offset.func_177958_n() && vec3d.field_72450_a <= pos.func_177958_n() - offset.func_177958_n() + 1 && vec3d.field_72448_b >= pos.func_177956_o() - offset.func_177956_o() && vec3d.field_72448_b <= pos.func_177956_o() - offset.func_177956_o() + 1 && vec3d.field_72449_c >= pos.func_177952_p() - offset.func_177952_p() && vec3d.field_72449_c <= pos.func_177952_p() - offset.func_177952_p() + 1;
    }
    
    public static HashSet<BlockPos> rayTrace(final Vec3d start, final Vec3d end, final World world) {
        return rayTrace(start, end, world, p -> {});
    }
    
    public static HashSet<BlockPos> rayTrace(Vec3d start, Vec3d end, final World world, final Consumer<BlockPos> out) {
        final HashSet<BlockPos> ret = new HashSet<BlockPos>();
        final HashSet<BlockPos> checked = new HashSet<BlockPos>();
        if (start.field_72450_a > end.field_72450_a) {
            final Vec3d tmp = start;
            start = end;
            end = tmp;
        }
        double min = start.field_72450_a;
        double dif = end.field_72450_a - min;
        double lengthAdd = Math.ceil(min) - start.field_72450_a;
        Vec3d mov = start.func_178788_d(end);
        if (mov.field_72450_a != 0.0) {
            mov = scalarProd(mov, 1.0 / mov.field_72450_a);
            ray(dif, mov, start, lengthAdd, ret, world, checked, out);
        }
        if (mov.field_72448_b != 0.0) {
            if (start.field_72448_b > end.field_72448_b) {
                final Vec3d tmp2 = start;
                start = end;
                end = tmp2;
            }
            min = start.field_72448_b;
            dif = end.field_72448_b - min;
            lengthAdd = Math.ceil(min) - start.field_72448_b;
            mov = start.func_178788_d(end);
            mov = scalarProd(mov, 1.0 / mov.field_72448_b);
            ray(dif, mov, start, lengthAdd, ret, world, checked, out);
        }
        if (mov.field_72449_c != 0.0) {
            if (start.field_72449_c > end.field_72449_c) {
                final Vec3d tmp2 = start;
                start = end;
                end = tmp2;
            }
            min = start.field_72449_c;
            dif = end.field_72449_c - min;
            lengthAdd = Math.ceil(min) - start.field_72449_c;
            mov = start.func_178788_d(end);
            mov = scalarProd(mov, 1.0 / mov.field_72449_c);
            ray(dif, mov, start, lengthAdd, ret, world, checked, out);
        }
        if (checked.isEmpty()) {
            final BlockPos pos = new BlockPos(start);
            final IBlockState state = world.func_180495_p(pos);
            final Block b = state.func_177230_c();
            if (b.func_176209_a(state, false) && state.func_185910_a(world, pos, start, end) != null) {
                ret.add(pos);
            }
            checked.add(pos);
            out.accept(pos);
        }
        return ret;
    }
    
    private static void ray(final double dif, final Vec3d mov, final Vec3d start, final double lengthAdd, final HashSet<BlockPos> ret, final World world, final HashSet<BlockPos> checked, final Consumer<BlockPos> out) {
        final boolean place = false;
        final double standartOff = 0.0625;
        for (int i = 0; i < dif; ++i) {
            final Vec3d pos = addVectors(start, scalarProd(mov, i + lengthAdd + standartOff));
            final Vec3d posNext = addVectors(start, scalarProd(mov, i + 1 + lengthAdd + standartOff));
            final Vec3d posPrev = addVectors(start, scalarProd(mov, i + lengthAdd - standartOff));
            final Vec3d posVeryPrev = addVectors(start, scalarProd(mov, i - 1 + lengthAdd - standartOff));
            BlockPos blockPos = new BlockPos((int)Math.floor(pos.field_72450_a), (int)Math.floor(pos.field_72448_b), (int)Math.floor(pos.field_72449_c));
            if (!checked.contains(blockPos) && i + lengthAdd + standartOff < dif) {
                final IBlockState state = world.func_180495_p(blockPos);
                final Block b = state.func_177230_c();
                if (b.func_176209_a(state, false) && state.func_185910_a(world, blockPos, pos, posNext) != null) {
                    ret.add(blockPos);
                }
                checked.add(blockPos);
                out.accept(blockPos);
            }
            blockPos = new BlockPos((int)Math.floor(posPrev.field_72450_a), (int)Math.floor(posPrev.field_72448_b), (int)Math.floor(posPrev.field_72449_c));
            if (!checked.contains(blockPos) && i + lengthAdd - standartOff < dif) {
                final IBlockState state = world.func_180495_p(blockPos);
                final Block b = state.func_177230_c();
                if (b.func_176209_a(state, false) && state.func_185910_a(world, blockPos, posVeryPrev, posPrev) != null) {
                    ret.add(blockPos);
                }
                checked.add(blockPos);
                out.accept(blockPos);
            }
        }
    }
    
    public static Vec3d scalarProd(final Vec3d v, final double s) {
        return new Vec3d(v.field_72450_a * s, v.field_72448_b * s, v.field_72449_c * s);
    }
    
    public static BlockPos rayTraceForFirst(final Vec3d start, final Vec3d end, final World w, final Set<BlockPos> ignore) {
        HashSet<BlockPos> trace = rayTrace(start, end, w);
        for (final BlockPos cc : ignore) {
            trace.remove(cc);
        }
        if (start.field_72450_a != end.field_72450_a) {
            trace = findMinOrMax(trace, start.field_72450_a > end.field_72450_a, 0);
        }
        if (start.field_72448_b != end.field_72448_b) {
            trace = findMinOrMax(trace, start.field_72448_b > end.field_72448_b, 0);
        }
        if (start.field_72449_c != end.field_72449_c) {
            trace = findMinOrMax(trace, start.field_72449_c > end.field_72449_c, 0);
        }
        if (trace.size() > 0) {
            final BlockPos ret = trace.iterator().next();
            return ret;
        }
        return null;
    }
    
    public static HashSet<BlockPos> findMinOrMax(final HashSet<BlockPos> in, final boolean max, final int coord) {
        final HashSet<BlockPos> ret = new HashSet<BlockPos>();
        int currMinMax = max ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        for (final BlockPos cc : in) {
            final int curr = (coord == 0) ? cc.func_177958_n() : ((coord == 1) ? cc.func_177956_o() : cc.func_177956_o());
            if (max ^ curr < currMinMax) {
                currMinMax = curr;
            }
        }
        for (final BlockPos cc : in) {
            final int curr = (coord == 0) ? cc.func_177958_n() : ((coord == 1) ? cc.func_177956_o() : cc.func_177952_p());
            if (curr == currMinMax) {
                ret.add(cc);
            }
        }
        return ret;
    }
    
    public static TileEntity getExistingTileEntity(final World world, final BlockPos pos) {
        if (world != null && world.func_175667_e(pos)) {
            return world.func_175625_s(pos);
        }
        return null;
    }
    
    public static NonNullList<ItemStack> readInventory(final NBTTagList nbt, final int size) {
        final NonNullList<ItemStack> inv = (NonNullList<ItemStack>)NonNullList.func_191197_a(size, (Object)ItemStack.field_190927_a);
        for (int max = nbt.func_74745_c(), i = 0; i < max; ++i) {
            final NBTTagCompound itemTag = nbt.func_150305_b(i);
            final int slot = itemTag.func_74771_c("Slot") & 0xFF;
            if (slot >= 0 && slot < size) {
                inv.set(slot, (Object)new ItemStack(itemTag));
            }
        }
        return inv;
    }
    
    public static NBTTagList writeInventory(final ItemStack[] inv) {
        final NBTTagList invList = new NBTTagList();
        for (int i = 0; i < inv.length; ++i) {
            if (!inv[i].func_190926_b()) {
                final NBTTagCompound itemTag = new NBTTagCompound();
                itemTag.func_74774_a("Slot", (byte)i);
                inv[i].func_77955_b(itemTag);
                invList.func_74742_a((NBTBase)itemTag);
            }
        }
        return invList;
    }
    
    public static NBTTagList writeInventory(final Collection<ItemStack> inv) {
        final NBTTagList invList = new NBTTagList();
        byte slot = 0;
        for (final ItemStack s : inv) {
            if (!s.func_190926_b()) {
                final NBTTagCompound itemTag = new NBTTagCompound();
                itemTag.func_74774_a("Slot", slot);
                s.func_77955_b(itemTag);
                invList.func_74742_a((NBTBase)itemTag);
            }
            ++slot;
        }
        return invList;
    }
    
    public static NonNullList<ItemStack> loadItemStacksFromNBT(final NBTBase nbt) {
        final NonNullList<ItemStack> itemStacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        if (nbt instanceof NBTTagCompound) {
            final ItemStack stack = new ItemStack((NBTTagCompound)nbt);
            itemStacks.add((Object)stack);
            return itemStacks;
        }
        if (nbt instanceof NBTTagList) {
            final NBTTagList list = (NBTTagList)nbt;
            return readInventory(list, list.func_74745_c());
        }
        return itemStacks;
    }
    
    public static void modifyInvStackSize(final NonNullList<ItemStack> inv, final int slot, final int amount) {
        if (slot >= 0 && slot < inv.size() && !((ItemStack)inv.get(slot)).func_190926_b()) {
            ((ItemStack)inv.get(slot)).func_190917_f(amount);
            if (((ItemStack)inv.get(slot)).func_190916_E() <= 0) {
                inv.set(slot, (Object)ItemStack.field_190927_a);
            }
        }
    }
    
    public static void shuffleLootItems(final List<ItemStack> stacks, int slotAmount, final Random rand) {
        final List<ItemStack> list = Lists.newArrayList();
        final Iterator<ItemStack> iterator = stacks.iterator();
        while (iterator.hasNext()) {
            final ItemStack itemstack = iterator.next();
            if (itemstack.func_190916_E() <= 0) {
                iterator.remove();
            }
            else {
                if (itemstack.func_190916_E() <= 1) {
                    continue;
                }
                list.add(itemstack);
                iterator.remove();
            }
        }
        slotAmount -= stacks.size();
        while (slotAmount > 0 && list.size() > 0) {
            final ItemStack itemstack2 = list.remove(MathHelper.func_76136_a(rand, 0, list.size() - 1));
            final int i = MathHelper.func_76136_a(rand, 1, itemstack2.func_190916_E() / 2);
            itemstack2.func_190918_g(i);
            final ItemStack itemstack3 = itemstack2.func_77946_l();
            itemstack3.func_190920_e(i);
            if (itemstack2.func_190916_E() > 1 && rand.nextBoolean()) {
                list.add(itemstack2);
            }
            else {
                stacks.add(itemstack2);
            }
            if (itemstack3.func_190916_E() > 1 && rand.nextBoolean()) {
                list.add(itemstack3);
            }
            else {
                stacks.add(itemstack3);
            }
        }
        stacks.addAll(list);
        Collections.shuffle(stacks, rand);
    }
    
    public static LootTable loadBuiltinLootTable(final ResourceLocation resource, final LootTableManager lootTableManager) {
        final URL url = Utils.class.getResource("/assets/" + resource.func_110624_b() + "/loot_tables/" + resource.func_110623_a() + ".json");
        if (url == null) {
            return LootTable.field_186464_a;
        }
        String s;
        try {
            s = Resources.toString(url, Charsets.UTF_8);
        }
        catch (final IOException ioexception) {
            ioexception.printStackTrace();
            return LootTable.field_186464_a;
        }
        try {
            return ForgeHooks.loadLootTable(Utils.GSON_INSTANCE, resource, s, false, lootTableManager);
        }
        catch (final JsonParseException jsonparseexception) {
            jsonparseexception.printStackTrace();
            return LootTable.field_186464_a;
        }
    }
    
    public static int calcRedstoneFromInventory(final IIEInventory inv) {
        if (inv == null) {
            return 0;
        }
        final int max = inv.getComparatedSize();
        int i = 0;
        float f = 0.0f;
        for (int j = 0; j < max; ++j) {
            final ItemStack itemstack = (ItemStack)inv.getInventory().get(j);
            if (!itemstack.func_190926_b()) {
                f += itemstack.func_190916_E() / (float)Math.min(inv.getSlotLimit(j), itemstack.func_77976_d());
                ++i;
            }
        }
        f /= max;
        return MathHelper.func_76141_d(f * 14.0f) + ((i > 0) ? 1 : 0);
    }
    
    public static Map<String, Object> saveStack(final ItemStack stack) {
        final HashMap<String, Object> ret = new HashMap<String, Object>();
        if (!stack.func_190926_b()) {
            ret.put("size", stack.func_190916_E());
            ret.put("name", Item.field_150901_e.func_177774_c((Object)stack.func_77973_b()));
            ret.put("nameUnlocalized", stack.func_77977_a());
            ret.put("label", stack.func_82833_r());
            ret.put("damage", stack.func_77952_i());
            ret.put("maxDamage", stack.func_77958_k());
            ret.put("maxSize", stack.func_77976_d());
            ret.put("hasTag", stack.func_77942_o());
        }
        return ret;
    }
    
    public static Map<String, Object> saveFluidTank(final FluidTank tank) {
        final HashMap<String, Object> ret = new HashMap<String, Object>();
        if (tank != null && tank.getFluid() != null) {
            ret.put("name", tank.getFluid().getFluid().getUnlocalizedName());
            ret.put("amount", tank.getFluidAmount());
            ret.put("capacity", tank.getCapacity());
            ret.put("hasTag", tank.getFluid().tag != null);
        }
        return ret;
    }
    
    public static Map<String, Object> saveFluidStack(final FluidStack tank) {
        final HashMap<String, Object> ret = new HashMap<String, Object>();
        if (tank != null && tank.getFluid() != null) {
            ret.put("name", tank.getFluid().getUnlocalizedName());
            ret.put("amount", tank.amount);
            ret.put("hasTag", tank.tag != null);
        }
        return ret;
    }
    
    public static void stateToNBT(final NBTTagCompound out, final IBlockState state) {
        out.func_74778_a("block", state.func_177230_c().getRegistryName().toString());
        for (final IProperty<?> prop : state.func_177227_a()) {
            saveProp(state, prop, out);
        }
    }
    
    public static IBlockState stateFromNBT(final NBTTagCompound in) {
        final Block b = Block.func_149684_b(in.func_74779_i("block"));
        if (b == null) {
            return Blocks.field_150342_X.func_176223_P();
        }
        IBlockState ret = b.func_176223_P();
        for (final IProperty<?> prop : ret.func_177227_a()) {
            final String name = prop.func_177701_a();
            if (in.func_150297_b(name, 8)) {
                ret = setProp(ret, prop, in.func_74779_i(name));
            }
        }
        return ret;
    }
    
    public static NonNullList<ItemStack> getDrops(final IBlockState state) {
        final IBlockAccess w = getSingleBlockWorldAccess(state);
        final NonNullList<ItemStack> ret = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        state.func_177230_c().getDrops((NonNullList)ret, w, BlockPos.field_177992_a, state, 0);
        return ret;
    }
    
    private static <T extends Comparable<T>> void saveProp(final IBlockState state, final IProperty<T> prop, final NBTTagCompound out) {
        out.func_74778_a(prop.func_177701_a(), prop.func_177702_a(state.func_177229_b((IProperty)prop)));
    }
    
    private static <T extends Comparable<T>> IBlockState setProp(final IBlockState state, final IProperty<T> prop, final String value) {
        final Optional<T> valueParsed = (Optional<T>)prop.func_185929_b(value);
        if (valueParsed.isPresent()) {
            return state.func_177226_a((IProperty)prop, (Comparable)valueParsed.get());
        }
        return state;
    }
    
    public static AxisAlignedBB transformAABB(final AxisAlignedBB original, final EnumFacing facing) {
        double minX = 0.0;
        double minZ = 0.0;
        double maxX = 0.0;
        double maxZ = 0.0;
        final EnumFacing right = facing.func_176746_e();
        switch (facing) {
            case NORTH: {
                minZ = original.field_72339_c;
                maxZ = original.field_72334_f;
                break;
            }
            case SOUTH: {
                minZ = 1.0 - original.field_72339_c;
                maxZ = 1.0 - original.field_72334_f;
                break;
            }
            case WEST: {
                minX = original.field_72339_c;
                maxX = original.field_72334_f;
                break;
            }
            case EAST: {
                minX = 1.0 - original.field_72339_c;
                maxX = 1.0 - original.field_72334_f;
                break;
            }
        }
        switch (right) {
            case EAST: {
                minX = original.field_72340_a;
                maxX = original.field_72336_d;
                break;
            }
            case WEST: {
                minX = 1.0 - original.field_72340_a;
                maxX = 1.0 - original.field_72336_d;
                break;
            }
            case SOUTH: {
                minZ = 1.0 - original.field_72340_a;
                maxZ = 1.0 - original.field_72336_d;
                break;
            }
            case NORTH: {
                minZ = original.field_72340_a;
                maxZ = original.field_72336_d;
                break;
            }
        }
        return new AxisAlignedBB(minX, original.field_72338_b, minZ, maxX, original.field_72337_e, maxZ);
    }
    
    public static IBlockAccess getSingleBlockWorldAccess(final IBlockState state) {
        return (IBlockAccess)new SingleBlockAcess(state);
    }
    
    static {
        RAND = new Random();
        NUMBERFORMAT_PREFIXED = new DecimalFormat("+#;-#");
        Utils.dyeNames = new String[] { "Black", "Red", "Green", "Brown", "Blue", "Purple", "Cyan", "LightGray", "Gray", "Pink", "Lime", "Yellow", "LightBlue", "Magenta", "Orange", "White" };
        Utils.UUIDBase = 109406000905L;
        Utils.UUIDAdd = 1L;
        Utils.m_getHarvestLevel = null;
        MODNAME_LOOKUP = new HashMap<String, String>();
        GSON_INSTANCE = new GsonBuilder().registerTypeAdapter((Type)RandomValueRange.class, (Object)new RandomValueRange.Serializer()).registerTypeAdapter((Type)LootPool.class, (Object)new LootPool.Serializer()).registerTypeAdapter((Type)LootTable.class, (Object)new LootTable.Serializer()).registerTypeHierarchyAdapter((Class)LootEntry.class, (Object)new LootEntry.Serializer()).registerTypeHierarchyAdapter((Class)LootFunction.class, (Object)new LootFunctionManager.Serializer()).registerTypeHierarchyAdapter((Class)LootCondition.class, (Object)new LootConditionManager.Serializer()).registerTypeHierarchyAdapter((Class)LootContext.EntityTarget.class, (Object)new LootContext.EntityTarget.Serializer()).create();
    }
    
    public static class InventoryCraftingFalse extends InventoryCrafting
    {
        private static final Container nullContainer;
        
        public InventoryCraftingFalse(final int w, final int h) {
            super(InventoryCraftingFalse.nullContainer, w, h);
        }
        
        public static InventoryCrafting createFilledCraftingInventory(final int w, final int h, final NonNullList<ItemStack> stacks) {
            final InventoryCrafting invC = new InventoryCraftingFalse(w, h);
            for (int j = 0; j < w * h; ++j) {
                if (!((ItemStack)stacks.get(j)).func_190926_b()) {
                    invC.func_70299_a(j, ((ItemStack)stacks.get(j)).func_77946_l());
                }
            }
            return invC;
        }
        
        static {
            nullContainer = new Container() {
                public void func_75130_a(final IInventory paramIInventory) {
                }
                
                public boolean func_75145_c(@Nonnull final EntityPlayer p_75145_1_) {
                    return false;
                }
            };
        }
    }
    
    private static class SingleBlockAcess implements IBlockAccess
    {
        IBlockState state;
        
        public SingleBlockAcess(final IBlockState state) {
            this.state = state;
        }
        
        @Nullable
        public TileEntity func_175625_s(@Nonnull final BlockPos pos) {
            return null;
        }
        
        public int func_175626_b(@Nonnull final BlockPos pos, final int lightValue) {
            return 0;
        }
        
        @Nonnull
        public IBlockState func_180495_p(@Nonnull final BlockPos pos) {
            return pos.equals((Object)BlockPos.field_177992_a) ? this.state : Blocks.field_150350_a.func_176223_P();
        }
        
        public boolean func_175623_d(@Nonnull final BlockPos pos) {
            return !pos.equals((Object)BlockPos.field_177992_a);
        }
        
        @Nonnull
        public Biome func_180494_b(@Nonnull final BlockPos pos) {
            return Biomes.field_76789_p;
        }
        
        public int func_175627_a(@Nonnull final BlockPos pos, @Nonnull final EnumFacing direction) {
            return 0;
        }
        
        @Nonnull
        public WorldType func_175624_G() {
            return WorldType.field_77137_b;
        }
        
        public boolean isSideSolid(@Nonnull final BlockPos pos, @Nonnull final EnumFacing side, final boolean _default) {
            return pos.equals((Object)BlockPos.field_177992_a) && this.state.isSideSolid((IBlockAccess)this, BlockPos.field_177992_a, side);
        }
    }
}
