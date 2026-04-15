// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import java.util.function.Function;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableList;
import java.util.Optional;
import blusunrize.immersiveengineering.common.EventHandler;
import net.minecraft.entity.EntityLiving;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFluidPipe;
import net.minecraft.item.ItemStack;
import java.util.function.Consumer;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import java.util.function.Predicate;
import org.apache.commons.lang3.tuple.Pair;
import java.util.HashMap;

public class IEIMCHandler
{
    private static final HashMap<String, Pair<Predicate<FMLInterModComms.IMCMessage>, Consumer<FMLInterModComms.IMCMessage>>> MESSAGE_HANDLERS;
    
    public static void init() {
        IEIMCHandler.MESSAGE_HANDLERS.put("fluidpipe_cover", (Pair<Predicate<FMLInterModComms.IMCMessage>, Consumer<FMLInterModComms.IMCMessage>>)Pair.of((Object)FMLInterModComms.IMCMessage::isFunctionMessage, imcMessage -> {
            final Optional opFunc = imcMessage.getFunctionValue((Class)ItemStack.class, (Class)Boolean.class);
            opFunc.ifPresent(itemStackBooleanFunction -> TileEntityFluidPipe.validPipeCovers.add(itemStackBooleanFunction));
            return;
        }));
        IEIMCHandler.MESSAGE_HANDLERS.put("fluidpipe_cover_climb", (Pair<Predicate<FMLInterModComms.IMCMessage>, Consumer<FMLInterModComms.IMCMessage>>)Pair.of((Object)FMLInterModComms.IMCMessage::isFunctionMessage, imcMessage -> {
            final Optional opFunc2 = imcMessage.getFunctionValue((Class)ItemStack.class, (Class)Boolean.class);
            opFunc2.ifPresent(itemStackBooleanFunction -> TileEntityFluidPipe.climbablePipeCovers.add(itemStackBooleanFunction));
            return;
        }));
        IEIMCHandler.MESSAGE_HANDLERS.put("shaderbag_exclude", (Pair<Predicate<FMLInterModComms.IMCMessage>, Consumer<FMLInterModComms.IMCMessage>>)Pair.of((Object)FMLInterModComms.IMCMessage::isStringMessage, imcMessage -> {
            final String s = imcMessage.getStringValue();
            try {
                final Class<?> clazz = Class.forName(s);
                if (EntityLiving.class.isAssignableFrom(clazz)) {
                    EventHandler.listOfBoringBosses.add((Class<? extends EntityLiving>)clazz);
                }
                else {
                    IELogger.error((Object)("IMC Handling: " + s + " is not an instance of EntityLiving."));
                }
            }
            catch (final ClassNotFoundException e) {
                IELogger.error((Object)("IMC Handling: " + s + " is not a valid classname."));
            }
        }));
    }
    
    public static void handleIMCMessages(final ImmutableList<FMLInterModComms.IMCMessage> messages) {
        for (final FMLInterModComms.IMCMessage message : messages) {
            if (IEIMCHandler.MESSAGE_HANDLERS.containsKey(message.key)) {
                final Pair<Predicate<FMLInterModComms.IMCMessage>, Consumer<FMLInterModComms.IMCMessage>> handler = IEIMCHandler.MESSAGE_HANDLERS.get(message.key);
                if (!((Predicate)handler.getLeft()).test(message)) {
                    continue;
                }
                ((Consumer)handler.getRight()).accept(message);
            }
        }
    }
    
    static {
        MESSAGE_HANDLERS = new HashMap<String, Pair<Predicate<FMLInterModComms.IMCMessage>, Consumer<FMLInterModComms.IMCMessage>>>();
    }
}
