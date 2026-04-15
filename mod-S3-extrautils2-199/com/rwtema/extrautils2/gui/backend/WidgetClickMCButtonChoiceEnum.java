// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.item.ItemStack;
import java.util.function.Function;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;

public class WidgetClickMCButtonChoiceEnum<T extends Enum<T>> extends WidgetClickMCButtonChoices<T>
{
    final NBTSerializable.NBTEnum<T> nbtEnum;
    
    public WidgetClickMCButtonChoiceEnum(final int x, final int y, final NBTSerializable.NBTEnum<T> nbtEnum) {
        this(x, y, (NBTSerializable.NBTEnum<Enum>)nbtEnum, anEnum -> StringHelper.capitalizeProp(anEnum.name()), t -> null, t -> null);
    }
    
    public WidgetClickMCButtonChoiceEnum(final int x, final int y, final NBTSerializable.NBTEnum<T> nbtEnum, final Function<T, String> caption, final Function<T, String> tooltip, final Function<T, ItemStack> stack) {
        super(x, y);
        this.nbtEnum = nbtEnum;
        final Class<T> aClass = nbtEnum.value.getDeclaringClass();
        for (final T anEnum : aClass.getEnumConstants()) {
            final ItemStack itemStack = stack.apply(anEnum);
            final String name = caption.apply(anEnum);
            if (itemStack == null && name == null) {
                throw new IllegalStateException();
            }
            if (itemStack == null) {
                this.addChoice(anEnum, name, tooltip.apply(anEnum));
            }
            else if (name != null) {
                this.addChoice(anEnum, name, itemStack, tooltip.apply(anEnum));
            }
            else {
                this.addChoice(anEnum, itemStack, tooltip.apply(anEnum));
            }
        }
    }
    
    public static <T extends Enum<T>> int getWidth(final Class<T> clazz) {
        int w = 0;
        for (final T t : clazz.getEnumConstants()) {
            w = Math.max(w, 8 + ExtraUtils2.proxy.apply(DynamicContainer.STRING_WIDTH_FUNCTION, StringHelper.capitalizeProp(t.name())));
        }
        return w;
    }
    
    @Override
    protected void onSelectedServer(final T marker) {
        this.nbtEnum.value = marker;
    }
    
    @Override
    public T getSelectedValue() {
        return this.nbtEnum.value;
    }
}
