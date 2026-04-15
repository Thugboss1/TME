// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import java.util.List;
import WayofTime.bloodmagic.core.data.Binding;
import WayofTime.bloodmagic.util.ChatUtil;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.google.common.collect.Lists;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.util.EnumActionResult;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import WayofTime.bloodmagic.iface.ISigil;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.iface.IAltarReader;

public class ItemSigilDivination extends ItemSigilBase implements IAltarReader
{
    public ItemSigilDivination(final boolean simple) {
        super(simple ? "divination" : "seer");
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        if (stack.func_77973_b() instanceof ISigil.Holding) {
            stack = ((ISigil.Holding)stack.func_77973_b()).getHeldItem(stack, player);
        }
        if (PlayerHelper.isFakePlayer(player)) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
        }
        if (!world.field_72995_K) {
            super.func_77659_a(world, player, hand);
            final Binding binding = this.getBinding(stack);
            if (binding != null) {
                final int currentEssence = NetworkHelper.getSoulNetwork(binding).getCurrentEssence();
                final List<ITextComponent> toSend = Lists.newArrayList();
                if (!binding.getOwnerId().equals(player.func_146103_bH().getId())) {
                    toSend.add((ITextComponent)new TextComponentTranslation(this.tooltipBase + "otherNetwork", new Object[] { binding.getOwnerName() }));
                }
                toSend.add((ITextComponent)new TextComponentTranslation(this.tooltipBase + "currentEssence", new Object[] { currentEssence }));
                ChatUtil.sendNoSpam(player, (ITextComponent[])toSend.toArray(new ITextComponent[toSend.size()]));
            }
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
}
