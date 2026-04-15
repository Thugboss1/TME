// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.entity;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import cofh.core.render.ShaderHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class TransportHandler
{
    public static final TransportHandler INSTANCE;
    @SideOnly(Side.CLIENT)
    Camera camera;
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    @SideOnly(Side.CLIENT)
    public void renderTravellers(final RenderLivingEvent.Pre event) {
        final EntityLivingBase entity = event.getEntity();
        final Entity ridingEntity = entity.func_184187_bx();
        if (ridingEntity != null && ridingEntity.getClass() == EntityTransport.class) {
            event.setCanceled(true);
            if (entity instanceof EntityPlayer) {
                return;
            }
            final float f = ShaderHelper.midGameTick;
            final EntityTransport transport = (EntityTransport)ridingEntity;
            transport.setPosition(f);
            ridingEntity.func_184232_k((Entity)entity);
            final float rotation = entity.field_70126_B + (entity.field_70177_z - entity.field_70126_B) * f;
            GlStateManager.func_179094_E();
            final float max = Math.max(Math.max(Math.max(entity.field_70131_O, entity.field_70130_N), transport.originalWidth), transport.originalHeight);
            GlStateManager.func_179137_b(event.getX(), event.getY(), event.getZ());
            if (max > 0.4) {
                final double h = 0.4 / max;
                GlStateManager.func_179137_b(0.0, -h / 2.0, 0.0);
                GlStateManager.func_179139_a(h, h, h);
            }
            else {
                GlStateManager.func_179109_b(0.0f, 0.0f, 0.0f);
            }
            try {
                entity.func_184210_p();
                event.getRenderer().func_76986_a(entity, 0.0, 0.0, 0.0, rotation, f);
            }
            finally {
                entity.func_184220_m((Entity)transport);
            }
            GlStateManager.func_179121_F();
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void controlPlayer(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            return;
        }
        final Minecraft mc = Minecraft.func_71410_x();
        final EntityPlayerSP thePlayer = mc.field_71439_g;
        if (thePlayer == null) {
            return;
        }
        final Entity ridingEntity = thePlayer.func_184187_bx();
        if (ridingEntity != null && ridingEntity.getClass() == EntityTransport.class) {
            final EntityTransport transport = (EntityTransport)ridingEntity;
            transport.updateRider((Entity)thePlayer);
            if (mc.field_71474_y.field_74320_O != 0) {
                return;
            }
            double rotationYaw = 0.0;
            double rotationPitch = 0.0;
            final byte d = transport.direction;
            switch (d) {
                case 0: {
                    rotationPitch = 90.0;
                    break;
                }
                case 1: {
                    rotationPitch = -90.0;
                    break;
                }
                case 2: {
                    rotationYaw = 180.0;
                    break;
                }
                case 3: {
                    rotationYaw = 0.0;
                    break;
                }
                case 4: {
                    rotationYaw = 90.0;
                    break;
                }
                case 5: {
                    rotationYaw = 270.0;
                    break;
                }
                default: {
                    return;
                }
            }
            final EntityPlayerSP entityPlayerSP = thePlayer;
            entityPlayerSP.field_70125_A += (float)(Math.sin((rotationPitch - thePlayer.field_70125_A) / 180.0 * 3.141592653589793) * 30.0);
            if (rotationPitch == 0.0) {
                final EntityPlayerSP entityPlayerSP2 = thePlayer;
                entityPlayerSP2.field_70177_z += (float)(Math.sin((rotationYaw - thePlayer.field_70177_z) / 180.0 * 3.141592653589793) * 30.0);
            }
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void controlCamera(final TickEvent.RenderTickEvent event) {
        final Minecraft mc = Minecraft.func_71410_x();
        final EntityPlayerSP thePlayer = mc.field_71439_g;
        if (thePlayer == null) {
            return;
        }
        final Entity ridingEntity = thePlayer.func_184187_bx();
        if (ridingEntity == null) {
            if (mc.func_175606_aa() != null && mc.func_175606_aa() == this.camera) {
                mc.func_175607_a((Entity)thePlayer);
                this.camera.field_70170_p = null;
            }
        }
        else if (ridingEntity.getClass() == EntityTransport.class) {
            final EntityTransport transport = (EntityTransport)ridingEntity;
            if (this.camera == null) {
                this.camera = new Camera();
            }
            this.camera.copyFromEntityTransport(transport, (EntityPlayer)thePlayer);
            mc.func_175607_a((Entity)this.camera);
        }
    }
    
    static {
        INSTANCE = new TransportHandler();
    }
}
