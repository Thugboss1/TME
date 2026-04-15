// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.core;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.common.eventhandler.Event;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import net.minecraft.util.EnumHand;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;

public class CommonProxy
{
    public final ResourceLocation iconConcealmentOverlayResource;
    public final ResourceLocation iconIndicatorCompOnResource;
    public final ResourceLocation iconIndicatorCompOffResource;
    public final ResourceLocation[] iconIndicatorOnResource;
    public final ResourceLocation[] iconIndicatorOffResource;
    
    public CommonProxy() {
        this.iconConcealmentOverlayResource = new ResourceLocation("storagedrawers:blocks/overlay/shading_concealment");
        this.iconIndicatorCompOnResource = new ResourceLocation("storagedrawers:blocks/indicator/indicator_comp_on");
        this.iconIndicatorCompOffResource = new ResourceLocation("storagedrawers:blocks/indicator/indicator_comp_off");
        this.iconIndicatorOnResource = new ResourceLocation[] { null, new ResourceLocation("storagedrawers:blocks/indicator/indicator_1_on"), new ResourceLocation("storagedrawers:blocks/indicator/indicator_2_on"), null, new ResourceLocation("storagedrawers:blocks/indicator/indicator_4_on") };
        this.iconIndicatorOffResource = new ResourceLocation[] { null, new ResourceLocation("storagedrawers:blocks/indicator/indicator_1_off"), new ResourceLocation("storagedrawers:blocks/indicator/indicator_2_off"), null, new ResourceLocation("storagedrawers:blocks/indicator/indicator_4_off") };
    }
    
    public void registerRenderers() {
    }
    
    public void updatePlayerInventory(final EntityPlayer player) {
        if (player instanceof EntityPlayerMP) {
            ((EntityPlayerMP)player).func_71120_a(player.field_71069_bz);
        }
    }
    
    @SubscribeEvent
    public void playerRightClick(final PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() == EnumHand.MAIN_HAND && event.getItemStack().func_190926_b()) {
            final TileEntity tile = event.getWorld().func_175625_s(event.getPos());
            if (tile instanceof TileEntityDrawers) {
                event.setUseBlock(Event.Result.ALLOW);
            }
        }
    }
}
