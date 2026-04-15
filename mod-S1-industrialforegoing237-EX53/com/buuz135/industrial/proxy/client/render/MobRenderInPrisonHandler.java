// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.render;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import com.buuz135.industrial.utils.ItemStackUtils;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.EntityList;
import net.minecraft.client.Minecraft;
import com.buuz135.industrial.item.MobImprisonmentToolItem;
import net.minecraftforge.client.event.RenderTooltipEvent;

public class MobRenderInPrisonHandler
{
    @SubscribeEvent
    public void onTooltip(final RenderTooltipEvent.PostText event) {
        if (event.getStack() == null || event.getStack().func_190926_b()) {
            return;
        }
        if (event.getStack().func_77973_b() instanceof MobImprisonmentToolItem && ((MobImprisonmentToolItem)event.getStack().func_77973_b()).containsEntity(event.getStack())) {
            try {
                final Entity entity = EntityList.func_75616_a(event.getStack().func_77978_p().func_74762_e("id"), (World)Minecraft.func_71410_x().field_71441_e);
                entity.func_70020_e(event.getStack().func_77978_p());
                ItemStackUtils.renderEntity((int)(event.getX() + 15 + entity.field_70130_N), (int)(event.getY() + 58 + entity.field_70131_O), 15, 0.0f, 0.0f, (EntityLivingBase)entity);
            }
            catch (final NullPointerException e) {
                e.printStackTrace();
            }
        }
    }
}
