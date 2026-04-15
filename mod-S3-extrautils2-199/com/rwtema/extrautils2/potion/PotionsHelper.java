// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.potion;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.potion.Potion;
import com.rwtema.extrautils2.compatibility.CompatHelper112;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraft.potion.PotionUtils;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.potion.PotionType;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.item.ItemStack;
import java.util.List;

public class PotionsHelper
{
    public static final List<ItemStack> splash_potions;
    public static final List<ItemStack> regular_potions;
    public static final List<ItemStack> lingering_potions;
    public static final List<ItemStack> potions;
    
    public static void addSimplePotionKeys(final String key, final String name) {
        Lang.translate("effect." + key, "" + name);
        Lang.translate("potion.effect." + key, "Potion of " + name);
        Lang.translate("lingering_potion.effect." + key, "Lingering Potion of " + name);
        Lang.translate("splash_potion.effect." + key, "Splash Potion of " + name);
        Lang.translate("tipped_arrow.effect." + key, "Arrow of " + name);
    }
    
    public static void addExplicitDerivedRecipes(final PotionType type) {
        BrewingRecipeRegistry.addRecipe(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), type), new ItemStack(Items.field_151016_H), PotionUtils.func_185188_a(new ItemStack((Item)Items.field_185155_bH), type));
        BrewingRecipeRegistry.addRecipe(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_185155_bH), type), new ItemStack(Items.field_185157_bK), PotionUtils.func_185188_a(new ItemStack((Item)Items.field_185156_bI), type));
    }
    
    public static PotionType newGenericPotion(final String s) {
        final String key = Lang.stripText(s);
        Lang.translate("potion.effect." + key, s + " Potion");
        Lang.translate("lingering_potion.effect." + key, s + " Lingering Potion");
        Lang.translate("splash_potion.effect." + key, s + " Splash Potion");
        Lang.translate("tipped_arrow.effect." + key, "Tipped Arrow");
        final PotionType type = new PotionType(new PotionEffect[0]);
        type.setRegistryName(new ResourceLocation("extrautils2", key));
        CompatHelper112.register(type);
        return type;
    }
    
    public static PotionType registerPotionType(final PotionEffect potionEffect) {
        final Potion potion = potionEffect.func_188419_a();
        final String name = potion.func_76393_a().substring("effect.".length());
        addSimplePotionKeys(name, ((XUPotion)potion).xuName);
        return registerPotionType(potionEffect, name);
    }
    
    public static PotionType registerDerivedPotionType(final PotionEffect potionEffect, final PotionType base, final String suffix) {
        final String resourcePathIn = base.getRegistryName().func_110623_a() + suffix;
        addSimplePotionKeys(resourcePathIn, ((XUPotion)potionEffect.func_188419_a()).xuName);
        return registerPotionType(potionEffect, resourcePathIn);
    }
    
    public static void registerPotion(final XUPotion potion, final String tooltip) {
        Lang.translate(potion.func_76393_a(), potion.xuName);
        potion.setRegistryName(new ResourceLocation("extrautils2", potion.func_76393_a()));
        CompatHelper112.register(potion);
        TooltipHandler.tooltips.put(potion, tooltip);
    }
    
    public static PotionType registerPotionType(final PotionEffect potionEffect, final String resourcePathIn) {
        final PotionType type = new PotionType(new PotionEffect[] { potionEffect });
        type.setRegistryName(new ResourceLocation("extrautils2", resourcePathIn));
        CompatHelper112.register(type);
        addExplicitDerivedRecipes(type);
        return type;
    }
    
    public static PotionType getVanillaType(final String name) {
        return (PotionType)PotionType.field_185176_a.func_82594_a((Object)new ResourceLocation(name));
    }
    
    public static PotionType getAwkwardPotionType() {
        return getVanillaType("awkward");
    }
    
    public static void serverStart() {
        PotionsHelper.potions.clear();
        PotionsHelper.regular_potions.clear();
        PotionsHelper.splash_potions.clear();
        PotionsHelper.lingering_potions.clear();
        for (final ResourceLocation resourceLocation : PotionType.field_185176_a.func_148742_b()) {
            final PotionType type = (PotionType)PotionType.field_185176_a.func_82594_a((Object)resourceLocation);
            PotionsHelper.regular_potions.add(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), type));
            PotionsHelper.splash_potions.add(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_185155_bH), type));
            PotionsHelper.lingering_potions.add(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_185156_bI), type));
        }
        PotionsHelper.potions.addAll(PotionsHelper.regular_potions);
        PotionsHelper.potions.addAll(PotionsHelper.splash_potions);
        PotionsHelper.potions.addAll(PotionsHelper.lingering_potions);
    }
    
    static {
        splash_potions = new ArrayList<ItemStack>();
        regular_potions = new ArrayList<ItemStack>();
        lingering_potions = new ArrayList<ItemStack>();
        potions = new ArrayList<ItemStack>();
    }
    
    public static class TooltipHandler
    {
        public static HashMap<Potion, String> tooltips;
        
        @SubscribeEvent
        @SideOnly(Side.CLIENT)
        public void addPotionTooltips(final ItemTooltipEvent event) {
            final ItemStack stack = event.getItemStack();
            if (!stack.func_77942_o()) {
                return;
            }
            final List<PotionEffect> list = PotionUtils.func_185189_a(stack);
            if (list.size() == 1) {
                final PotionEffect effect = list.get(0);
                final String s = TooltipHandler.tooltips.get(effect.func_188419_a());
                if (s != null) {
                    for (final String s2 : s.split("\\n")) {
                        event.getToolTip().add(s2);
                    }
                }
            }
        }
        
        static {
            TooltipHandler.tooltips = new HashMap<Potion, String>();
            MinecraftForge.EVENT_BUS.register((Object)new TooltipHandler());
        }
    }
}
