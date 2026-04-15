// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.gui.button;

import mekanism.client.render.MekanismRenderer;
import mekanism.api.EnumColor;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;
import mekanism.generators.common.tile.reactor.TileEntityReactorLogicAdapter;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class GuiReactorLogicButton extends GuiButton
{
    @Nonnull
    private final TileEntityReactorLogicAdapter tile;
    private final ResourceLocation resourceLocation;
    private final TileEntityReactorLogicAdapter.ReactorLogic type;
    
    public GuiReactorLogicButton(final int id, final int x, final int y, final TileEntityReactorLogicAdapter.ReactorLogic type, @Nonnull final TileEntityReactorLogicAdapter tile, final ResourceLocation resource) {
        super(id, x, y, 128, 22, "");
        this.tile = tile;
        this.type = type;
        this.resourceLocation = resource;
    }
    
    public void func_191745_a(@Nonnull final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            mc.func_110434_K().func_110577_a(this.resourceLocation);
            MekanismRenderer.color(EnumColor.RED);
            this.func_73729_b(this.field_146128_h, this.field_146129_i, 0, 166 + ((this.type == this.tile.logicType) ? 22 : 0), this.field_146120_f, this.field_146121_g);
            MekanismRenderer.resetColor();
        }
    }
    
    public TileEntityReactorLogicAdapter.ReactorLogic getType() {
        return this.type;
    }
}
