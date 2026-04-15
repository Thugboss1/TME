// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.integration;

import java.util.Iterator;
import net.minecraftforge.fml.common.ModContainer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import com.brandon3055.draconicevolution.integration.jei.DEJEIPlugin;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import com.brandon3055.draconicevolution.handlers.CustomArmorHandler;
import net.minecraft.item.ItemStack;
import com.brandon3055.brandonscore.handlers.HandHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.item.Item;
import java.util.Map;

public class ModHelper
{
    private static Map<String, String> loadedMods;
    public static boolean isTConInstalled;
    public static boolean isAvaritiaInstalled;
    public static boolean isRotaryCraftInstalled;
    public static boolean isJEIInstalled;
    public static boolean isBaublesInstalled;
    private static Item cleaver;
    private static Item avaritiaSword;
    private static Item bedrockSword;
    
    public static void init() {
        ModHelper.isTConInstalled = Loader.isModLoaded("tconstruct");
        ModHelper.isAvaritiaInstalled = Loader.isModLoaded("avaritia");
        ModHelper.isRotaryCraftInstalled = Loader.isModLoaded("rotarycraft");
        ModHelper.isJEIInstalled = Loader.isModLoaded("jei");
        ModHelper.isBaublesInstalled = Loader.isModLoaded("baubles");
    }
    
    public static boolean isHoldingCleaver(final EntityPlayer player) {
        if (!ModHelper.isTConInstalled) {
            return false;
        }
        if (ModHelper.cleaver == null) {
            ModHelper.cleaver = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("tconstruct", "cleaver"));
        }
        return ModHelper.cleaver != null && HandHelper.getItem(player, ModHelper.cleaver) != null;
    }
    
    public static boolean isHoldingAvaritiaSword(final EntityPlayer player) {
        if (!ModHelper.isAvaritiaInstalled) {
            return false;
        }
        if (ModHelper.avaritiaSword == null) {
            ModHelper.avaritiaSword = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("Avaritia", "Infinity_Sword"));
        }
        return ModHelper.avaritiaSword != null && player.func_184614_ca() != null && player.func_184614_ca().func_77973_b().equals(ModHelper.avaritiaSword);
    }
    
    public static boolean isHoldingBedrockSword(final EntityPlayer player) {
        if (!ModHelper.isRotaryCraftInstalled) {
            return false;
        }
        if (ModHelper.bedrockSword == null) {
            ModHelper.bedrockSword = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("rotarycraft", "rotarycraft_item_bedsword"));
        }
        return ModHelper.bedrockSword != null && !player.func_184614_ca().func_190926_b() && player.func_184614_ca().func_77973_b().equals(ModHelper.bedrockSword);
    }
    
    public static boolean canRemoveEnchants(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        final ResourceLocation registry = stack.func_77973_b().getRegistryName();
        return registry != null && !registry.func_110624_b().equals("tconstruct");
    }
    
    public static float applyModDamageAdjustments(final CustomArmorHandler.ArmorSummery summery, final LivingAttackEvent event) {
        if (summery == null) {
            return event.getAmount();
        }
        final EntityPlayer attacker = (event.getSource().func_76346_g() instanceof EntityPlayer) ? event.getSource().func_76346_g() : null;
        if (attacker == null) {
            return event.getAmount();
        }
        if (isHoldingAvaritiaSword(attacker)) {
            event.getEntityLiving().field_70172_ad = 0;
            return 300.0f;
        }
        if (isHoldingBedrockSword(attacker)) {
            summery.entropy += 10.0f;
            if (summery.entropy > 100.0f) {
                summery.entropy = 100.0f;
            }
            return Math.max(event.getAmount(), Math.min(50.0f, summery.protectionPoints));
        }
        if (event.getSource().func_76363_c() || event.getSource().func_76357_e()) {
            summery.entropy += 3.0f;
            if (summery.entropy > 100.0f) {
                summery.entropy = 100.0f;
            }
            return event.getAmount() * 2.0f;
        }
        return event.getAmount();
    }
    
    public static void reloadJEI() {
        if (ModHelper.isJEIInstalled) {
            DEJEIPlugin.reloadJEI();
        }
    }
    
    public static boolean isWrench(final ItemStack stack) {
        final String name = String.valueOf(stack.func_77973_b().getRegistryName()).toLowerCase(Locale.ENGLISH);
        return name.contains("wrench") || name.contains("binder") || name.contains("hammer");
    }
    
    public static Map<String, String> getLoadedMods() {
        if (ModHelper.loadedMods == null) {
            ModHelper.loadedMods = Collections.synchronizedMap(new HashMap<String, String>());
            for (final ModContainer mod : Loader.instance().getModList()) {
                ModHelper.loadedMods.put(mod.getModId(), mod.getName());
            }
        }
        return ModHelper.loadedMods;
    }
    
    static {
        ModHelper.loadedMods = null;
    }
}
