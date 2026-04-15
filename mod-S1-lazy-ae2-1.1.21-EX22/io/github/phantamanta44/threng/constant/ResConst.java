// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.constant;

import io.github.phantamanta44.threng.ThrEng;
import io.github.phantamanta44.threng.util.ButtonRender;
import io.github.phantamanta44.libnine.util.render.TextureRegion;
import io.github.phantamanta44.libnine.util.render.TextureResource;

public class ResConst
{
    public static final TextureResource GUI_AGGREGATOR;
    public static final TextureRegion GUI_AGGREGATOR_PROGRESS;
    public static final TextureResource GUI_CENTRIFUGE;
    public static final TextureRegion GUI_CENTRIFUGE_PROGRESS;
    public static final TextureResource GUI_ETCHER;
    public static final TextureRegion GUI_ETCHER_PROGRESS;
    public static final TextureRegion GUI_ETCHER_PRESS_TOP;
    public static final TextureRegion GUI_ETCHER_PRESS_BOTTOM;
    public static final TextureResource GUI_FAST_CRAFTER;
    public static final TextureResource GUI_LEVEL_MAINTAINER;
    public static final TextureResource GUI_BIG_ASSEMBLER;
    public static final TextureRegion GUI_BIG_ASSEMBLER_QUEUE;
    public static final TextureRegion GUI_BIG_ASSEMBLER_CPUS;
    public static final TextureRegion GUI_BIG_ASSEMBLER_PROGRESS;
    public static final TextureResource GUI_ENERGIZER;
    public static final TextureRegion GUI_ENERGIZER_PROGRESS;
    private static final TextureResource GUI_COMP_ENERGY;
    public static final TextureRegion GUI_COMP_ENERGY_BG;
    public static final TextureRegion GUI_COMP_ENERGY_FG;
    private static final TextureResource GUI_COMP_SIDE_IO;
    public static final TextureRegion GUI_COMP_SIDE_IO_BG;
    public static final TextureRegion GUI_COMP_SIDE_IO_IN;
    public static final TextureRegion GUI_COMP_SIDE_IO_OUT;
    public static final TextureRegion GUI_COMP_SIDE_IO_OMNI;
    private static final TextureResource GUI_COMP_SUBMIT;
    public static final TextureRegion GUI_COMP_SUBMIT_NORMAL;
    public static final TextureRegion GUI_COMP_SUBMIT_DISABLED;
    public static final TextureRegion GUI_COMP_SUBMIT_HOVERED;
    private static final TextureResource GUI_COMP_NEXT_PREV;
    public static final ButtonRender GUI_COMP_NEXT_PREV_PREV;
    public static final ButtonRender GUI_COMP_NEXT_PREV_NEXT;
    public static final ButtonRender GUI_COMP_NEXT_PREV_FIRST;
    public static final ButtonRender GUI_COMP_NEXT_PREV_LAST;
    private static final TextureResource INT_JEI_CAT_AGG;
    public static final TextureRegion INT_JEI_CAT_AGG_BG;
    private static final TextureResource INT_JEI_CAT_PURIFY;
    public static final TextureRegion INT_JEI_CAT_PURIFY_BG;
    private static final TextureResource INT_JEI_CAT_ETCH;
    public static final TextureRegion INT_JEI_CAT_ETCH_BG;
    private static final TextureResource INT_JEI_CAT_ENERGIZE;
    public static final TextureRegion INT_JEI_CAT_ENERGIZE_BG;
    
    private static TextureResource getTexture(final String path, final int width, final int height) {
        return ThrEng.INSTANCE.newTextureResource("textures/" + path + ".png", width, height);
    }
    
    private static TextureResource getTextureGui(final String path, final int width, final int height) {
        return getTexture("gui/" + path, width, height);
    }
    
    private static TextureResource getTextureGuiComp(final String path, final int width, final int height) {
        return getTextureGui("component/" + path, width, height);
    }
    
    private static TextureResource getTextureJeiInt(final String path, final int width, final int height) {
        return getTexture("jei/" + path, width, height);
    }
    
    static {
        GUI_AGGREGATOR = getTextureGui("aggregator", 256, 256);
        GUI_AGGREGATOR_PROGRESS = ResConst.GUI_AGGREGATOR.getRegion(176, 0, 24, 14);
        GUI_CENTRIFUGE = getTextureGui("centrifuge", 256, 256);
        GUI_CENTRIFUGE_PROGRESS = ResConst.GUI_CENTRIFUGE.getRegion(176, 0, 22, 14);
        GUI_ETCHER = getTextureGui("etcher", 256, 256);
        GUI_ETCHER_PROGRESS = ResConst.GUI_ETCHER.getRegion(176, 0, 22, 14);
        GUI_ETCHER_PRESS_TOP = ResConst.GUI_ETCHER.getRegion(198, 0, 22, 11);
        GUI_ETCHER_PRESS_BOTTOM = ResConst.GUI_ETCHER.getRegion(220, 0, 22, 11);
        GUI_FAST_CRAFTER = getTextureGui("fast_crafter", 256, 256);
        GUI_LEVEL_MAINTAINER = getTextureGui("level_maintainer", 256, 256);
        GUI_BIG_ASSEMBLER = getTextureGui("big_assembler", 256, 256);
        GUI_BIG_ASSEMBLER_QUEUE = ResConst.GUI_BIG_ASSEMBLER.getRegion(176, 0, 3, 25);
        GUI_BIG_ASSEMBLER_CPUS = ResConst.GUI_BIG_ASSEMBLER.getRegion(179, 0, 3, 25);
        GUI_BIG_ASSEMBLER_PROGRESS = ResConst.GUI_BIG_ASSEMBLER.getRegion(182, 0, 16, 2);
        GUI_ENERGIZER = getTextureGui("energizer", 256, 256);
        GUI_ENERGIZER_PROGRESS = ResConst.GUI_ENERGIZER.getRegion(176, 0, 22, 29);
        GUI_COMP_ENERGY = getTextureGuiComp("energy", 6, 72);
        GUI_COMP_ENERGY_BG = ResConst.GUI_COMP_ENERGY.getRegion(0, 0, 4, 72);
        GUI_COMP_ENERGY_FG = ResConst.GUI_COMP_ENERGY.getRegion(4, 0, 2, 70);
        GUI_COMP_SIDE_IO = getTextureGuiComp("side_io", 22, 17);
        GUI_COMP_SIDE_IO_BG = ResConst.GUI_COMP_SIDE_IO.getRegion(0, 0, 17, 17);
        GUI_COMP_SIDE_IO_IN = ResConst.GUI_COMP_SIDE_IO.getRegion(17, 0, 5, 5);
        GUI_COMP_SIDE_IO_OUT = ResConst.GUI_COMP_SIDE_IO.getRegion(17, 5, 5, 5);
        GUI_COMP_SIDE_IO_OMNI = ResConst.GUI_COMP_SIDE_IO.getRegion(17, 10, 5, 5);
        GUI_COMP_SUBMIT = getTextureGuiComp("submit", 39, 13);
        GUI_COMP_SUBMIT_NORMAL = ResConst.GUI_COMP_SUBMIT.getRegion(0, 0, 13, 13);
        GUI_COMP_SUBMIT_DISABLED = ResConst.GUI_COMP_SUBMIT.getRegion(13, 0, 13, 13);
        GUI_COMP_SUBMIT_HOVERED = ResConst.GUI_COMP_SUBMIT.getRegion(26, 0, 13, 13);
        GUI_COMP_NEXT_PREV = getTextureGuiComp("next_prev", 58, 33);
        GUI_COMP_NEXT_PREV_PREV = new ButtonRender(ResConst.GUI_COMP_NEXT_PREV, 0, 0, 18, 11);
        GUI_COMP_NEXT_PREV_NEXT = new ButtonRender(ResConst.GUI_COMP_NEXT_PREV, 18, 0, 18, 11);
        GUI_COMP_NEXT_PREV_FIRST = new ButtonRender(ResConst.GUI_COMP_NEXT_PREV, 36, 0, 11, 11);
        GUI_COMP_NEXT_PREV_LAST = new ButtonRender(ResConst.GUI_COMP_NEXT_PREV, 47, 0, 11, 11);
        INT_JEI_CAT_AGG = getTextureJeiInt("aggregator", 256, 256);
        INT_JEI_CAT_AGG_BG = ResConst.INT_JEI_CAT_AGG.getRegion(0, 0, 130, 34);
        INT_JEI_CAT_PURIFY = getTextureJeiInt("centrifuge", 256, 256);
        INT_JEI_CAT_PURIFY_BG = ResConst.INT_JEI_CAT_PURIFY.getRegion(0, 0, 90, 34);
        INT_JEI_CAT_ETCH = getTextureJeiInt("etcher", 256, 256);
        INT_JEI_CAT_ETCH_BG = ResConst.INT_JEI_CAT_ETCH.getRegion(0, 0, 113, 62);
        INT_JEI_CAT_ENERGIZE = getTextureJeiInt("energizer", 256, 256);
        INT_JEI_CAT_ENERGIZE_BG = ResConst.INT_JEI_CAT_ENERGIZE.getRegion(0, 0, 90, 47);
    }
}
