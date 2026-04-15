// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.util.Calendar;
import java.util.Properties;
import java.io.InputStream;
import java.io.FileNotFoundException;
import net.optifine.util.PropertiesOrdered;
import java.util.Arrays;
import net.optifine.util.ResUtils;
import java.util.List;
import java.util.ArrayList;
import net.optifine.override.PlayerControllerOF;

public class CustomGuis
{
    private static bib mc;
    private static PlayerControllerOF playerControllerOF;
    private static CustomGuiProperties[][] guiProperties;
    public static boolean isChristmas;
    
    public static nf getTextureLocation(final nf loc) {
        if (CustomGuis.guiProperties == null) {
            return loc;
        }
        final blk screen = CustomGuis.mc.m;
        if (!(screen instanceof bmg)) {
            return loc;
        }
        if (!loc.b().equals("minecraft") || !loc.a().startsWith("textures/gui/")) {
            return loc;
        }
        if (CustomGuis.playerControllerOF == null) {
            return loc;
        }
        final amy world = (amy)CustomGuis.mc.f;
        if (world == null) {
            return loc;
        }
        if (screen instanceof bmp) {
            return getTexturePos(CustomGuiProperties.EnumContainer.CREATIVE, CustomGuis.mc.h.c(), world, loc, screen);
        }
        if (screen instanceof bmx) {
            return getTexturePos(CustomGuiProperties.EnumContainer.INVENTORY, CustomGuis.mc.h.c(), world, loc, screen);
        }
        final et pos = CustomGuis.playerControllerOF.getLastClickBlockPos();
        if (pos != null) {
            if (screen instanceof bmh) {
                return getTexturePos(CustomGuiProperties.EnumContainer.ANVIL, pos, world, loc, screen);
            }
            if (screen instanceof bmi) {
                return getTexturePos(CustomGuiProperties.EnumContainer.BEACON, pos, world, loc, screen);
            }
            if (screen instanceof bmk) {
                return getTexturePos(CustomGuiProperties.EnumContainer.BREWING_STAND, pos, world, loc, screen);
            }
            if (screen instanceof bmm) {
                return getTexturePos(CustomGuiProperties.EnumContainer.CHEST, pos, world, loc, screen);
            }
            if (screen instanceof bmn) {
                return getTexturePos(CustomGuiProperties.EnumContainer.CRAFTING, pos, world, loc, screen);
            }
            if (screen instanceof bmq) {
                return getTexturePos(CustomGuiProperties.EnumContainer.DISPENSER, pos, world, loc, screen);
            }
            if (screen instanceof bmt) {
                return getTexturePos(CustomGuiProperties.EnumContainer.ENCHANTMENT, pos, world, loc, screen);
            }
            if (screen instanceof bmu) {
                return getTexturePos(CustomGuiProperties.EnumContainer.FURNACE, pos, world, loc, screen);
            }
            if (screen instanceof bmv) {
                return getTexturePos(CustomGuiProperties.EnumContainer.HOPPER, pos, world, loc, screen);
            }
            if (screen instanceof bna) {
                return getTexturePos(CustomGuiProperties.EnumContainer.SHULKER_BOX, pos, world, loc, screen);
            }
        }
        final vg entity = CustomGuis.playerControllerOF.getLastClickEntity();
        if (entity != null) {
            if (screen instanceof bmw) {
                return getTextureEntity(CustomGuiProperties.EnumContainer.HORSE, entity, world, loc);
            }
            if (screen instanceof bmy) {
                return getTextureEntity(CustomGuiProperties.EnumContainer.VILLAGER, entity, world, loc);
            }
        }
        return loc;
    }
    
    private static nf getTexturePos(final CustomGuiProperties.EnumContainer container, final et pos, final amy blockAccess, final nf loc, final blk screen) {
        final CustomGuiProperties[] props = CustomGuis.guiProperties[container.ordinal()];
        if (props == null) {
            return loc;
        }
        for (int i = 0; i < props.length; ++i) {
            final CustomGuiProperties prop = props[i];
            if (prop.matchesPos(container, pos, blockAccess, screen)) {
                return prop.getTextureLocation(loc);
            }
        }
        return loc;
    }
    
    private static nf getTextureEntity(final CustomGuiProperties.EnumContainer container, final vg entity, final amy blockAccess, final nf loc) {
        final CustomGuiProperties[] props = CustomGuis.guiProperties[container.ordinal()];
        if (props == null) {
            return loc;
        }
        for (int i = 0; i < props.length; ++i) {
            final CustomGuiProperties prop = props[i];
            if (prop.matchesEntity(container, entity, blockAccess)) {
                return prop.getTextureLocation(loc);
            }
        }
        return loc;
    }
    
    public static void update() {
        CustomGuis.guiProperties = null;
        if (!Config.isCustomGuis()) {
            return;
        }
        final List<List<CustomGuiProperties>> listProps = new ArrayList<List<CustomGuiProperties>>();
        final cer[] rps = Config.getResourcePacks();
        for (int i = rps.length - 1; i >= 0; --i) {
            final cer rp = rps[i];
            update(rp, listProps);
        }
        CustomGuis.guiProperties = propertyListToArray(listProps);
    }
    
    private static CustomGuiProperties[][] propertyListToArray(final List<List<CustomGuiProperties>> listProps) {
        if (listProps.isEmpty()) {
            return null;
        }
        final CustomGuiProperties[][] cgps = new CustomGuiProperties[CustomGuiProperties.EnumContainer.values().length][];
        for (int i = 0; i < cgps.length; ++i) {
            if (listProps.size() > i) {
                final List<CustomGuiProperties> subList = listProps.get(i);
                if (subList != null) {
                    final CustomGuiProperties[] subArr = subList.toArray(new CustomGuiProperties[subList.size()]);
                    cgps[i] = subArr;
                }
            }
        }
        return cgps;
    }
    
    private static void update(final cer rp, final List<List<CustomGuiProperties>> listProps) {
        final String[] paths = ResUtils.collectFiles(rp, "optifine/gui/container/", ".properties", null);
        Arrays.sort(paths);
        for (int i = 0; i < paths.length; ++i) {
            final String name = paths[i];
            Config.dbg("CustomGuis: " + name);
            try {
                final nf locFile = new nf(name);
                final InputStream in = rp.a(locFile);
                if (in == null) {
                    Config.warn("CustomGuis file not found: " + name);
                }
                else {
                    final Properties props = new PropertiesOrdered();
                    props.load(in);
                    in.close();
                    final CustomGuiProperties cgp = new CustomGuiProperties(props, name);
                    if (cgp.isValid(name)) {
                        addToList(cgp, listProps);
                    }
                }
            }
            catch (final FileNotFoundException e) {
                Config.warn("CustomGuis file not found: " + name);
            }
            catch (final Exception e2) {
                e2.printStackTrace();
            }
        }
    }
    
    private static void addToList(final CustomGuiProperties cgp, final List<List<CustomGuiProperties>> listProps) {
        if (cgp.getContainer() == null) {
            warn("Invalid container: " + cgp.getContainer());
            return;
        }
        final int indexContainer = cgp.getContainer().ordinal();
        while (listProps.size() <= indexContainer) {
            listProps.add(null);
        }
        List<CustomGuiProperties> subList = listProps.get(indexContainer);
        if (subList == null) {
            subList = new ArrayList<CustomGuiProperties>();
            listProps.set(indexContainer, subList);
        }
        subList.add(cgp);
    }
    
    public static PlayerControllerOF getPlayerControllerOF() {
        return CustomGuis.playerControllerOF;
    }
    
    public static void setPlayerControllerOF(final PlayerControllerOF playerControllerOF) {
        CustomGuis.playerControllerOF = playerControllerOF;
    }
    
    private static boolean isChristmas() {
        final Calendar calendar = Calendar.getInstance();
        return calendar.get(2) + 1 == 12 && calendar.get(5) >= 24 && calendar.get(5) <= 26;
    }
    
    private static void warn(final String str) {
        Config.warn("[CustomGuis] " + str);
    }
    
    static {
        CustomGuis.mc = Config.getMinecraft();
        CustomGuis.playerControllerOF = null;
        CustomGuis.guiProperties = null;
        CustomGuis.isChristmas = isChristmas();
    }
}
