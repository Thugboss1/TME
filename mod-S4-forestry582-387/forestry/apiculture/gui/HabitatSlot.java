// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.gui;

import net.minecraft.client.renderer.GlStateManager;
import java.util.Collections;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.render.TextureManagerForestry;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.core.gui.tooltips.ToolTip;
import java.util.Locale;
import forestry.core.gui.widgets.WidgetManager;
import net.minecraftforge.common.BiomeDictionary;
import java.util.Collection;
import forestry.core.gui.widgets.Widget;

public class HabitatSlot extends Widget
{
    private final Collection<BiomeDictionary.Type> biomes;
    private final String name;
    private final String iconIndex;
    public boolean isActive;
    
    public HabitatSlot(final WidgetManager widgetManager, final int xPos, final int yPos, final String name, final Collection<BiomeDictionary.Type> biomes) {
        super(widgetManager, xPos, yPos);
        this.isActive = false;
        this.biomes = biomes;
        this.name = name;
        this.iconIndex = "habitats/" + name.toLowerCase(Locale.ENGLISH);
    }
    
    @Override
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        final ToolTip tooltip = new ToolTip();
        tooltip.add(this.name);
        return tooltip;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getIcon() {
        return TextureManagerForestry.getInstance().getDefault(this.iconIndex);
    }
    
    public void setActive(final Collection<BiomeDictionary.Type> biomes) {
        this.isActive = !Collections.disjoint(this.biomes, biomes);
    }
    
    @Override
    public void draw(final int startX, final int startY) {
        if (!this.isActive) {
            GlStateManager.func_179131_c(0.2f, 0.2f, 0.2f, 0.2f);
        }
        else {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        TextureManagerForestry.getInstance().bindGuiTextureMap();
        this.manager.gui.func_175175_a(startX + this.xPos, startY + this.yPos, this.getIcon(), 16, 16);
    }
}
