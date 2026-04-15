// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.interf;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collections;
import net.minecraft.client.resources.I18n;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public interface IDropInItem
{
    @CapabilityInject(IDropInItem.class)
    public static final Capability<IDropInItem> DROP_IN_CAPABILITY = null;
    
    boolean canDropItemIn(final EntityPlayer p0, final ItemStack p1, final ItemStack p2);
    
    ItemStack dropItemIn(final EntityPlayer p0, final ItemStack p1, final ItemStack p2);
    
    @SideOnly(Side.CLIENT)
    default List<String> getDropInTooltip(final ItemStack stack) {
        return Collections.singletonList(I18n.func_135052_a("arl.misc.rightClickAdd", new Object[0]));
    }
}
