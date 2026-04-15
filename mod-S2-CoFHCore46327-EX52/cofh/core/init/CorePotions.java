// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.init;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.init.PotionTypes;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionType;

public class CorePotions
{
    public static final CorePotions INSTANCE;
    public static boolean disableAll;
    private static boolean registered;
    public static PotionType haste;
    public static PotionType hasteLong;
    public static PotionType hasteStrong;
    public static PotionType resistance;
    public static PotionType resistanceLong;
    public static PotionType resistanceStrong;
    public static PotionType levitation;
    public static PotionType levitationLong;
    public static PotionType absorption;
    public static PotionType absorptionLong;
    public static PotionType absorptionStrong;
    public static PotionType luck;
    public static PotionType luckLong;
    public static PotionType luckStrong;
    public static PotionType unluck;
    public static PotionType unluckLong;
    public static PotionType unluckStrong;
    public static PotionType wither;
    public static PotionType witherLong;
    public static PotionType witherStrong;
    
    private CorePotions() {
    }
    
    public static void preInit() {
        final int duration = 3600;
        final int durationLong = 9600;
        final int durationStrong = 1800;
        CorePotions.haste = new PotionType("haste", new PotionEffect[] { new PotionEffect(MobEffects.field_76422_e, duration) });
        CorePotions.hasteLong = new PotionType("haste", new PotionEffect[] { new PotionEffect(MobEffects.field_76422_e, durationLong) });
        CorePotions.hasteStrong = new PotionType("haste", new PotionEffect[] { new PotionEffect(MobEffects.field_76422_e, durationStrong, 1) });
        CorePotions.resistance = new PotionType("resistance", new PotionEffect[] { new PotionEffect(MobEffects.field_76429_m, duration) });
        CorePotions.resistanceLong = new PotionType("resistance", new PotionEffect[] { new PotionEffect(MobEffects.field_76429_m, durationLong) });
        CorePotions.resistanceStrong = new PotionType("resistance", new PotionEffect[] { new PotionEffect(MobEffects.field_76429_m, durationStrong, 1) });
        CorePotions.levitation = new PotionType("levitation", new PotionEffect[] { new PotionEffect(MobEffects.field_188424_y, duration) });
        CorePotions.levitationLong = new PotionType("levitation", new PotionEffect[] { new PotionEffect(MobEffects.field_188424_y, durationLong) });
        CorePotions.absorption = new PotionType("absorption", new PotionEffect[] { new PotionEffect(MobEffects.field_76444_x, duration) });
        CorePotions.absorptionLong = new PotionType("absorption", new PotionEffect[] { new PotionEffect(MobEffects.field_76444_x, durationLong) });
        CorePotions.absorptionStrong = new PotionType("absorption", new PotionEffect[] { new PotionEffect(MobEffects.field_76444_x, durationStrong, 1) });
        CorePotions.luck = new PotionType("luck", new PotionEffect[] { new PotionEffect(MobEffects.field_188425_z, duration) });
        CorePotions.luckLong = new PotionType("luck", new PotionEffect[] { new PotionEffect(MobEffects.field_188425_z, durationLong) });
        CorePotions.luckStrong = new PotionType("luck", new PotionEffect[] { new PotionEffect(MobEffects.field_188425_z, durationStrong, 1) });
        CorePotions.unluck = new PotionType("unluck", new PotionEffect[] { new PotionEffect(MobEffects.field_189112_A, duration / 2) });
        CorePotions.unluckLong = new PotionType("unluck", new PotionEffect[] { new PotionEffect(MobEffects.field_189112_A, durationLong / 2) });
        CorePotions.unluckStrong = new PotionType("unluck", new PotionEffect[] { new PotionEffect(MobEffects.field_189112_A, durationStrong / 2, 1) });
        CorePotions.wither = new PotionType("wither", new PotionEffect[] { new PotionEffect(MobEffects.field_82731_v, duration / 4) });
        CorePotions.witherLong = new PotionType("wither", new PotionEffect[] { new PotionEffect(MobEffects.field_82731_v, 2 * duration / 4) });
        CorePotions.witherStrong = new PotionType("wither", new PotionEffect[] { new PotionEffect(MobEffects.field_82731_v, durationStrong / 4, 1) });
        CorePotions.haste.setRegistryName("haste");
        CorePotions.hasteLong.setRegistryName("haste+");
        CorePotions.hasteStrong.setRegistryName("haste2");
        CorePotions.resistance.setRegistryName("resistance");
        CorePotions.resistanceLong.setRegistryName("resistance+");
        CorePotions.resistanceStrong.setRegistryName("resistance2");
        CorePotions.levitation.setRegistryName("levitation");
        CorePotions.levitationLong.setRegistryName("levitation+");
        CorePotions.absorption.setRegistryName("absorption");
        CorePotions.absorptionLong.setRegistryName("absorption+");
        CorePotions.absorptionStrong.setRegistryName("absorption2");
        CorePotions.luck.setRegistryName("luck");
        CorePotions.luckLong.setRegistryName("luck+");
        CorePotions.luckStrong.setRegistryName("luck2");
        CorePotions.unluck.setRegistryName("unluck");
        CorePotions.unluckLong.setRegistryName("unluck+");
        CorePotions.unluckStrong.setRegistryName("unluck2");
        CorePotions.wither.setRegistryName("wither");
        CorePotions.witherLong.setRegistryName("wither+");
        CorePotions.witherStrong.setRegistryName("wither2");
    }
    
    public static void register() {
        if (CorePotions.disableAll || CorePotions.registered) {
            return;
        }
        final ModContainer callingContainer = Loader.instance().activeModContainer();
        final ModContainer cofhContainer = FMLCommonHandler.instance().findContainerFor((Object)"cofhcore");
        Loader.instance().setActiveModContainer(cofhContainer);
        MinecraftForge.EVENT_BUS.register((Object)CorePotions.INSTANCE);
        CorePotions.registered = true;
        Loader.instance().setActiveModContainer(callingContainer);
    }
    
    public static boolean registered() {
        return CorePotions.registered;
    }
    
    @SubscribeEvent
    public void registerPotionTypes(final RegistryEvent.Register<PotionType> event) {
        final IForgeRegistry<PotionType> registry = (IForgeRegistry<PotionType>)event.getRegistry();
        registry.register((IForgeRegistryEntry)CorePotions.haste);
        registry.register((IForgeRegistryEntry)CorePotions.hasteLong);
        registry.register((IForgeRegistryEntry)CorePotions.hasteStrong);
        registry.register((IForgeRegistryEntry)CorePotions.resistance);
        registry.register((IForgeRegistryEntry)CorePotions.resistanceLong);
        registry.register((IForgeRegistryEntry)CorePotions.resistanceStrong);
        registry.register((IForgeRegistryEntry)CorePotions.levitation);
        registry.register((IForgeRegistryEntry)CorePotions.levitationLong);
        registry.register((IForgeRegistryEntry)CorePotions.absorption);
        registry.register((IForgeRegistryEntry)CorePotions.absorptionLong);
        registry.register((IForgeRegistryEntry)CorePotions.absorptionStrong);
        registry.register((IForgeRegistryEntry)CorePotions.luck);
        registry.register((IForgeRegistryEntry)CorePotions.luckLong);
        registry.register((IForgeRegistryEntry)CorePotions.luckStrong);
        registry.register((IForgeRegistryEntry)CorePotions.unluck);
        registry.register((IForgeRegistryEntry)CorePotions.unluckLong);
        registry.register((IForgeRegistryEntry)CorePotions.unluckStrong);
        registry.register((IForgeRegistryEntry)CorePotions.wither);
        registry.register((IForgeRegistryEntry)CorePotions.witherLong);
        registry.register((IForgeRegistryEntry)CorePotions.witherStrong);
        int min = 3;
        int max = 4;
        this.createStrongPotionTypes(event, PotionTypes.field_185238_j, min, max);
        this.createStrongPotionTypes(event, PotionTypes.field_185243_o, min, max);
        this.createStrongPotionTypes(event, PotionTypes.field_185250_v, min, max);
        this.createStrongPotionTypes(event, PotionTypes.field_185252_x, min, max);
        this.createStrongPotionTypes(event, PotionTypes.field_185254_z, min, max);
        this.createStrongPotionTypes(event, PotionTypes.field_185220_C, min, max);
        this.createStrongPotionTypes(event, PotionTypes.field_185223_F, min, max);
        this.createStrongPotionTypes(event, CorePotions.haste, min, max);
        this.createStrongPotionTypes(event, CorePotions.resistance, min, max);
        this.createStrongPotionTypes(event, CorePotions.absorption, min, max);
        this.createStrongPotionTypes(event, CorePotions.luck, min, max);
        this.createStrongPotionTypes(event, CorePotions.unluck, min, max);
        this.createStrongPotionTypes(event, CorePotions.wither, min, max);
        min = 2;
        max = 3;
        this.createStrongPotionTypes(event, PotionTypes.field_185239_k, min, max, "+");
        this.createStrongPotionTypes(event, PotionTypes.field_185244_p, min, max, "+");
        this.createStrongPotionTypes(event, PotionTypes.field_185218_A, min, max, "+");
        this.createStrongPotionTypes(event, PotionTypes.field_185221_D, min, max, "+");
        this.createStrongPotionTypes(event, PotionTypes.field_185224_G, min, max, "+");
        this.createStrongPotionTypes(event, CorePotions.hasteLong, min, max, "+");
        this.createStrongPotionTypes(event, CorePotions.resistanceLong, min, max, "+");
        this.createStrongPotionTypes(event, CorePotions.absorptionLong, min, max, "+");
        this.createStrongPotionTypes(event, CorePotions.luckLong, min, max, "+");
        this.createStrongPotionTypes(event, CorePotions.unluckLong, min, max, "+");
        this.createStrongPotionTypes(event, CorePotions.witherLong, min, max, "+");
    }
    
    public void createStrongPotionTypes(final RegistryEvent.Register<PotionType> event, final PotionType type, final int minAmplifier, final int maxAmplifier) {
        this.createStrongPotionTypes(event, type, minAmplifier, maxAmplifier, "");
    }
    
    public void createStrongPotionTypes(final RegistryEvent.Register<PotionType> event, final PotionType type, final int minAmplifier, final int maxAmplifier, final String postfix) {
        final List<PotionEffect> baseEffects = type.func_185170_a();
        final String baseName = type.func_185174_b("");
        if (baseEffects.isEmpty()) {
            return;
        }
        final List<PotionEffect> effects = new ArrayList<PotionEffect>();
        for (int i = minAmplifier; i <= maxAmplifier; ++i) {
            effects.clear();
            for (final PotionEffect effect : baseEffects) {
                effects.add(new PotionEffect(effect.func_188419_a(), Math.max(1, effect.func_76459_b() / (1 + i)), i - 1));
            }
            final PotionType potion = new PotionType(baseName, (PotionEffect[])effects.toArray(new PotionEffect[effects.size()]));
            potion.setRegistryName(baseName + i + postfix);
            event.getRegistry().register((IForgeRegistryEntry)potion);
        }
    }
    
    static {
        INSTANCE = new CorePotions();
        CorePotions.disableAll = false;
        CorePotions.registered = false;
    }
}
