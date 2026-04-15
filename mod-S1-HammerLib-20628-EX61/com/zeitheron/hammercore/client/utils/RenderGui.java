// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import java.lang.reflect.Field;
import com.zeitheron.hammercore.client.gui.impl.smooth.GuiBrewingStandSmooth;
import net.minecraft.client.gui.inventory.GuiBrewingStand;
import com.zeitheron.hammercore.client.gui.impl.smooth.GuiFurnaceSmooth;
import net.minecraft.client.gui.inventory.GuiFurnace;
import com.zeitheron.hammercore.cfg.HammerCoreConfigs;
import com.zeitheron.hammercore.client.gui.impl.GuiMissingApis;
import com.zeitheron.hammercore.api.RequiredDeps;
import net.minecraft.client.gui.GuiMainMenu;
import com.zeitheron.hammercore.client.gui.impl.GuiCustomizeSkinHC;
import net.minecraft.client.gui.GuiCustomizeSkin;
import net.minecraft.client.gui.GuiScreen;
import com.zeitheron.hammercore.client.gui.impl.GuiConfirmAuthority;
import com.zeitheron.hammercore.client.HCClientOptions;
import net.minecraftforge.client.event.GuiOpenEvent;
import java.util.List;
import net.minecraft.world.World;
import java.util.Map;
import com.zeitheron.hammercore.utils.WorldUtil;
import com.zeitheron.hammercore.tile.TileSyncable;
import net.minecraft.util.math.RayTraceResult;
import com.zeitheron.hammercore.client.HammerCoreClient;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import com.zeitheron.hammercore.lib.zlib.utils.IndexedMap;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderGui
{
    private static final UV hammer;
    private static final ResourceLocation main_menu_widgets;
    private double modListHoverTip;
    public boolean renderF3;
    private final IndexedMap<String, Object> f3Right;
    private Thread mmDwnT;
    
    public RenderGui() {
        this.modListHoverTip = 0.0;
        this.f3Right = new IndexedMap<String, Object>();
    }
    
    @SubscribeEvent
    public void addF3Info(final RenderGameOverlayEvent.Pre event) {
        if (event.getType() == RenderGameOverlayEvent.ElementType.DEBUG) {
            this.renderF3 = true;
        }
    }
    
    @SubscribeEvent
    public void addF3Info(final RenderGameOverlayEvent.Text f3) {
        final RayTraceResult omon = Minecraft.func_71410_x().field_71476_x;
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        if (this.renderF3) {
            List<String> tip = f3.getLeft();
            tip.add(TextFormatting.GOLD + "[HammerCore]" + TextFormatting.RESET + " Approx. Ping: " + HammerCoreClient.ping + " ms.");
            tip = f3.getRight();
            if (world != null && omon != null && omon.field_72313_a == RayTraceResult.Type.BLOCK) {
                final TileSyncable ts = WorldUtil.cast(world.func_175625_s(omon.func_178782_a()), TileSyncable.class);
                if (ts != null) {
                    final String f3r = ts.getF3Registry();
                    if (f3r != null) {
                        final int reg = tip.indexOf(world.func_180495_p(omon.func_178782_a()).func_177230_c().getRegistryName().toString());
                        if (reg != -1) {
                            tip.set(reg, f3r);
                        }
                    }
                    this.f3Right.clear();
                    ts.addProperties(this.f3Right, omon);
                    final List<String> keys = this.f3Right.getKeys();
                    for (int i = 0; i < keys.size(); ++i) {
                        final String key = keys.get(i);
                        final Object val = this.f3Right.get(key);
                        String str = "";
                        if (val instanceof Boolean) {
                            str = new StringBuilder().append((val == Boolean.TRUE) ? TextFormatting.GREEN : TextFormatting.RED).append(val).append("").append(TextFormatting.RESET).toString();
                        }
                        else {
                            str = val + "";
                        }
                        tip.add(key.toLowerCase() + ": " + str);
                    }
                }
            }
            this.renderF3 = false;
        }
    }
    
    @SubscribeEvent
    public void openGui(final GuiOpenEvent evt) {
        final GuiScreen fgui;
        GuiScreen gui = fgui = evt.getGui();
        if (!HCClientOptions.getOptions().checkAuthority()) {
            evt.setGui((GuiScreen)new GuiConfirmAuthority());
            return;
        }
        if (gui instanceof GuiCustomizeSkin) {
            final Field parentScreen = GuiCustomizeSkin.class.getDeclaredFields()[0];
            parentScreen.setAccessible(true);
            try {
                gui = (GuiScreen)parentScreen.get(gui);
                gui = (GuiScreen)new GuiCustomizeSkinHC(gui);
            }
            catch (final Throwable t) {}
        }
        if (gui instanceof GuiMainMenu && !RequiredDeps.allDepsResolved()) {
            gui = new GuiMissingApis();
        }
        if (HammerCoreConfigs.client_smoothVanillaGuis) {
            if (gui instanceof GuiFurnace) {
                final GuiFurnace g = (GuiFurnace)gui;
                gui = (GuiScreen)new GuiFurnaceSmooth(g.field_175383_v, g.field_147086_v);
            }
            if (gui instanceof GuiBrewingStand) {
                final GuiBrewingStand g2 = (GuiBrewingStand)gui;
                gui = (GuiScreen)new GuiBrewingStandSmooth(g2.field_175384_v, g2.field_147013_v);
            }
        }
        if (fgui != gui) {
            evt.setGui(gui);
        }
    }
    
    static {
        hammer = new UV(new ResourceLocation("hammercore", "textures/hammer.png"), 0.0, 0.0, 256.0, 256.0);
        main_menu_widgets = new ResourceLocation("hammercore", "textures/gui/main_menu_widgets.png");
    }
}
