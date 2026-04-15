// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import mekanism.common.frequency.Frequency;
import mekanism.common.util.ItemDataUtils;
import java.util.UUID;
import net.minecraft.util.EnumActionResult;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.security.SecurityData;
import mekanism.common.network.PacketSecurityUpdate;
import mekanism.common.Mekanism;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.util.SecurityUtils;
import mekanism.client.MekanismClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import mekanism.common.config.MekanismConfig;
import mekanism.api.Coord4D;
import net.minecraft.entity.Entity;
import mekanism.common.security.IOwnerItem;

public class ItemPortableTeleporter extends ItemEnergized implements IOwnerItem
{
    public ItemPortableTeleporter() {
        super(1000000.0);
    }
    
    public static double calculateEnergyCost(final Entity entity, final Coord4D coords) {
        if (coords == null) {
            return 0.0;
        }
        int neededEnergy = MekanismConfig.current().usage.teleporterBase.val();
        if (entity.field_70170_p.field_73011_w.getDimension() != coords.dimensionId) {
            neededEnergy += MekanismConfig.current().usage.teleporterDimensionPenalty.val();
        }
        else {
            final int distance = (int)entity.func_70011_f((double)coords.x, (double)coords.y, (double)coords.z);
            neededEnergy += distance * MekanismConfig.current().usage.teleporterDistance.val();
        }
        return neededEnergy;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack itemstack, final World world, final List<String> list, final ITooltipFlag flag) {
        list.add(SecurityUtils.getOwnerDisplay((EntityPlayer)Minecraft.func_71410_x().field_71439_g, MekanismClient.clientUUIDMap.get(this.getOwnerUUID(itemstack))));
        if (this.getFrequency(itemstack) != null) {
            list.add(EnumColor.INDIGO + LangUtils.localize("gui.frequency") + ": " + EnumColor.GREY + this.getFrequency(itemstack).name);
            list.add(EnumColor.INDIGO + LangUtils.localize("gui.mode") + ": " + EnumColor.GREY + LangUtils.localize("gui." + (this.getFrequency(itemstack).publicFreq ? "public" : "private")));
        }
        super.func_77624_a(itemstack, world, list, flag);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer entityplayer, @Nonnull final EnumHand hand) {
        final ItemStack itemstack = entityplayer.func_184586_b(hand);
        if (!world.field_72995_K) {
            if (this.getOwnerUUID(itemstack) == null) {
                this.setOwnerUUID(itemstack, entityplayer.func_110124_au());
                Mekanism.packetHandler.sendToAll((IMessage)new PacketSecurityUpdate.SecurityUpdateMessage(PacketSecurityUpdate.SecurityPacket.UPDATE, entityplayer.func_110124_au(), null));
                entityplayer.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + " " + EnumColor.GREY + LangUtils.localize("gui.nowOwn")));
            }
            else if (SecurityUtils.canAccess(entityplayer, itemstack)) {
                MekanismUtils.openItemGui(entityplayer, hand, 14);
            }
            else {
                SecurityUtils.displayNoAccess(entityplayer);
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemstack);
    }
    
    @Override
    public boolean canSend(final ItemStack itemStack) {
        return false;
    }
    
    @Override
    public UUID getOwnerUUID(final ItemStack stack) {
        if (ItemDataUtils.hasData(stack, "ownerUUID")) {
            return UUID.fromString(ItemDataUtils.getString(stack, "ownerUUID"));
        }
        return null;
    }
    
    @Override
    public void setOwnerUUID(final ItemStack stack, final UUID owner) {
        this.setFrequency(stack, null);
        if (owner == null) {
            ItemDataUtils.removeData(stack, "ownerUUID");
            return;
        }
        ItemDataUtils.setString(stack, "ownerUUID", owner.toString());
    }
    
    @Override
    public boolean hasOwner(final ItemStack stack) {
        return true;
    }
    
    public Frequency.Identity getFrequency(final ItemStack stack) {
        if (ItemDataUtils.hasData(stack, "frequency")) {
            return Frequency.Identity.load(ItemDataUtils.getCompound(stack, "frequency"));
        }
        return null;
    }
    
    public void setFrequency(final ItemStack stack, final Frequency frequency) {
        if (frequency == null) {
            ItemDataUtils.removeData(stack, "frequency");
            return;
        }
        ItemDataUtils.setCompound(stack, "frequency", frequency.getIdentity().serialize());
    }
}
