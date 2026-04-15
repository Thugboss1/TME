// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.interfaces;

import xaero.common.XaeroMinimapSession;
import net.minecraft.client.resources.I18n;
import xaero.common.settings.ModOptions;
import xaero.common.graphics.CursorBox;

public abstract class Interface
{
    private CursorBox cBox;
    private String iname;
    private int id;
    private int bx;
    private int by;
    private int x;
    private int y;
    private int actualx;
    private int actualy;
    private int w0;
    private int h0;
    private int w;
    private int h;
    private int wc;
    private int hc;
    private boolean multisized;
    private boolean centered;
    private boolean bcentered;
    private boolean flipped;
    private boolean bflipped;
    private boolean flippedInitial;
    private boolean fromRight;
    private boolean bfromRight;
    private boolean fromBottom;
    private boolean bfromBottom;
    private ModOptions option;
    
    public Interface(final InterfaceManager interfaceHandler, final String name, final int id, final int w, final int h, final ModOptions option) {
        this(interfaceHandler, name, id, w, h, w, h, option);
    }
    
    public Interface(final InterfaceManager interfaceHandler, final String name, final int id, final int w, final int h, final int wc, final int hc, final ModOptions option) {
        this.id = id;
        this.iname = name;
        this.w = w;
        this.w0 = w;
        this.h = h;
        this.h0 = h;
        this.wc = wc;
        this.hc = hc;
        this.multisized = (wc != w || hc != h);
        final boolean flippedInitial = false;
        this.bflipped = flippedInitial;
        this.flipped = flippedInitial;
        this.flippedInitial = flippedInitial;
        final Preset preset = interfaceHandler.getDefaultPreset();
        final int bx = preset.getCoords(id)[0];
        this.x = bx;
        this.actualx = bx;
        this.bx = bx;
        final int by = preset.getCoords(id)[1];
        this.y = by;
        this.actualy = by;
        this.by = by;
        final boolean b = preset.getTypes(id)[0];
        this.centered = b;
        this.bcentered = b;
        final boolean b2 = preset.getTypes(id)[1];
        this.fromRight = b2;
        this.bfromRight = b2;
        final boolean b3 = preset.getTypes(id)[2];
        this.fromBottom = b3;
        this.bfromBottom = b3;
        this.option = option;
        this.cBox = new CursorBox(3) {
            @Override
            public String getString(final int line) {
                switch (line) {
                    case 0: {
                        return I18n.func_135052_a(Interface.this.iname, new Object[0]);
                    }
                    case 1: {
                        return I18n.func_135052_a("gui.xaero_centered", new Object[0]) + " " + I18n.func_135052_a(Interface.this.centered ? "gui.xaero_true" : "gui.xaero_false", new Object[0]) + " " + I18n.func_135052_a("gui.xaero_press_c", new Object[0]);
                    }
                    case 2: {
                        return I18n.func_135052_a("gui.xaero_flipped", new Object[0]) + " " + I18n.func_135052_a(Interface.this.flipped ? "gui.xaero_true" : "gui.xaero_false", new Object[0]) + " " + I18n.func_135052_a("gui.xaero_press_f", new Object[0]);
                    }
                    default: {
                        return "";
                    }
                }
            }
        }.withWidth(150);
    }
    
    public InterfaceInstance createInterfaceInstance(final XaeroMinimapSession minimapSession) {
        return new InterfaceInstance(this);
    }
    
    public boolean shouldFlip(final int width) {
        return (this.flipped && this.x + this.w / 2 < width / 2) || (!this.flipped && this.x + this.w / 2 > width / 2);
    }
    
    public void backup() {
        this.bx = this.actualx;
        this.by = this.actualy;
        this.bcentered = this.centered;
        this.bflipped = this.flipped;
        this.bfromRight = this.fromRight;
        this.bfromBottom = this.fromBottom;
    }
    
    public void restore() {
        this.actualx = this.bx;
        this.actualy = this.by;
        this.centered = this.bcentered;
        this.flipped = this.bflipped;
        this.fromRight = this.bfromRight;
        this.fromBottom = this.bfromBottom;
    }
    
    public void applyPreset(final Preset preset) {
        this.actualx = preset.getCoords(this.id)[0];
        this.actualy = preset.getCoords(this.id)[1];
        this.centered = preset.getTypes(this.id)[0];
        this.flipped = this.flippedInitial;
        this.fromRight = preset.getTypes(this.id)[1];
        this.fromBottom = preset.getTypes(this.id)[2];
    }
    
    public ModOptions getOption() {
        return this.option;
    }
    
    public boolean isFromRight() {
        return this.fromRight;
    }
    
    public void setFromRight(final boolean fromRight) {
        this.fromRight = fromRight;
    }
    
    int getW(final double scale) {
        return this.w;
    }
    
    int getH(final double scale) {
        return this.h;
    }
    
    int getWC(final double scale) {
        return this.wc;
    }
    
    int getHC(final double scale) {
        return this.hc;
    }
    
    int getW0(final double scale) {
        return this.w0;
    }
    
    int getH0(final double scale) {
        return this.h0;
    }
    
    int getSize() {
        return this.w * this.h;
    }
    
    public int getX() {
        return this.x;
    }
    
    public void setX(final int x) {
        this.x = x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public void setY(final int y) {
        this.y = y;
    }
    
    public boolean isFlipped() {
        return this.flipped;
    }
    
    public void setFlipped(final boolean flipped) {
        this.flipped = flipped;
    }
    
    public boolean isCentered() {
        return this.centered;
    }
    
    public void setCentered(final boolean centered) {
        this.centered = centered;
    }
    
    public int getActualx() {
        return this.actualx;
    }
    
    public void setActualx(final int actualx) {
        this.actualx = actualx;
    }
    
    public int getActualy() {
        return this.actualy;
    }
    
    public void setActualy(final int actualy) {
        this.actualy = actualy;
    }
    
    public boolean isMulti() {
        return this.multisized;
    }
    
    public int getW() {
        return this.w;
    }
    
    public void setW(final int w) {
        this.w = w;
    }
    
    public int getH() {
        return this.h;
    }
    
    public void setH(final int h) {
        this.h = h;
    }
    
    public CursorBox getcBox() {
        return this.cBox;
    }
    
    public String getIname() {
        return this.iname;
    }
    
    public boolean isFromBottom() {
        return this.fromBottom;
    }
    
    public void setFromBottom(final boolean fromBottom) {
        this.fromBottom = fromBottom;
    }
}
