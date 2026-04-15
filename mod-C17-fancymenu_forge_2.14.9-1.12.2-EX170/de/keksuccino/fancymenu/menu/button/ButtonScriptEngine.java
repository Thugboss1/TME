// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.button;

import java.util.ArrayList;
import java.util.HashMap;
import de.keksuccino.fancymenu.menu.button.buttonactions.LegacyButtonActions;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import de.keksuccino.fancymenu.menu.fancy.helper.MenuReloadedEvent;
import java.util.Locale;
import de.keksuccino.fancymenu.api.buttonaction.ButtonActionContainer;
import java.io.InputStream;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerBase;
import java.util.Iterator;
import de.keksuccino.fancymenu.api.buttonaction.ButtonActionRegistry;
import de.keksuccino.fancymenu.menu.world.LastWorldHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.CustomizationHelper;
import java.nio.file.StandardCopyOption;
import java.nio.file.CopyOption;
import java.nio.file.Paths;
import java.net.URL;
import de.keksuccino.konkrete.file.FileUtils;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMNotificationPopup;
import de.keksuccino.konkrete.localization.Locals;
import java.awt.Color;
import de.keksuccino.fancymenu.menu.guiconstruction.GuiConstructor;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiLoader;
import de.keksuccino.fancymenu.menu.animation.AdvancedAnimation;
import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerRegistry;
import net.minecraft.world.WorldSettings;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.ServerData;
import de.keksuccino.fancymenu.mixin.client.IMixinServerList;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.client.event.ClientChatEvent;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.input.CharacterFilter;
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderParser;
import java.io.File;
import com.google.common.io.Files;
import de.keksuccino.fancymenu.FancyMenu;
import net.minecraftforge.common.MinecraftForge;
import java.util.Map;
import java.util.List;

public class ButtonScriptEngine
{
    private static final List<String> LEGACY_IDENTIFIERS;
    private static Map<String, ButtonScript> scripts;
    private static boolean init;
    
    public static void init() {
        if (!ButtonScriptEngine.init) {
            ButtonScriptEngine.init = true;
            MinecraftForge.EVENT_BUS.register((Object)new ButtonScriptEngine());
            updateButtonScripts();
        }
    }
    
    public static void updateButtonScripts() {
        ButtonScriptEngine.scripts.clear();
        if (!FancyMenu.getButtonScriptPath().exists()) {
            FancyMenu.getButtonScriptPath().mkdirs();
        }
        for (final File f : FancyMenu.getButtonScriptPath().listFiles()) {
            if (f.isFile() && f.getPath().toLowerCase().endsWith(".txt")) {
                ButtonScriptEngine.scripts.put(Files.getNameWithoutExtension(f.getPath()), new ButtonScript(f));
            }
        }
    }
    
    public static void runButtonScript(final String name) {
        if (ButtonScriptEngine.scripts.containsKey(name)) {
            ButtonScriptEngine.scripts.get(name).runScript();
        }
    }
    
    public static Map<String, ButtonScript> getButtonScripts() {
        return ButtonScriptEngine.scripts;
    }
    
    public static void runButtonAction(final String action, String value) {
        try {
            if (value != null) {
                value = PlaceholderParser.replacePlaceholders(value);
            }
            if (action.equalsIgnoreCase("openlink")) {
                value = CharacterFilter.getUrlCharacterFilter().filterForAllowedChars(value);
                openWebLink(StringUtils.convertFormatCodes(value, "§", "&"));
            }
            if (action.equalsIgnoreCase("sendmessage") && Minecraft.func_71410_x().field_71441_e != null && !MinecraftForge.EVENT_BUS.post((Event)new ClientChatEvent(value))) {
                Minecraft.func_71410_x().field_71439_g.func_71165_d(value);
            }
            if (action.equalsIgnoreCase("quitgame")) {
                Minecraft.func_71410_x().func_71400_g();
            }
            if (action.equalsIgnoreCase("joinserver")) {
                ServerData d = null;
                final ServerList l = new ServerList(Minecraft.func_71410_x());
                l.func_78853_a();
                for (final ServerData data : ((IMixinServerList)l).getServersFancyMenu()) {
                    if (data.field_78845_b.equals(value)) {
                        d = data;
                        break;
                    }
                }
                if (d == null) {
                    d = new ServerData(value, value, false);
                    l.func_78849_a(d);
                    l.func_78855_b();
                }
                Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiConnecting(Minecraft.func_71410_x().field_71462_r, Minecraft.func_71410_x(), d));
            }
            if (action.equalsIgnoreCase("loadworld") && Minecraft.func_71410_x().func_71359_d().func_90033_f(value)) {
                Minecraft.func_71410_x().func_71371_a(value, value, (WorldSettings)null);
            }
            if (action.equalsIgnoreCase("openfile")) {
                final File f = new File(value.replace("\\", "/"));
                if (f.exists()) {
                    openFile(f);
                }
            }
            if (action.equalsIgnoreCase("prevbackground")) {
                final MenuHandlerBase handler = MenuHandlerRegistry.getLastActiveHandler();
                if (handler != null) {
                    final int cur = handler.getCurrentBackgroundAnimationId();
                    if (cur > 0) {
                        for (final IAnimationRenderer an : handler.backgroundAnimations()) {
                            if (an instanceof AdvancedAnimation) {
                                ((AdvancedAnimation)an).stopAudio();
                            }
                        }
                        handler.setBackgroundAnimation(cur - 1);
                    }
                }
            }
            if (action.equalsIgnoreCase("nextbackground")) {
                final MenuHandlerBase handler = MenuHandlerRegistry.getLastActiveHandler();
                if (handler != null) {
                    final int cur = handler.getCurrentBackgroundAnimationId();
                    if (cur < handler.backgroundAnimations().size() - 1) {
                        for (final IAnimationRenderer an : handler.backgroundAnimations()) {
                            if (an instanceof AdvancedAnimation) {
                                ((AdvancedAnimation)an).stopAudio();
                            }
                        }
                        handler.setBackgroundAnimation(cur + 1);
                    }
                }
            }
            if (action.equalsIgnoreCase("opencustomgui") && CustomGuiLoader.guiExists(value)) {
                Minecraft.func_71410_x().func_147108_a((GuiScreen)CustomGuiLoader.getGui(value, Minecraft.func_71410_x().field_71462_r, null));
            }
            if (action.equalsIgnoreCase("opengui")) {
                try {
                    if (CustomGuiLoader.guiExists(value)) {
                        Minecraft.func_71410_x().func_147108_a((GuiScreen)CustomGuiLoader.getGui(value, Minecraft.func_71410_x().field_71462_r, null));
                    }
                    else {
                        final GuiScreen s = GuiConstructor.tryToConstruct(MenuCustomization.getValidMenuIdentifierFor(value));
                        if (s != null) {
                            Minecraft.func_71410_x().func_147108_a(s);
                        }
                        else {
                            PopupHandler.displayPopup((Popup)new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, new String[] { Locals.localize("custombuttons.action.opengui.cannotopengui", new String[0]) }));
                        }
                    }
                }
                catch (final Exception e) {
                    PopupHandler.displayPopup((Popup)new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, new String[] { Locals.localize("custombuttons.action.opengui.cannotopengui", new String[0]) }));
                    e.printStackTrace();
                }
            }
            if (action.equalsIgnoreCase("movefile") && value.contains(";")) {
                final String from = cleanPath(value.split("[;]", 2)[0]);
                final String to = cleanPath(value.split("[;]", 2)[1]);
                final File toFile = new File(to);
                final File fromFile = new File(from);
                FileUtils.moveFile(fromFile, toFile);
            }
            if (action.equalsIgnoreCase("copyfile") && value.contains(";")) {
                final String from = cleanPath(value.split("[;]", 2)[0]);
                final String to = cleanPath(value.split("[;]", 2)[1]);
                final File toFile = new File(to);
                final File fromFile = new File(from);
                FileUtils.copyFile(fromFile, toFile);
            }
            if (action.equalsIgnoreCase("deletefile")) {
                final File f = new File(cleanPath(value));
                if (f.exists() && f.delete()) {
                    for (int i = 0; f.exists() && i < 100; ++i) {
                        Thread.sleep(100L);
                    }
                }
            }
            if (action.equalsIgnoreCase("renamefile") && value.contains(";")) {
                final String path = cleanPath(value.split("[;]", 2)[0]);
                final String name = value.split("[;]", 2)[1];
                final File f2 = new File(path);
                if (f2.exists()) {
                    final String parent = f2.getParent();
                    if (parent != null) {
                        f2.renameTo(new File(parent + "/" + name));
                    }
                    else {
                        f2.renameTo(new File(name));
                    }
                }
            }
            if (action.equalsIgnoreCase("downloadfile") && value.contains(";")) {
                final String url = StringUtils.convertFormatCodes(cleanPath(value.split("[;]", 2)[0]), "§", "&");
                final String path2 = cleanPath(value.split("[;]", 2)[1]);
                final File f2 = new File(path2);
                if (!f2.exists()) {
                    f2.mkdirs();
                }
                final InputStream in = new URL(url).openStream();
                java.nio.file.Files.copy(in, Paths.get(new File(path2).toURI()), StandardCopyOption.REPLACE_EXISTING);
            }
            if (action.equalsIgnoreCase("unpackzip") && value.contains(";")) {
                final String zipPath = cleanPath(value.split("[;]", 2)[0]);
                final String outputDir = cleanPath(value.split("[;]", 2)[1]);
                FileUtils.unpackZip(zipPath, outputDir);
            }
            if (action.equalsIgnoreCase("reloadmenu")) {
                CustomizationHelper.reloadSystemAndMenu();
            }
            if (action.equalsIgnoreCase("runscript") && ButtonScriptEngine.scripts.containsKey(value)) {
                runButtonScript(value);
            }
            if (action.equalsIgnoreCase("mutebackgroundsounds") && value != null) {
                if (value.equalsIgnoreCase("true")) {
                    FancyMenu.config.setValue("playbackgroundsounds", Boolean.valueOf(false));
                    MenuCustomization.stopSounds();
                }
                if (value.equalsIgnoreCase("false")) {
                    FancyMenu.config.setValue("playbackgroundsounds", Boolean.valueOf(true));
                    CustomizationHelper.reloadSystemAndMenu();
                }
            }
            if (action.equalsIgnoreCase("runcmd")) {
                runCMD(value);
            }
            if (action.equalsIgnoreCase("closegui")) {
                Minecraft.func_71410_x().func_147108_a((GuiScreen)null);
            }
            if (action.equalsIgnoreCase("copytoclipboard")) {
                GuiScreen.func_146275_d(value);
            }
            if (action.equalsIgnoreCase("mimicbutton")) {
                if (value != null && value.contains(":")) {
                    if (!ButtonMimeHandler.executeButtonAction(value)) {
                        PopupHandler.displayPopup((Popup)new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, new String[] { Locals.localize("fancymenu.custombutton.action.mimicbutton.unabletoexecute", new String[0]) }));
                    }
                }
                else {
                    PopupHandler.displayPopup((Popup)new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, new String[] { Locals.localize("fancymenu.custombutton.action.mimicbutton.unabletoexecute", new String[0]) }));
                }
            }
            if (action.equalsIgnoreCase("join_last_world") && !LastWorldHandler.getLastWorld().equals("")) {
                if (!LastWorldHandler.isLastWorldServer()) {
                    final File f = new File(LastWorldHandler.getLastWorld());
                    if (Minecraft.func_71410_x().func_71359_d().func_90033_f(f.getName())) {
                        Minecraft.func_71410_x().func_71371_a(f.getName(), f.getName(), (WorldSettings)null);
                    }
                }
                else {
                    final String ipRaw = LastWorldHandler.getLastWorld().replace(" ", "");
                    ServerData d2 = null;
                    final ServerList j = new ServerList(Minecraft.func_71410_x());
                    j.func_78853_a();
                    for (final ServerData data2 : ((IMixinServerList)j).getServersFancyMenu()) {
                        if (data2.field_78845_b.equals(ipRaw)) {
                            d2 = data2;
                            break;
                        }
                    }
                    if (d2 == null) {
                        d2 = new ServerData(ipRaw, ipRaw, false);
                        j.func_78849_a(d2);
                        j.func_78855_b();
                    }
                    Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiConnecting(Minecraft.func_71410_x().field_71462_r, Minecraft.func_71410_x(), d2));
                }
            }
            if (ButtonScriptEngine.LEGACY_IDENTIFIERS.contains(action)) {
                return;
            }
            final ButtonActionContainer c = ButtonActionRegistry.getActionByName(action);
            if (c != null) {
                if (c.hasValue()) {
                    c.execute(value);
                }
                else {
                    c.execute(null);
                }
            }
        }
        catch (final Exception e) {
            System.out.println("################ ERROR [FANCYMENU] ################");
            System.out.println("An error happened while trying to execute a button action!");
            System.out.println("Action: " + action);
            System.out.println("Value: " + value);
            System.out.println("###################################################");
            e.printStackTrace();
        }
    }
    
    private static void openWebLink(String url) {
        try {
            final String s = System.getProperty("os.name").toLowerCase(Locale.ROOT);
            final URL u = new URL(url);
            if (!Minecraft.field_142025_a) {
                if (s.contains("win")) {
                    Runtime.getRuntime().exec(new String[] { "rundll32", "url.dll,FileProtocolHandler", url });
                }
                else {
                    if (u.getProtocol().equals("file")) {
                        url = url.replace("file:", "file://");
                    }
                    Runtime.getRuntime().exec(new String[] { "xdg-open", url });
                }
            }
            else {
                Runtime.getRuntime().exec(new String[] { "open", url });
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    private static void openFile(final File f) {
        try {
            openWebLink(f.toURI().toURL().toString());
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    private static boolean isMacOS() {
        return Minecraft.field_142025_a;
    }
    
    private static boolean isWindows() {
        final String s = System.getProperty("os.name").toLowerCase(Locale.ROOT);
        return s.contains("win");
    }
    
    private static void runCMD(String cmd) {
        try {
            if (cmd != null) {
                cmd = cmd.replace("];", "%e%;");
                cmd = cmd.replace("[windows:", "%s%windows:");
                cmd = cmd.replace("[macos:", "%s%macos:");
                cmd = cmd.replace("[linux:", "%s%linux:");
                if (cmd.contains("%s%") && cmd.contains("%e%;")) {
                    String s = null;
                    if (isMacOS()) {
                        if (cmd.contains("%s%macos:")) {
                            s = cmd.split("%s%macos:", 2)[1];
                        }
                    }
                    else if (isWindows()) {
                        if (cmd.contains("%s%windows:")) {
                            s = cmd.split("%s%windows:", 2)[1];
                        }
                    }
                    else if (cmd.contains("%s%linux:")) {
                        s = cmd.split("%s%linux:", 2)[1];
                    }
                    if (s != null) {
                        if (s.contains("%e%;")) {
                            s = s.split("%e%;", 2)[0];
                            Runtime.getRuntime().exec(s);
                        }
                    }
                    else {
                        System.out.println("############## ERROR [FANCYMENU] ##############");
                        System.out.println("Invalid value for 'runcmd' button action!");
                        System.out.println("Missing OS name in '" + cmd.replace("%s%", "[").replace("%e%", "]") + "'!");
                        System.out.println("###############################################");
                    }
                }
                else {
                    Runtime.getRuntime().exec(cmd);
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    private static String cleanPath(final String path) {
        int i = 0;
        for (final char c : path.toCharArray()) {
            if (c != " ".charAt(0)) {
                break;
            }
            ++i;
        }
        if (i <= path.length()) {
            return path.substring(i).replace("\\", "/");
        }
        return "";
    }
    
    @SubscribeEvent
    public void onMenuReload(final MenuReloadedEvent e) {
        updateButtonScripts();
    }
    
    static {
        LEGACY_IDENTIFIERS = LegacyButtonActions.getLegacyIdentifiers();
        ButtonScriptEngine.scripts = new HashMap<String, ButtonScript>();
        ButtonScriptEngine.init = false;
    }
    
    public static class ButtonScript
    {
        public final File script;
        public final List<String> actions;
        public final List<String> values;
        
        public ButtonScript(final File script) {
            this.actions = new ArrayList<String>();
            this.values = new ArrayList<String>();
            this.script = script;
            for (final String s : FileUtils.getFileLines(script)) {
                String action = "";
                String value = "";
                if (s.contains(":")) {
                    action = s.split("[:]", 2)[0].replace(" ", "");
                    value = s.split("[:]", 2)[1];
                }
                else {
                    action = s.replace(" ", "");
                }
                this.actions.add(action);
                this.values.add(value);
            }
        }
        
        public void runScript() {
            if (!this.actions.isEmpty()) {
                for (int i = 0; i <= this.actions.size() - 1; ++i) {
                    ButtonScriptEngine.runButtonAction(this.actions.get(i), this.values.get(i));
                }
            }
        }
    }
    
    public static class ActionContainer
    {
        public volatile String action;
        public volatile String value;
        
        public ActionContainer(final String action, final String value) {
            this.action = action;
            this.value = value;
        }
        
        public void execute() {
            try {
                ButtonScriptEngine.runButtonAction(this.action, this.value);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
    }
}
