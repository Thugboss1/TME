// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.util.handler;

import arcaratus.bloodarsenal.item.IProfilable;
import arcaratus.bloodarsenal.network.ProfilablePacketProcessor;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import arcaratus.bloodarsenal.network.SigilAugmentedHoldingPacketProcessor;
import arcaratus.bloodarsenal.network.BloodArsenalPacketHandler;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import WayofTime.bloodmagic.ConfigHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import arcaratus.bloodarsenal.item.sigil.ItemSigilAugmentedHolding;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.MouseEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientHandler
{
    @SubscribeEvent
    public void onMouseEvent(final MouseEvent event) {
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        if (event.getDwheel() != 0 && player != null && player.func_70093_af()) {
            final ItemStack stack = player.func_184614_ca();
            if (stack.func_77973_b() instanceof ItemSigilAugmentedHolding) {
                this.cycleSigil(stack, (EntityPlayer)player, event.getDwheel());
                event.setCanceled(true);
            }
        }
    }
    
    private void cycleSigil(final ItemStack stack, final EntityPlayer player, final int dWheel) {
        int mode = dWheel;
        if (!ConfigHandler.client.sigilHoldingSkipsEmptySlots) {
            mode = ItemSigilAugmentedHolding.getCurrentItemOrdinal(stack);
            mode = ((dWheel < 0) ? BloodArsenalUtils.next(mode, 9) : BloodArsenalUtils.prev(mode, 9));
        }
        ItemSigilAugmentedHolding.cycleToNextSigil(stack, mode);
        BloodArsenalPacketHandler.INSTANCE.sendToServer((IMessage)new SigilAugmentedHoldingPacketProcessor(player.field_71071_by.field_70461_c, mode));
        final ItemStack newStack = ItemSigilAugmentedHolding.getItemStackInSlot(stack, ItemSigilAugmentedHolding.getCurrentItemOrdinal(stack));
        player.func_146105_b((ITextComponent)(newStack.func_190926_b() ? new TextComponentString("") : newStack.func_151000_E()), true);
    }
    
    private void cycleProfile(final ItemStack itemStack, final EntityPlayer player, final int dWheel) {
        final IProfilable profilable = BloodArsenalUtils.Profilable.getProfilable(itemStack);
        final int maxProfiles = BloodArsenalUtils.Profilable.getMaxProfiles(itemStack);
        int mode = BloodArsenalUtils.Profilable.getProfileIndex(itemStack);
        mode = ((dWheel < 0) ? BloodArsenalUtils.next(mode, maxProfiles) : BloodArsenalUtils.prev(mode, maxProfiles));
        if (profilable != null) {
            BloodArsenalUtils.Profilable.setProfileIndex(itemStack, mode);
        }
        BloodArsenalPacketHandler.INSTANCE.sendToServer((IMessage)new ProfilablePacketProcessor(player.field_71071_by.field_70461_c, mode));
    }
}
