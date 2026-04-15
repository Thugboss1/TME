// 
// Decompiled by Procyon v0.6.0
// 

package com.artemis.artemislib.proxy;

import net.minecraft.util.IThreadListener;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class ClientProxy extends CommonProxy
{
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        super.preInit(event);
    }
    
    @Override
    public void init(final FMLInitializationEvent event) {
        super.init(event);
    }
    
    @Override
    public void registerItemRenderer(final Item item, final int meta, final String id) {
        ModelLoader.setCustomModelResourceLocation(item, meta, new ModelResourceLocation(item.getRegistryName(), id));
    }
    
    @Nullable
    @Override
    public EntityLivingBase getEntityLivingBase(final MessageContext context, final int entityID) {
        final EntityPlayer player = (EntityPlayer)(context.side.isClient() ? Minecraft.func_71410_x().field_71439_g : context.getServerHandler().field_147369_b);
        final Entity entity = player.field_70170_p.func_73045_a(entityID);
        return (entity instanceof EntityLivingBase) ? entity : null;
    }
    
    @Override
    public IThreadListener getThreadListener(final MessageContext context) {
        if (context.side.isClient()) {
            return (IThreadListener)Minecraft.func_71410_x();
        }
        return (IThreadListener)context.getServerHandler().field_147369_b.field_71133_b;
    }
}
