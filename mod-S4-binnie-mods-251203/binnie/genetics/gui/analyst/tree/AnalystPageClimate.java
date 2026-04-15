// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.analyst.tree;

import binnie.core.gui.controls.ControlToleranceBar;
import java.util.Iterator;
import java.util.List;
import forestry.api.genetics.EnumTolerance;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.genetics.gui.analyst.ControlBiome;
import forestry.api.core.EnumHumidity;
import binnie.core.genetics.Tolerance;
import forestry.api.core.EnumTemperature;
import net.minecraft.init.Biomes;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.world.biome.Biome;
import java.util.ArrayList;
import binnie.core.gui.controls.ControlText;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.util.I18N;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.controls.ControlTextCentered;
import net.minecraft.util.text.TextFormatting;
import binnie.genetics.api.analyst.IClimatePlugin;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.ITitledWidget;
import binnie.core.gui.controls.core.Control;
import forestry.api.genetics.IIndividual;

@SideOnly(Side.CLIENT)
public class AnalystPageClimate<T extends IIndividual> extends Control implements ITitledWidget
{
    public AnalystPageClimate(final IWidget parent, final IArea area, final T ind, final IClimatePlugin<T> plugin) {
        super(parent, area);
        this.setColor(26163);
        final EnumTemperature temp = ind.getGenome().getPrimary().getTemperature();
        final EnumTolerance tempTol = plugin.getTemperatureTolerance(ind);
        final EnumHumidity humid = ind.getGenome().getPrimary().getHumidity();
        final EnumTolerance humidTol = plugin.getHumidityTolerance(ind);
        int y = 4;
        new ControlTextCentered(this, y, TextFormatting.UNDERLINE + this.getTitle()).setColor(this.getColor());
        y += 16;
        new ControlText(this, new Area(4, y, this.getWidth() - 8, 14), I18N.localise("genetics.gui.analyst.climate.temp"), TextJustification.MIDDLE_CENTER).setColor(this.getColor());
        y += 12;
        this.createTemperatureBar(this, (this.getWidth() - 100) / 2, y, 100, 10, temp, tempTol);
        y += 16;
        if (plugin.showHumiditySection()) {
            new ControlText(this, new Area(4, y, this.getWidth() - 8, 14), I18N.localise("genetics.gui.analyst.climate.hum"), TextJustification.MIDDLE_CENTER).setColor(this.getColor());
            y += 12;
            this.createHumidity(this, (this.getWidth() - 100) / 2, y, 100, 10, humid, humidTol);
            y += 16;
        }
        new ControlText(this, new Area(4, y, this.getWidth() - 8, 14), I18N.localise("genetics.gui.analyst.climate.biomes"), TextJustification.MIDDLE_CENTER).setColor(this.getColor());
        y += 12;
        final List<Biome> biomes = new ArrayList<Biome>();
        for (final Biome biome : ForgeRegistries.BIOMES.getValuesCollection()) {
            if (biome != null && biome != Biomes.field_76776_l && Tolerance.canTolerate(temp, EnumTemperature.getFromBiome(biome), tempTol) && Tolerance.canTolerate(humid, EnumHumidity.getFromValue(biome.func_76727_i()), humidTol)) {
                boolean match = false;
                for (final Biome eBiome : biomes) {
                    if (biome.func_185359_l().contains(eBiome.func_185359_l()) && EnumHumidity.getFromValue(eBiome.func_76727_i()) == EnumHumidity.getFromValue(biome.func_76727_i()) && EnumTemperature.getFromBiome(eBiome) == EnumTemperature.getFromBiome(biome)) {
                        match = true;
                    }
                }
                if (match) {
                    continue;
                }
                biomes.add(biome);
            }
        }
        final int maxBiomePerLine = (this.getWidth() + 2 - 16) / 18;
        final int biomeListX = (this.getWidth() - (Math.min(maxBiomePerLine, biomes.size()) * 18 - 2)) / 2;
        int dx = 0;
        int dy = 0;
        for (final Biome biome2 : biomes) {
            new ControlBiome(this, biomeListX + dx, y + dy, 16, 16, biome2);
            dx += 18;
            if (dx >= 18 * maxBiomePerLine) {
                dx = 0;
                dy += 18;
            }
        }
        this.setSize(new Point(this.getWidth(), y + dy + 18 + 8));
    }
    
    protected void createTemperatureBar(final IWidget parent, final int x, final int y, final int w, final int h, final EnumTemperature value, final EnumTolerance tol) {
        new TemperatureBar(parent, x, y, w, h).setValues(value, tol);
    }
    
    protected void createHumidity(final IWidget parent, final int x, final int y, final int w, final int h, final EnumHumidity value, final EnumTolerance tol) {
        new HumidityBar(parent, x, y, w, h).setValues(value, tol);
    }
    
    @Override
    public String getTitle() {
        return I18N.localise("genetics.gui.analyst.climate.title");
    }
    
    private static class TemperatureBar extends ControlToleranceBar<EnumTemperature>
    {
        public TemperatureBar(final IWidget parent, final int x, final int y, final int w, final int h) {
            super(parent, x, y, w, h, EnumTemperature.class);
        }
        
        @Override
        protected String getName(final EnumTemperature value) {
            return value.name;
        }
        
        @Override
        protected int getColour(final EnumTemperature value) {
            return (new int[] { 65531, 7912447, 5242672, 16776960, 16753152, 16711680 })[value.ordinal() - 1];
        }
    }
    
    private static class HumidityBar extends ControlToleranceBar<EnumHumidity>
    {
        public HumidityBar(final IWidget parent, final int x, final int y, final int w, final int h) {
            super(parent, x, y, w, h, EnumHumidity.class);
        }
        
        @Override
        protected String getName(final EnumHumidity value) {
            return value.name;
        }
        
        @Override
        protected int getColour(final EnumHumidity value) {
            return (new int[] { 16770979, 1769216, 3177727 })[value.ordinal()];
        }
    }
}
