// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.util.entity;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.item.Item;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import java.util.UUID;

public class PlayerUtil
{
    @SideOnly(Side.CLIENT)
    public static UUID getClientPlayerUUID() {
        final Minecraft minecraft = Minecraft.func_71410_x();
        return minecraft.func_110432_I().func_148256_e().getId();
    }
    
    public static EnumHand getHandForItemAndMeta(final EntityPlayer player, final Item item, final int meta) {
        for (final EnumHand hand : EnumHand.values()) {
            final ItemStack heldStack = player.func_184586_b(hand);
            if (!heldStack.func_190926_b() && heldStack.func_77973_b() == item && heldStack.func_77960_j() == meta) {
                return hand;
            }
        }
        return EnumHand.MAIN_HAND;
    }
}
