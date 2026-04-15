// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.screens.config;

import net.minecraft.util.text.TextFormatting;
import mcp.mobius.waila.api.impl.ConfigHandler;
import java.io.FileWriter;
import java.io.File;
import mcp.mobius.waila.Waila;
import org.apache.commons.lang3.RandomStringUtils;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import java.awt.Color;
import mcp.mobius.waila.config.OverlayConfig;
import org.apache.commons.lang3.StringEscapeUtils;
import mcp.mobius.waila.config.FormattingConfig;
import mcp.mobius.waila.config.ColorConfig;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.gui.GuiTextField;
import com.google.common.base.Predicate;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;

@SideOnly(Side.CLIENT)
public class ScreenFormatConfig extends GuiScreen
{
    public static final String MOD_NAME_FORMAT = "§9§o%s";
    public static final String BLOCK_FORMAT = "§r§f%s";
    public static final String FLUID_FORMAT = "§r§f%s";
    public static final String ENTITY_FORMAT = "§r§f%s";
    public static final String META_FORMAT = "§7[%s@%d]";
    public static final int BACKGROUND_COLOR = 1048592;
    public static final int GRADIENT_TOP_COLOR = 5243135;
    public static final int GRADIENT_BOTTOM_COLOR = 2621567;
    public static final int FONT_COLOR = 10526880;
    private static final Predicate<String> HEX_COLOR;
    private static int cachedTemplateIndex;
    private final GuiScreen parent;
    private int templateIndex;
    private GuiTextField nameFormat;
    private GuiTextField blockFormat;
    private GuiTextField fluidFormat;
    private GuiTextField entityFormat;
    private GuiTextField metaFormat;
    private GuiTextField backgroundColor;
    private GuiTextField gradientTop;
    private GuiTextField gradientBottom;
    private GuiTextField textColor;
    
    public ScreenFormatConfig(final GuiScreen parent) {
        this.parent = parent;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        Keyboard.enableRepeatEvents(true);
        this.field_146292_n.add(new GuiButton(0, this.field_146294_l / 2 - 125, this.field_146295_m - 25, 80, 20, I18n.func_135052_a("screen.button.ok", new Object[0])));
        this.field_146292_n.add(new GuiButton(1, this.field_146294_l / 2 - 40, this.field_146295_m - 25, 80, 20, I18n.func_135052_a("screen.button.cancel", new Object[0])));
        this.field_146292_n.add(new GuiButton(2, this.field_146294_l / 2 + 45, this.field_146295_m - 25, 80, 20, I18n.func_135052_a("screen.button.default", new Object[0])));
        int textFieldOffset = 0;
        if (!ColorConfig.ACTIVE_CONFIGS.isEmpty()) {
            this.field_146292_n.add(new ButtonCycleTheme(this, 3, this.field_146294_l / 2 - 75, this.field_146295_m - 48, 150, 20));
            this.templateIndex = ScreenFormatConfig.cachedTemplateIndex;
            textFieldOffset = -10;
        }
        (this.nameFormat = new GuiTextField(3, this.field_146289_q, this.field_146294_l / 4, 20 + textFieldOffset, 150, 16)).func_146180_a(StringEscapeUtils.escapeJava(FormattingConfig.modNameFormat));
        (this.blockFormat = new GuiTextField(4, this.field_146289_q, this.field_146294_l / 4, 40 + textFieldOffset, 150, 16)).func_146180_a(StringEscapeUtils.escapeJava(FormattingConfig.blockFormat));
        (this.fluidFormat = new GuiTextField(5, this.field_146289_q, this.field_146294_l / 4, 60 + textFieldOffset, 150, 16)).func_146180_a(StringEscapeUtils.escapeJava(FormattingConfig.fluidFormat));
        (this.entityFormat = new GuiTextField(6, this.field_146289_q, this.field_146294_l / 4, 80 + textFieldOffset, 150, 16)).func_146180_a(StringEscapeUtils.escapeJava(FormattingConfig.entityFormat));
        (this.metaFormat = new GuiTextField(7, this.field_146289_q, this.field_146294_l / 4, 100 + textFieldOffset, 150, 16)).func_146180_a(StringEscapeUtils.escapeJava(FormattingConfig.metaFormat));
        (this.backgroundColor = new GuiTextField(8, this.field_146289_q, this.field_146294_l / 4, 120 + textFieldOffset, 150, 16)).func_146180_a(OverlayConfig.toHex(new Color(OverlayConfig.bgcolor)));
        this.backgroundColor.func_175205_a((Predicate)ScreenFormatConfig.HEX_COLOR);
        (this.gradientTop = new GuiTextField(9, this.field_146289_q, this.field_146294_l / 4, 140 + textFieldOffset, 150, 16)).func_146180_a(OverlayConfig.toHex(new Color(OverlayConfig.gradient1)));
        this.gradientTop.func_175205_a((Predicate)ScreenFormatConfig.HEX_COLOR);
        (this.gradientBottom = new GuiTextField(9, this.field_146289_q, this.field_146294_l / 4, 160 + textFieldOffset, 150, 16)).func_146180_a(OverlayConfig.toHex(new Color(OverlayConfig.gradient2)));
        this.gradientBottom.func_175205_a((Predicate)ScreenFormatConfig.HEX_COLOR);
        (this.textColor = new GuiTextField(9, this.field_146289_q, this.field_146294_l / 4, 180 + textFieldOffset, 150, 16)).func_146180_a(OverlayConfig.toHex(new Color(OverlayConfig.fontcolor)));
        this.textColor.func_175205_a((Predicate)ScreenFormatConfig.HEX_COLOR);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_73731_b(this.field_146289_q, I18n.func_135052_a("choice.format.modname", new Object[0]), this.nameFormat.field_146209_f + this.nameFormat.field_146218_h + 5, this.nameFormat.field_146210_g + 5, 16777215);
        this.nameFormat.func_146194_f();
        this.func_73731_b(this.field_146289_q, I18n.func_135052_a("choice.format.blockname", new Object[0]), this.blockFormat.field_146209_f + this.blockFormat.field_146218_h + 5, this.blockFormat.field_146210_g + 5, 16777215);
        this.blockFormat.func_146194_f();
        this.func_73731_b(this.field_146289_q, I18n.func_135052_a("choice.format.fluidname", new Object[0]), this.fluidFormat.field_146209_f + this.fluidFormat.field_146218_h + 5, this.fluidFormat.field_146210_g + 5, 16777215);
        this.fluidFormat.func_146194_f();
        this.func_73731_b(this.field_146289_q, I18n.func_135052_a("choice.format.entityname", new Object[0]), this.entityFormat.field_146209_f + this.entityFormat.field_146218_h + 5, this.entityFormat.field_146210_g + 5, 16777215);
        this.entityFormat.func_146194_f();
        this.func_73731_b(this.field_146289_q, I18n.func_135052_a("choice.format.metadata", new Object[0]), this.metaFormat.field_146209_f + this.metaFormat.field_146218_h + 5, this.metaFormat.field_146210_g + 5, 16777215);
        this.metaFormat.func_146194_f();
        this.func_73731_b(this.field_146289_q, I18n.func_135052_a("choice.format.background", new Object[0]), this.backgroundColor.field_146209_f + this.backgroundColor.field_146218_h + 5, this.backgroundColor.field_146210_g + 5, 16777215);
        this.backgroundColor.func_146194_f();
        this.func_73731_b(this.field_146289_q, I18n.func_135052_a("choice.format.gradienttop", new Object[0]), this.gradientTop.field_146209_f + this.gradientTop.field_146218_h + 5, this.gradientTop.field_146210_g + 5, 16777215);
        this.gradientTop.func_146194_f();
        this.func_73731_b(this.field_146289_q, I18n.func_135052_a("choice.format.gradientbottom", new Object[0]), this.gradientBottom.field_146209_f + this.gradientBottom.field_146218_h + 5, this.gradientBottom.field_146210_g + 5, 16777215);
        this.gradientBottom.func_146194_f();
        this.func_73731_b(this.field_146289_q, I18n.func_135052_a("choice.format.font", new Object[0]), this.textColor.field_146209_f + this.textColor.field_146218_h + 5, this.textColor.field_146210_g + 5, 16777215);
        this.textColor.func_146194_f();
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (keyCode == 1) {
            Minecraft.func_71410_x().func_147108_a(this.parent);
        }
        this.nameFormat.func_146201_a(typedChar, keyCode);
        this.blockFormat.func_146201_a(typedChar, keyCode);
        this.fluidFormat.func_146201_a(typedChar, keyCode);
        this.entityFormat.func_146201_a(typedChar, keyCode);
        this.metaFormat.func_146201_a(typedChar, keyCode);
        this.backgroundColor.func_146201_a(typedChar, keyCode);
        this.gradientTop.func_146201_a(typedChar, keyCode);
        this.gradientBottom.func_146201_a(typedChar, keyCode);
        this.textColor.func_146201_a(typedChar, keyCode);
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        this.nameFormat.func_146192_a(mouseX, mouseY, mouseButton);
        this.blockFormat.func_146192_a(mouseX, mouseY, mouseButton);
        this.fluidFormat.func_146192_a(mouseX, mouseY, mouseButton);
        this.entityFormat.func_146192_a(mouseX, mouseY, mouseButton);
        this.metaFormat.func_146192_a(mouseX, mouseY, mouseButton);
        this.backgroundColor.func_146192_a(mouseX, mouseY, mouseButton);
        this.gradientTop.func_146192_a(mouseX, mouseY, mouseButton);
        this.gradientBottom.func_146192_a(mouseX, mouseY, mouseButton);
        this.textColor.func_146192_a(mouseX, mouseY, mouseButton);
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        switch (button.field_146127_k) {
            case 0: {
                Minecraft.func_71410_x().func_147108_a(this.parent);
                this.updateConfig();
            }
            case 1: {
                Minecraft.func_71410_x().func_147108_a(this.parent);
            }
            case 2: {
                this.nameFormat.func_146180_a(StringEscapeUtils.escapeJava("§9§o%s"));
                this.blockFormat.func_146180_a(StringEscapeUtils.escapeJava("§r§f%s"));
                this.fluidFormat.func_146180_a(StringEscapeUtils.escapeJava("§r§f%s"));
                this.entityFormat.func_146180_a(StringEscapeUtils.escapeJava("§r§f%s"));
                this.metaFormat.func_146180_a(StringEscapeUtils.escapeJava("§7[%s@%d]"));
                this.backgroundColor.func_146180_a(OverlayConfig.toHex(new Color(1048592)));
                this.gradientTop.func_146180_a(OverlayConfig.toHex(new Color(5243135)));
                this.gradientBottom.func_146180_a(OverlayConfig.toHex(new Color(2621567)));
                this.textColor.func_146180_a(OverlayConfig.toHex(new Color(10526880)));
            }
            case 3: {
                if (Keyboard.isKeyDown(42)) {
                    final ColorConfig config = new ColorConfig(RandomStringUtils.randomAlphanumeric(10), OverlayConfig.fromHex(this.backgroundColor.func_146179_b()), OverlayConfig.fromHex(this.gradientTop.func_146179_b()), OverlayConfig.fromHex(this.gradientBottom.func_146179_b()), OverlayConfig.fromHex(this.textColor.func_146179_b()));
                    final String json = OverlayConfig.GSON.toJson((Object)config);
                    try {
                        final FileWriter fileWriter = new FileWriter(new File(Waila.themeDir, config.getName() + ".json"));
                        fileWriter.write(json);
                        fileWriter.close();
                    }
                    catch (final Exception ex) {}
                    return;
                }
                final int n = (this.templateIndex + 1) % ColorConfig.ACTIVE_CONFIGS.size();
                this.templateIndex = n;
                ScreenFormatConfig.cachedTemplateIndex = n;
                ColorConfig.ACTIVE_CONFIGS.get(this.templateIndex).apply(this.backgroundColor, this.gradientTop, this.gradientBottom, this.textColor);
                break;
            }
        }
    }
    
    public void func_146281_b() {
        Keyboard.enableRepeatEvents(false);
    }
    
    private void updateConfig() {
        final ConfigHandler config = ConfigHandler.instance();
        config.setConfig("general", "waila.cfg.modnameformat", this.nameFormat.func_146179_b());
        FormattingConfig.modNameFormat = StringEscapeUtils.unescapeJava(this.nameFormat.func_146179_b());
        if (this.blockFormat.func_146179_b().contains("%s")) {
            config.setConfig("general", "waila.cfg.blocknameformat", this.blockFormat.func_146179_b());
            FormattingConfig.blockFormat = StringEscapeUtils.unescapeJava(this.blockFormat.func_146179_b());
        }
        if (this.fluidFormat.func_146179_b().contains("%s")) {
            config.setConfig("general", "waila.cfg.fluidnameformat", this.fluidFormat.func_146179_b());
            FormattingConfig.fluidFormat = StringEscapeUtils.unescapeJava(this.fluidFormat.func_146179_b());
        }
        if (this.entityFormat.func_146179_b().contains("%s")) {
            config.setConfig("general", "waila.cfg.entitynameformat", this.entityFormat.func_146179_b());
            FormattingConfig.entityFormat = StringEscapeUtils.unescapeJava(this.entityFormat.func_146179_b());
        }
        if (this.metaFormat.func_146179_b().contains("%s") && this.metaFormat.func_146179_b().contains("%d")) {
            config.setConfig("general", "waila.cfg.metadataformat", this.metaFormat.func_146179_b());
            FormattingConfig.metaFormat = StringEscapeUtils.unescapeJava(this.metaFormat.func_146179_b());
        }
        config.setConfig("general", "waila.cfg.bgcolor", OverlayConfig.fromHex(this.backgroundColor.func_146179_b()).getRGB());
        config.setConfig("general", "waila.cfg.gradient1", OverlayConfig.fromHex(this.gradientTop.func_146179_b()).getRGB());
        config.setConfig("general", "waila.cfg.gradient2", OverlayConfig.fromHex(this.gradientBottom.func_146179_b()).getRGB());
        config.setConfig("general", "waila.cfg.fontcolor", OverlayConfig.fromHex(this.textColor.func_146179_b()).getRGB());
        OverlayConfig.updateColors();
    }
    
    static {
        HEX_COLOR = (input -> {
            if (input == null) {
                return false;
            }
            if (input.length() == 1) {
                return input.equalsIgnoreCase("#");
            }
            return input.startsWith("#") && input.substring(1).matches("^[a-zA-Z0-9]*$") && input.length() < 8;
        });
        ScreenFormatConfig.cachedTemplateIndex = 0;
    }
    
    public static class ButtonCycleTheme extends GuiButton
    {
        private final ScreenFormatConfig parent;
        
        public ButtonCycleTheme(final ScreenFormatConfig parent, final int buttonId, final int x, final int y, final int widthIn, final int heightIn) {
            super(buttonId, x, y, widthIn, heightIn, "");
            this.parent = parent;
        }
        
        public ButtonCycleTheme(final ScreenFormatConfig parent, final int buttonId, final int x, final int y) {
            this(parent, buttonId, x, y, 200, 20);
        }
        
        public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
            if (!this.field_146125_m) {
                return;
            }
            String toDraw = ColorConfig.ACTIVE_CONFIGS.get(this.parent.templateIndex).getName();
            if (I18n.func_188566_a(toDraw)) {
                toDraw = I18n.func_135052_a(toDraw, new Object[0]);
            }
            if (Keyboard.isKeyDown(42)) {
                toDraw = TextFormatting.GREEN + I18n.func_135052_a("screen.button.exporttheme", new Object[0]);
            }
            this.field_146126_j = toDraw;
            super.func_191745_a(mc, mouseX, mouseY, partialTicks);
        }
    }
}
