// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology.gui.elements;

import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IIndividual;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.gui.events.GuiElementEvent;
import forestry.core.climate.ClimateStateHelper;
import forestry.api.genetics.AlleleManager;
import net.minecraft.client.Minecraft;
import forestry.api.gui.events.GuiEvent;
import forestry.api.climate.IClimateTransformer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.elements.GuiElement;

@SideOnly(Side.CLIENT)
public class SpeciesSelectionElement extends GuiElement
{
    public SpeciesSelectionElement(final int xPos, final int yPos, final IClimateTransformer transformer) {
        super(xPos, yPos, 22, 22);
        this.addSelfEventHandler((Class<? super GuiElementEvent>)GuiEvent.DownEvent.class, event -> {
            final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
            final ItemStack itemstack = player.field_71071_by.func_70445_o();
            if (!itemstack.func_190926_b()) {
                final IIndividual individual = AlleleManager.alleleRegistry.getIndividual(itemstack);
                if (individual != null) {
                    final IAlleleSpecies primary = individual.getGenome().getPrimary();
                    final EnumTemperature temperature = primary.getTemperature();
                    final EnumHumidity humidity = primary.getHumidity();
                    float temp = 0.0f;
                    switch (temperature) {
                        case HELLISH: {
                            temp = 2.0f;
                            break;
                        }
                        case HOT: {
                            temp = 1.25f;
                            break;
                        }
                        case WARM: {
                            temp = 0.9f;
                            break;
                        }
                        case COLD: {
                            temp = 0.15f;
                            break;
                        }
                        case ICY: {
                            temp = 0.0f;
                            break;
                        }
                        default: {
                            temp = 0.79f;
                            break;
                        }
                    }
                    float humid = 0.0f;
                    switch (humidity) {
                        case DAMP: {
                            humid = 0.9f;
                            break;
                        }
                        case ARID: {
                            humid = 0.2f;
                            break;
                        }
                        default: {
                            humid = 0.4f;
                            break;
                        }
                    }
                    transformer.setTarget(ClimateStateHelper.INSTANCE.create(temp, humid));
                }
            }
        });
    }
    
    @Override
    public void drawElement(final int mouseX, final int mouseY) {
        super.drawElement(mouseX, mouseY);
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        textureManager.func_110577_a(new ResourceLocation("forestry", "textures/gui/habitat_former.png"));
        GlStateManager.func_179141_d();
        this.func_73729_b(0, 0, 224, 46, 22, 22);
        GlStateManager.func_179118_c();
    }
    
    public boolean canMouseOver() {
        return true;
    }
}
