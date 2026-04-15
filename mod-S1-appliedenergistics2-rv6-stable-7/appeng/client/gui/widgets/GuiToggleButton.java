// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.widgets;

import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import java.util.regex.Pattern;
import net.minecraft.client.gui.GuiButton;

public class GuiToggleButton extends GuiButton implements ITooltip
{
    private static final Pattern PATTERN_NEW_LINE;
    private final int iconIdxOn;
    private final int iconIdxOff;
    private final String displayName;
    private final String displayHint;
    private boolean isActive;
    
    public GuiToggleButton(final int x, final int y, final int on, final int off, final String displayName, final String displayHint) {
        super(0, 0, 16, "");
        this.iconIdxOn = on;
        this.iconIdxOff = off;
        this.displayName = displayName;
        this.displayHint = displayHint;
        this.field_146128_h = x;
        this.field_146129_i = y;
        this.field_146120_f = 16;
        this.field_146121_g = 16;
    }
    
    public void setState(final boolean isOn) {
        this.isActive = isOn;
    }
    
    public void func_191745_a(final Minecraft par1Minecraft, final int par2, final int par3, final float partial) {
        if (this.field_146125_m) {
            final int iconIndex = this.getIconIndex();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            par1Minecraft.field_71446_o.func_110577_a(new ResourceLocation("appliedenergistics2", "textures/guis/states.png"));
            this.field_146123_n = (par2 >= this.field_146128_h && par3 >= this.field_146129_i && par2 < this.field_146128_h + this.field_146120_f && par3 < this.field_146129_i + this.field_146121_g);
            final int uv_y = (int)Math.floor(iconIndex / 16);
            final int uv_x = iconIndex - uv_y * 16;
            this.func_73729_b(this.field_146128_h, this.field_146129_i, 240, 240, 16, 16);
            this.func_73729_b(this.field_146128_h, this.field_146129_i, uv_x * 16, uv_y * 16, 16, 16);
            this.func_146119_b(par1Minecraft, par2, par3);
        }
    }
    
    private int getIconIndex() {
        return this.isActive ? this.iconIdxOn : this.iconIdxOff;
    }
    
    public String getMessage() {
        if (this.displayName != null) {
            String name = I18n.func_74838_a(this.displayName);
            String value = I18n.func_74838_a(this.displayHint);
            if (name == null || name.isEmpty()) {
                name = this.displayName;
            }
            if (value == null || value.isEmpty()) {
                value = this.displayHint;
            }
            value = GuiToggleButton.PATTERN_NEW_LINE.matcher(value).replaceAll("\n");
            final StringBuilder sb = new StringBuilder(value);
            int i = sb.lastIndexOf("\n");
            if (i <= 0) {
                i = 0;
            }
            while (i + 30 < sb.length() && (i = sb.lastIndexOf(" ", i + 30)) != -1) {
                sb.replace(i, i + 1, "\n");
            }
            return name + '\n' + (Object)sb;
        }
        return null;
    }
    
    public int xPos() {
        return this.field_146128_h;
    }
    
    public int yPos() {
        return this.field_146129_i;
    }
    
    public int getWidth() {
        return 16;
    }
    
    public int getHeight() {
        return 16;
    }
    
    public boolean isVisible() {
        return this.field_146125_m;
    }
    
    static {
        PATTERN_NEW_LINE = Pattern.compile("\\n", 16);
    }
}
