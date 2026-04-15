// 
// Decompiled by Procyon v0.6.0
// 

package com.artemis.artemislib.compatibilities;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.artemis.artemislib.compatibilities.sizeCap.ISizeCap;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.util.ResourceLocation;
import com.artemis.artemislib.compatibilities.sizeCap.SizeDefaultCap;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import com.artemis.artemislib.compatibilities.sizeCap.SizeCapPro;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.AttachCapabilitiesEvent;

public class CapabilitiesHandler
{
    @SubscribeEvent
    public void onAddCapabilites(final AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof EntityLivingBase && !((Entity)event.getObject()).hasCapability((Capability)SizeCapPro.sizeCapability, (EnumFacing)null)) {
            final EntityLivingBase entity = (EntityLivingBase)event.getObject();
            final boolean transformed = false;
            final float defaultWidth = entity.field_70130_N;
            final float defaultHeight = entity.field_70131_O;
            final ISizeCap cap = new SizeDefaultCap(false, defaultWidth, defaultHeight);
            event.addCapability(new ResourceLocation("artemislib", "Capability"), (ICapabilityProvider)new SizeCapPro(cap));
        }
    }
}
