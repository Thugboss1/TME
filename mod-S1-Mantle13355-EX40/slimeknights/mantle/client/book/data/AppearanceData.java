// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.data;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class AppearanceData implements IDataItem
{
    public int coverColor;
    public int arrowColor;
    public int arrowColorHover;
    public int hoverColor;
    public int slotColor;
    public int lockedSectionColor;
    public float scale;
    public String title;
    public String subtitle;
    public boolean drawPageNumbers;
    public boolean drawSectionListText;
    public int structureButtonColor;
    public int structureButtonColorHovered;
    public int structureButtonColorToggled;
    
    public AppearanceData() {
        this.coverColor = 9127473;
        this.arrowColor = 16777171;
        this.arrowColorHover = 16733212;
        this.hoverColor = 2012107804;
        this.slotColor = 16745548;
        this.lockedSectionColor = 0;
        this.scale = 0.5f;
        this.title = "";
        this.subtitle = "";
        this.drawPageNumbers = true;
        this.drawSectionListText = false;
        this.structureButtonColor = 14934972;
        this.structureButtonColorHovered = 7786984;
        this.structureButtonColorToggled = 6801256;
    }
    
    @Override
    public void load() {
    }
}
