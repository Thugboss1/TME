// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.gui;

import javax.annotation.Nullable;
import java.util.function.Function;
import net.minecraft.client.gui.GuiScreen;

@FunctionalInterface
public interface IGuiScreenHandler<T extends GuiScreen> extends Function<T, IGuiProperties>
{
    @Nullable
    IGuiProperties apply(final T p0);
}
