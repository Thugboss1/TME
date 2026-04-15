// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.render;

import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import binnie.core.machines.Machine;
import binnie.core.machines.component.IRender;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.machines.TileEntityTESRMachine;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class RenderTESRMachine extends TileEntitySpecialRenderer<TileEntityTESRMachine>
{
    public void render(final TileEntityTESRMachine te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final Machine machine = te.getMachine();
        if (machine != null) {
            for (final IRender.Render renders : machine.getInterfaces(IRender.Render.class)) {
                renders.renderInWorld(x, y, z);
            }
        }
    }
}
