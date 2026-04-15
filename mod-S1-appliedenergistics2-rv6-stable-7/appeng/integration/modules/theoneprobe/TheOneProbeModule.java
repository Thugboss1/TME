// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.theoneprobe;

import mcjty.theoneprobe.api.IProbeInfoProvider;
import mcjty.theoneprobe.api.IProbeConfigProvider;
import appeng.integration.modules.theoneprobe.config.AEConfigProvider;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import mcjty.theoneprobe.api.ITheOneProbe;
import java.util.function.Function;
import appeng.integration.IIntegrationModule;

public class TheOneProbeModule implements IIntegrationModule, Function<ITheOneProbe, Void>
{
    @Override
    public void preInit() throws Throwable {
        FMLInterModComms.sendFunctionMessage("theoneprobe", "getTheOneProbe", this.getClass().getName());
    }
    
    @Override
    public Void apply(final ITheOneProbe input) {
        input.registerProbeConfigProvider((IProbeConfigProvider)new AEConfigProvider());
        input.registerProvider((IProbeInfoProvider)new TileInfoProvider());
        input.registerProvider((IProbeInfoProvider)new PartInfoProvider());
        return null;
    }
}
