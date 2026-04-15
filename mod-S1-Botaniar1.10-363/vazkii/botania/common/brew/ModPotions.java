// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.brew;

import vazkii.botania.common.brew.potion.PotionClear;
import vazkii.botania.common.brew.potion.PotionAllure;
import vazkii.botania.common.brew.potion.PotionBloodthirst;
import vazkii.botania.common.brew.potion.PotionEmptiness;
import vazkii.botania.common.brew.potion.PotionFeatherfeet;
import vazkii.botania.common.brew.potion.PotionSoulCross;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.potion.Potion;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "botania")
public class ModPotions
{
    public static final Potion soulCross;
    public static final Potion featherfeet;
    public static final Potion emptiness;
    public static final Potion bloodthrst;
    public static final Potion allure;
    public static final Potion clear;
    
    @SubscribeEvent
    public static void registerPotions(final RegistryEvent.Register<Potion> evt) {
        evt.getRegistry().register((IForgeRegistryEntry)ModPotions.soulCross);
        evt.getRegistry().register((IForgeRegistryEntry)ModPotions.featherfeet);
        evt.getRegistry().register((IForgeRegistryEntry)ModPotions.emptiness);
        evt.getRegistry().register((IForgeRegistryEntry)ModPotions.bloodthrst);
        evt.getRegistry().register((IForgeRegistryEntry)ModPotions.allure);
        evt.getRegistry().register((IForgeRegistryEntry)ModPotions.clear);
    }
    
    static {
        soulCross = new PotionSoulCross();
        featherfeet = new PotionFeatherfeet();
        emptiness = new PotionEmptiness();
        bloodthrst = new PotionBloodthirst();
        allure = new PotionAllure();
        clear = new PotionClear();
    }
}
