// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.brew;

import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.Potion;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import vazkii.botania.api.brew.Brew;

public class ModBrews
{
    public static Brew speed;
    public static Brew strength;
    public static Brew haste;
    public static Brew healing;
    public static Brew jumpBoost;
    public static Brew regen;
    public static Brew regenWeak;
    public static Brew resistance;
    public static Brew fireResistance;
    public static Brew waterBreathing;
    public static Brew invisibility;
    public static Brew nightVision;
    public static Brew absorption;
    public static Brew allure;
    public static Brew soulCross;
    public static Brew featherfeet;
    public static Brew emptiness;
    public static Brew bloodthirst;
    public static Brew overload;
    public static Brew clear;
    public static Brew warpWard;
    
    public static void init() {
        ModBrews.speed = new BrewMod("speed", 5879807, 4000, new PotionEffect[] { new PotionEffect(MobEffects.field_76424_c, 1800, 1) });
        ModBrews.strength = new BrewMod("strength", 15613759, 4000, new PotionEffect[] { new PotionEffect(MobEffects.field_76420_g, 1800, 1) });
        ModBrews.haste = new BrewMod("haste", 16032818, 4000, new PotionEffect[] { new PotionEffect(MobEffects.field_76422_e, 1800, 1) });
        ModBrews.healing = new BrewMod("healing", 16735948, 6000, new PotionEffect[] { new PotionEffect(MobEffects.field_76432_h, 1, 1) });
        ModBrews.jumpBoost = new BrewMod("jumpBoost", 3339373, 4000, new PotionEffect[] { new PotionEffect(MobEffects.field_76430_j, 1800, 1) });
        ModBrews.regen = new BrewMod("regen", 16606344, 7000, new PotionEffect[] { new PotionEffect(MobEffects.field_76428_l, 500, 1) });
        ModBrews.regenWeak = new BrewMod("regenWeak", 16606344, 9000, new PotionEffect[] { new PotionEffect(MobEffects.field_76428_l, 2400, 0) });
        ModBrews.resistance = new BrewMod("resistance", 11816471, 4000, new PotionEffect[] { new PotionEffect(MobEffects.field_76429_m, 1800, 1) });
        ModBrews.fireResistance = new BrewMod("fireResistance", 16279808, 4000, new PotionEffect[] { new PotionEffect(MobEffects.field_76426_n, 9600, 0) });
        ModBrews.waterBreathing = new BrewMod("waterBreathing", 8693711, 4000, new PotionEffect[] { new PotionEffect(MobEffects.field_76427_o, 9600, 0) });
        ModBrews.invisibility = new BrewMod("invisibility", 11447982, 8000, new PotionEffect[] { new PotionEffect(MobEffects.field_76441_p, 9600, 0) }).setNotBloodPendantInfusable();
        ModBrews.nightVision = new BrewMod("nightVision", 8145899, 4000, new PotionEffect[] { new PotionEffect(MobEffects.field_76439_r, 9600, 0) });
        ModBrews.absorption = new BrewMod("absorption", 15919907, 7000, new PotionEffect[] { new PotionEffect(MobEffects.field_76444_x, 1800, 3) }).setNotBloodPendantInfusable().setNotIncenseInfusable();
        ModBrews.overload = new BrewMod("overload", 2302755, 12000, new PotionEffect[] { new PotionEffect(MobEffects.field_76420_g, 1800, 3), new PotionEffect(MobEffects.field_76424_c, 1800, 2), new PotionEffect(MobEffects.field_76437_t, 3600, 1), new PotionEffect(MobEffects.field_76438_s, 200, 2) });
        ModBrews.soulCross = new BrewMod("soulCross", 10000, new PotionEffect[] { new PotionEffect(ModPotions.soulCross, 1800, 0) });
        ModBrews.featherfeet = new BrewMod("featherFeet", 7000, new PotionEffect[] { new PotionEffect(ModPotions.featherfeet, 1800, 0) });
        ModBrews.emptiness = new BrewMod("emptiness", 30000, new PotionEffect[] { new PotionEffect(ModPotions.emptiness, 7200, 0) });
        ModBrews.bloodthirst = new BrewMod("bloodthirst", 20000, new PotionEffect[] { new PotionEffect(ModPotions.bloodthrst, 7200, 0) });
        ModBrews.allure = new BrewMod("allure", 2000, new PotionEffect[] { new PotionEffect(ModPotions.allure, 4800, 0) });
        ModBrews.clear = new BrewMod("clear", 4000, new PotionEffect[] { new PotionEffect(ModPotions.clear, 0, 0) });
    }
    
    public static void initTC() {
        final Potion warpWardPotion = (Potion)Potion.field_188414_b.func_82594_a((Object)new ResourceLocation("thaumcraft:warpward"));
        if (warpWardPotion != null) {
            ModBrews.warpWard = new BrewMod("warpWard", 16498175, 25000, new PotionEffect[] { new PotionEffect(warpWardPotion, 12000, 0) }).setNotBloodPendantInfusable();
        }
    }
}
