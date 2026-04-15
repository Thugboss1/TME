// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.init;

import net.minecraft.item.Item;
import net.minecraft.potion.PotionUtils;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.init.PotionTypes;
import net.minecraft.potion.PotionType;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidStack;
import cofh.core.render.IModelRegister;
import cofh.thermalfoundation.ThermalFoundation;
import cofh.thermalfoundation.fluid.BlockFluidMana;
import cofh.thermalfoundation.fluid.BlockFluidPetrotheum;
import cofh.thermalfoundation.fluid.BlockFluidAerotheum;
import cofh.thermalfoundation.fluid.BlockFluidCryotheum;
import cofh.thermalfoundation.fluid.BlockFluidPyrotheum;
import cofh.thermalfoundation.fluid.BlockFluidEnder;
import cofh.thermalfoundation.fluid.BlockFluidGlowstone;
import cofh.thermalfoundation.fluid.BlockFluidRedstone;
import cofh.thermalfoundation.fluid.BlockFluidCrudeOil;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.thermalfoundation.fluid.FluidPotion;
import net.minecraft.item.EnumRarity;
import cofh.core.fluid.FluidCore;
import java.util.Iterator;
import cofh.core.fluid.BlockFluidCore;
import net.minecraftforge.fluids.Fluid;
import cofh.core.util.core.IInitializer;
import java.util.ArrayList;

public class TFFluids
{
    public static final TFFluids INSTANCE;
    private static ArrayList<IInitializer> initList;
    public static Fluid fluidSteam;
    public static Fluid fluidCreosote;
    public static Fluid fluidCoal;
    public static Fluid fluidCrudeOil;
    public static Fluid fluidRefinedOil;
    public static Fluid fluidFuel;
    public static Fluid fluidSap;
    public static Fluid fluidSyrup;
    public static Fluid fluidResin;
    public static Fluid fluidTreeOil;
    public static Fluid fluidSeedOil;
    public static Fluid fluidBiocrude;
    public static Fluid fluidBiofuel;
    public static Fluid fluidMushroomStew;
    public static Fluid fluidExperience;
    public static Fluid fluidPotion;
    public static Fluid fluidPotionSplash;
    public static Fluid fluidPotionLingering;
    public static Fluid fluidRedstone;
    public static Fluid fluidGlowstone;
    public static Fluid fluidEnder;
    public static Fluid fluidPyrotheum;
    public static Fluid fluidCryotheum;
    public static Fluid fluidAerotheum;
    public static Fluid fluidPetrotheum;
    public static Fluid fluidMana;
    public static BlockFluidCore blockFluidCrudeOil;
    public static BlockFluidCore blockFluidRedstone;
    public static BlockFluidCore blockFluidGlowstone;
    public static BlockFluidCore blockFluidEnder;
    public static BlockFluidCore blockFluidPyrotheum;
    public static BlockFluidCore blockFluidCryotheum;
    public static BlockFluidCore blockFluidAerotheum;
    public static BlockFluidCore blockFluidPetrotheum;
    public static BlockFluidCore blockFluidMana;
    
    private TFFluids() {
    }
    
    public static void preInit() {
        registerAllFluids();
        registerAllFluidBlocks();
        createBuckets();
        refreshReferences();
        for (final IInitializer init : TFFluids.initList) {
            init.preInit();
        }
    }
    
    public static void registerAllFluids() {
        TFFluids.fluidSteam = new FluidCore("steam", "thermalfoundation").setDensity(-1000).setViscosity(200).setTemperature(750).setGaseous(true);
        TFFluids.fluidCreosote = new FluidCore("creosote", "thermalfoundation").setDensity(1100).setViscosity(2000);
        TFFluids.fluidCoal = new FluidCore("coal", "thermalfoundation").setDensity(900).setViscosity(2000);
        TFFluids.fluidCrudeOil = new FluidCore("crude_oil", "thermalfoundation").setDensity(900).setViscosity(2000);
        TFFluids.fluidRefinedOil = new FluidCore("refined_oil", "thermalfoundation").setDensity(800).setViscosity(1400);
        TFFluids.fluidFuel = new FluidCore("refined_fuel", "thermalfoundation").setDensity(750).setViscosity(800);
        TFFluids.fluidSap = new FluidCore("sap", "thermalfoundation").setDensity(1050).setViscosity(1500);
        TFFluids.fluidSyrup = new FluidCore("syrup", "thermalfoundation").setDensity(1400).setViscosity(2500);
        TFFluids.fluidResin = new FluidCore("resin", "thermalfoundation").setDensity(900).setViscosity(3000);
        TFFluids.fluidTreeOil = new FluidCore("tree_oil", "thermalfoundation").setDensity(900).setViscosity(1200);
        TFFluids.fluidSeedOil = new FluidCore("seed_oil", "thermalfoundation").setDensity(950).setViscosity(1300);
        TFFluids.fluidBiocrude = new FluidCore("biocrude", "thermalfoundation").setDensity(1500).setViscosity(2500);
        TFFluids.fluidBiofuel = new FluidCore("refined_biofuel", "thermalfoundation").setDensity(750).setViscosity(800);
        TFFluids.fluidMushroomStew = new FluidCore("mushroom_stew", "thermalfoundation").setDensity(2000).setViscosity(2000);
        TFFluids.fluidExperience = new FluidCore("experience", "thermalfoundation").setLuminosity(12).setDensity(-200).setViscosity(200).setGaseous(true).setRarity(EnumRarity.UNCOMMON);
        TFFluids.fluidPotion = new FluidPotion("potion", "thermalfoundation", "potion.effect.").setLuminosity(3).setDensity(500).setViscosity(1500).setRarity(EnumRarity.UNCOMMON);
        TFFluids.fluidPotionSplash = new FluidPotion("potion_splash", "thermalfoundation", "splash_potion.effect.").setLuminosity(3).setDensity(500).setViscosity(1500).setRarity(EnumRarity.UNCOMMON);
        TFFluids.fluidPotionLingering = new FluidPotion("potion_lingering", "thermalfoundation", "lingering_potion.effect.").setLuminosity(3).setDensity(500).setViscosity(1500).setRarity(EnumRarity.UNCOMMON);
        TFFluids.fluidRedstone = new FluidCore("redstone", "thermalfoundation").setLuminosity(7).setDensity(1200).setViscosity(1500).setRarity(EnumRarity.UNCOMMON);
        TFFluids.fluidGlowstone = new FluidCore("glowstone", "thermalfoundation").setLuminosity(15).setDensity(-500).setViscosity(100).setGaseous(true).setRarity(EnumRarity.UNCOMMON);
        TFFluids.fluidEnder = new FluidCore("ender", "thermalfoundation").setLuminosity(3).setDensity(4000).setViscosity(2500).setRarity(EnumRarity.UNCOMMON);
        TFFluids.fluidPyrotheum = new FluidCore("pyrotheum", "thermalfoundation").setLuminosity(15).setDensity(2000).setViscosity(1200).setTemperature(4000).setRarity(EnumRarity.RARE);
        TFFluids.fluidCryotheum = new FluidCore("cryotheum", "thermalfoundation").setDensity(4000).setViscosity(4000).setTemperature(50).setRarity(EnumRarity.RARE);
        TFFluids.fluidAerotheum = new FluidCore("aerotheum", "thermalfoundation").setDensity(-800).setViscosity(100).setGaseous(true).setRarity(EnumRarity.RARE);
        TFFluids.fluidPetrotheum = new FluidCore("petrotheum", "thermalfoundation").setDensity(4000).setViscosity(1500).setTemperature(350).setRarity(EnumRarity.RARE);
        TFFluids.fluidMana = new FluidCore("mana", "thermalfoundation").setLuminosity(15).setDensity(600).setViscosity(6000).setTemperature(350).setRarity(EnumRarity.EPIC);
        FluidRegistry.registerFluid(TFFluids.fluidSteam);
        FluidRegistry.registerFluid(TFFluids.fluidCreosote);
        FluidRegistry.registerFluid(TFFluids.fluidCoal);
        FluidRegistry.registerFluid(TFFluids.fluidCrudeOil);
        FluidRegistry.registerFluid(TFFluids.fluidRefinedOil);
        FluidRegistry.registerFluid(TFFluids.fluidFuel);
        FluidRegistry.registerFluid(TFFluids.fluidSap);
        FluidRegistry.registerFluid(TFFluids.fluidSyrup);
        FluidRegistry.registerFluid(TFFluids.fluidResin);
        FluidRegistry.registerFluid(TFFluids.fluidTreeOil);
        FluidRegistry.registerFluid(TFFluids.fluidSeedOil);
        FluidRegistry.registerFluid(TFFluids.fluidBiocrude);
        FluidRegistry.registerFluid(TFFluids.fluidBiofuel);
        FluidRegistry.registerFluid(TFFluids.fluidMushroomStew);
        FluidRegistry.registerFluid(TFFluids.fluidExperience);
        FluidRegistry.registerFluid(TFFluids.fluidPotion);
        FluidRegistry.registerFluid(TFFluids.fluidPotionSplash);
        FluidRegistry.registerFluid(TFFluids.fluidPotionLingering);
        FluidRegistry.registerFluid(TFFluids.fluidRedstone);
        FluidRegistry.registerFluid(TFFluids.fluidGlowstone);
        FluidRegistry.registerFluid(TFFluids.fluidEnder);
        FluidRegistry.registerFluid(TFFluids.fluidPyrotheum);
        FluidRegistry.registerFluid(TFFluids.fluidCryotheum);
        FluidRegistry.registerFluid(TFFluids.fluidAerotheum);
        FluidRegistry.registerFluid(TFFluids.fluidPetrotheum);
        FluidRegistry.registerFluid(TFFluids.fluidMana);
    }
    
    public static void registerAllFluidBlocks() {
        TFFluids.blockFluidCrudeOil = new BlockFluidCrudeOil(TFFluids.fluidCrudeOil);
        TFFluids.blockFluidRedstone = new BlockFluidRedstone(TFFluids.fluidRedstone);
        TFFluids.blockFluidGlowstone = new BlockFluidGlowstone(TFFluids.fluidGlowstone);
        TFFluids.blockFluidEnder = new BlockFluidEnder(TFFluids.fluidEnder);
        TFFluids.blockFluidPyrotheum = (BlockFluidCore)new BlockFluidPyrotheum(TFFluids.fluidPyrotheum);
        TFFluids.blockFluidCryotheum = (BlockFluidCore)new BlockFluidCryotheum(TFFluids.fluidCryotheum);
        TFFluids.blockFluidAerotheum = new BlockFluidAerotheum(TFFluids.fluidAerotheum);
        TFFluids.blockFluidPetrotheum = (BlockFluidCore)new BlockFluidPetrotheum(TFFluids.fluidPetrotheum);
        TFFluids.blockFluidMana = (BlockFluidCore)new BlockFluidMana(TFFluids.fluidMana);
        TFFluids.initList.add((IInitializer)TFFluids.blockFluidCrudeOil);
        TFFluids.initList.add((IInitializer)TFFluids.blockFluidRedstone);
        TFFluids.initList.add((IInitializer)TFFluids.blockFluidGlowstone);
        TFFluids.initList.add((IInitializer)TFFluids.blockFluidEnder);
        TFFluids.initList.add((IInitializer)TFFluids.blockFluidPyrotheum);
        TFFluids.initList.add((IInitializer)TFFluids.blockFluidCryotheum);
        TFFluids.initList.add((IInitializer)TFFluids.blockFluidAerotheum);
        TFFluids.initList.add((IInitializer)TFFluids.blockFluidPetrotheum);
        TFFluids.initList.add((IInitializer)TFFluids.blockFluidMana);
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)TFFluids.blockFluidCrudeOil);
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)TFFluids.blockFluidRedstone);
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)TFFluids.blockFluidGlowstone);
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)TFFluids.blockFluidEnder);
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)TFFluids.blockFluidPyrotheum);
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)TFFluids.blockFluidCryotheum);
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)TFFluids.blockFluidAerotheum);
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)TFFluids.blockFluidPetrotheum);
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)TFFluids.blockFluidMana);
    }
    
    public static void createBuckets() {
        FluidRegistry.addBucketForFluid(TFFluids.fluidSteam);
        FluidRegistry.addBucketForFluid(TFFluids.fluidCreosote);
        FluidRegistry.addBucketForFluid(TFFluids.fluidCoal);
        FluidRegistry.addBucketForFluid(TFFluids.fluidCrudeOil);
        FluidRegistry.addBucketForFluid(TFFluids.fluidRefinedOil);
        FluidRegistry.addBucketForFluid(TFFluids.fluidFuel);
        FluidRegistry.addBucketForFluid(TFFluids.fluidSap);
        FluidRegistry.addBucketForFluid(TFFluids.fluidSyrup);
        FluidRegistry.addBucketForFluid(TFFluids.fluidResin);
        FluidRegistry.addBucketForFluid(TFFluids.fluidTreeOil);
        FluidRegistry.addBucketForFluid(TFFluids.fluidSeedOil);
        FluidRegistry.addBucketForFluid(TFFluids.fluidBiocrude);
        FluidRegistry.addBucketForFluid(TFFluids.fluidBiofuel);
        FluidRegistry.addBucketForFluid(TFFluids.fluidMushroomStew);
        FluidRegistry.addBucketForFluid(TFFluids.fluidExperience);
        FluidRegistry.addBucketForFluid(TFFluids.fluidPotion);
        FluidRegistry.addBucketForFluid(TFFluids.fluidPotionSplash);
        FluidRegistry.addBucketForFluid(TFFluids.fluidPotionLingering);
        FluidRegistry.addBucketForFluid(TFFluids.fluidRedstone);
        FluidRegistry.addBucketForFluid(TFFluids.fluidGlowstone);
        FluidRegistry.addBucketForFluid(TFFluids.fluidEnder);
        FluidRegistry.addBucketForFluid(TFFluids.fluidPyrotheum);
        FluidRegistry.addBucketForFluid(TFFluids.fluidCryotheum);
        FluidRegistry.addBucketForFluid(TFFluids.fluidAerotheum);
        FluidRegistry.addBucketForFluid(TFFluids.fluidPetrotheum);
        FluidRegistry.addBucketForFluid(TFFluids.fluidMana);
    }
    
    public static void refreshReferences() {
        TFFluids.fluidSteam = FluidRegistry.getFluid("steam");
        TFFluids.fluidCreosote = FluidRegistry.getFluid("creosote");
        TFFluids.fluidCoal = FluidRegistry.getFluid("coal");
        TFFluids.fluidCrudeOil = FluidRegistry.getFluid("crude_oil");
        TFFluids.fluidRefinedOil = FluidRegistry.getFluid("refined_oil");
        TFFluids.fluidFuel = FluidRegistry.getFluid("refined_fuel");
        TFFluids.fluidSap = FluidRegistry.getFluid("sap");
        TFFluids.fluidSyrup = FluidRegistry.getFluid("syrup");
        TFFluids.fluidResin = FluidRegistry.getFluid("resin");
        TFFluids.fluidTreeOil = FluidRegistry.getFluid("tree_oil");
        TFFluids.fluidSeedOil = FluidRegistry.getFluid("seed_oil");
        TFFluids.fluidBiofuel = FluidRegistry.getFluid("refined_biofuel");
        TFFluids.fluidMushroomStew = FluidRegistry.getFluid("mushroom_stew");
        TFFluids.fluidExperience = FluidRegistry.getFluid("experience");
        TFFluids.fluidPotion = FluidRegistry.getFluid("potion");
        TFFluids.fluidPotionSplash = FluidRegistry.getFluid("potion_splash");
        TFFluids.fluidPotionLingering = FluidRegistry.getFluid("potion_lingering");
        TFFluids.fluidRedstone = FluidRegistry.getFluid("redstone");
        TFFluids.fluidGlowstone = FluidRegistry.getFluid("glowstone");
        TFFluids.fluidEnder = FluidRegistry.getFluid("ender");
        TFFluids.fluidPyrotheum = FluidRegistry.getFluid("pyrotheum");
        TFFluids.fluidCryotheum = FluidRegistry.getFluid("cryotheum");
        TFFluids.fluidAerotheum = FluidRegistry.getFluid("aerotheum");
        TFFluids.fluidPetrotheum = FluidRegistry.getFluid("petrotheum");
        TFFluids.fluidMana = FluidRegistry.getFluid("mana");
    }
    
    public static boolean isPotion(@Nonnull final FluidStack stack) {
        return stack.getFluid().getName().equals(TFFluids.fluidPotion.getName());
    }
    
    public static boolean isSplashPotion(@Nonnull final FluidStack stack) {
        return stack.getFluid().getName().equals(TFFluids.fluidPotionSplash.getName());
    }
    
    public static boolean isLingeringPotion(@Nonnull final FluidStack stack) {
        return stack.getFluid().getName().equals(TFFluids.fluidPotionLingering.getName());
    }
    
    public static FluidStack getPotion(final int amount, final PotionType type) {
        if (type == null || type == PotionTypes.field_185229_a) {
            return null;
        }
        if (type == PotionTypes.field_185230_b) {
            return new FluidStack(FluidRegistry.WATER, amount);
        }
        return addPotionToFluidStack(new FluidStack(TFFluids.fluidPotion, amount), type);
    }
    
    public static FluidStack getSplashPotion(final int amount, final PotionType type) {
        if (type == null || type == PotionTypes.field_185229_a) {
            return null;
        }
        return addPotionToFluidStack(new FluidStack(TFFluids.fluidPotionSplash, amount), type);
    }
    
    public static FluidStack getLingeringPotion(final int amount, final PotionType type) {
        if (type == null || type == PotionTypes.field_185229_a) {
            return null;
        }
        return addPotionToFluidStack(new FluidStack(TFFluids.fluidPotionLingering, amount), type);
    }
    
    public static FluidStack addPotionToFluidStack(final FluidStack stack, final PotionType type) {
        final ResourceLocation resourcelocation = (ResourceLocation)PotionType.field_185176_a.func_177774_c((Object)type);
        if (resourcelocation == null) {
            return null;
        }
        if (type == PotionTypes.field_185229_a) {
            if (stack.tag != null) {
                stack.tag.func_82580_o("Potion");
                if (stack.tag.func_82582_d()) {
                    stack.tag = null;
                }
            }
        }
        else {
            if (stack.tag == null) {
                stack.tag = new NBTTagCompound();
            }
            stack.tag.func_74778_a("Potion", resourcelocation.toString());
        }
        return stack;
    }
    
    public static FluidStack getPotionFluid(final int amount, final ItemStack stack) {
        final Item item = stack.func_77973_b();
        if (item.equals(Items.field_151068_bn)) {
            return getPotion(amount, PotionUtils.func_185191_c(stack));
        }
        if (item.equals(Items.field_185155_bH)) {
            return getSplashPotion(amount, PotionUtils.func_185191_c(stack));
        }
        if (item.equals(Items.field_185156_bI)) {
            return getLingeringPotion(amount, PotionUtils.func_185191_c(stack));
        }
        return null;
    }
    
    public static FluidStack getXPFluid(final FluidStack stack) {
        if (stack == null) {
            return null;
        }
        if (stack.getFluid().equals(TFFluids.fluidExperience)) {
            return stack;
        }
        final String name = stack.getFluid().getName();
        if (name.equals("essence") || name.equals("xpjuice")) {
            return new FluidStack(TFFluids.fluidExperience, stack.amount);
        }
        return null;
    }
    
    static {
        INSTANCE = new TFFluids();
        TFFluids.initList = new ArrayList<IInitializer>();
    }
}
