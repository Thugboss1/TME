// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.entity.EntityNPCInterface;

public class GuiNpcTextureCloaks extends GuiNpcSelectionInterface
{
    public GuiNpcTextureCloaks(final EntityNPCInterface npc, final GuiScreen parent) {
        super(npc, parent, npc.display.getCapeTexture().isEmpty() ? "customnpcs:textures/cloak/" : npc.display.getCapeTexture());
        this.title = "Select Cloak";
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        final int index = this.npc.display.getCapeTexture().lastIndexOf("/");
        if (index > 0) {
            final String asset = this.npc.display.getCapeTexture().substring(index + 1);
            if (this.npc.display.getCapeTexture().equals(this.assets.getAsset(asset))) {
                this.slot.selected = asset;
            }
        }
    }
    
    @Override
    public void func_73863_a(final int i, final int j, final float f) {
        final int l = -50;
        final int i2 = this.field_146295_m / 2 + 30;
        this.drawNpc((EntityLivingBase)this.npc, l, i2, 2.0f, 180);
        super.func_73863_a(i, j, f);
    }
    
    @Override
    public void elementClicked() {
        if (this.dataTextures.contains(this.slot.selected) && this.slot.selected != null) {
            this.npc.display.setCapeTexture(this.assets.getAsset(this.slot.selected));
        }
    }
    
    @Override
    public void save() {
    }
    
    @Override
    public String[] getExtension() {
        return new String[] { "png" };
    }
}
