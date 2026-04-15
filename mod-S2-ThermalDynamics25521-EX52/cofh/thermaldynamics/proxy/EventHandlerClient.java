// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.proxy;

import net.minecraft.tileentity.TileEntity;
import cofh.core.render.hitbox.ICustomHitBox;
import codechicken.lib.vec.Cuboid6;
import cofh.thermaldynamics.duct.Attachment;
import net.minecraft.item.ItemStack;
import cofh.core.render.hitbox.RenderHitbox;
import cofh.core.render.hitbox.CustomHitBox;
import cofh.core.util.RayTracer;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermaldynamics.item.ItemAttachment;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import cofh.thermaldynamics.render.RenderDuct;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.TDDucts;
import cofh.thermaldynamics.init.TDTextures;
import net.minecraftforge.client.event.TextureStitchEvent;

public class EventHandlerClient
{
    public static final EventHandlerClient INSTANCE;
    
    @SubscribeEvent
    public void handleTextureStitchEventPre(final TextureStitchEvent.Pre event) {
        TDTextures.registerTextures(event.getMap());
        for (int i = 0; i < TDDucts.ductList.size(); ++i) {
            if (TDDucts.isValid(i)) {
                TDDucts.ductList.get(i).registerIcons(event.getMap());
            }
        }
        TDDucts.structureInvis.registerIcons(event.getMap());
    }
    
    @SubscribeEvent
    public void handleTextureStitchEventPost(final TextureStitchEvent.Post event) {
        RenderDuct.initialize();
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onBlockHighlight(final DrawBlockHighlightEvent event) {
        final RayTraceResult target = event.getTarget();
        final EntityPlayer player = event.getPlayer();
        final float partialTicks = event.getPartialTicks();
        if (this.doAttachmentHighlight(target, player, partialTicks)) {
            event.setCanceled(true);
        }
        else if (this.doDuctHighlight(target, player, partialTicks)) {
            event.setCanceled(true);
        }
    }
    
    private boolean doAttachmentHighlight(final RayTraceResult target, final EntityPlayer player, final float partialTicks) {
        if (!(ItemHelper.getHeldStack(player).func_77973_b() instanceof ItemAttachment) || target.field_72313_a != RayTraceResult.Type.BLOCK) {
            return false;
        }
        RayTracer.retraceBlock(player.field_70170_p, player, target.func_178782_a());
        final ItemStack stack = ItemHelper.getHeldStack(player);
        final Attachment attachment = ItemAttachment.getAttachment(stack, player, player.field_70170_p, target.func_178782_a(), target.field_178784_b);
        if (attachment == null || !attachment.canAddToTile(attachment.baseTile)) {
            return false;
        }
        final Cuboid6 c = attachment.getCuboid();
        c.max.subtract(c.min);
        RenderHitbox.drawSelectionBox(player, target, partialTicks, new CustomHitBox(c.max.y, c.max.z, c.max.x, attachment.baseTile.x() + c.min.x, attachment.baseTile.y() + c.min.y, attachment.baseTile.z() + c.min.z));
        attachment.drawSelectionExtra(player, target, partialTicks);
        return true;
    }
    
    private boolean doDuctHighlight(final RayTraceResult target, final EntityPlayer player, final float partialTicks) {
        if (target.field_72313_a != RayTraceResult.Type.BLOCK) {
            return false;
        }
        RayTracer.retraceBlock(player.field_70170_p, player, target.func_178782_a());
        final TileEntity tile = player.field_70170_p.func_175625_s(target.func_178782_a());
        if (tile instanceof ICustomHitBox) {
            final ICustomHitBox hitbox = (ICustomHitBox)tile;
            if (hitbox.shouldRenderCustomHitBox(target.subHit, player)) {
                RenderHitbox.drawSelectionBox(player, target, partialTicks, hitbox.getCustomHitBox(target.subHit, player));
                return true;
            }
        }
        return false;
    }
    
    static {
        INSTANCE = new EventHandlerClient();
    }
}
