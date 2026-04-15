// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.element;

import java.util.function.Function;
import java.util.function.Consumer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class InputElement<T extends IElementGUI> extends InputElementBase<T>
{
    private Consumer<InputElementBase<T>> onSubmit;
    private Function<Integer, Boolean> allowKey;
    
    public InputElement(final T gui, final float posX, final float posY, final int width, final String text, final Consumer<InputElementBase<T>> onSubmit) {
        this((IElementGUI)gui, posX, posY, width, text, true, (Consumer<InputElementBase<IElementGUI>>)onSubmit, key -> true);
    }
    
    public InputElement(final T gui, final float posX, final float posY, final int width, final String text, final boolean editable, final Consumer<InputElementBase<T>> onSubmit, final Function<Integer, Boolean> allowKey) {
        super(gui, posX, posY, width, editable, text);
        this.onSubmit = onSubmit;
        this.allowKey = allowKey;
    }
    
    @Override
    protected void onSubmit() {
        this.onSubmit.accept(this);
    }
    
    @Override
    protected boolean allowKey(final int key) {
        return this.allowKey.apply(key);
    }
}
