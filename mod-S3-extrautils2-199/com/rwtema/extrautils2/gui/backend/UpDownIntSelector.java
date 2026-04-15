// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import javax.annotation.Nonnull;
import java.util.stream.Stream;
import java.util.Iterator;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.rwtema.extrautils2.items.ItemIngredients;
import net.minecraft.item.ItemStack;
import org.lwjgl.input.Keyboard;

public abstract class UpDownIntSelector implements Iterable<WidgetBase>
{
    final WidgetClickMCButtonBase up;
    final WidgetClickMCButtonBase down;
    final WidgetTextData text;
    
    public static int getOffset() {
        if (Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54)) {
            return 10;
        }
        return 1;
    }
    
    protected UpDownIntSelector(final int x, final int y, final int w) {
        this.up = new WidgetClickMCButtonIcon(x + w / 2 - 9, y) {
            @Override
            protected ItemStack getStack() {
                return ItemIngredients.Type.BUTTON_UP.newStack();
            }
            
            @Nullable
            @Override
            public XUPacketBuffer getPacketToSend(final int mouseButton) {
                if (mouseButton == 0) {
                    final XUPacketBuffer buffer = new XUPacketBuffer();
                    buffer.writeInt(UpDownIntSelector.this.getValue() + UpDownIntSelector.getOffset());
                    return buffer;
                }
                return null;
            }
            
            @Override
            public void receiveClientPacket(final XUPacketBuffer buffer) {
                UpDownIntSelector.this.setValue(buffer.readInt());
            }
        };
        this.text = new WidgetTextData(x, y + 18 + 2, w, 9, 0, 4210752) {
            @Override
            public void addToDescription(final XUPacketBuffer packet) {
                packet.writeInt(UpDownIntSelector.this.getValue());
            }
            
            @Override
            protected String constructText(final XUPacketBuffer packet) {
                final int newVal = packet.readInt();
                UpDownIntSelector.this.setValue(newVal);
                return StringHelper.format(newVal);
            }
        };
        this.down = new WidgetClickMCButtonIcon(x + w / 2 - 9, y + 4 + 18 + 9) {
            @Override
            protected ItemStack getStack() {
                return ItemIngredients.Type.BUTTON_DOWN.newStack();
            }
            
            @Nullable
            @Override
            public XUPacketBuffer getPacketToSend(final int mouseButton) {
                if (mouseButton == 0) {
                    final XUPacketBuffer buffer = new XUPacketBuffer();
                    buffer.writeInt(UpDownIntSelector.this.getValue() - UpDownIntSelector.getOffset());
                    return buffer;
                }
                return null;
            }
            
            @Override
            public void receiveClientPacket(final XUPacketBuffer buffer) {
                UpDownIntSelector.this.setValue(buffer.readInt());
            }
        };
    }
    
    public abstract int getValue();
    
    public abstract void setValue(final int p0);
    
    @Nonnull
    @Override
    public Iterator<WidgetBase> iterator() {
        return Stream.of(new WidgetBase[] { this.up, this.down, this.text }).iterator();
    }
}
