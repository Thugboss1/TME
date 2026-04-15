// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.recipe;

import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.common.eventhandler.Event;

public class ElvenPortalUpdateEvent extends Event
{
    public final TileEntity portalTile;
    public final AxisAlignedBB aabb;
    public final boolean open;
    public final List<ItemStack> stacksInside;
    
    public ElvenPortalUpdateEvent(final TileEntity te, final AxisAlignedBB aabb, final boolean open, final List<ItemStack> stacks) {
        this.portalTile = te;
        this.aabb = aabb;
        this.open = open;
        this.stacksInside = stacks;
    }
}
