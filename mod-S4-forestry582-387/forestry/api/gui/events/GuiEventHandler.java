// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui.events;

import javax.annotation.Nullable;
import forestry.api.gui.IGuiElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.function.Consumer;

@SideOnly(Side.CLIENT)
public final class GuiEventHandler<E extends GuiElementEvent> implements Consumer<E>
{
    private final Consumer<E> handlerAction;
    private final Class<? super E> eventClass;
    private final GuiEventOrigin origin;
    @Nullable
    private final IGuiElement relative;
    
    public GuiEventHandler(final Class<? super E> eventClass, final Consumer<E> handlerAction) {
        this.origin = GuiEventOrigin.ANY;
        this.relative = null;
        this.eventClass = eventClass;
        this.handlerAction = handlerAction;
    }
    
    public GuiEventHandler(final Class<? super E> eventClass, final GuiEventOrigin origin, final IGuiElement relative, final Consumer<E> handlerAction) {
        this.origin = origin;
        this.relative = relative;
        this.eventClass = eventClass;
        this.handlerAction = handlerAction;
    }
    
    private boolean canHandle(final GuiElementEvent event) {
        final boolean instance = this.eventClass.isInstance(event);
        return instance && this.origin.isOrigin(event.getOrigin(), this.relative);
    }
    
    @Override
    public final void accept(final E e) {
        if (this.canHandle(e)) {
            this.handlerAction.accept(e);
        }
    }
}
