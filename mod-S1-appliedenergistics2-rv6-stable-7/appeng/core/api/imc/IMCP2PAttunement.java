// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.api.imc;

import net.minecraft.item.ItemStack;
import appeng.api.AEApi;
import java.util.Arrays;
import appeng.api.config.TunnelType;
import java.util.Locale;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import appeng.core.api.IIMCProcessor;

public class IMCP2PAttunement implements IIMCProcessor
{
    @Override
    public void process(final FMLInterModComms.IMCMessage m) {
        final String key = m.key.substring("add-p2p-attunement-".length()).replace('-', '_').toUpperCase(Locale.ENGLISH);
        final TunnelType type = TunnelType.valueOf(key);
        if (type == null) {
            throw new IllegalStateException("invalid type in message " + m + " is not contained in " + Arrays.toString(TunnelType.values()));
        }
        final ItemStack is = m.getItemStackValue();
        if (!is.func_190926_b()) {
            AEApi.instance().registries().p2pTunnel().addNewAttunement(is, type);
            return;
        }
        throw new IllegalStateException("invalid item in message " + m);
    }
}
