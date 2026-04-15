// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.asm;

import net.ilexiconn.llibrary.server.asm.Method;
import org.objectweb.asm.tree.TypeInsnNode;
import net.ilexiconn.llibrary.server.asm.MappingHandler;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import net.ilexiconn.llibrary.server.asm.MethodPatcher;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.util.EnumHand;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemRenderer;
import net.ilexiconn.llibrary.server.asm.InsnPredicate;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemElytra;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;
import net.minecraft.entity.player.EntityPlayer;
import me.paulf.wings.server.asm.plugin.MethodExt;
import net.minecraft.entity.EntityLivingBase;
import net.ilexiconn.llibrary.server.asm.RuntimePatcher;

public final class WingsRuntimePatcher extends RuntimePatcher
{
    public void onInit() {
        final InsnPredicate.Method isElytraFlying = new MethodExt(EntityLivingBase.class, "isElytraFlying", new Object[] { Boolean.TYPE }).on(EntityPlayer.class);
        this.patchClass((Object)EntityPlayer.class).patchMethod("updateSize", new Object[] { Void.TYPE }).apply(RuntimePatcher.Patch.AFTER, (Predicate)isElytraFlying, m -> m.var(25, 0).node(95).method(184, (Object)WingsHooks.class, "onFlightCheck", new Object[] { EntityPlayer.class, Boolean.TYPE, Boolean.TYPE })).pop().patchMethod("getEyeHeight", new Object[] { Float.TYPE }).apply(RuntimePatcher.Patch.AFTER, (Predicate)isElytraFlying, m -> m.var(25, 0).node(95).method(184, (Object)WingsHooks.class, "onFlightCheck", new Object[] { EntityPlayer.class, Boolean.TYPE, Boolean.TYPE })).pop().patchMethod("addMovementStat", new Object[] { Double.TYPE, Double.TYPE, Double.TYPE, Void.TYPE }).apply(RuntimePatcher.Patch.BEFORE, (Predicate)addMovementStatTarget(), m -> m.var(25, 0).var(24, 1).var(24, 3).var(24, 5).method(184, (Object)WingsHooks.class, "onAddFlown", new Object[] { EntityPlayer.class, Double.TYPE, Double.TYPE, Double.TYPE, Void.TYPE })).pop().patchMethod("replaceItemInInventory", new Object[] { Integer.TYPE, ItemStack.class, Boolean.TYPE }).apply(RuntimePatcher.Patch.REPLACE_NODE, (Predicate)typeInsn(193, ItemElytra.class), m -> m.var(25, 2).method(184, (Object)WingsHooks.class, "onReplaceItemSlotCheck", new Object[] { Item.class, ItemStack.class, Boolean.TYPE }));
        this.patchClass((Object)NetHandlerPlayServer.class).patchMethod("processPlayer", new Object[] { CPacketPlayer.class, Void.TYPE }).apply(RuntimePatcher.Patch.AFTER, (Predicate)isElytraFlying, m -> m.var(25, 0).field(180, (Object)NetHandlerPlayServer.class, "player", (Object)EntityPlayerMP.class).node(95).method(184, (Object)WingsHooks.class, "onFlightCheck", new Object[] { EntityPlayer.class, Boolean.TYPE, Boolean.TYPE }));
        this.patchClass((Object)EntityRenderer.class).patchMethod("orientCamera", new Object[] { Float.TYPE, Void.TYPE }).apply(RuntimePatcher.Patch.REPLACE_NODE, (Predicate)new InsnPredicate.Method((Object)Entity.class, "getEyeHeight", new Object[] { Float.TYPE }), m -> m.var(23, 1).method(184, (Object)WingsHooks.class, "onGetCameraEyeHeight", new Object[] { Entity.class, Float.TYPE, Float.TYPE }));
        this.patchClass((Object)EntityLivingBase.class).patchMethod("updateDistance", new Object[] { Float.TYPE, Float.TYPE, Float.TYPE }).apply(RuntimePatcher.Patch.REPLACE, m -> m.var(25, 0).var(23, 1).method(184, (Object)WingsHooks.class, "onUpdateBodyRotation", new Object[] { EntityLivingBase.class, Float.TYPE, Void.TYPE }).var(16, 0).node(134).node(174));
        this.patchClass((Object)Entity.class).patchMethod("turn", new Object[] { Float.TYPE, Float.TYPE, Void.TYPE }).apply(RuntimePatcher.Patch.BEFORE, (Predicate)new InsnPredicate.Op().opcode(177), m -> m.var(25, 0).node(89).field(180, (Object)Entity.class, "rotationYaw", (Object)Float.TYPE).var(23, 4).node(102).method(184, (Object)WingsHooksClient.class, "onTurn", new Object[] { Entity.class, Float.TYPE, Void.TYPE }));
        this.patchClass((Object)ItemRenderer.class).patchMethod("renderItemInFirstPerson", new Object[] { AbstractClientPlayer.class, Float.TYPE, Float.TYPE, EnumHand.class, Float.TYPE, ItemStack.class, Float.TYPE, Void.TYPE }).apply(RuntimePatcher.Patch.AFTER, (Predicate)renderFirstPersonHandTarget(), m -> m.var(25, 0).field(180, (Object)ItemRenderer.class, "itemStackMainHand", (Object)ItemStack.class).method(184, (Object)WingsHooksClient.class, "onCheckRenderEmptyHand", new Object[] { Boolean.TYPE, ItemStack.class, Boolean.TYPE }));
        this.patchClass((Object)ForgeHooksClient.class).patchMethod("shouldCauseReequipAnimation", new Object[] { ItemStack.class, ItemStack.class, Integer.TYPE, Boolean.TYPE }).apply(RuntimePatcher.Patch.REPLACE, m -> m.var(25, 0).var(25, 1).var(21, 2).method(184, (Object)WingsHooksClient.class, "onCheckDoReequipAnimation", new Object[] { ItemStack.class, ItemStack.class, Integer.TYPE, Boolean.TYPE }).node(172));
    }
    
    private static Predicate<MethodPatcher.PredicateData> renderFirstPersonHandTarget() {
        final InsnPredicate iload8 = new InsnPredicate.Var().var(8).opcode(21);
        final MethodExt isInvisible = new MethodExt(Entity.class, "isInvisible", new Object[] { Boolean.TYPE }).on(AbstractClientPlayer.class);
        return iload8.and(data -> data.node.getNext() != null && data.node.getNext().getNext() != null && isInvisible.test(data.node.getNext().getNext().getNext()));
    }
    
    private static Predicate<MethodPatcher.PredicateData> addMovementStatTarget() {
        final InsnPredicate iload7 = new InsnPredicate.Var().var(7).opcode(21);
        final Predicate<AbstractInsnNode> bipush25 = node -> node instanceof IntInsnNode && ((IntInsnNode)node).operand == 25;
        return iload7.and(data -> data.node.getNext() != null && bipush25.test(data.node.getNext()));
    }
    
    private static Predicate<MethodPatcher.PredicateData> typeInsn(final int opcode, final Object target) {
        final String desc = MappingHandler.INSTANCE.getClassMapping(target);
        return p -> p.node instanceof TypeInsnNode && p.node.getOpcode() == opcode && desc.equals(((TypeInsnNode)p.node).desc);
    }
}
