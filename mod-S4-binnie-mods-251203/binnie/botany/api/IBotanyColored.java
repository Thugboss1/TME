// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api;

import javax.annotation.Nullable;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.IStringSerializable;

public interface IBotanyColored extends IStringSerializable
{
    @Nullable
    TextFormatting getColor();
}
