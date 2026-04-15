// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.util.DamageSource;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import c4.conarm.common.armor.traits.ArmorTraits;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.utils.ToolHelper;
import c4.conarm.lib.tinkering.TinkersArmor;
import net.minecraft.inventory.EntityEquipmentSlot;
import c4.conarm.common.ConfigHandler;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.client.network.NetHandlerPlayClient;
import slimeknights.mantle.network.AbstractPacketThreadsafe;

public class ArmorBouncedPacket extends AbstractPacketThreadsafe
{
    private double magnitude;
    
    public ArmorBouncedPacket() {
    }
    
    public ArmorBouncedPacket(final double y) {
        this.magnitude = y;
    }
    
    public void handleClientSafe(final NetHandlerPlayClient netHandler) {
        throw new UnsupportedOperationException("Serverside only");
    }
    
    public void handleServerSafe(final NetHandlerPlayServer netHandler) {
        final EntityPlayer player = (EntityPlayer)netHandler.field_147369_b;
        player.field_70143_R = 0.0f;
        if (ConfigHandler.bounceDurability) {
            final ItemStack armor = player.func_184582_a(EntityEquipmentSlot.FEET);
            if (armor.func_77973_b() instanceof TinkersArmor && !ToolHelper.isBroken(armor) && TinkerUtil.hasTrait(TagUtil.getTagSafe(armor), ArmorTraits.bouncy.getIdentifier())) {
                ArmorHelper.damageArmor(armor, DamageSource.field_76379_h, (int)(1.0 + this.magnitude), player, EntityEquipmentSlot.FEET.func_188454_b());
            }
        }
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.magnitude = buf.readDouble();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeDouble(this.magnitude);
    }
}
