// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.minecraft.control;

import binnie.core.api.gui.Alignment;
import binnie.core.gui.resource.textures.Texture;
import binnie.core.api.gui.IWidget;

public class ControlMachineProgress extends ControlProgress
{
    public ControlMachineProgress(final IWidget parent, final int x, final int y, final Texture base, final Texture progress, final Alignment dir) {
        super(parent, x, y, base, progress, dir);
    }
}
