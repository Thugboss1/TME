// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.item;

import appeng.api.AEApi;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import thaumicenergistics.client.render.IThEModel;
import appeng.api.parts.IPartItem;

public abstract class ItemPartBase extends ItemBase implements IPartItem, IThEModel
{
    public ItemPartBase(final String id) {
        super(id);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        return AEApi.instance().partHelper().placeBus(player.func_184586_b(hand), pos, side, player, hand, world);
    }
}
