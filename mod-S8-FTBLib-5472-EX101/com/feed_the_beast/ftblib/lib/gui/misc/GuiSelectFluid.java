// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui.misc;

import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import net.minecraft.client.resources.I18n;
import java.util.function.Consumer;
import net.minecraftforge.fluids.Fluid;
import java.util.function.Supplier;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;

public class GuiSelectFluid extends GuiButtonListBase
{
    private final IOpenableGui callbackGui;
    private final Supplier<Fluid> defaultFluid;
    private final Consumer<Fluid> callback;
    
    public GuiSelectFluid(final IOpenableGui g, final Supplier<Fluid> def, final Consumer<Fluid> c) {
        this.setTitle(I18n.func_135052_a("ftblib.select_fluid.gui", new Object[0]));
        this.setHasSearchBox(true);
        this.callbackGui = g;
        this.defaultFluid = def;
        this.callback = c;
    }
    
    @Override
    public void addButtons(final Panel panel) {
        if (this.defaultFluid.get() == null) {
            panel.add(new SimpleTextButton(panel, I18n.func_135052_a("ftblib.select_fluid.none", new Object[0]), GuiIcons.BARRIER) {
                @Override
                public void onClicked(final MouseButton button) {
                    GuiHelper.playClickSound();
                    GuiSelectFluid.this.callbackGui.openGui();
                    GuiSelectFluid.this.callback.accept(null);
                }
            });
        }
        for (final Fluid fluid : FluidRegistry.getRegisteredFluids().values()) {
            final FluidStack fluidStack = new FluidStack(fluid, 1000);
            panel.add(new SimpleTextButton(panel, fluid.getLocalizedName(fluidStack), Icon.getIcon(fluid.getStill(fluidStack).toString()).withTint(Color4I.rgb(fluid.getColor(fluidStack)))) {
                @Override
                public void onClicked(final MouseButton button) {
                    GuiHelper.playClickSound();
                    GuiSelectFluid.this.callbackGui.openGui();
                    GuiSelectFluid.this.callback.accept(fluid);
                }
                
                @Override
                public Object getIngredientUnderMouse() {
                    return new FluidStack(fluid, 1000);
                }
            });
        }
    }
}
