// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.entity;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import net.minecraft.entity.player.EntityPlayerMP;
import thecodex6824.thaumicaugmentation.common.network.PacketWispZap;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import thecodex6824.thaumicaugmentation.common.entity.EntityPrimalWisp;
import thecodex6824.thaumicaugmentation.api.util.QuadConsumer;
import thaumcraft.api.aspects.Aspect;
import java.util.IdentityHashMap;

public final class PrimalWispAttackRegistry
{
    protected static final IdentityHashMap<Aspect, QuadConsumer<EntityPrimalWisp, EntityLivingBase, Aspect, Integer>> ATTACKS;
    
    private PrimalWispAttackRegistry() {
    }
    
    public static void registerAttack(final Aspect aspect, final QuadConsumer<EntityPrimalWisp, EntityLivingBase, Aspect, Integer> attack) {
        PrimalWispAttackRegistry.ATTACKS.put(aspect, attack);
    }
    
    @Nullable
    public static QuadConsumer<EntityPrimalWisp, EntityLivingBase, Aspect, Integer> getAttack(final Aspect aspect) {
        return PrimalWispAttackRegistry.ATTACKS.get(aspect);
    }
    
    public static void createWispZap(final Entity source, final Entity target, final int color) {
        createWispZap(source, target, color, true);
    }
    
    public static void createWispZap(final Entity source, final Entity target, final int color, final boolean sound) {
        if (!(source instanceof EntityPlayer)) {
            source.func_184185_a(SoundsTC.zap, 1.0f, 1.1f);
        }
        else {
            source.func_130014_f_().func_184133_a((EntityPlayer)null, source.func_180425_c(), SoundsTC.zap, SoundCategory.PLAYERS, 1.0f, 1.1f);
        }
        final PacketWispZap packet = new PacketWispZap(source.func_145782_y(), target.func_145782_y(), color);
        if (source instanceof EntityPlayerMP) {
            TANetwork.INSTANCE.sendTo((IMessage)packet, (EntityPlayerMP)source);
        }
        TANetwork.INSTANCE.sendToAllTracking((IMessage)packet, source);
    }
    
    static {
        ATTACKS = new IdentityHashMap<Aspect, QuadConsumer<EntityPrimalWisp, EntityLivingBase, Aspect, Integer>>();
    }
}
