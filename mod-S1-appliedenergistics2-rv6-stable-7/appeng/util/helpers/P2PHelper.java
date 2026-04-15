// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.helpers;

import com.google.common.base.Preconditions;
import appeng.api.util.AEColor;

public class P2PHelper
{
    public AEColor[] toColors(final short frequency) {
        final AEColor[] colors = new AEColor[4];
        for (int i = 0; i < 4; ++i) {
            final int nibble = frequency >> 4 * (3 - i) & 0xF;
            colors[i] = AEColor.values()[nibble];
        }
        return colors;
    }
    
    public short fromColors(final AEColor[] colors) {
        Preconditions.checkArgument(colors.length == 4);
        int t = 0;
        for (int i = 0; i < 4; ++i) {
            final int code = colors[3 - i].ordinal() << 4 * i;
            t |= code;
        }
        return (short)(t & 0xFFFF);
    }
    
    public String toHexDigit(final AEColor color) {
        return String.format("%01X", color.ordinal());
    }
    
    public String toHexString(final short frequency) {
        return String.format("%04X", frequency);
    }
}
