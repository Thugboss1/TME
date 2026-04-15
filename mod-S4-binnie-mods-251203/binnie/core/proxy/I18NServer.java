// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.proxy;

import java.util.IllegalFormatException;
import binnie.core.util.Log;
import net.minecraft.util.ResourceLocation;
import binnie.core.ModId;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.SERVER)
public class I18NServer implements I18NProxy
{
    @Override
    public String localiseOrBlank(final String key) {
        final String trans = this.localise(key);
        return trans.equals(key) ? "" : trans;
    }
    
    @Override
    public String localise(final String key) {
        if (I18n.func_94522_b(key)) {
            return I18n.func_74838_a(key);
        }
        return I18n.func_150826_b(key);
    }
    
    @Override
    public String localise(final ModId modId, final String path, final Object... format) {
        return this.localise(modId.getDomain() + '.' + path, format);
    }
    
    @Override
    public String localise(final ResourceLocation key) {
        return this.localise(key.func_110624_b() + '.' + key.func_110623_a());
    }
    
    @Override
    public boolean canLocalise(final String key) {
        return I18n.func_94522_b(key);
    }
    
    @Override
    public String localise(final String key, final Object... format) {
        final String s = this.localise(key);
        try {
            return String.format(s, format);
        }
        catch (final IllegalFormatException e) {
            final String errorMessage = "Format error: " + s;
            Log.error(errorMessage, e);
            return errorMessage;
        }
    }
    
    @Override
    public String localise(final ResourceLocation key, final Object... format) {
        return this.localise(key.func_110624_b() + '.' + key.func_110623_a(), format);
    }
}
