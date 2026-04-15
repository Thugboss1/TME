// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.button;

import mekanism.client.render.MekanismRenderer;
import mekanism.common.tile.component.TileComponentConfig;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import mekanism.api.EnumColor;
import mekanism.common.SideData;
import java.util.function.Supplier;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class GuiSideDataButton extends GuiButton
{
    private final Supplier<SideData> sideDataSupplier;
    private final Supplier<EnumColor> colorSupplier;
    private final ResourceLocation resourceLocation;
    private final int slotPosMapIndex;
    
    public GuiSideDataButton(final int id, final int x, final int y, final ResourceLocation resource, final int slotPosMapIndex, final Supplier<SideData> sideDataSupplier, final Supplier<EnumColor> colorSupplier) {
        super(id, x, y, 14, 14, "");
        this.resourceLocation = resource;
        this.slotPosMapIndex = slotPosMapIndex;
        this.sideDataSupplier = sideDataSupplier;
        this.colorSupplier = colorSupplier;
    }
    
    public void func_191745_a(@Nonnull final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            mc.func_110434_K().func_110577_a(this.resourceLocation);
            final SideData data = this.sideDataSupplier.get();
            if (data == TileComponentConfig.EMPTY) {
                this.func_73729_b(this.field_146128_h, this.field_146129_i, 176, 28, this.field_146120_f, this.field_146121_g);
            }
            else {
                final EnumColor color = this.getColor();
                final boolean doColor = color != null && color != EnumColor.GREY;
                if (doColor) {
                    MekanismRenderer.color(this.getColor());
                }
                this.func_73729_b(this.field_146128_h, this.field_146129_i, 176, this.field_146123_n ? 0 : 14, this.field_146120_f, this.field_146121_g);
                if (doColor) {
                    MekanismRenderer.resetColor();
                }
            }
        }
    }
    
    public int getSlotPosMapIndex() {
        return this.slotPosMapIndex;
    }
    
    public SideData getSideData() {
        return this.sideDataSupplier.get();
    }
    
    public EnumColor getColor() {
        return this.colorSupplier.get();
    }
}
