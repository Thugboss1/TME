// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "botania")
public final class ModSounds
{
    public static final SoundEvent airRod;
    public static final SoundEvent agricarnation;
    public static final SoundEvent altarCraft;
    public static final SoundEvent babylonAttack;
    public static final SoundEvent babylonSpawn;
    public static final SoundEvent bellows;
    public static final SoundEvent bifrostRod;
    public static final SoundEvent blackLotus;
    public static final SoundEvent dash;
    public static final SoundEvent ding;
    public static final SoundEvent divaCharm;
    public static final SoundEvent divinationRod;
    public static final SoundEvent doit;
    public static final SoundEvent enchanterFade;
    public static final SoundEvent enchanterForm;
    public static final SoundEvent enchanterEnchant;
    public static final SoundEvent endoflame;
    public static final SoundEvent equipBauble;
    public static final SoundEvent gaiaTrap;
    public static final SoundEvent goldenLaurel;
    public static final SoundEvent holyCloak;
    public static final SoundEvent laputaStart;
    public static final SoundEvent lexiconOpen;
    public static final SoundEvent lexiconPage;
    public static final SoundEvent lightRelay;
    public static final SoundEvent manaBlaster;
    public static final SoundEvent manaPoolCraft;
    public static final SoundEvent missile;
    public static final SoundEvent orechid;
    public static final SoundEvent potionCreate;
    public static final SoundEvent runeAltarCraft;
    public static final SoundEvent runeAltarStart;
    public static final SoundEvent spreaderFire;
    public static final SoundEvent starcaller;
    public static final SoundEvent terraBlade;
    public static final SoundEvent terraformRod;
    public static final SoundEvent terraPickMode;
    public static final SoundEvent terrasteelCraft;
    public static final SoundEvent thermalily;
    public static final SoundEvent unholyCloak;
    public static final SoundEvent way;
    public static final SoundEvent gaiaMusic1;
    public static final SoundEvent gaiaMusic2;
    
    private static SoundEvent makeSoundEvent(final String name) {
        final ResourceLocation loc = new ResourceLocation("botania", name);
        return (SoundEvent)new SoundEvent(loc).setRegistryName(loc);
    }
    
    @SubscribeEvent
    public static void registerSounds(final RegistryEvent.Register<SoundEvent> evt) {
        final IForgeRegistry<SoundEvent> r = (IForgeRegistry<SoundEvent>)evt.getRegistry();
        r.register((IForgeRegistryEntry)ModSounds.airRod);
        r.register((IForgeRegistryEntry)ModSounds.agricarnation);
        r.register((IForgeRegistryEntry)ModSounds.altarCraft);
        r.register((IForgeRegistryEntry)ModSounds.babylonAttack);
        r.register((IForgeRegistryEntry)ModSounds.babylonSpawn);
        r.register((IForgeRegistryEntry)ModSounds.bellows);
        r.register((IForgeRegistryEntry)ModSounds.bifrostRod);
        r.register((IForgeRegistryEntry)ModSounds.blackLotus);
        r.register((IForgeRegistryEntry)ModSounds.dash);
        r.register((IForgeRegistryEntry)ModSounds.ding);
        r.register((IForgeRegistryEntry)ModSounds.divaCharm);
        r.register((IForgeRegistryEntry)ModSounds.divinationRod);
        r.register((IForgeRegistryEntry)ModSounds.doit);
        r.register((IForgeRegistryEntry)ModSounds.enchanterFade);
        r.register((IForgeRegistryEntry)ModSounds.enchanterForm);
        r.register((IForgeRegistryEntry)ModSounds.enchanterEnchant);
        r.register((IForgeRegistryEntry)ModSounds.endoflame);
        r.register((IForgeRegistryEntry)ModSounds.equipBauble);
        r.register((IForgeRegistryEntry)ModSounds.gaiaTrap);
        r.register((IForgeRegistryEntry)ModSounds.goldenLaurel);
        r.register((IForgeRegistryEntry)ModSounds.holyCloak);
        r.register((IForgeRegistryEntry)ModSounds.laputaStart);
        r.register((IForgeRegistryEntry)ModSounds.lexiconOpen);
        r.register((IForgeRegistryEntry)ModSounds.lexiconPage);
        r.register((IForgeRegistryEntry)ModSounds.lightRelay);
        r.register((IForgeRegistryEntry)ModSounds.manaBlaster);
        r.register((IForgeRegistryEntry)ModSounds.manaPoolCraft);
        r.register((IForgeRegistryEntry)ModSounds.missile);
        r.register((IForgeRegistryEntry)ModSounds.orechid);
        r.register((IForgeRegistryEntry)ModSounds.potionCreate);
        r.register((IForgeRegistryEntry)ModSounds.runeAltarCraft);
        r.register((IForgeRegistryEntry)ModSounds.runeAltarStart);
        r.register((IForgeRegistryEntry)ModSounds.spreaderFire);
        r.register((IForgeRegistryEntry)ModSounds.starcaller);
        r.register((IForgeRegistryEntry)ModSounds.terraBlade);
        r.register((IForgeRegistryEntry)ModSounds.terraformRod);
        r.register((IForgeRegistryEntry)ModSounds.terraPickMode);
        r.register((IForgeRegistryEntry)ModSounds.terrasteelCraft);
        r.register((IForgeRegistryEntry)ModSounds.thermalily);
        r.register((IForgeRegistryEntry)ModSounds.unholyCloak);
        r.register((IForgeRegistryEntry)ModSounds.way);
        r.register((IForgeRegistryEntry)ModSounds.gaiaMusic1);
        r.register((IForgeRegistryEntry)ModSounds.gaiaMusic2);
    }
    
    private ModSounds() {
    }
    
    static {
        airRod = makeSoundEvent("airrod");
        agricarnation = makeSoundEvent("agricarnation");
        altarCraft = makeSoundEvent("altarcraft");
        babylonAttack = makeSoundEvent("babylonattack");
        babylonSpawn = makeSoundEvent("babylonspawn");
        bellows = makeSoundEvent("bellows");
        bifrostRod = makeSoundEvent("bifrostrod");
        blackLotus = makeSoundEvent("blacklotus");
        dash = makeSoundEvent("dash");
        ding = makeSoundEvent("ding");
        divaCharm = makeSoundEvent("divacharm");
        divinationRod = makeSoundEvent("divinationrod");
        doit = makeSoundEvent("doit");
        enchanterFade = makeSoundEvent("enchanterform");
        enchanterForm = makeSoundEvent("enchanterfade");
        enchanterEnchant = makeSoundEvent("enchanterenchant");
        endoflame = makeSoundEvent("endoflame");
        equipBauble = makeSoundEvent("equipbauble");
        gaiaTrap = makeSoundEvent("gaiatrap");
        goldenLaurel = makeSoundEvent("goldenlaurel");
        holyCloak = makeSoundEvent("holycloak");
        laputaStart = makeSoundEvent("laputastart");
        lexiconOpen = makeSoundEvent("lexiconopen");
        lexiconPage = makeSoundEvent("lexiconpage");
        lightRelay = makeSoundEvent("lightrelay");
        manaBlaster = makeSoundEvent("manablaster");
        manaPoolCraft = makeSoundEvent("manapoolcraft");
        missile = makeSoundEvent("missile");
        orechid = makeSoundEvent("orechid");
        potionCreate = makeSoundEvent("potioncreate");
        runeAltarCraft = makeSoundEvent("runealtarcraft");
        runeAltarStart = makeSoundEvent("runealtarstart");
        spreaderFire = makeSoundEvent("spreaderfire");
        starcaller = makeSoundEvent("starcaller");
        terraBlade = makeSoundEvent("terrablade");
        terraformRod = makeSoundEvent("terraformrod");
        terraPickMode = makeSoundEvent("terrapickmode");
        terrasteelCraft = makeSoundEvent("terrasteelcraft");
        thermalily = makeSoundEvent("thermalily");
        unholyCloak = makeSoundEvent("unholycloak");
        way = makeSoundEvent("way");
        gaiaMusic1 = makeSoundEvent("music.gaia1");
        gaiaMusic2 = makeSoundEvent("music.gaia2");
    }
}
