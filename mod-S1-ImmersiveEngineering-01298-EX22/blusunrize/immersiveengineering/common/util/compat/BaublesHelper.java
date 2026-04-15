// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.client.render.IEBipedLayerRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import baubles.api.cap.BaublesCapabilities;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.common.MinecraftForge;
import blusunrize.immersiveengineering.api.Lib;
import baubles.api.IBauble;

public class BaublesHelper extends IECompatModule
{
    private static final IBauble BAUBLE_POWERPACK;
    
    @Override
    public void preInit() {
        Lib.BAUBLES = true;
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
    }
    
    @SubscribeEvent
    public void onCapabilitiesAttach(final AttachCapabilitiesEvent<ItemStack> event) {
        if (((ItemStack)event.getObject()).func_77973_b() == IEContent.itemPowerpack) {
            event.addCapability(new ResourceLocation("baubles", "bauble_cap"), (ICapabilityProvider)new ICapabilityProvider() {
                public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
                    return capability == BaublesCapabilities.CAPABILITY_ITEM_BAUBLE;
                }
                
                @Nullable
                public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
                    return (T)((capability == BaublesCapabilities.CAPABILITY_ITEM_BAUBLE) ? BaublesCapabilities.CAPABILITY_ITEM_BAUBLE.cast((Object)BaublesHelper.BAUBLE_POWERPACK) : null);
                }
            });
        }
    }
    
    static {
        BAUBLE_POWERPACK = (IBauble)new IBauble() {
            public BaubleType getBaubleType(final ItemStack itemStack) {
                return BaubleType.BODY;
            }
            
            public void onWornTick(final ItemStack itemstack, final EntityLivingBase player) {
                if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT) {
                    IEBipedLayerRenderer.addWornPowerpack(player, itemstack);
                }
                if (player instanceof EntityPlayer) {
                    IEContent.itemPowerpack.onArmorTick(player.field_70170_p, (EntityPlayer)player, itemstack);
                }
            }
        };
    }
}
