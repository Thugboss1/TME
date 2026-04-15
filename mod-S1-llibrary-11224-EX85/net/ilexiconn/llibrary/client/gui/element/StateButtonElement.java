// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.element;

import java.util.function.Function;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class StateButtonElement<T extends IElementGUI> extends ButtonElement<T>
{
    private List<String> states;
    private int state;
    
    public StateButtonElement(final T handler, final float posX, final float posY, final int width, final int height, final List<String> states, final Function<ButtonElement<T>, Boolean> function) {
        super(handler, states.get(0), posX, posY, width, height, function);
        this.states = states;
    }
    
    @Override
    public boolean mouseClicked(final float mouseX, final float mouseY, final int button) {
        if (this.isSelected(mouseX, mouseY)) {
            if (this.function.apply(this)) {
                ++this.state;
                if (this.state >= this.states.size()) {
                    this.state = 0;
                }
                this.text = this.states.get(this.state);
                this.gui.playClickSound();
            }
            return true;
        }
        return false;
    }
    
    public int getState() {
        return this.state;
    }
    
    public StateButtonElement<T> withState(final int state) {
        this.state = state;
        if (this.state >= this.states.size()) {
            this.state = 0;
        }
        else if (this.state < 0) {
            this.state = this.states.size() - 1;
        }
        this.text = this.states.get(this.state);
        return this;
    }
}
