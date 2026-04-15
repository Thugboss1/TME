// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.brew;

import com.meteor.extrabotany.common.brew.potion.PotionHealReverse;
import com.meteor.extrabotany.common.brew.potion.PotionVegetable;
import com.meteor.extrabotany.common.brew.potion.PotionWitchCurse;
import com.meteor.extrabotany.common.brew.potion.PotionTemptation;
import com.meteor.extrabotany.common.brew.potion.PotionBloodTemptation;
import com.meteor.extrabotany.common.brew.potion.PotionDivineJustice;
import com.meteor.extrabotany.common.brew.potion.PotionConstantPain;
import com.meteor.extrabotany.common.brew.potion.PotionBlackSabbath;
import com.meteor.extrabotany.common.brew.potion.PotionReflect;
import com.meteor.extrabotany.common.brew.potion.PotionEternity;
import com.meteor.extrabotany.common.brew.potion.PotionMindCrack;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.potion.Potion;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "extrabotany")
public class ModPotions
{
    public static final Potion mindcrack;
    public static final Potion eternity;
    public static final Potion reflect;
    public static final Potion blacksabbath;
    public static final Potion constantpain;
    public static final Potion divinejustice;
    public static final Potion bloodtemptation;
    public static final Potion temptation;
    public static final Potion witchcurse;
    public static final Potion vegetable;
    public static final Potion healreverse;
    
    @SubscribeEvent
    public static void registerPotions(final RegistryEvent.Register<Potion> evt) {
        evt.getRegistry().register((IForgeRegistryEntry)ModPotions.mindcrack);
        evt.getRegistry().register((IForgeRegistryEntry)ModPotions.eternity);
        evt.getRegistry().register((IForgeRegistryEntry)ModPotions.reflect);
        evt.getRegistry().register((IForgeRegistryEntry)ModPotions.constantpain);
        evt.getRegistry().register((IForgeRegistryEntry)ModPotions.divinejustice);
        evt.getRegistry().register((IForgeRegistryEntry)ModPotions.blacksabbath);
        evt.getRegistry().register((IForgeRegistryEntry)ModPotions.bloodtemptation);
        evt.getRegistry().register((IForgeRegistryEntry)ModPotions.temptation);
        evt.getRegistry().register((IForgeRegistryEntry)ModPotions.witchcurse);
        evt.getRegistry().register((IForgeRegistryEntry)ModPotions.vegetable);
        evt.getRegistry().register((IForgeRegistryEntry)ModPotions.healreverse);
    }
    
    static {
        mindcrack = new PotionMindCrack();
        eternity = new PotionEternity();
        reflect = new PotionReflect();
        blacksabbath = new PotionBlackSabbath();
        constantpain = new PotionConstantPain();
        divinejustice = new PotionDivineJustice();
        bloodtemptation = new PotionBloodTemptation();
        temptation = new PotionTemptation();
        witchcurse = new PotionWitchCurse();
        vegetable = new PotionVegetable();
        healreverse = new PotionHealReverse();
    }
}
