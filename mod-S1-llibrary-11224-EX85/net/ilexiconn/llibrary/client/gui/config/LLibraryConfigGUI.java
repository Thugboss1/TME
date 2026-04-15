// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.config;

import net.ilexiconn.llibrary.client.gui.element.ColorElement;
import net.ilexiconn.llibrary.server.property.IIntProperty;
import net.ilexiconn.llibrary.client.gui.element.CheckboxElement;
import net.ilexiconn.llibrary.server.property.IBooleanProperty;
import net.ilexiconn.llibrary.client.gui.element.Element;
import java.util.ArrayList;
import net.minecraftforge.common.config.Configuration;
import net.ilexiconn.llibrary.LLibrary;
import net.minecraft.client.gui.GuiScreen;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class LLibraryConfigGUI extends ConfigGUI
{
    private static final List<ConfigProperty> GENERAL_PROPERTIES;
    private static final List<ConfigProperty> APPEARANCE_PROPERTIES;
    
    public LLibraryConfigGUI(final GuiScreen parent) {
        super(parent, LLibrary.INSTANCE, null);
        this.categories.add(new ConfigCategory("General", LLibraryConfigGUI.GENERAL_PROPERTIES));
        this.categories.add(new ConfigCategory("Appearance", LLibraryConfigGUI.APPEARANCE_PROPERTIES));
    }
    
    @Override
    public void func_146281_b() {
        LLibrary.CONFIG.save();
        super.func_146281_b();
    }
    
    static {
        GENERAL_PROPERTIES = new ArrayList<ConfigProperty>();
        APPEARANCE_PROPERTIES = new ArrayList<ConfigProperty>();
        LLibraryConfigGUI.GENERAL_PROPERTIES.add(new ConfigProperty("Patreon Effects") {
            @Override
            public Element<ConfigGUI> provideElement(final ConfigGUI gui, final float x, final float y) {
                return new CheckboxElement<ConfigGUI>(gui, x, y, new IBooleanProperty() {
                    @Override
                    public boolean getBoolean() {
                        return LLibrary.CONFIG.hasPatreonEffects();
                    }
                    
                    @Override
                    public void setBoolean(final boolean value) {
                        LLibrary.CONFIG.setPatreonEffects(value);
                    }
                    
                    @Override
                    public boolean isValidBoolean(final boolean value) {
                        return true;
                    }
                });
            }
        });
        LLibraryConfigGUI.GENERAL_PROPERTIES.add(new ConfigProperty("Version Checker") {
            @Override
            public Element<ConfigGUI> provideElement(final ConfigGUI gui, final float x, final float y) {
                return new CheckboxElement<ConfigGUI>(gui, x, y, new IBooleanProperty() {
                    @Override
                    public boolean getBoolean() {
                        return LLibrary.CONFIG.hasVersionCheck();
                    }
                    
                    @Override
                    public void setBoolean(final boolean value) {
                        LLibrary.CONFIG.setVersionCheck(value);
                    }
                    
                    @Override
                    public boolean isValidBoolean(final boolean value) {
                        return true;
                    }
                });
            }
        });
        LLibraryConfigGUI.GENERAL_PROPERTIES.add(new ConfigProperty("Survival Tabs Always Visible") {
            @Override
            public Element<ConfigGUI> provideElement(final ConfigGUI gui, final float x, final float y) {
                return new CheckboxElement<ConfigGUI>(gui, x, y, new IBooleanProperty() {
                    @Override
                    public boolean getBoolean() {
                        return LLibrary.CONFIG.areTabsAlwaysVisible();
                    }
                    
                    @Override
                    public void setBoolean(final boolean value) {
                        LLibrary.CONFIG.setTabsAlwaysVisible(value);
                    }
                    
                    @Override
                    public boolean isValidBoolean(final boolean value) {
                        return true;
                    }
                });
            }
        });
        LLibraryConfigGUI.GENERAL_PROPERTIES.add(new ConfigProperty("Survival Tabs Left Side") {
            @Override
            public Element<ConfigGUI> provideElement(final ConfigGUI gui, final float x, final float y) {
                return new CheckboxElement<ConfigGUI>(gui, x, y, new IBooleanProperty() {
                    @Override
                    public boolean getBoolean() {
                        return LLibrary.CONFIG.areTabsLeftSide();
                    }
                    
                    @Override
                    public void setBoolean(final boolean value) {
                        LLibrary.CONFIG.setTabsLeftSide(value);
                    }
                    
                    @Override
                    public boolean isValidBoolean(final boolean value) {
                        return true;
                    }
                });
            }
        });
        LLibraryConfigGUI.APPEARANCE_PROPERTIES.add(new ConfigProperty("Accent Color") {
            @Override
            public Element<ConfigGUI> provideElement(final ConfigGUI gui, final float x, final float y) {
                return new ColorElement<ConfigGUI>(gui, x, y, 195, 149, new IIntProperty() {
                    @Override
                    public int getInt() {
                        return LLibrary.CONFIG.getAccentColor();
                    }
                    
                    @Override
                    public void setInt(final int value) {
                        LLibrary.CONFIG.setAccentColor(value);
                    }
                    
                    @Override
                    public boolean isValidInt(final int value) {
                        return true;
                    }
                });
            }
        });
        LLibraryConfigGUI.APPEARANCE_PROPERTIES.add(new ConfigProperty("Dark Mode") {
            @Override
            public Element<ConfigGUI> provideElement(final ConfigGUI gui, final float x, final float y) {
                return new CheckboxElement<ConfigGUI>(gui, x, y, new IBooleanProperty() {
                    @Override
                    public boolean getBoolean() {
                        return LLibrary.CONFIG.getColorMode().equals("dark");
                    }
                    
                    @Override
                    public void setBoolean(final boolean value) {
                        LLibrary.CONFIG.setColorMode(value ? "dark" : "light");
                    }
                    
                    @Override
                    public boolean isValidBoolean(final boolean value) {
                        return true;
                    }
                });
            }
        });
    }
}
