// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.witty;

import net.minecraft.client.Minecraft;
import java.util.Iterator;
import net.minecraft.client.resources.I18n;
import java.util.ArrayList;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.fml.common.Loader;
import java.util.function.BooleanSupplier;
import com.zeitheron.hammercore.lib.zlib.tuple.TwoTuple;
import java.util.List;

public class SplashTextHelper
{
    public static IWittyComment splash;
    private static String lastSplashText;
    private static final List<TwoTuple<BooleanSupplier, String>> mods;
    
    public static void addModSplashesIfOneModInstalled(final String ident, final String... modsOR) {
        SplashTextHelper.mods.add(new TwoTuple<BooleanSupplier, String>(() -> {
            final int length = modsOR.length;
            int i = 0;
            while (i < length) {
                final String mod = modsOR[i];
                if (Loader.isModLoaded(mod)) {
                    return true;
                }
                else {
                    ++i;
                }
            }
            return false;
        }, ident));
    }
    
    public static void addModSplashesIfAllModsInstalled(final String ident, final String... modsAND) {
        SplashTextHelper.mods.add(new TwoTuple<BooleanSupplier, String>(() -> {
            final int length = modsAND.length;
            int i = 0;
            while (i < length) {
                final String mod = modsAND[i];
                if (!Loader.isModLoaded(mod)) {
                    return false;
                }
                else {
                    ++i;
                }
            }
            return true;
        }, ident));
    }
    
    public static String handle(final String sp) {
        if (SplashTextHelper.splash != null) {
            return SplashTextHelper.splash.get();
        }
        return sp;
    }
    
    @SubscribeEvent
    public void guiOpen(final GuiOpenEvent e) {
        if (e.getGui() instanceof GuiMainMenu) {
            final String birthday = DaylengthSplashes.getDaylengthSplash();
            if (birthday != null) {
                SplashTextHelper.splash = IWittyComment.ofStatic(birthday);
            }
            else {
                final WittyCommentChooseEvent w = new WittyCommentChooseEvent();
                MinecraftForge.EVENT_BUS.post((Event)w);
                SplashTextHelper.splash = w.getWittyComment();
            }
        }
    }
    
    @SubscribeEvent
    public void addSplashes(final WittyCommentChooseEvent e) {
        final List<String> sp = new ArrayList<String>();
        addFormattedSubs("hc.splash", sp);
        for (final TwoTuple<BooleanSupplier, String> tt : SplashTextHelper.mods) {
            if (tt.get1().getAsBoolean()) {
                addFormattedSubs(tt.get2(), sp);
            }
        }
        for (final String modid : SplashModPool.modIds()) {
            if (!Loader.isModLoaded(modid)) {
                sp.add(I18n.func_135052_a("hc.splash.mod", new Object[] { SplashModPool.getName(modid) }));
            }
        }
        double log2 = Math.log(sp.size());
        log2 *= log2;
        if (!e.isCustomWittyComment() && e.rand.nextFloat() * log2 < 0.05f * sp.size()) {
            e.setWittyComment(IWittyComment.ofStatic(this.replaceVars(sp.get(e.rand.nextInt(sp.size())))));
        }
    }
    
    private static void addFormattedSubs(final String base, final List<String> list) {
        int t = 1;
        while (true) {
            final String raw = base + '.' + t;
            final String f = I18n.func_135052_a(raw, new Object[0]);
            if (raw.equals(f)) {
                break;
            }
            list.add(f);
            ++t;
        }
    }
    
    private String replaceVars(String str) {
        str = str.replaceAll("%player%", Minecraft.func_71410_x().func_110432_I().func_111285_a());
        return str;
    }
    
    static {
        mods = new ArrayList<TwoTuple<BooleanSupplier, String>>();
        addModSplashesIfOneModInstalled("hc.splash.thaumcraft", "thaumcraft", "lostthaumaturgy");
        addModSplashesIfOneModInstalled("hc.splash.draconicevolution", "draconicevolution");
        addModSplashesIfOneModInstalled("hc.splash.ae2", "appliedenergistics2");
        addModSplashesIfOneModInstalled("hc.splash.ic2", "ic2");
    }
}
