// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.advsolar.gui;

import net.minecraft.util.ResourceLocation;
import java.util.Locale;
import ic2.core.gui.Gauge;

public enum ProgressBars implements Gauge.IGaugeStyle
{
    PROGRESS_MOLECULAR_TRANSFORMER(new Gauge.GaugePropertyBuilder(221, 7, 10, 15, Gauge.GaugePropertyBuilder.GaugeOrientation.Down).withTexture(new ResourceLocation("advanced_solar_panels", "textures/gui/MolecularTransformer.png"))), 
    PROGRESS_JEI_MOLECULAR_TRANSFORMER(new Gauge.GaugePropertyBuilder(176, 2, 12, 11, Gauge.GaugePropertyBuilder.GaugeOrientation.Down).withTexture(new ResourceLocation("advanced_solar_panels", "textures/gui/MolecularTransformer JEI.png"))), 
    ENERGY_ADVANCED_SOLAR(new Gauge.GaugePropertyBuilder(195, 0, 24, 14, Gauge.GaugePropertyBuilder.GaugeOrientation.Right).withTexture(new ResourceLocation("advanced_solar_panels", "textures/gui/AdvancedSolarPanel.png")));
    
    private final String name;
    private final Gauge.GaugeProperties properties;
    
    private ProgressBars(final Gauge.GaugePropertyBuilder properties) {
        this.name = this.name().toLowerCase(Locale.ENGLISH);
        this.properties = properties.build();
    }
    
    public Gauge.GaugeProperties getProperties() {
        return this.properties;
    }
    
    public static void addStyles() {
        for (final ProgressBars bar : values()) {
            Gauge.GaugeStyle.addStyle(bar.name, (Gauge.IGaugeStyle)bar);
        }
    }
}
