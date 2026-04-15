// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.lasso;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import com.google.common.collect.Maps;
import com.google.common.collect.LinkedHashMultimap;
import java.util.HashMap;

public class GoldenLassoBlackList
{
    public static final HashMap<String, PickupHandler> PICKUP_HANDLERS;
    public static final LinkedHashMultimap<String, TooltipsHandler> TOOLTIP_HANDLERS;
    
    public static void setEntityBlackList(final String entityID) {
        GoldenLassoBlackList.PICKUP_HANDLERS.put(entityID, PickupHandler.ALWAYS_BLACKLIST);
    }
    
    static {
        PICKUP_HANDLERS = Maps.newHashMap();
        TOOLTIP_HANDLERS = LinkedHashMultimap.create();
    }
    
    interface PickupHandler
    {
        public static final PickupHandler ALWAYS_BLACKLIST = new PickupHandler() {
            @Override
            public boolean preventPickup(final EntityLivingBase target, final EntityPlayer player, final ItemStack stack, final boolean isMobLasso) {
                return true;
            }
        };
        
        boolean preventPickup(final EntityLivingBase p0, final EntityPlayer p1, final ItemStack p2, final boolean p3);
    }
    
    interface TooltipsHandler
    {
        @SideOnly(Side.CLIENT)
        void addEntityTooltips(final NBTTagCompound p0, final List<String> p1);
    }
}
