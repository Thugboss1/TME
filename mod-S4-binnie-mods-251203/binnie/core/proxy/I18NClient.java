// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.proxy;

import net.minecraft.util.ResourceLocation;
import binnie.core.ModId;
import binnie.core.util.Log;
import net.minecraft.client.resources.I18n;
import net.minecraft.launchwrapper.Launch;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class I18NClient implements I18NProxy
{
    private final boolean devEnvironment;
    
    public I18NClient() {
        this.devEnvironment = (Launch.blackboard.get("fml.deobfuscatedEnvironment") == Boolean.TRUE);
    }
    
    @Override
    public String localiseOrBlank(final String key) {
        final String trans = this.localise(key);
        return trans.equals(key) ? "" : trans;
    }
    
    @Override
    public String localise(final String key) {
        if (I18n.func_188566_a(key)) {
            return I18n.func_135052_a(key, new Object[0]);
        }
        if (this.devEnvironment) {
            Log.warning("Key not localized: " + key, new Object[0]);
        }
        return key;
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
        return I18n.func_188566_a(key);
    }
    
    @Override
    public String localise(final String key, final Object... format) {
        if (I18n.func_188566_a(key)) {
            return I18n.func_135052_a(key, format);
        }
        if (this.devEnvironment) {
            Log.warning("Key(format) not localized: " + key, new Object[0]);
        }
        return key;
    }
    
    @Override
    public String localise(final ResourceLocation key, final Object... format) {
        return this.localise(key.func_110624_b() + '.' + key.func_110623_a(), format);
    }
}
