// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.event;

import thecodex6824.thaumicaugmentation.core.transformer.TransformUtil;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import org.objectweb.asm.Type;
import net.minecraft.util.ActionResult;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.init.SoundEvents;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.PlaySoundAtEntityEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicaugmentation")
public class TCSoundFixer
{
    protected static final String ON_ITEM_RIGHT_CLICK;
    protected static final String ON_ITEM_USE_FIRST = "onItemUseFirst";
    protected static final String ON_USING_TICK = "onUsingTick";
    protected static final String CASTER_MANAGER = "thaumcraft.common.items.casters.CasterManager";
    protected static final String CHANGE_FOCUS = "changeFocus";
    protected static final String LOOT_BAG = "thaumcraft.common.items.curios.ItemLootBag";
    protected static final String PHIAL = "thaumcraft.common.items.consumables.ItemPhial";
    protected static final String WIND_SWORD = "thaumcraft.common.items.tools.ItemElementalSword";
    protected static final String HAND_MIRROR = "thaumcraft.common.items.tools.ItemHandMirror";
    protected static final String HAND_MIRROR_TRANSPORT = "transport";
    protected static final String JAR_ITEM = "thaumcraft.common.blocks.essentia.BlockJarItem";
    
    protected static boolean frameMatches(final StackTraceElement frame, final String className, final String methodName) {
        return frame.getClassName().equals(className) && frame.getMethodName().equals(methodName);
    }
    
    protected static void correctAndCancelSound(final PlaySoundAtEntityEvent event) {
        event.getEntity().func_130014_f_().func_184133_a((EntityPlayer)null, event.getEntity().func_180425_c(), event.getSound(), event.getCategory(), event.getDefaultVolume(), event.getDefaultPitch());
        event.setCanceled(true);
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void fixEntitySounds(final PlaySoundAtEntityEvent event) {
        if (event.getEntity() instanceof EntityPlayer && !event.getEntity().func_130014_f_().field_72995_K) {
            if (event.getSound() == SoundsTC.ticks) {
                final StackTraceElement[] stack = new Throwable().getStackTrace();
                if (stack.length >= 8) {
                    final StackTraceElement frame = stack[7];
                    if (frameMatches(frame, "thaumcraft.common.items.casters.CasterManager", "changeFocus")) {
                        correctAndCancelSound(event);
                    }
                }
            }
            else if (event.getSound() == SoundsTC.coins) {
                final StackTraceElement[] stack = new Throwable().getStackTrace();
                if (stack.length >= 8) {
                    final StackTraceElement frame = stack[7];
                    if (frameMatches(frame, "thaumcraft.common.items.curios.ItemLootBag", TCSoundFixer.ON_ITEM_RIGHT_CLICK)) {
                        correctAndCancelSound(event);
                    }
                }
            }
            else if (event.getSound() == SoundEvents.field_187615_H) {
                final StackTraceElement[] stack = new Throwable().getStackTrace();
                if (stack.length >= 8) {
                    final StackTraceElement frame = stack[7];
                    if (frameMatches(frame, "thaumcraft.common.items.consumables.ItemPhial", "onItemUseFirst") || frameMatches(frame, "thaumcraft.common.blocks.essentia.BlockJarItem", "onItemUseFirst")) {
                        correctAndCancelSound(event);
                    }
                }
            }
            else if (event.getSound() == SoundsTC.wind) {
                final StackTraceElement[] stack = new Throwable().getStackTrace();
                if (stack.length >= 8) {
                    final StackTraceElement frame = stack[7];
                    if (frameMatches(frame, "thaumcraft.common.items.tools.ItemElementalSword", "onUsingTick")) {
                        correctAndCancelSound(event);
                    }
                }
            }
            else if (event.getSound() == SoundsTC.zap) {
                final StackTraceElement[] stack = new Throwable().getStackTrace();
                if (stack.length >= 8) {
                    final StackTraceElement frame = stack[7];
                    if (frameMatches(frame, "thaumcraft.common.items.tools.ItemHandMirror", TCSoundFixer.ON_ITEM_RIGHT_CLICK) || frameMatches(frame, "thaumcraft.common.items.tools.ItemHandMirror", "transport")) {
                        correctAndCancelSound(event);
                    }
                }
            }
            else if (event.getSound() == SoundEvents.field_187534_aX) {
                final StackTraceElement[] stack = new Throwable().getStackTrace();
                if (stack.length >= 8) {
                    final StackTraceElement frame = stack[7];
                    if (frameMatches(frame, "thaumcraft.common.items.tools.ItemHandMirror", "transport")) {
                        correctAndCancelSound(event);
                    }
                }
            }
        }
    }
    
    static {
        ON_ITEM_RIGHT_CLICK = TransformUtil.remapMethodName("net/minecraft/item/Item", "func_77659_a", Type.getType((Class)ActionResult.class), Type.getType((Class)World.class), Type.getType((Class)EntityPlayer.class), Type.getType((Class)EnumHand.class));
    }
}
