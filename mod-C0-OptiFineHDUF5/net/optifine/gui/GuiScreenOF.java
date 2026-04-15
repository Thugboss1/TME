// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.gui;

import java.util.List;
import java.io.IOException;

public class GuiScreenOF extends blk
{
    protected void actionPerformedRightClick(final bja button) throws IOException {
    }
    
    protected void a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.a(mouseX, mouseY, mouseButton);
        if (mouseButton == 1) {
            final bja btn = getSelectedButton(mouseX, mouseY, this.n);
            if (btn != null && btn.l) {
                btn.a(this.j.U());
                this.actionPerformedRightClick(btn);
            }
        }
    }
    
    public static bja getSelectedButton(final int x, final int y, final List<bja> listButtons) {
        for (int i = 0; i < listButtons.size(); ++i) {
            final bja btn = listButtons.get(i);
            if (btn.m) {
                final int btnWidth = bls.getButtonWidth(btn);
                final int btnHeight = bls.getButtonHeight(btn);
                if (x >= btn.h && y >= btn.i && x < btn.h + btnWidth && y < btn.i + btnHeight) {
                    return btn;
                }
            }
        }
        return null;
    }
}
