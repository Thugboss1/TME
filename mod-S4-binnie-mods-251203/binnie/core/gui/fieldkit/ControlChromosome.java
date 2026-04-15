// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.fieldkit;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.ITexture;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.CraftGUI;
import java.util.Iterator;
import binnie.core.api.genetics.IFieldKitPlugin;
import binnie.core.api.gui.IPoint;
import java.util.Map;
import com.google.common.base.Preconditions;
import forestry.api.genetics.ISpeciesRoot;
import binnie.core.api.gui.IWidget;
import binnie.core.api.genetics.IBreedingSystem;
import javax.annotation.Nullable;
import forestry.api.genetics.IChromosomeType;
import binnie.core.gui.controls.core.IControlValue;
import binnie.core.gui.controls.core.Control;

public class ControlChromosome extends Control implements IControlValue<IChromosomeType>
{
    @Nullable
    private IChromosomeType chromo;
    @Nullable
    private IBreedingSystem breedingSystem;
    
    public ControlChromosome(final IWidget parent, final int x, final int y) {
        super(parent, x, y, 96, 96);
    }
    
    public ISpeciesRoot getRoot() {
        Preconditions.checkState(this.breedingSystem != null, (Object)"root has not been set");
        return this.breedingSystem.getSpeciesRoot();
    }
    
    public void setSystem(@Nullable final IBreedingSystem breedingSystem) {
        if (this.breedingSystem != breedingSystem) {
            this.breedingSystem = breedingSystem;
            this.deleteAllChildren();
            if (breedingSystem != null) {
                final IFieldKitPlugin fieldKitPlugin = breedingSystem.getFieldKitPlugin();
                fieldKitPlugin.getChromosomePickerPositions();
                for (final Map.Entry<IChromosomeType, IPoint> entry : fieldKitPlugin.getChromosomePickerPositions().entrySet()) {
                    final IChromosomeType chromosomeType = entry.getKey();
                    final IPoint position = entry.getValue();
                    new ControlChromoPicker(this, position.xPos(), position.yPos(), chromosomeType);
                }
            }
        }
    }
    
    @Override
    public IChromosomeType getValue() {
        return this.chromo;
    }
    
    @Override
    public void setValue(final IChromosomeType value) {
        this.chromo = value;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        if (this.breedingSystem == null) {
            return;
        }
        super.onRenderBackground(guiWidth, guiHeight);
        final ITexture texture = this.getTypeTexture();
        CraftGUI.RENDER.texture(texture, Point.ZERO);
    }
    
    @Nullable
    private ITexture getTypeTexture() {
        if (this.breedingSystem == null) {
            return null;
        }
        final IFieldKitPlugin fieldKitPlugin = this.breedingSystem.getFieldKitPlugin();
        return fieldKitPlugin.getTypeTexture();
    }
}
