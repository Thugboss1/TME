// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.widget.dumps;

import codechicken.nei.LayoutManager;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.vec.Rectangle4i;
import codechicken.lib.gui.GuiDraw;
import java.io.IOException;
import java.util.Iterator;
import java.io.PrintWriter;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import codechicken.nei.util.LogHelper;
import codechicken.nei.util.NEIClientUtils;
import java.io.File;
import codechicken.lib.util.CommonUtils;
import codechicken.nei.config.Option;

public abstract class DataDumper extends Option
{
    public DataDumper(final String name) {
        super(name);
    }
    
    public abstract String[] header();
    
    public abstract Iterable<String[]> dump(final int p0);
    
    public String renderName() {
        return this.translateN(this.name + "s", new Object[0]);
    }
    
    public void dumpFile() {
        try {
            final File file = new File(CommonUtils.getMinecraftDir(), "dumps/" + this.getFileName(this.name.replaceFirst(".+\\.", "")));
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            this.dumpTo(file);
            NEIClientUtils.printChatMessage(this.dumpMessage(file));
        }
        catch (final Exception e) {
            LogHelper.errorError("Error dumping " + this.renderName() + " mode: " + this.getMode(), e);
        }
    }
    
    public String getFileName(final String prefix) {
        return prefix + this.getFileExtension();
    }
    
    public String getFileExtension() {
        return ".csv";
    }
    
    public ITextComponent dumpMessage(final File file) {
        return (ITextComponent)new TextComponentTranslation("nei.options.tools.dump.dumped", new Object[] { this.translateN(this.name, new Object[0]), "dumps/" + file.getName() });
    }
    
    public void dumpTo(final File file) throws IOException {
        final int mode = this.getMode();
        final PrintWriter w = new PrintWriter(file);
        w.println(concat(this.header()));
        for (final String[] line : this.dump(mode)) {
            w.println(concat(line));
        }
        w.close();
    }
    
    public static String concat(final String[] header) {
        final StringBuilder sb = new StringBuilder();
        for (String s : header) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            if (s == null) {
                s = "null";
            }
            if (s.indexOf(44) > 0 || s.indexOf(34) > 0) {
                s = '\"' + s.replace("\"", "\"\"") + '\"';
            }
            sb.append(s);
        }
        return sb.toString();
    }
    
    @Override
    public void draw(final int mousex, final int mousey, final float frame) {
        this.drawPrefix();
        if (this.modeCount() > 1) {
            this.drawButton(mousex, mousey, this.modeButtonSize(), this.modeButtonText());
        }
        this.drawButton(mousex, mousey, this.dumpButtonSize(), this.dumpButtonText());
    }
    
    public void drawPrefix() {
        GuiDraw.drawString(this.renderName(), 10, 6, -1);
    }
    
    public Rectangle4i dumpButtonSize() {
        final int width = 80;
        return new Rectangle4i(this.slot.slotWidth() - width, 0, width, 20);
    }
    
    public Rectangle4i modeButtonSize() {
        final int width = 60;
        return new Rectangle4i(this.dumpButtonSize().x - width - 6, 0, width, 20);
    }
    
    public String dumpButtonText() {
        return NEIClientUtils.lang.translate("options.tools.dump.dump");
    }
    
    public String modeButtonText() {
        return NEIClientUtils.lang.translate("options.tools.dump.mode." + this.getMode());
    }
    
    public int getMode() {
        return this.renderTag().getIntValue(0);
    }
    
    public void drawButton(final int mousex, final int mousey, final Rectangle4i b, final String text) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final boolean hover = b.contains(mousex, mousey);
        LayoutManager.drawButtonBackground(b.x, b.y, b.w, b.h, true, this.getButtonTex(hover));
        GuiDraw.drawStringC(text, b.x, b.y, b.w, b.h, this.getTextColour(hover));
    }
    
    public int getButtonTex(final boolean hover) {
        return hover ? 2 : 1;
    }
    
    public int getTextColour(final boolean hover) {
        return hover ? -96 : -2039584;
    }
    
    @Override
    public void mouseClicked(final int mousex, final int mousey, final int button) {
        if (this.modeCount() > 1 && this.modeButtonSize().contains(mousex, mousey)) {
            NEIClientUtils.playClickSound();
            this.getTag().setIntValue((this.getMode() + 1) % this.modeCount());
        }
        else if (this.dumpButtonSize().contains(mousex, mousey)) {
            NEIClientUtils.playClickSound();
            this.dumpFile();
        }
    }
    
    public int modeCount() {
        return 3;
    }
}
