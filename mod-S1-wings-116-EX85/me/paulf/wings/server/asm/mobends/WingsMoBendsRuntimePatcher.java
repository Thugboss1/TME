// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.asm.mobends;

import net.ilexiconn.llibrary.server.asm.Method;
import java.util.function.Predicate;
import net.minecraft.entity.player.EntityPlayer;
import net.ilexiconn.llibrary.server.asm.InsnPredicate;
import net.minecraft.entity.EntityLivingBase;
import me.paulf.wings.server.asm.plugin.ClassPatchers;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelPlayer;
import net.gobbob.mobends.client.model.entity.ModelBendsPlayer;
import net.ilexiconn.llibrary.server.asm.RuntimePatcher;

public final class WingsMoBendsRuntimePatcher extends RuntimePatcher
{
    public void onInit() {
        ClassPatchers.patchMethod(this.patchClass((Object)ModelBendsPlayer.class), ModelPlayer.class, "setRotationAngles", 6, Float.TYPE, Entity.class, Void.TYPE).apply(RuntimePatcher.Patch.AFTER, (Predicate)new InsnPredicate.Method((Object)EntityLivingBase.class, "isElytraFlying", new Object[] { Boolean.TYPE }), m -> m.var(25, 7).cast((Object)EntityPlayer.class).node(95).method(184, (Object)WingsMoBendsHooks.class, "onTestPlayerAnimation", new Object[] { EntityPlayer.class, Boolean.TYPE, Boolean.TYPE })).apply(RuntimePatcher.Patch.REPLACE_NODE, (Predicate)new InsnPredicate.Ldc().cst((Object)"elytra"), m -> m.method(184, (Object)WingsMoBendsHooks.class, "getPlayerAnimation", new Object[] { String.class }));
    }
}
