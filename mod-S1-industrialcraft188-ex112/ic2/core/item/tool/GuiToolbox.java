// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.tool;

import ic2.core.gui.GuiElement;
import ic2.core.gui.Text;
import ic2.core.ref.ItemName;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import ic2.core.GuiIC2;

@SideOnly(Side.CLIENT)
public class GuiToolbox extends GuiIC2<ContainerToolbox>
{
    private static final ResourceLocation background;
    
    public GuiToolbox(final ContainerToolbox container) {
        super(container);
        this.addElement(Text.create(this, 65, 11, ItemName.tool_box.getItemStack().func_82833_r(), 0, false));
    }
    
    @Override
    protected void drawBackgroundAndTitle(final float partialTicks, final int mouseX, final int mouseY) {
        this.bindTexture();
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    @Override
    protected ResourceLocation getTexture() {
        return GuiToolbox.background;
    }
    
    static {
        background = new ResourceLocation("ic2", "textures/gui/GUIToolbox.png");
    }
}
