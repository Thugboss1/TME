// 
// Decompiled by Procyon v0.6.0
// 

package com.artemis.artemislib.proxy;

import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.IThreadListener;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.item.Item;
import com.artemis.artemislib.util.AttachAttributes;
import com.artemis.artemislib.compatibilities.CapabilitiesHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import com.artemis.artemislib.compatibilities.Capabilities;
import com.artemis.artemislib.network.NetworkHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class CommonProxy
{
    public void preInit(final FMLPreInitializationEvent event) {
        NetworkHandler.init();
        Capabilities.init();
    }
    
    public void init(final FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register((Object)new CapabilitiesHandler());
        MinecraftForge.EVENT_BUS.register((Object)new AttachAttributes());
    }
    
    public void registerItemRenderer(final Item item, final int meta, final String id) {
    }
    
    public IThreadListener getThreadListener(final MessageContext context) {
        if (context.side.isServer()) {
            return (IThreadListener)context.getServerHandler().field_147369_b.field_71133_b;
        }
        throw new WrongSideException("Tried to get the IThreadListener from a client-side MessageContext on the dedicated server");
    }
    
    @Nullable
    public EntityLivingBase getEntityLivingBase(final MessageContext context, final int entityID) {
        if (context.side.isServer()) {
            final Entity entity = context.getServerHandler().field_147369_b.field_70170_p.func_73045_a(entityID);
            return (entity instanceof EntityLivingBase) ? entity : null;
        }
        throw new WrongSideException("Tried to get the player from a client-side MessageContext on the dedicated server");
    }
    
    class WrongSideException extends RuntimeException
    {
        public WrongSideException(final String message) {
            super(message);
        }
        
        public WrongSideException(final String message, final Throwable cause) {
            super(message, cause);
        }
    }
}
