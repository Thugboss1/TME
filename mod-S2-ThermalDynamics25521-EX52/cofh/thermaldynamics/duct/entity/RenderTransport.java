// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.entity;

import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.client.entity.AbstractClientPlayer;
import org.lwjgl.opengl.GL11;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import java.util.WeakHashMap;
import net.minecraft.client.renderer.entity.RenderEntity;

public class RenderTransport extends RenderEntity
{
    RenderPlayerRiding renderPlayer;
    WeakHashMap<EntityPlayer, EntityOtherPlayerMP> dolls;
    
    public RenderTransport(final RenderManager renderManager) {
        super(renderManager);
        this.dolls = new WeakHashMap<EntityPlayer, EntityOtherPlayerMP>();
        this.renderPlayer = new RenderPlayerRiding(renderManager);
    }
    
    public void func_76986_a(final Entity entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        if (!entity.func_184207_aI()) {
            return;
        }
        EntityPlayer player = null;
        if (entity.func_184188_bt().get(0) instanceof EntityPlayer) {
            player = entity.func_184188_bt().get(0);
        }
        if (player == Minecraft.func_71410_x().field_71439_g && Minecraft.func_71410_x().field_71474_y.field_74320_O == 0) {
            return;
        }
        if (player == null) {
            return;
        }
        final EntityTransport transport = (EntityTransport)entity;
        transport.setPosition(partialTicks);
        transport.func_184232_k((Entity)player);
        EntityOtherPlayerMP doll = this.dolls.get(player);
        if (doll == null) {
            doll = new EntityOtherPlayerMP(player.field_70170_p, player.func_146103_bH());
            this.dolls.put(player, doll);
        }
        final List<EntityDataManager.DataEntry<?>> allWatched = player.func_184212_Q().func_187231_c();
        if (allWatched != null) {
            doll.func_184212_Q().func_187218_a((List)allWatched);
        }
        for (final EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
            doll.func_184201_a(slot, player.func_184582_a(slot));
        }
        transport.setPosition(0.0);
        GL11.glPushMatrix();
        RenderPlayerRiding.transport = transport;
        final double dx = 0.0;
        final double dy = player.func_70033_W() + 0.35;
        final double dz = 0.0;
        this.renderPlayer.func_76986_a((AbstractClientPlayer)doll, x + dx, y + dy, z + dz, entityYaw, partialTicks);
        RenderPlayerRiding.transport = null;
        GL11.glPopMatrix();
    }
    
    protected ResourceLocation func_110775_a(final Entity entity) {
        return null;
    }
    
    public void copyFromEntityTransport(final Entity doll, final EntityTransport other, final EntityPlayer player) {
        if (other.pos != null) {
            other.setPosition(0.0);
        }
        doll.field_70170_p = (World)Minecraft.func_71410_x().field_71441_e;
        final double dx = 0.0;
        final double dy = -(player.field_70163_u - (player.func_174813_aQ().field_72337_e + player.func_174813_aQ().field_72338_b));
        final double dz = 0.0;
        doll.field_70165_t = other.field_70165_t + dx;
        doll.field_70163_u = other.field_70163_u + dy;
        doll.field_70161_v = other.field_70161_v + dz;
        doll.field_70142_S = other.field_70142_S + dx;
        doll.field_70137_T = other.field_70137_T + dy;
        doll.field_70136_U = other.field_70136_U + dz;
        doll.field_70169_q = other.field_70169_q + dx;
        doll.field_70167_r = other.field_70167_r + dy;
        doll.field_70166_s = other.field_70166_s + dz;
        doll.field_70177_z = player.field_70177_z;
        doll.field_70125_A = player.field_70125_A;
        doll.field_70126_B = player.field_70126_B;
        doll.field_70127_C = player.field_70127_C;
    }
}
