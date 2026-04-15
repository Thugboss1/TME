// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail;

import net.minecraft.entity.player.EntityPlayer;
import forestry.core.network.IForestryPacketClient;
import forestry.core.utils.NetworkUtil;
import forestry.mail.network.packets.PacketPOBoxInfoResponse;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.utils.PlayerUtil;
import forestry.api.mail.ITradeStation;
import forestry.api.mail.PostManager;
import forestry.api.mail.IPostalState;
import net.minecraft.item.ItemStack;
import forestry.api.mail.IMailAddress;
import forestry.api.mail.IPostOffice;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.render.TextureManagerForestry;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.core.utils.Translator;
import forestry.api.mail.EnumAddressee;
import forestry.api.mail.IPostalCarrier;

public class PostalCarrier implements IPostalCarrier
{
    private final String iconID;
    private final EnumAddressee type;
    
    public PostalCarrier(final EnumAddressee type) {
        this.iconID = "mail/carrier." + type;
        this.type = type;
    }
    
    @Override
    public EnumAddressee getType() {
        return this.type;
    }
    
    @Override
    public String getName() {
        return Translator.translateToLocal("for.gui.addressee." + this.type);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getSprite() {
        return TextureManagerForestry.getInstance().getDefault(this.iconID);
    }
    
    @Override
    public IPostalState deliverLetter(final World world, final IPostOffice office, final IMailAddress recipient, final ItemStack letterStack, final boolean doDeliver) {
        if (this.type == EnumAddressee.TRADER) {
            return handleTradeLetter(world, recipient, letterStack, doDeliver);
        }
        return storeInPOBox(world, recipient, letterStack);
    }
    
    private static IPostalState handleTradeLetter(final World world, final IMailAddress recipient, final ItemStack letterStack, final boolean doLodge) {
        final ITradeStation trade = PostManager.postRegistry.getTradeStation(world, recipient);
        if (trade == null) {
            return EnumDeliveryState.NO_MAILBOX;
        }
        return trade.handleLetter(world, recipient, letterStack, doLodge);
    }
    
    private static EnumDeliveryState storeInPOBox(final World world, final IMailAddress recipient, final ItemStack letterStack) {
        final POBox pobox = PostRegistry.getPOBox(world, recipient);
        if (pobox == null) {
            return EnumDeliveryState.NO_MAILBOX;
        }
        if (!pobox.storeLetter(letterStack.func_77946_l())) {
            return EnumDeliveryState.MAILBOX_FULL;
        }
        final EntityPlayer player = PlayerUtil.getPlayer(world, recipient.getPlayerProfile());
        if (player instanceof EntityPlayerMP) {
            NetworkUtil.sendToPlayer(new PacketPOBoxInfoResponse(pobox.getPOBoxInfo()), player);
        }
        return EnumDeliveryState.OK;
    }
}
