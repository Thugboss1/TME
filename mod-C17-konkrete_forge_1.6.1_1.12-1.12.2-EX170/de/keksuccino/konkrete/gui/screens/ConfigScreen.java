// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.gui.screens;

import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.konkrete.input.CharacterFilter;
import de.keksuccino.konkrete.gui.content.AdvancedTextField;
import de.keksuccino.konkrete.input.MouseInput;
import net.minecraft.client.gui.GuiButton;
import de.keksuccino.konkrete.rendering.RenderUtils;
import de.keksuccino.konkrete.input.StringUtils;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.konkrete.config.ConfigEntry;
import de.keksuccino.konkrete.gui.content.scrollarea.ScrollAreaEntry;
import java.util.HashMap;
import java.awt.Color;
import java.util.Map;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.konkrete.gui.content.scrollarea.ScrollArea;
import de.keksuccino.konkrete.config.Config;
import net.minecraft.client.gui.GuiScreen;

public class ConfigScreen extends GuiScreen
{
    protected Config config;
    protected ScrollArea configList;
    protected GuiScreen parent;
    protected String title;
    protected AdvancedButton doneBtn;
    protected String activeDescription;
    protected Map<String, String> descriptions;
    protected static final Color ENTRY_BACKGROUND_COLOR;
    protected static final Color SCREEN_BACKGROUND_COLOR;
    protected static final Color HEADER_FOOTER_COLOR;
    
    public ConfigScreen(final Config config, final String title, final GuiScreen parent) {
        this.activeDescription = null;
        this.descriptions = new HashMap<String, String>();
        this.config = config;
        this.parent = parent;
        this.title = title;
        this.configList = new ScrollArea(0, 50, 300, 0);
        this.configList.backgroundColor = ConfigScreen.ENTRY_BACKGROUND_COLOR;
        for (final String s : this.config.getCategorys()) {
            this.configList.addEntry(new CategoryConfigScrollAreaEntry(this.configList, s));
            for (final ConfigEntry e : this.config.getEntrysForCategory(s)) {
                if (e.getType() == ConfigEntry.EntryType.STRING) {
                    this.configList.addEntry(new StringConfigScrollAreaEntry(this.configList, e));
                }
                if (e.getType() == ConfigEntry.EntryType.INTEGER) {
                    this.configList.addEntry(new IntegerConfigScrollAreaEntry(this.configList, e));
                }
                if (e.getType() == ConfigEntry.EntryType.DOUBLE) {
                    this.configList.addEntry(new DoubleConfigScrollAreaEntry(this.configList, e));
                }
                if (e.getType() == ConfigEntry.EntryType.FLOAT) {
                    this.configList.addEntry(new FloatConfigScrollAreaEntry(this.configList, e));
                }
                if (e.getType() == ConfigEntry.EntryType.LONG) {
                    this.configList.addEntry(new LongConfigScrollAreaEntry(this.configList, e));
                }
                if (e.getType() == ConfigEntry.EntryType.BOOLEAN) {
                    this.configList.addEntry(new BooleanConfigScrollAreaEntry(this.configList, e));
                }
            }
        }
        colorizeButton(this.doneBtn = new AdvancedButton(0, 0, 100, 20, Locals.localize("popup.done", new String[0]), true, press -> Minecraft.func_71410_x().func_147108_a(this.parent)));
        this.doneBtn.ignoreBlockedInput = true;
        this.doneBtn.ignoreLeftMouseDownClickBlock = true;
    }
    
    public void func_73866_w_() {
        this.configList.x = this.field_146294_l / 2 - 150;
        this.configList.height = this.field_146295_m - 100;
    }
    
    public void func_146281_b() {
        this.saveConfig();
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        GlStateManager.func_179147_l();
        func_73734_a(0, 0, this.field_146294_l, this.field_146295_m, ConfigScreen.SCREEN_BACKGROUND_COLOR.getRGB());
        this.configList.render();
        func_73734_a(0, 0, this.field_146294_l, 50, ConfigScreen.HEADER_FOOTER_COLOR.getRGB());
        if (this.title != null) {
            this.func_73731_b(font, this.title, this.field_146294_l / 2 - font.func_78256_a(this.title) / 2, 20, Color.WHITE.getRGB());
        }
        func_73734_a(0, this.field_146295_m - 50, this.field_146294_l, this.field_146295_m, ConfigScreen.HEADER_FOOTER_COLOR.getRGB());
        this.doneBtn.field_146128_h = this.field_146294_l / 2 - this.doneBtn.field_146120_f / 2;
        this.doneBtn.field_146129_i = this.field_146295_m - 35;
        this.doneBtn.func_191745_a(Minecraft.func_71410_x(), mouseX, mouseY, partialTicks);
        super.func_73863_a(mouseX, mouseY, partialTicks);
        for (final ScrollAreaEntry e : this.configList.getEntries()) {
            if (e instanceof ConfigScrollAreaEntry && e.isHovered()) {
                final String name = ((ConfigScrollAreaEntry)e).configEntry.getName();
                if (!this.descriptions.containsKey(name)) {
                    continue;
                }
                if (!ConfigScrollAreaEntry.isHeaderFooterHovered()) {
                    renderDescription(this.descriptions.get(name), mouseX, mouseY);
                    break;
                }
                break;
            }
        }
    }
    
    public void setValueDescription(final String valueName, final String desc) {
        this.descriptions.put(valueName, desc);
    }
    
    public void setCategoryDisplayName(final String categoryName, final String displayName) {
        final CategoryConfigScrollAreaEntry e = this.getCategoryEntryByName(categoryName);
        if (e != null) {
            e.displayName = displayName;
        }
    }
    
    public void setValueDisplayName(final String valueName, final String displayName) {
        final ConfigScrollAreaEntry e = this.getEntryByValueName(valueName);
        if (e != null) {
            e.displayName = displayName;
        }
    }
    
    protected ConfigScrollAreaEntry getEntryByValueName(final String valueName) {
        for (final ScrollAreaEntry e : this.configList.getEntries()) {
            if (e instanceof ConfigScrollAreaEntry && ((ConfigScrollAreaEntry)e).configEntry.getName().equals(valueName)) {
                return (ConfigScrollAreaEntry)e;
            }
        }
        return null;
    }
    
    protected CategoryConfigScrollAreaEntry getCategoryEntryByName(final String categoryName) {
        for (final ScrollAreaEntry e : this.configList.getEntries()) {
            if (e instanceof CategoryConfigScrollAreaEntry && ((CategoryConfigScrollAreaEntry)e).category.equals(categoryName)) {
                return (CategoryConfigScrollAreaEntry)e;
            }
        }
        return null;
    }
    
    protected void saveConfig() {
        for (final ScrollAreaEntry e : this.configList.getEntries()) {
            if (e instanceof ConfigScrollAreaEntry) {
                ((ConfigScrollAreaEntry)e).onSave();
            }
        }
        this.config.syncConfig();
    }
    
    protected static void renderDescription(final String description, int mouseX, int mouseY) {
        if (description != null) {
            int width = 10;
            int height = 10;
            final String[] splitLines;
            final String[] desc = splitLines = StringUtils.splitLines(description, "%n%");
            for (final String s : splitLines) {
                final int i = Minecraft.func_71410_x().field_71466_p.func_78256_a(s) + 10;
                if (i > width) {
                    width = i;
                }
                height += 10;
            }
            mouseX += 5;
            mouseY += 5;
            if (Minecraft.func_71410_x().field_71462_r.field_146294_l < mouseX + width) {
                mouseX -= width + 10;
            }
            if (Minecraft.func_71410_x().field_71462_r.field_146295_m < mouseY + height) {
                mouseY -= height + 10;
            }
            RenderUtils.setZLevelPre(600);
            renderDescriptionBackground(mouseX, mouseY, width, height);
            GlStateManager.func_179147_l();
            int i2 = 5;
            for (final String s2 : desc) {
                Minecraft.func_71410_x().field_71466_p.func_175063_a(s2, (float)(mouseX + 5), (float)(mouseY + i2), Color.WHITE.getRGB());
                i2 += 10;
            }
            RenderUtils.setZLevelPost();
            GlStateManager.func_179084_k();
        }
    }
    
    protected static void renderDescriptionBackground(final int x, final int y, final int width, final int height) {
        func_73734_a(x, y, x + width, y + height, new Color(26, 26, 26, 250).getRGB());
    }
    
    protected static void colorizeButton(final AdvancedButton b) {
        b.setBackgroundColor(new Color(100, 100, 100), new Color(130, 130, 130), new Color(180, 180, 180), new Color(199, 199, 199), 1);
    }
    
    static {
        ENTRY_BACKGROUND_COLOR = new Color(92, 92, 92);
        SCREEN_BACKGROUND_COLOR = new Color(54, 54, 54);
        HEADER_FOOTER_COLOR = new Color(33, 33, 33);
    }
    
    protected abstract static class ConfigScrollAreaEntry extends ScrollAreaEntry
    {
        protected ConfigEntry configEntry;
        protected FontRenderer font;
        protected String displayName;
        
        public ConfigScrollAreaEntry(final ScrollArea parent, final ConfigEntry configEntry) {
            super(parent);
            this.font = Minecraft.func_71410_x().field_71466_p;
            this.configEntry = configEntry;
        }
        
        @Override
        public void renderEntry() {
            final int center = this.x + this.getWidth() / 2;
            func_73734_a(this.x, this.y, this.x + this.getWidth(), this.y + this.getHeight(), ConfigScreen.ENTRY_BACKGROUND_COLOR.getRGB());
            if (this.displayName != null) {
                final int nameWidth = this.font.func_78256_a(this.displayName);
                this.func_73731_b(this.font, this.displayName, center - nameWidth - 10, this.y + 10, Color.WHITE.getRGB());
            }
            else {
                final int nameWidth = this.font.func_78256_a(this.configEntry.getName());
                this.func_73731_b(this.font, this.configEntry.getName(), center - nameWidth - 10, this.y + 10, Color.WHITE.getRGB());
            }
        }
        
        @Override
        public int getHeight() {
            return 26;
        }
        
        protected abstract void onSave();
        
        public static boolean isHeaderFooterHovered() {
            final GuiScreen s = Minecraft.func_71410_x().field_71462_r;
            if (s != null) {
                final int mouseX = MouseInput.getMouseX();
                final int mouseY = MouseInput.getMouseY();
                final int minXHeaderFooter = 0;
                final int maxXHeaderFooter = s.field_146294_l;
                final int minYHeader = 0;
                final int maxYHeader = 50;
                final int minYFooter = s.field_146295_m - 50;
                final int maxYFooter = s.field_146295_m;
                if (mouseX >= minXHeaderFooter && mouseX <= maxXHeaderFooter && mouseY >= minYHeader && mouseY <= maxYHeader) {
                    return true;
                }
                if (mouseX >= minXHeaderFooter && mouseX <= maxXHeaderFooter && mouseY >= minYFooter && mouseY <= maxYFooter) {
                    return true;
                }
            }
            return false;
        }
    }
    
    protected static class StringConfigScrollAreaEntry extends ConfigScrollAreaEntry
    {
        private AdvancedTextField input;
        
        public StringConfigScrollAreaEntry(final ScrollArea parent, final ConfigEntry configEntry) {
            super(parent, configEntry);
            (this.input = new AdvancedTextField(this.font, 0, 0, 100, 20, true, null)).func_146203_f(10000);
            this.input.func_146180_a(configEntry.getValue());
        }
        
        @Override
        public void render() {
            super.render();
            final int center = this.x + this.getWidth() / 2;
            this.input.field_146209_f = center + 10;
            this.input.field_146210_g = this.y + 3;
            this.input.func_146194_f();
        }
        
        @Override
        protected void onSave() {
            this.configEntry.setValue(this.input.func_146179_b());
        }
    }
    
    protected static class IntegerConfigScrollAreaEntry extends ConfigScrollAreaEntry
    {
        private AdvancedTextField input;
        
        public IntegerConfigScrollAreaEntry(final ScrollArea parent, final ConfigEntry configEntry) {
            super(parent, configEntry);
            (this.input = new AdvancedTextField(this.font, 0, 0, 100, 20, true, CharacterFilter.getIntegerCharacterFiler())).func_146203_f(10000);
            this.input.func_146180_a(configEntry.getValue());
        }
        
        @Override
        public void render() {
            super.render();
            final int center = this.x + this.getWidth() / 2;
            this.input.field_146209_f = center + 10;
            this.input.field_146210_g = this.y + 3;
            this.input.func_146194_f();
        }
        
        @Override
        protected void onSave() {
            if (MathUtils.isInteger(this.input.func_146179_b())) {
                this.configEntry.setValue(this.input.func_146179_b());
            }
            else {
                System.out.println("################ ERROR [KONKRETE] ################");
                System.out.println("Unable to save value to config! Invalid value type!");
                System.out.println("Value: " + this.input.func_146179_b());
                System.out.println("Variable Type: INTEGER");
                System.out.println("##################################################");
            }
        }
    }
    
    protected static class DoubleConfigScrollAreaEntry extends ConfigScrollAreaEntry
    {
        private AdvancedTextField input;
        
        public DoubleConfigScrollAreaEntry(final ScrollArea parent, final ConfigEntry configEntry) {
            super(parent, configEntry);
            (this.input = new AdvancedTextField(this.font, 0, 0, 100, 20, true, CharacterFilter.getDoubleCharacterFiler())).func_146203_f(10000);
            this.input.func_146180_a(configEntry.getValue());
        }
        
        @Override
        public void render() {
            super.render();
            final int center = this.x + this.getWidth() / 2;
            this.input.field_146209_f = center + 10;
            this.input.field_146210_g = this.y + 3;
            this.input.func_146194_f();
        }
        
        @Override
        protected void onSave() {
            if (MathUtils.isDouble(this.input.func_146179_b())) {
                this.configEntry.setValue(this.input.func_146179_b());
            }
            else {
                System.out.println("################ ERROR [KONKRETE] ################");
                System.out.println("Unable to save value to config! Invalid value type!");
                System.out.println("Value: " + this.input.func_146179_b());
                System.out.println("Variable Type: DOUBLE");
                System.out.println("##################################################");
            }
        }
    }
    
    protected static class LongConfigScrollAreaEntry extends ConfigScrollAreaEntry
    {
        private AdvancedTextField input;
        
        public LongConfigScrollAreaEntry(final ScrollArea parent, final ConfigEntry configEntry) {
            super(parent, configEntry);
            (this.input = new AdvancedTextField(this.font, 0, 0, 100, 20, true, CharacterFilter.getIntegerCharacterFiler())).func_146203_f(10000);
            this.input.func_146180_a(configEntry.getValue());
        }
        
        @Override
        public void render() {
            super.render();
            final int center = this.x + this.getWidth() / 2;
            this.input.field_146209_f = center + 10;
            this.input.field_146210_g = this.y + 3;
            this.input.func_146194_f();
        }
        
        @Override
        protected void onSave() {
            if (MathUtils.isLong(this.input.func_146179_b())) {
                this.configEntry.setValue(this.input.func_146179_b());
            }
            else {
                System.out.println("################ ERROR [KONKRETE] ################");
                System.out.println("Unable to save value to config! Invalid value type!");
                System.out.println("Value: " + this.input.func_146179_b());
                System.out.println("Variable Type: LONG");
                System.out.println("##################################################");
            }
        }
    }
    
    protected static class FloatConfigScrollAreaEntry extends ConfigScrollAreaEntry
    {
        private AdvancedTextField input;
        
        public FloatConfigScrollAreaEntry(final ScrollArea parent, final ConfigEntry configEntry) {
            super(parent, configEntry);
            (this.input = new AdvancedTextField(this.font, 0, 0, 100, 20, true, CharacterFilter.getDoubleCharacterFiler())).func_146203_f(10000);
            this.input.func_146180_a(configEntry.getValue());
        }
        
        @Override
        public void render() {
            super.render();
            final int center = this.x + this.getWidth() / 2;
            this.input.field_146209_f = center + 10;
            this.input.field_146210_g = this.y + 3;
            this.input.func_146194_f();
        }
        
        @Override
        protected void onSave() {
            if (MathUtils.isFloat(this.input.func_146179_b())) {
                this.configEntry.setValue(this.input.func_146179_b());
            }
            else {
                System.out.println("################ ERROR [KONKRETE] ################");
                System.out.println("Unable to save value to config! Invalid value type!");
                System.out.println("Value: " + this.input.func_146179_b());
                System.out.println("Variable Type: FLOAT");
                System.out.println("##################################################");
            }
        }
    }
    
    protected static class BooleanConfigScrollAreaEntry extends ConfigScrollAreaEntry
    {
        private AdvancedButton toggleBtn;
        private boolean state;
        
        public BooleanConfigScrollAreaEntry(final ScrollArea parent, final ConfigEntry configEntry) {
            super(parent, configEntry);
            this.state = false;
            if (configEntry.getValue().equalsIgnoreCase("true")) {
                this.state = true;
            }
            this.toggleBtn = new AdvancedButton(0, 0, 102, 20, "", true, press -> {
                if (!ConfigScrollAreaEntry.isHeaderFooterHovered()) {
                    this.state = !this.state;
                    if (this.state) {
                        this.toggleBtn.field_146126_j = "§a" + Locals.localize("configscreen.boolean.enabled", new String[0]);
                    }
                    else {
                        this.toggleBtn.field_146126_j = "§c" + Locals.localize("configscreen.boolean.disabled", new String[0]);
                    }
                }
                return;
            });
            if (this.state) {
                this.toggleBtn.field_146126_j = "§a" + Locals.localize("configscreen.boolean.enabled", new String[0]);
            }
            else {
                this.toggleBtn.field_146126_j = "§c" + Locals.localize("configscreen.boolean.disabled", new String[0]);
            }
            ConfigScreen.colorizeButton(this.toggleBtn);
        }
        
        @Override
        public void render() {
            super.render();
            final int center = this.x + this.getWidth() / 2;
            this.toggleBtn.field_146128_h = center + 9;
            this.toggleBtn.field_146129_i = this.y + 3;
            this.toggleBtn.func_191745_a(Minecraft.func_71410_x(), MouseInput.getMouseX(), MouseInput.getMouseY(), Minecraft.func_71410_x().func_184121_ak());
        }
        
        @Override
        protected void onSave() {
            this.configEntry.setValue("" + this.state);
        }
    }
    
    protected static class CategoryConfigScrollAreaEntry extends ScrollAreaEntry
    {
        protected String category;
        protected FontRenderer font;
        protected String displayName;
        
        public CategoryConfigScrollAreaEntry(final ScrollArea parent, final String category) {
            super(parent);
            this.font = Minecraft.func_71410_x().field_71466_p;
            this.category = category;
        }
        
        @Override
        public void renderEntry() {
            final int center = this.x + this.getWidth() / 2;
            func_73734_a(this.x, this.y, this.x + this.getWidth(), this.y + this.getHeight(), ConfigScreen.ENTRY_BACKGROUND_COLOR.getRGB());
            if (this.displayName != null) {
                final int nameWidth = this.font.func_78256_a(this.displayName);
                this.func_73731_b(this.font, this.displayName, center - nameWidth / 2, this.y + 10, Color.WHITE.getRGB());
            }
            else {
                final int nameWidth = this.font.func_78256_a(this.category);
                this.func_73731_b(this.font, this.category, center - nameWidth / 2, this.y + 10, Color.WHITE.getRGB());
            }
        }
        
        @Override
        public int getHeight() {
            return 30;
        }
    }
}
