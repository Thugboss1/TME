// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.api.imc;

import appeng.core.AELog;
import net.minecraft.tileentity.TileEntity;
import appeng.api.AEApi;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import appeng.core.api.IIMCProcessor;

public class IMCSpatial implements IIMCProcessor
{
    @Override
    public void process(final FMLInterModComms.IMCMessage m) {
        try {
            final Class classInstance = Class.forName(m.getStringValue());
            AEApi.instance().registries().movable().whiteListTileEntity(classInstance);
        }
        catch (final ClassNotFoundException e) {
            AELog.info("Bad Class Registered: " + m.getStringValue() + " by " + m.getSender(), new Object[0]);
        }
    }
}
