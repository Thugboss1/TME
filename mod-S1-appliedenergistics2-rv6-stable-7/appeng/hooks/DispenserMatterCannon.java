// 
// Decompiled by Procyon v0.6.0
// 

package appeng.hooks;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.util.EnumHand;
import appeng.util.Platform;
import net.minecraft.world.WorldServer;
import appeng.api.util.AEPartLocation;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDispenser;
import net.minecraft.util.EnumFacing;
import appeng.items.tools.powered.ToolMatterCannon;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;

public final class DispenserMatterCannon extends BehaviorDefaultDispenseItem
{
    protected ItemStack func_82487_b(final IBlockSource dispenser, ItemStack dispensedItem) {
        final Item i = dispensedItem.func_77973_b();
        if (i instanceof ToolMatterCannon) {
            final EnumFacing enumfacing = (EnumFacing)dispenser.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
            AEPartLocation dir = AEPartLocation.INTERNAL;
            for (final AEPartLocation d : AEPartLocation.SIDE_LOCATIONS) {
                if (enumfacing.func_82601_c() == d.xOffset && enumfacing.func_96559_d() == d.yOffset && enumfacing.func_82599_e() == d.zOffset) {
                    dir = d;
                }
            }
            final ToolMatterCannon tm = (ToolMatterCannon)i;
            final World w = dispenser.func_82618_k();
            if (w instanceof WorldServer) {
                final EntityPlayer p = Platform.getPlayer((WorldServer)w);
                Platform.configurePlayer(p, dir, dispenser.func_150835_j());
                final EntityPlayer entityPlayer = p;
                entityPlayer.field_70165_t += dir.xOffset;
                final EntityPlayer entityPlayer2 = p;
                entityPlayer2.field_70163_u += dir.yOffset;
                final EntityPlayer entityPlayer3 = p;
                entityPlayer3.field_70161_v += dir.zOffset;
                dispensedItem = (ItemStack)tm.func_77659_a(w, p, null).func_188398_b();
            }
        }
        return dispensedItem;
    }
}
