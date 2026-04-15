// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.config;

import net.ilexiconn.llibrary.LLibrary;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.Gui;
import java.util.function.Consumer;
import net.ilexiconn.llibrary.client.gui.element.ListElement;
import net.ilexiconn.llibrary.client.gui.element.LabelElement;
import net.ilexiconn.llibrary.client.gui.element.IElementGUI;
import net.ilexiconn.llibrary.client.gui.element.ButtonElement;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.ilexiconn.llibrary.client.gui.config.property.ForgeConfigProperty;
import net.minecraftforge.common.config.Property;
import java.util.function.Function;
import java.util.Collection;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.ArrayList;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.Mod;
import net.ilexiconn.llibrary.client.gui.element.Element;
import java.util.Map;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ResourceLocation;
import net.ilexiconn.llibrary.client.gui.element.color.ColorScheme;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.ilexiconn.llibrary.client.gui.ElementGUI;

@SideOnly(Side.CLIENT)
public class ConfigGUI extends ElementGUI
{
    public static final ColorScheme RETURN;
    public static final ColorScheme SIDEBAR;
    public static final ResourceLocation SETTINGS_ICON;
    protected GuiScreen parent;
    protected String parentName;
    protected List<ConfigCategory> categories;
    protected Map<ConfigProperty, Element<ConfigGUI>> propertyElements;
    protected ConfigCategory selectedCategory;
    private Mod mod;
    
    public ConfigGUI(final GuiScreen parent, final Object mod, final Configuration config) {
        this(parent, mod, config, "Mod List");
    }
    
    public ConfigGUI(final GuiScreen parent, final Object mod, final Configuration config, final String parentName) {
        this.categories = new ArrayList<ConfigCategory>();
        this.propertyElements = new HashMap<ConfigProperty, Element<ConfigGUI>>();
        this.parent = parent;
        this.parentName = parentName;
        if (!mod.getClass().isAnnotationPresent((Class<? extends Annotation>)Mod.class)) {
            throw new RuntimeException("@Mod annotation not found in class " + mod + "!");
        }
        this.mod = mod.getClass().getAnnotation(Mod.class);
        if (config != null) {
            this.categories.addAll((Collection<? extends ConfigCategory>)config.getCategoryNames().stream().map(config::getCategory).filter(category -> category.size() > 0).map(category -> {
                final ArrayList<ConfigProperty> configProperties = new ArrayList<ConfigProperty>();
                category.values().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Property property = iterator.next();
                    final ConfigProperty configProperty = ForgeConfigProperty.factory(property);
                    if (configProperty != null) {
                        configProperties.add(configProperty);
                    }
                }
                return new ConfigCategory(category.getQualifiedName(), configProperties);
            }).collect(Collectors.toList()));
        }
    }
    
    public void initElements() {
        this.addElement(new ButtonElement(this, "<", 0.0f, 0.0f, 30, 20, button -> {
            this.field_146297_k.func_147108_a(this.parent);
            return Boolean.valueOf(true);
        }).withColorScheme(this.getReturnButtonColorScheme()));
        this.addElement(new LabelElement(this, this.parentName, 35.0f, 6.0f));
        this.addElement(new LabelElement(this, this.mod.name().toUpperCase() + " SETTINGS", 35.0f, 26.0f));
        final ListElement<ConfigGUI> categoryList = (ListElement<ConfigGUI>)new ListElement(this, 0.0f, 40.0f, 120, this.field_146295_m - 40, this.categories.stream().map((Function<? super Object, ?>)ConfigCategory::getName).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), 20, list -> {
            this.selectedCategory = this.categories.get(list.getSelectedIndex());
            this.propertyElements.values().forEach(this::removeElement);
            this.propertyElements.clear();
            return Boolean.valueOf(true);
        }).withPersistence(true).withColorScheme(this.getSidebarColorScheme());
        categoryList.setSelectedIndex(0);
        this.selectedCategory = this.categories.get(0);
        this.addElement(categoryList);
        this.propertyElements.clear();
    }
    
    @Override
    public void drawScreen(final float mouseX, final float mouseY, final float partialTicks) {
        Gui.func_73734_a(0, 0, this.field_146294_l, 40, this.getTopBackgroundColor());
        Gui.func_73734_a(120, 40, this.field_146294_l, this.field_146295_m, this.getContentBackgroundColor());
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        final int color = this.getAccentColor();
        final float a = (color >> 24 & 0xFF) / 255.0f;
        final float r = (color >> 16 & 0xFF) / 255.0f;
        final float g = (color >> 8 & 0xFF) / 255.0f;
        final float b = (color & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(r, g, b, a);
        GlStateManager.func_179152_a(0.15f, 0.15f, 0.15f);
        this.field_146297_k.func_110434_K().func_110577_a(ConfigGUI.SETTINGS_ICON);
        this.func_73729_b(40, 135, 0, 0, 128, 128);
        GlStateManager.func_179084_k();
        GlStateManager.func_179121_F();
        final int x = 125;
        int y = 45;
        for (final ConfigProperty property : this.selectedCategory.getProperties()) {
            this.field_146289_q.func_78276_b(property.name, x, y, this.getTextColor());
            y += 10;
            if (property.description != null && property.description.length() > 0) {
                this.field_146289_q.func_78276_b(property.description, x, y, this.getTextColor());
                y += 10;
            }
            Element<ConfigGUI> propertyElement = this.propertyElements.get(property);
            if (propertyElement == null) {
                propertyElement = property.provideElement(this, (float)x, (float)y);
                if (propertyElement != null) {
                    this.decoratePropertyElement(propertyElement);
                    this.propertyElements.put(property, propertyElement);
                    this.addElement(propertyElement);
                }
            }
            if (propertyElement != null) {
                y += propertyElement.getHeight() + 4;
            }
        }
    }
    
    @Override
    public void func_146281_b() {
        MinecraftForge.EVENT_BUS.post((Event)new ConfigChangedEvent.OnConfigChangedEvent(this.mod.modid(), (String)null, this.field_146297_k.field_71441_e != null, false));
        super.func_146281_b();
    }
    
    public ColorScheme getReturnButtonColorScheme() {
        return ConfigGUI.RETURN;
    }
    
    public ColorScheme getSidebarColorScheme() {
        return ConfigGUI.SIDEBAR;
    }
    
    public int getTopBackgroundColor() {
        return LLibrary.CONFIG.getPrimaryColor();
    }
    
    public int getContentBackgroundColor() {
        return LLibrary.CONFIG.getColorMode().equals("dark") ? -15132391 : -1;
    }
    
    public int getAccentColor() {
        return LLibrary.CONFIG.getAccentColor();
    }
    
    public int getTextColor() {
        return LLibrary.CONFIG.getTextColor();
    }
    
    public void decoratePropertyElement(final Element<ConfigGUI> element) {
    }
    
    public GuiScreen getParent() {
        return this.parent;
    }
    
    static {
        RETURN = ColorScheme.create(() -> LLibrary.CONFIG.getPrimaryColor(), () -> LLibrary.CONFIG.getSecondaryColor());
        SIDEBAR = ColorScheme.create(() -> LLibrary.CONFIG.getPrimaryColor(), () -> LLibrary.CONFIG.getTertiaryColor());
        SETTINGS_ICON = new ResourceLocation("llibrary", "textures/gui/settings.png");
    }
}
