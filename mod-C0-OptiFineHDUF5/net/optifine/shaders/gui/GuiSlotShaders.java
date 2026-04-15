// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders.gui;

import net.optifine.Lang;
import java.util.Properties;
import java.io.InputStream;
import net.optifine.util.ResUtils;
import net.optifine.shaders.IShaderPack;
import net.optifine.shaders.Shaders;
import java.util.ArrayList;

class GuiSlotShaders extends bjr
{
    private ArrayList shaderslist;
    private int selectedIndex;
    private long lastClickedCached;
    final GuiShaders shadersGui;
    
    public GuiSlotShaders(final GuiShaders par1GuiShaders, final int width, final int height, final int top, final int bottom, final int slotHeight) {
        super(par1GuiShaders.getMc(), width, height, top, bottom, slotHeight);
        this.lastClickedCached = 0L;
        this.shadersGui = par1GuiShaders;
        this.updateList();
        this.n = 0.0f;
        final int posYSelected = this.selectedIndex * slotHeight;
        final int wMid = (bottom - top) / 2;
        if (posYSelected > wMid) {
            this.h(posYSelected - wMid);
        }
    }
    
    public int c() {
        return this.b - 20;
    }
    
    public void updateList() {
        this.shaderslist = Shaders.listOfShaders();
        this.selectedIndex = 0;
        for (int i = 0, n = this.shaderslist.size(); i < n; ++i) {
            if (this.shaderslist.get(i).equals(Shaders.currentShaderName)) {
                this.selectedIndex = i;
                break;
            }
        }
    }
    
    protected int b() {
        return this.shaderslist.size();
    }
    
    protected void a(final int index, final boolean doubleClicked, final int mouseX, final int mouseY) {
        if (index == this.selectedIndex && this.p == this.lastClickedCached) {
            return;
        }
        final String name = this.shaderslist.get(index);
        final IShaderPack sp = Shaders.getShaderPack(name);
        if (!this.checkCompatible(sp, index)) {
            return;
        }
        this.selectIndex(index);
    }
    
    private void selectIndex(final int index) {
        this.selectedIndex = index;
        this.lastClickedCached = this.p;
        Shaders.setShaderPack(this.shaderslist.get(index));
        Shaders.uninit();
        this.shadersGui.updateButtons();
    }
    
    private boolean checkCompatible(final IShaderPack sp, final int index) {
        if (sp == null) {
            return true;
        }
        final InputStream in = sp.getResourceAsStream("/shaders/shaders.properties");
        final Properties props = ResUtils.readProperties(in, "Shaders");
        if (props == null) {
            return true;
        }
        final String keyVer = "version.1.12.2";
        String relMin = props.getProperty(keyVer);
        if (relMin == null) {
            return true;
        }
        relMin = relMin.trim();
        final String rel = "F5";
        final int res = Config.compareRelease(rel, relMin);
        if (res >= 0) {
            return true;
        }
        final String verMin = ("HD_U_" + relMin).replace('_', ' ');
        final String msg1 = cey.a("of.message.shaders.nv1", new Object[] { verMin });
        final String msg2 = cey.a("of.message.shaders.nv2", new Object[0]);
        final int theIndex = index;
        final bkp callback = (bkp)new bkp() {
            public void a(final boolean result, final int id) {
                if (result) {
                    GuiSlotShaders.this.selectIndex(theIndex);
                }
                GuiSlotShaders.this.a.a((blk)GuiSlotShaders.this.shadersGui);
            }
        };
        final bkq guiYesNo = new bkq(callback, msg1, msg2, 0);
        this.a.a((blk)guiYesNo);
        return false;
    }
    
    protected boolean a(final int index) {
        return index == this.selectedIndex;
    }
    
    protected int d() {
        return this.b - 6;
    }
    
    protected int k() {
        return this.b() * 18;
    }
    
    protected void a() {
    }
    
    protected void a(final int index, final int posX, final int posY, final int contentY, final int mouseX, final int mouseY, final float partialTicks) {
        String label = this.shaderslist.get(index);
        if (label.equals("OFF")) {
            label = Lang.get("of.options.shaders.packNone");
        }
        else if (label.equals("(internal)")) {
            label = Lang.get("of.options.shaders.packDefault");
        }
        this.shadersGui.drawCenteredString(label, this.b / 2, posY + 1, 14737632);
    }
    
    public int getSelectedIndex() {
        return this.selectedIndex;
    }
}
