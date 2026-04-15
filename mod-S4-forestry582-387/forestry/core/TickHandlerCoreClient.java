// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.utils.GeneticsUtil;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class TickHandlerCoreClient
{
    private boolean hasNaturalistEye;
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            final Minecraft minecraft = Minecraft.func_71410_x();
            if (minecraft != null) {
                final EntityPlayer player = (EntityPlayer)minecraft.field_71439_g;
                if (player != null) {
                    final boolean hasNaturalistEye = GeneticsUtil.hasNaturalistEye(player);
                    if (this.hasNaturalistEye != hasNaturalistEye) {
                        this.hasNaturalistEye = hasNaturalistEye;
                        final RenderGlobal renderGlobal = minecraft.field_71438_f;
                        if (renderGlobal != null) {
                            renderGlobal.func_147585_a((int)player.field_70165_t - 32, (int)player.field_70163_u - 32, (int)player.field_70161_v - 32, (int)player.field_70165_t + 32, (int)player.field_70163_u + 32, (int)player.field_70161_v + 32);
                        }
                    }
                }
            }
        }
    }
}
