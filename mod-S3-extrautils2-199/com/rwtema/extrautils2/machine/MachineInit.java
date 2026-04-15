// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.machine;

import java.util.function.Function;
import com.rwtema.extrautils2.api.machine.MachineSlot;
import com.rwtema.extrautils2.compatibility.XUShapedRecipe;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.block.BlockDoublePlant;
import com.rwtema.extrautils2.items.ItemIngredients;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.block.BlockFlower;
import com.rwtema.extrautils2.items.itemmatching.IMatcherMaker;
import com.rwtema.extrautils2.utils.datastructures.ItemRef;
import net.minecraft.init.Items;
import net.minecraftforge.fluids.FluidStack;
import java.util.Map;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.crafting.FurnaceRecipes;
import java.util.Collection;
import com.rwtema.extrautils2.recipes.SingleInputStackToStackRecipeCached;
import net.minecraft.util.EnumParticleTypes;
import com.rwtema.extrautils2.api.machine.XUMachineCrusher;
import com.rwtema.extrautils2.api.machine.MachineRegistry;
import com.rwtema.extrautils2.api.machine.XUMachineFurnace;
import net.minecraft.potion.Potion;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.world.IBlockAccess;
import com.rwtema.extrautils2.network.XUPacketBase;
import com.rwtema.extrautils2.network.NetworkHandler;
import com.rwtema.extrautils2.particles.PacketParticleSplineCurve;
import com.rwtema.extrautils2.utils.helpers.VecHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.EnumDifficulty;
import javax.annotation.Nonnull;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.api.machine.XUMachineGenerators;
import com.rwtema.extrautils2.api.machine.RecipeBuilder;
import com.rwtema.extrautils2.recipes.GenericMachineRecipe;
import net.minecraftforge.common.MinecraftForge;
import com.rwtema.extrautils2.api.machine.IMachineRecipe;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import java.util.List;
import com.rwtema.extrautils2.api.machine.Machine;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.api.machine.XUMachineEnchanter;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Pattern;
import com.google.common.collect.Sets;
import net.minecraftforge.oredict.OreDictionary;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;
import java.util.HashSet;

public class MachineInit
{
    static HashSet<String> registeredDusts;
    private static MachineSlotItem SLOT_SLIME_SECONDARY;
    
    @SubscribeEvent
    public static void onOreRegister(final OreDictionary.OreRegisterEvent event) {
        final String name = event.getName();
        if (name.startsWith("ingot") || name.startsWith("ore") || name.startsWith("dust")) {
            final Set<String> oreNames = Sets.newHashSet((Object[])OreDictionary.getOreNames());
            for (final String dust : oreNames) {
                if (dust.startsWith("dust")) {
                    if (MachineInit.registeredDusts.contains(dust)) {
                        continue;
                    }
                    final String ore = Pattern.compile("dust", 16).matcher(dust).replaceFirst("ore");
                    final String ingot = Pattern.compile("dust", 16).matcher(dust).replaceFirst("ingot");
                    if (!oreNames.contains(ore) || !oreNames.contains(ingot)) {
                        continue;
                    }
                    addCrusherOreRecipe(ore, dust, 2);
                    addCrusherOreRecipe(ingot, dust, 1);
                    MachineInit.registeredDusts.add(dust);
                }
            }
        }
    }
    
    public static void init() {
        XUMachineEnchanter.INSTANCE = new Machine("extrautils2:enchanter", 100000, 1000, ImmutableList.of((Object)XUMachineEnchanter.INPUT, (Object)XUMachineEnchanter.INPUT_LAPIS), ImmutableList.of(), ImmutableList.of((Object)XUMachineEnchanter.OUTPUT), ImmutableList.of(), "extrautils2:machine/enchanter_off", "extrautils2:machine/enchanter_on", Machine.EnergyMode.USES_ENERGY, 16777215, null, null, null, null) {
            @Override
            public float getSpeed(final World world, final BlockPos pos, final TileMachine tileMachine) {
                float power = 0.0f;
                for (int dx = -1; dx <= 1; ++dx) {
                    for (int dz = -1; dz <= 1; ++dz) {
                        if (dx != 0 || dz != 0) {
                            if (this.isPassable(world, pos.func_177982_a(dz, 0, dx)) && this.isPassable(world, pos.func_177982_a(dz, 1, dx))) {
                                power += ForgeHooks.getEnchantPower(world, pos.func_177982_a(dz * 2, 0, dx * 2));
                                power += ForgeHooks.getEnchantPower(world, pos.func_177982_a(dz * 2, 1, dx * 2));
                                if (dz != 0 && dx != 0) {
                                    power += ForgeHooks.getEnchantPower(world, pos.func_177982_a(dz * 2, 0, dx));
                                    power += ForgeHooks.getEnchantPower(world, pos.func_177982_a(dz * 2, 1, dx));
                                    power += ForgeHooks.getEnchantPower(world, pos.func_177982_a(dz, 0, dx * 2));
                                    power += ForgeHooks.getEnchantPower(world, pos.func_177982_a(dz, 1, dx * 2));
                                }
                                if (power >= 15.0f) {
                                    return 1.0f;
                                }
                            }
                        }
                    }
                }
                if (power < 15.0f) {
                    return 0.0f;
                }
                return 1.0f;
            }
            
            public boolean isPassable(final World world, final BlockPos pos) {
                return !world.func_175665_u(pos);
            }
            
            @Nullable
            @Override
            public String getRunError(final World world, final BlockPos pos, final TileMachine tileMachine, final float speed) {
                if (speed != 0.0f) {
                    return null;
                }
                return Lang.translate("Enchanter requires a full set of nearby bookshelves, or other enchantment boosting blocks");
            }
            
            @Override
            public void randomDisplayTick(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand, final TileMachine tileMachine) {
                for (int i = 0; i < 3; ++i) {
                    Blocks.field_150381_bn.func_180655_c(Blocks.field_150381_bn.func_176223_P(), worldIn, pos, rand);
                }
            }
        };
        XUMachineEnchanter.INSTANCE.recipes_registry.addRecipe(new MechEnchantmentRecipe(6000, (List<ItemStack>)OreDictionary.getOres("gemLapis"), MechEnchantmentRecipe.EnchantType.LOWEST));
        XUMachineEnchanter.INSTANCE.recipes_registry.addRecipe(new MechEnchantmentRecipe(36000, (List<ItemStack>)OreDictionary.getOres("netherStar"), MechEnchantmentRecipe.EnchantType.HIGHEST));
        MinecraftForge.EVENT_BUS.register((Object)MachineInit.class);
        RecipeBuilder.Builder.builder = (Function<Machine, RecipeBuilder>)GenericMachineRecipe.Builder::new;
        XUMachineGenerators.FURNACE_GENERATOR = new Machine("extrautils2:generator", 10000, 1000, (List<MachineSlotItem>)ImmutableList.of((Object)XUMachineGenerators.INPUT_ITEM), (List<MachineSlotFluid>)ImmutableList.of(), (List<MachineSlotItem>)ImmutableList.of(), (List<MachineSlotFluid>)ImmutableList.of(), "extrautils2:machine/generator_off", "extrautils2:machine/generator_on", Machine.EnergyMode.GENERATES_ENERGY, 16777215, null, null, null, null);
        XUMachineGenerators.SURVIVALIST_GENERATOR = new Machine("extrautils2:generator_survival", 10000, 1000, (List<MachineSlotItem>)ImmutableList.of((Object)XUMachineGenerators.INPUT_ITEM), (List<MachineSlotFluid>)ImmutableList.of(), (List<MachineSlotItem>)ImmutableList.of(), (List<MachineSlotFluid>)ImmutableList.of(), "extrautils2:machine/generator_off", "extrautils2:machine/generator_on", Machine.EnergyMode.GENERATES_ENERGY, 16777215, "minecraft:blocks/furnace_top", "minecraft:blocks/furnace_side", "minecraft:blocks/furnace_top", null);
        XUMachineGenerators.CULINARY_GENERATOR = new Machine("extrautils2:generator_culinary", 100000, 8000, (List<MachineSlotItem>)ImmutableList.of((Object)XUMachineGenerators.INPUT_ITEM), (List<MachineSlotFluid>)ImmutableList.of(), (List<MachineSlotItem>)ImmutableList.of(), (List<MachineSlotFluid>)ImmutableList.of(), "extrautils2:machine/generator_off", "extrautils2:machine/generator_on", Machine.EnergyMode.GENERATES_ENERGY, 16777215, "extrautils2:machine/machine_base_white", "extrautils2:machine/machine_base_white_side", "extrautils2:machine/machine_base_white_bottom", "extrautils2:machine/generator/generator_culinary");
        XUMachineGenerators.POTION_GENERATOR = new Machine("extrautils2:generator_potion", 100000, 1000, (List<MachineSlotItem>)ImmutableList.of((Object)XUMachineGenerators.INPUT_ITEM), (List<MachineSlotFluid>)ImmutableList.of(), (List<MachineSlotItem>)ImmutableList.of(), (List<MachineSlotFluid>)ImmutableList.of(), "extrautils2:machine/generator_off", "extrautils2:machine/generator_on", Machine.EnergyMode.GENERATES_ENERGY, 5509553, "extrautils2:machine/machine_base_white", "extrautils2:machine/machine_base_white_side", "extrautils2:machine/machine_base_white_bottom", "extrautils2:machine/generator/generator_potion");
        XUMachineGenerators.TNT_GENERATOR = new Machine("extrautils2:generator_tnt", 100000, 1000, ImmutableList.of((Object)XUMachineGenerators.INPUT_ITEM), ImmutableList.of(), ImmutableList.of(), ImmutableList.of(), "extrautils2:machine/generator_off", "extrautils2:machine/generator_on", Machine.EnergyMode.GENERATES_ENERGY, 14369818, "extrautils2:machine/machine_base_white", "extrautils2:machine/machine_base_white_side", "extrautils2:machine/machine_base_white_bottom", "extrautils2:machine/generator/generator_tnt") {
            @Override
            public void processingTick(final TileEntity tileMachine, final IMachineRecipe curRecipe, final float processTime, final int n) {
                final World world = tileMachine.func_145831_w();
                final Random rand = world.field_73012_v;
                for (int j = 0; j < n; ++j) {
                    if (rand.nextInt(41) == 0) {
                        final BlockPos pos = tileMachine.func_174877_v();
                        for (int i = 0; i < 10; ++i) {
                            final double v = 1.5;
                            final double x = pos.func_177958_n() + 0.5 + v * rand.nextGaussian();
                            final double y = pos.func_177956_o() + 0.5 + v * rand.nextGaussian();
                            final double z = pos.func_177952_p() + 0.5 + v * rand.nextGaussian();
                            final BlockPos otherPos = new BlockPos(x, y, z);
                            if (i == 9 || !pos.equals((Object)otherPos)) {
                                final IBlockState state = world.func_180495_p(otherPos);
                                if (i >= 5 || state.func_177230_c().func_149638_a((Entity)null) == 0.0f) {
                                    world.func_72885_a((Entity)null, x, y, z, 2.0f, false, false);
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        };
        XUMachineGenerators.LAVA_GENERATOR = new Machine("extrautils2:generator_lava", 100000, 1000, (List<MachineSlotItem>)ImmutableList.of(), (List<MachineSlotFluid>)ImmutableList.of((Object)XUMachineGenerators.INPUT_FLUID), (List<MachineSlotItem>)ImmutableList.of(), (List<MachineSlotFluid>)ImmutableList.of(), "extrautils2:machine/generator_off", "extrautils2:machine/generator_on", Machine.EnergyMode.GENERATES_ENERGY, 10032418, "extrautils2:machine/machine_base_white", "extrautils2:machine/machine_base_white_side", "extrautils2:machine/machine_base_white_bottom", null);
        XUMachineGenerators.PINK_GENERATOR = new Machine("extrautils2:generator_pink", 100000, 100, (List<MachineSlotItem>)ImmutableList.of((Object)XUMachineGenerators.INPUT_ITEM), (List<MachineSlotFluid>)ImmutableList.of(), (List<MachineSlotItem>)ImmutableList.of(), (List<MachineSlotFluid>)ImmutableList.of(), "extrautils2:machine/generator_off", "extrautils2:machine/generator_on", Machine.EnergyMode.GENERATES_ENERGY, 16729424, "extrautils2:machine/machine_base_white", "extrautils2:machine/machine_base_white_side", "extrautils2:machine/machine_base_white_bottom", "extrautils2:machine/generator/generator_pink");
        XUMachineGenerators.NETHERSTAR_GENERATOR = new Machine("extrautils2:generator_netherstar", 400000, 400000, ImmutableList.of((Object)XUMachineGenerators.INPUT_ITEM), ImmutableList.of(), ImmutableList.of(), ImmutableList.of(), "extrautils2:machine/generator_off", "extrautils2:machine/generator_on", Machine.EnergyMode.GENERATES_ENERGY, 16777215, "extrautils2:machine/generator/machine_base_netherstar", "extrautils2:machine/generator/machine_base_netherstar_side", "extrautils2:machine/generator/machine_base_netherstar_bottom", "extrautils2:machine/generator/generator_netherstar") {
            @Override
            public void processingTick(final TileEntity tileMachine, final IMachineRecipe curRecipe, final float processTime, final int n) {
                final World world = tileMachine.func_145831_w();
                final BlockPos pos = tileMachine.func_174877_v();
                for (final EntityLivingBase entity : world.func_72872_a((Class)EntityLivingBase.class, this.getRadius(pos))) {
                    if (!(entity instanceof EntityEndermite)) {
                        entity.func_70690_d(new PotionEffect(MobEffects.field_82731_v, 410, (int)Math.floor(Math.sqrt(5 + n)) - 1));
                    }
                }
            }
            
            @Nonnull
            private AxisAlignedBB getRadius(final BlockPos pos) {
                return new AxisAlignedBB(pos).func_72314_b(5.0, 5.0, 5.0);
            }
            
            @Override
            public void clientTick(final TileEntity tileMachine, final boolean active) {
                if (active) {
                    final BlockPos pos = tileMachine.func_174877_v();
                    final AxisAlignedBB radius = this.getRadius(pos);
                    for (int i = 0; i < 2; ++i) {
                        spawnParticlesNearby(tileMachine.func_145831_w(), radius, 0.1f, 0.1f, 0.1f);
                    }
                }
            }
        };
        XUMachineGenerators.ENDER_GENERATOR = new Machine("extrautils2:generator_ender", 100000, 4000, (List<MachineSlotItem>)ImmutableList.of((Object)XUMachineGenerators.INPUT_ITEM), (List<MachineSlotFluid>)ImmutableList.of(), (List<MachineSlotItem>)ImmutableList.of(), (List<MachineSlotFluid>)ImmutableList.of(), "extrautils2:machine/generator_off", "extrautils2:machine/generator_on", Machine.EnergyMode.GENERATES_ENERGY, 2458740, "extrautils2:machine/machine_base_white", "extrautils2:machine/machine_base_white_side", "extrautils2:machine/machine_base_white_bottom", "extrautils2:machine/generator/generator_ender");
        XUMachineGenerators.REDSTONE_GENERATOR = new Machine("extrautils2:generator_redstone", 100000, 1600, (List<MachineSlotItem>)ImmutableList.of((Object)XUMachineGenerators.INPUT_ITEM), (List<MachineSlotFluid>)ImmutableList.of((Object)XUMachineGenerators.INPUT_FLUID), (List<MachineSlotItem>)ImmutableList.of(), (List<MachineSlotFluid>)ImmutableList.of(), "extrautils2:machine/generator_off", "extrautils2:machine/generator_on", Machine.EnergyMode.GENERATES_ENERGY, 11161091, "extrautils2:machine/machine_base_white", "extrautils2:machine/machine_base_white_side", "extrautils2:machine/machine_base_white_bottom", "extrautils2:machine/generator/generator_redstone");
        XUMachineGenerators.OVERCLOCK_GENERATOR = new Machine("extrautils2:generator_overclock", 1000000, 1000000, ImmutableList.of((Object)XUMachineGenerators.INPUT_ITEM), ImmutableList.of(), ImmutableList.of(), ImmutableList.of(), "extrautils2:machine/generator_off", "extrautils2:machine/generator_on", Machine.EnergyMode.GENERATES_ENERGY, 1773488, "extrautils2:machine/machine_base_white", "extrautils2:machine/machine_base_white_side", "extrautils2:machine/machine_base_white_bottom", "extrautils2:machine/generator/generator_overclock") {
            @Override
            public void processingTick(final TileEntity tileMachine, final IMachineRecipe curRecipe, final float processTime, final int n) {
            }
        };
        XUMachineGenerators.DRAGON_GENERATOR = new Machine("extrautils2:generator_dragonsbreath", 1000000, 8000, ImmutableList.of((Object)XUMachineGenerators.INPUT_ITEM), ImmutableList.of(), ImmutableList.of(), ImmutableList.of(), "extrautils2:machine/generator_off", "extrautils2:machine/generator_on", Machine.EnergyMode.GENERATES_ENERGY, 10975911, "extrautils2:machine/machine_base_white", "extrautils2:machine/machine_base_white_side", "extrautils2:machine/machine_base_white_bottom", null) {
            @Override
            public void processingTick(final TileEntity tileMachine, final IMachineRecipe curRecipe, final float processTime, final int n) {
                final World world = tileMachine.func_145831_w();
                if (world.func_175659_aa() == EnumDifficulty.PEACEFUL) {
                    return;
                }
                if (world.field_73012_v.nextInt(1200) == 0) {
                    final BlockPos pos = tileMachine.func_174877_v();
                    final double x = tileMachine.func_174877_v().func_177958_n() + 0.5 + world.field_73012_v.nextGaussian() * 3.0;
                    final double y = tileMachine.func_174877_v().func_177956_o() + 0.5 + world.field_73012_v.nextGaussian() * 3.0;
                    final double z = tileMachine.func_174877_v().func_177952_p() + 0.5 + world.field_73012_v.nextGaussian() * 3.0;
                    final EntityEndermite entityEndermite = new EntityEndermite(world);
                    entityEndermite.func_70012_b(x, y, z, MathHelper.func_76142_g(world.field_73012_v.nextFloat() * 360.0f), 0.0f);
                    entityEndermite.field_70759_as = entityEndermite.field_70177_z;
                    entityEndermite.field_70761_aq = entityEndermite.field_70177_z;
                    entityEndermite.func_180482_a(world.func_175649_E(new BlockPos((Entity)entityEndermite)), (IEntityLivingData)null);
                    entityEndermite.field_70728_aV = 0;
                    if (entityEndermite.func_70058_J()) {
                        world.func_72838_d((Entity)entityEndermite);
                        entityEndermite.func_70642_aH();
                        NetworkHandler.sendToAllAround(new PacketParticleSplineCurve(new Vec3d((Vec3i)pos).func_72441_c(0.5, 0.5, 0.5), new Vec3d(entityEndermite.field_70165_t, entityEndermite.field_70163_u, entityEndermite.field_70161_v), VecHelper.randUnitVec(world.field_73012_v), VecHelper.randUnitVec(world.field_73012_v), -65281), world.field_73011_w.getDimension(), pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), 32.0);
                    }
                    else {
                        entityEndermite.func_70106_y();
                    }
                }
            }
        };
        XUMachineGenerators.ICE_GENERATOR = new Machine("extrautils2:generator_ice", 100000, 1000, ImmutableList.of((Object)XUMachineGenerators.INPUT_ITEM), ImmutableList.of(), ImmutableList.of(), ImmutableList.of(), "extrautils2:machine/generator_off", "extrautils2:machine/generator/generator_on_ice", Machine.EnergyMode.GENERATES_ENERGY, 5139615, "extrautils2:machine/machine_base_white", "extrautils2:machine/machine_base_white_side", "extrautils2:machine/machine_base_white_bottom", null) {
            @Override
            public void processingTick(final TileEntity tileMachine, final IMachineRecipe curRecipe, final float processTime, final int n) {
                final World world = tileMachine.func_145831_w();
                final BlockPos pos = tileMachine.func_174877_v();
                final BlockPos.MutableBlockPos newPos = new BlockPos.MutableBlockPos();
                final int dist = 9;
                for (int i = 0; i < n; ++i) {
                    if (world.field_73012_v.nextInt(1024) == 0) {
                        for (int i2 = 0; i2 < 40; ++i2) {
                            double d;
                            do {
                                newPos.func_181079_c(pos.func_177958_n() + world.field_73012_v.nextInt(19) - 9, pos.func_177956_o() + world.field_73012_v.nextInt(19) - 9, pos.func_177952_p() + world.field_73012_v.nextInt(19) - 9);
                            } while ((d = newPos.func_177951_i((Vec3i)pos)) > 81.0);
                            final IBlockState blockState = world.func_180495_p((BlockPos)newPos);
                            final Block block = blockState.func_177230_c();
                            if (block.isAir(blockState, (IBlockAccess)world, (BlockPos)newPos)) {
                                if (Blocks.field_150431_aC.func_176196_c(world, (BlockPos)newPos)) {
                                    world.func_175656_a((BlockPos)newPos, Blocks.field_150431_aC.func_176223_P());
                                    break;
                                }
                            }
                            else if (blockState.func_185904_a() == Material.field_151586_h && (block == Blocks.field_150355_j || block == Blocks.field_150358_i)) {
                                if ((int)blockState.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0) {
                                    world.func_175656_a((BlockPos)newPos, Blocks.field_150432_aD.func_176223_P());
                                    break;
                                }
                            }
                            else if (block == Blocks.field_150431_aC) {
                                final int value = (int)blockState.func_177229_b((IProperty)BlockSnow.field_176315_a);
                                if (value < 8 && (9.0 - Math.sqrt(d)) * 1.25 > value) {
                                    world.func_175656_a((BlockPos)newPos, blockState.func_177226_a((IProperty)BlockSnow.field_176315_a, (Comparable)(value + 1)));
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        };
        XUMachineGenerators.DEATH_GENERATOR = new Machine("extrautils2:generator_death", 100000, 1000, ImmutableList.of((Object)XUMachineGenerators.INPUT_ITEM), ImmutableList.of(), ImmutableList.of(), ImmutableList.of(), "extrautils2:machine/generator_off", "extrautils2:machine/generator_on", Machine.EnergyMode.GENERATES_ENERGY, 14208412, "extrautils2:machine/machine_base_white", "extrautils2:machine/machine_base_white_side", "extrautils2:machine/machine_base_white_bottom", "extrautils2:machine/generator/generator_death") {
            @Override
            public void processingTick(final TileEntity tileMachine, final IMachineRecipe curRecipe, final float processTime, final int n) {
                if (!XU2Entries.potionDoom.isActive()) {
                    return;
                }
                final World world = tileMachine.func_145831_w();
                final BlockPos pos = tileMachine.func_174877_v();
                for (final EntityPlayer entity : world.func_72872_a((Class)EntityPlayer.class, this.getRadius(pos))) {
                    final PotionEffect activePotionEffect = entity.func_70660_b((Potion)XU2Entries.potionDoom.value);
                    if (activePotionEffect == null) {
                        entity.func_70690_d(new PotionEffect((Potion)XU2Entries.potionDoom.value, 1200, 0));
                    }
                }
            }
            
            @Nonnull
            private AxisAlignedBB getRadius(final BlockPos pos) {
                return new AxisAlignedBB(pos).func_72314_b(1.0, 1.0, 1.0);
            }
            
            @Override
            public void clientTick(final TileEntity tileMachine, final boolean active) {
                if (active) {
                    final BlockPos pos = tileMachine.func_174877_v();
                    final AxisAlignedBB radius = this.getRadius(pos);
                    for (int i = 0; i < 4; ++i) {
                        spawnParticlesNearby(tileMachine.func_145831_w(), radius, 0.7f, 0.1f, 0.1f);
                    }
                }
            }
        };
        XUMachineGenerators.ENCHANT_GENERATOR = new Machine("extrautils2:generator_enchant", 100000, 1000, (List<MachineSlotItem>)ImmutableList.of((Object)XUMachineGenerators.INPUT_ITEM), (List<MachineSlotFluid>)ImmutableList.of(), (List<MachineSlotItem>)ImmutableList.of(), (List<MachineSlotFluid>)ImmutableList.of(), "extrautils2:machine/generator_off", "extrautils2:machine/generator_on", Machine.EnergyMode.GENERATES_ENERGY, 3944534, "extrautils2:machine/machine_base_white", "extrautils2:machine/machine_base_white_side", "extrautils2:machine/machine_base_white_bottom", "extrautils2:machine/generator/generator_enchant");
        MachineInit.SLOT_SLIME_SECONDARY = new MachineSlotItem("input2");
        XUMachineGenerators.SLIME_GENERATOR = new Machine("extrautils2:generator_slime", 100000, 1000, ImmutableList.of((Object)XUMachineGenerators.INPUT_ITEM, (Object)MachineInit.SLOT_SLIME_SECONDARY), ImmutableList.of(), ImmutableList.of(), ImmutableList.of(), "extrautils2:machine/generator_off", "extrautils2:machine/generator_on", Machine.EnergyMode.GENERATES_ENERGY, 16777215, "extrautils2:machine/generator/machine_base_slime", "extrautils2:machine/generator/machine_base_slime_side", "extrautils2:machine/generator/machine_base_slime_bottom", null) {
            @Override
            public void processingTick(final TileEntity tileMachine, final IMachineRecipe curRecipe, final float processTime, final int n) {
            }
        };
        MachineRegistry.register(XUMachineFurnace.INSTANCE);
        MachineRegistry.register(XUMachineCrusher.INSTANCE);
        MachineRegistry.register(XUMachineEnchanter.INSTANCE);
        MachineRegistry.register(XUMachineGenerators.SURVIVALIST_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.FURNACE_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.CULINARY_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.LAVA_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.REDSTONE_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.ENDER_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.POTION_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.PINK_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.OVERCLOCK_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.TNT_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.NETHERSTAR_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.DRAGON_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.ICE_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.DEATH_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.ENCHANT_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.SLIME_GENERATOR);
    }
    
    private static void spawnParticlesNearby(final World world, final AxisAlignedBB radius, final float r, final float g, final float b) {
        world.func_175688_a(EnumParticleTypes.SPELL_MOB, radius.field_72340_a + (radius.field_72336_d - radius.field_72340_a) * world.field_73012_v.nextFloat(), radius.field_72338_b + (radius.field_72337_e - radius.field_72338_b) * world.field_73012_v.nextFloat(), radius.field_72339_c + (radius.field_72334_f - radius.field_72339_c) * world.field_73012_v.nextFloat(), (double)r, (double)g, (double)b, new int[0]);
    }
    
    public static void addMachineRecipes() {
        XUMachineFurnace.INSTANCE.recipes_registry.addRecipe(new SingleInputStackToStackRecipeCached(XUMachineFurnace.INPUT, XUMachineFurnace.OUTPUT) {
            @Nonnull
            @Override
            public Collection<ItemStack> getInputValues() {
                return FurnaceRecipes.func_77602_a().func_77599_b().keySet();
            }
            
            @Override
            public ItemStack getResult(@Nonnull final ItemStack stack) {
                return FurnaceRecipes.func_77602_a().func_151395_a(stack);
            }
            
            @Nullable
            @Override
            public ItemStack getContainer(final ItemStack stack) {
                return StackHelper.empty();
            }
            
            @Override
            public int getEnergyOutput(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
                return 2000;
            }
            
            @Override
            public int getProcessingTime(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
                return 100;
            }
        });
        XUMachineGenerators.FURNACE_GENERATOR.recipes_registry.addRecipe(new FurnaceRecipe() {
            @Override
            protected float getEnergyRate(@Nonnull final ItemStack itemStack) {
                return 40.0f;
            }
        });
        XUMachineGenerators.SURVIVALIST_GENERATOR.recipes_registry.addRecipe(new FurnaceRecipe() {
            @Override
            protected float getEnergyRate(@Nonnull final ItemStack itemStack) {
                return 5.0f;
            }
            
            @Override
            public int getEnergyOutput(@Nonnull final ItemStack itemStack) {
                return super.getEnergyOutput(itemStack) * 5;
            }
        });
        XUMachineGenerators.OVERCLOCK_GENERATOR.recipes_registry.addRecipe(new FurnaceRecipe() {
            @Override
            protected float getEnergyRate(@Nonnull final ItemStack itemStack) {
                return 4000.0f;
            }
            
            @Override
            public int getEnergyOutput(@Nonnull final ItemStack itemStack) {
                return super.getEnergyOutput(itemStack) / 10;
            }
        });
        XUMachineGenerators.NETHERSTAR_GENERATOR.recipes_registry.addRecipe(new EnergyBaseRecipe.EnergyBaseItem(ItemRef.wrap(Items.field_151156_bN), 9600000, 4000));
        XUMachineGenerators.ENDER_GENERATOR.recipes_registry.addRecipe(new EnergyBaseRecipe.EnergyBaseItem(ItemRef.wrap(Items.field_151079_bi), 64000, 40));
        XUMachineGenerators.ENDER_GENERATOR.recipes_registry.addRecipe(new EnergyBaseRecipe.EnergyBaseItem(ItemRef.wrap(Items.field_151061_bv), 256000, 80));
        XUMachineGenerators.TNT_GENERATOR.recipes_registry.addRecipe(new EnergyBaseRecipe.EnergyBaseItem(ItemRef.wrap(Blocks.field_150335_W), 512000, 160));
        XUMachineGenerators.TNT_GENERATOR.recipes_registry.addRecipe(new EnergyBaseRecipe.EnergyBaseItem(ItemRef.wrap(Items.field_151016_H), 64000, 160));
        XUMachineGenerators.PINK_GENERATOR.recipes_registry.addRecipe(new PinkRecipe());
        XUMachineGenerators.PINK_GENERATOR.recipes_registry.addRecipe(new EnergyBaseRecipe.EnergyBaseItem(ItemRef.wrap(new ItemStack((Block)Blocks.field_150328_O, 1, BlockFlower.EnumFlowerType.PINK_TULIP.func_176968_b())), 400, 40));
        XUMachineGenerators.DRAGON_GENERATOR.recipes_registry.addRecipe(new EnergyBaseRecipe.EnergyBaseItem(ItemRef.wrap(Items.field_185157_bK), 480000, 40));
        XUMachineGenerators.ICE_GENERATOR.recipes_registry.addRecipe(new EnergyBaseRecipe.EnergyBaseItem(ItemRef.wrap(Blocks.field_150432_aD), 1600, 40));
        XUMachineGenerators.ICE_GENERATOR.recipes_registry.addRecipe(new EnergyBaseRecipe.EnergyBaseItem(ItemRef.wrap(Blocks.field_150403_cj), 1600, 40));
        XUMachineGenerators.ICE_GENERATOR.recipes_registry.addRecipe(new EnergyBaseRecipe.EnergyBaseItem(ItemRef.wrap(Items.field_151126_ay), 200, 40));
        XUMachineGenerators.ICE_GENERATOR.recipes_registry.addRecipe(new EnergyBaseRecipe.EnergyBaseItem(ItemRef.wrap(Blocks.field_150433_aE), 800, 40));
        XUMachineGenerators.ICE_GENERATOR.recipes_registry.addRecipe(new EnergyBaseRecipe.EnergyBaseItem(ItemRef.wrap(Blocks.field_150431_aC), 100, 40));
        XUMachineGenerators.DEATH_GENERATOR.recipes_registry.addRecipe(new EnergyBaseRecipe.EnergyBaseItem(ItemRef.wrap(Items.field_151103_aS), 16000));
        XUMachineGenerators.DEATH_GENERATOR.recipes_registry.addRecipe(new EnergyBaseRecipe.EnergyBaseItem(ItemRef.wrap(Blocks.field_189880_di), 48000));
        XUMachineGenerators.DEATH_GENERATOR.recipes_registry.addRecipe(new EnergyBaseRecipe.EnergyBaseItem(ItemRef.wrap(Items.field_151078_bh), 8000));
        XUMachineGenerators.DEATH_GENERATOR.recipes_registry.addRecipe(new EnergyBaseRecipe.EnergyBaseItem(ItemRef.wrap(new ItemStack(Items.field_151144_bL, 1, 1)), 60000));
        XUMachineGenerators.LAVA_GENERATOR.recipes_registry.addRecipe(RecipeBuilder.newbuilder(XUMachineGenerators.LAVA_GENERATOR).setRFRate(5000, 40.0f).setFluidInputFluidStack(XUMachineGenerators.INPUT_FLUID, new FluidStack(FluidRegistry.LAVA, 50)).build());
        XUMachineGenerators.REDSTONE_GENERATOR.recipes_registry.addRecipe(RecipeBuilder.newbuilder(XUMachineGenerators.REDSTONE_GENERATOR).setRFRate(20000, 160.0f).setItemInput(XUMachineGenerators.INPUT_ITEM, "dustRedstone", 1).setFluidInputFluidStack(XUMachineGenerators.INPUT_FLUID, new FluidStack(FluidRegistry.LAVA, 50)).build());
        XUMachineGenerators.SLIME_GENERATOR.recipes_registry.addRecipe(RecipeBuilder.newbuilder(XUMachineGenerators.SLIME_GENERATOR).setRFRate(192000, 400.0f).setItemInput(XUMachineGenerators.INPUT_ITEM, "slimeball", 4).setItemInput(MachineInit.SLOT_SLIME_SECONDARY, new ItemStack(Items.field_151117_aB, 1)).build());
        XUMachineGenerators.POTION_GENERATOR.recipes_registry.addRecipe(new BrewingEnergyRecipe());
        XUMachineGenerators.ENCHANT_GENERATOR.recipes_registry.addRecipe(new DischantEnergyRecipe());
        XUMachineGenerators.CULINARY_GENERATOR.recipes_registry.addRecipe(new FoodEnergyRecipe());
        XUMachineCrusher.addRecipe(new ItemStack(Items.field_151072_bj), new ItemStack(Items.field_151065_br, 2), new ItemStack(Items.field_151065_br, 3), 0.4f);
        XUMachineCrusher.addRecipe(new ItemStack(Items.field_151103_aS), new ItemStack(Items.field_151100_aR, 3, EnumDyeColor.WHITE.func_176767_b()), new ItemStack(Items.field_151100_aR, 3, EnumDyeColor.WHITE.func_176767_b()), 0.5f);
        for (int i = 0; i < 16; ++i) {
            ItemStack outputSecondary;
            if (15 - i != 4) {
                outputSecondary = new ItemStack(Items.field_151100_aR, 1, 15 - i);
            }
            else {
                outputSecondary = ItemIngredients.Type.DYE_POWDER_BLUE.newStack();
            }
            XUMachineCrusher.addRecipe(new ItemStack(Blocks.field_150325_L, 1, i), new ItemStack(Items.field_151007_F, 3), outputSecondary, 0.05f);
            XUMachineCrusher.addRecipe(new ItemStack(Blocks.field_150404_cg, 1, i), new ItemStack(Items.field_151007_F, 2), outputSecondary, 0.05f);
        }
        XUMachineCrusher.addRecipe(new ItemStack((Block)Blocks.field_150327_N, 1, BlockFlower.EnumFlowerType.DANDELION.func_176968_b()), new ItemStack(Items.field_151100_aR, 2, EnumDyeColor.YELLOW.func_176767_b()));
        XUMachineCrusher.addRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, BlockFlower.EnumFlowerType.POPPY.func_176968_b()), new ItemStack(Items.field_151100_aR, 2, EnumDyeColor.RED.func_176767_b()));
        XUMachineCrusher.addRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, BlockFlower.EnumFlowerType.BLUE_ORCHID.func_176968_b()), new ItemStack(Items.field_151100_aR, 2, EnumDyeColor.LIGHT_BLUE.func_176767_b()));
        XUMachineCrusher.addRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, BlockFlower.EnumFlowerType.ALLIUM.func_176968_b()), new ItemStack(Items.field_151100_aR, 2, EnumDyeColor.MAGENTA.func_176767_b()));
        XUMachineCrusher.addRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, BlockFlower.EnumFlowerType.HOUSTONIA.func_176968_b()), new ItemStack(Items.field_151100_aR, 2, EnumDyeColor.SILVER.func_176767_b()));
        XUMachineCrusher.addRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, BlockFlower.EnumFlowerType.RED_TULIP.func_176968_b()), new ItemStack(Items.field_151100_aR, 2, EnumDyeColor.RED.func_176767_b()));
        XUMachineCrusher.addRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, BlockFlower.EnumFlowerType.ORANGE_TULIP.func_176968_b()), new ItemStack(Items.field_151100_aR, 2, EnumDyeColor.ORANGE.func_176767_b()));
        XUMachineCrusher.addRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, BlockFlower.EnumFlowerType.WHITE_TULIP.func_176968_b()), new ItemStack(Items.field_151100_aR, 2, EnumDyeColor.SILVER.func_176767_b()));
        XUMachineCrusher.addRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, BlockFlower.EnumFlowerType.PINK_TULIP.func_176968_b()), new ItemStack(Items.field_151100_aR, 2, EnumDyeColor.PINK.func_176767_b()));
        XUMachineCrusher.addRecipe(new ItemStack((Block)Blocks.field_150328_O, 1, BlockFlower.EnumFlowerType.OXEYE_DAISY.func_176968_b()), new ItemStack(Items.field_151100_aR, 2, EnumDyeColor.SILVER.func_176767_b()));
        XUMachineCrusher.addRecipe(new ItemStack((Block)Blocks.field_150398_cm, 1, BlockDoublePlant.EnumPlantType.SUNFLOWER.func_176936_a()), new ItemStack(Items.field_151100_aR, 4, EnumDyeColor.YELLOW.func_176767_b()));
        XUMachineCrusher.addRecipe(new ItemStack((Block)Blocks.field_150398_cm, 1, BlockDoublePlant.EnumPlantType.SYRINGA.func_176936_a()), new ItemStack(Items.field_151100_aR, 4, EnumDyeColor.MAGENTA.func_176767_b()));
        XUMachineCrusher.addRecipe(new ItemStack((Block)Blocks.field_150398_cm, 1, BlockDoublePlant.EnumPlantType.ROSE.func_176936_a()), new ItemStack(Items.field_151100_aR, 4, EnumDyeColor.RED.func_176767_b()));
        XUMachineCrusher.addRecipe(new ItemStack((Block)Blocks.field_150398_cm, 1, BlockDoublePlant.EnumPlantType.PAEONIA.func_176936_a()), new ItemStack(Items.field_151100_aR, 4, EnumDyeColor.PINK.func_176767_b()));
        XUMachineCrusher.addRecipe(new ItemStack(Items.field_185164_cV, 1), new ItemStack(Items.field_151100_aR, 2, EnumDyeColor.RED.func_176767_b()));
        final List<Pair<String, String>> pairedOres = (List<Pair<String, String>>)ImmutableList.of((Object)Pair.of((Object)"Iron", (Object)"Gold"), (Object)Pair.of((Object)"Gold", (Object)"Iron"), (Object)Pair.of((Object)"Copper", (Object)"Tin"), (Object)Pair.of((Object)"Tin", (Object)"Copper"), (Object)Pair.of((Object)"Lead", (Object)"Silver"), (Object)Pair.of((Object)"Silver", (Object)"Lead"), (Object)Pair.of((Object)"Nickel", (Object)"Platinum"), (Object)Pair.of((Object)"Platinum", (Object)"Nickel"));
        for (final Pair<String, String> pair : pairedOres) {
            final String s = (String)pair.getLeft();
            addCrusherOreRecipe("ore" + s, "dust" + s, 2, "dust" + (String)pair.getRight(), 1, 0.1f);
            addCrusherOreRecipe("ingot" + s, "dust" + s, 1);
        }
        addCrusherOreRecipe("oreDiamond", "gemDiamond", 1, "gemDiamond", 3, 0.2f);
        addCrusherOreRecipe("oreEmerald", "gemEmerald", 1, "gemEmerald", 3, 0.2f);
        addCrusherOreRecipe("cobblestone", "gravel", 1, "sand", 1, 0.1f);
        addCrusherOreRecipe("gravel", "sand", 1);
        addCrusherOreRecipe("oreLapis", "gemLapis", 8);
        addCrusherOreRecipe("oreRedstone", "dustRedstone", 8);
        addCrusherOreRecipe("oreQuartz", "gemQuartz", 1, "gemQuartz", 3, 0.2f);
        addCrusherOreRecipe("glowstone", "dustGlowstone", 4);
        addCrusherOreRecipe("oreCoal", Items.field_151044_h, 4);
    }
    
    static void addCrusherOreRecipe(@Nonnull final Object oreInput, @Nonnull final Object dustOutput, final int amount) {
        addCrusherOreRecipe(oreInput, dustOutput, amount, null, 0, 0.0f);
    }
    
    static void addCrusherOreRecipe(@Nonnull final Object oreInput, @Nonnull final Object dustOutput, final int amount, @Nullable final Object outputSecondary, final int outputSecondaryAmount, final float outputSecondaryProbability) {
        final RecipeBuilder recipeBuilder = RecipeBuilder.newbuilder(XUMachineCrusher.INSTANCE);
        recipeBuilder.setItemInput(XUMachineCrusher.INPUT, XUShapedRecipe.getRecipeStackList(oreInput), 1);
        recipeBuilder.setItemOutput(XUMachineCrusher.OUTPUT, XUShapedRecipe.getRecipeStackList(dustOutput), amount);
        if (outputSecondary != null && outputSecondaryAmount > 0) {
            recipeBuilder.setItemOutput(XUMachineCrusher.OUTPUT_SECONDARY, XUShapedRecipe.getRecipeStackList(outputSecondary), outputSecondaryAmount);
            recipeBuilder.setProbability(XUMachineCrusher.OUTPUT_SECONDARY, outputSecondaryProbability);
        }
        recipeBuilder.setEnergy(4000);
        recipeBuilder.setProcessingTime(200);
        XUMachineCrusher.INSTANCE.recipes_registry.addRecipe(recipeBuilder.build());
    }
    
    public static void register() {
        MachineRegistry.register(XUMachineFurnace.INSTANCE);
        MachineRegistry.register(XUMachineCrusher.INSTANCE);
        MachineRegistry.register(XUMachineEnchanter.INSTANCE);
        MachineRegistry.register(XUMachineGenerators.SURVIVALIST_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.FURNACE_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.CULINARY_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.LAVA_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.REDSTONE_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.ENDER_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.POTION_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.PINK_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.OVERCLOCK_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.TNT_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.NETHERSTAR_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.DRAGON_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.ICE_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.DEATH_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.ENCHANT_GENERATOR);
        MachineRegistry.register(XUMachineGenerators.SLIME_GENERATOR);
    }
    
    static {
        MachineInit.registeredDusts = Sets.newHashSet((Object[])new String[] { "dustIron", "dustGold", "dustCopper", "dustTin", "dustLead", "dustSilver", "dustNickel", "dustPlatinum" });
    }
}
