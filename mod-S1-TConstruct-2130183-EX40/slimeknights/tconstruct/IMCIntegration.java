// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct;

import java.util.LinkedList;
import slimeknights.tconstruct.library.Util;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityList;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import net.minecraftforge.oredict.OreDictionary;
import slimeknights.tconstruct.smeltery.TinkerSmeltery;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.fluids.FluidStack;
import com.google.common.collect.Lists;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.MaterialIntegration;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraftforge.fluids.FluidRegistry;
import java.util.Iterator;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import java.util.List;
import org.apache.logging.log4j.Logger;

public abstract class IMCIntegration
{
    static final Logger log;
    private static List<FMLInterModComms.IMCMessage> earlyMessages;
    
    private IMCIntegration() {
    }
    
    public static void integrateSmeltery() {
        for (final FMLInterModComms.IMCMessage message : FMLInterModComms.fetchRuntimeMessages((Object)TConstruct.instance)) {
            if (message.key.equals("integrateSmeltery")) {
                try {
                    integrateSmeltery(message);
                }
                catch (final ClassCastException e) {
                    IMCIntegration.log.error("Got invalid integrateSmeltery IMC from {}", (Object)message.getSender());
                }
            }
            else {
                IMCIntegration.earlyMessages.add(message);
            }
        }
    }
    
    public static void handleIMC(final FMLInterModComms.IMCEvent event) {
        handleMessages(IMCIntegration.earlyMessages);
        IMCIntegration.earlyMessages.clear();
        handleMessages((List<FMLInterModComms.IMCMessage>)event.getMessages());
    }
    
    private static void handleMessages(final List<FMLInterModComms.IMCMessage> messages) {
        for (final FMLInterModComms.IMCMessage message : messages) {
            try {
                final String key = message.key;
                switch (key) {
                    case "integrateSmeltery": {
                        IMCIntegration.log.error("Received integrateSmetery IMC from {} too late, must be sent during Register<Item> at latest!", (Object)message.getSender());
                        continue;
                    }
                    case "alloy": {
                        alloy(message);
                        continue;
                    }
                    case "blacklistMelting": {
                        blacklistMelting(message);
                        continue;
                    }
                    case "addDryingRecipe": {
                        addDryingRecipe(message);
                        continue;
                    }
                    case "addHeadDrop": {
                        addHeadDrop(message);
                        continue;
                    }
                    default: {
                        IMCIntegration.log.error("Got invalid IMC type {} from {}", (Object)message.key, (Object)message.getSender());
                        continue;
                    }
                }
            }
            catch (final ClassCastException e) {
                IMCIntegration.log.error("Got invalid {} IMC from {}", (Object)message.key, (Object)message.getSender());
            }
        }
    }
    
    protected static void integrateSmeltery(final FMLInterModComms.IMCMessage message) {
        if (!message.isNBTMessage()) {
            IMCIntegration.log.error("Got invalid integrateSmeltery IMC from {}, expected NBT message", (Object)message.getSender());
            return;
        }
        final NBTTagCompound tag = message.getNBTValue();
        final String fluidName = tag.func_74779_i("fluid");
        final String ore = tag.func_74779_i("ore");
        final boolean toolforge = tag.func_74767_n("toolforge");
        final Fluid fluid = FluidRegistry.getFluid(fluidName);
        if (fluid != null && !ore.isEmpty()) {
            boolean isNew = true;
            for (final MaterialIntegration mi : TinkerRegistry.getMaterialIntegrations()) {
                if (mi.fluid != null && mi.fluid.getName().equals(fluidName)) {
                    isNew = false;
                }
            }
            if (isNew) {
                final MaterialIntegration materialIntegration = new MaterialIntegration(null, fluid, ore);
                if (toolforge) {
                    materialIntegration.toolforge();
                }
                TinkerRegistry.integrate(materialIntegration);
                materialIntegration.preInit();
                IMCIntegration.log.debug("Added integration smelting for " + ore + " from " + message.getSender());
            }
        }
        alloy(message);
    }
    
    protected static void alloy(final FMLInterModComms.IMCMessage message) {
        if (!message.isNBTMessage()) {
            IMCIntegration.log.error("Got invalid alloy IMC from {}, expected NBT message", (Object)message.getSender());
            return;
        }
        final NBTTagCompound tags = message.getNBTValue();
        if (tags.func_150297_b("alloy", 9)) {
            final NBTTagList list = tags.func_150295_c("alloy", 10);
            final List<FluidStack> fluids = Lists.newLinkedList();
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final NBTTagCompound tag = list.func_150305_b(i);
                final FluidStack fs = FluidStack.loadFluidStackFromNBT(tag);
                if (fs == null) {
                    IMCIntegration.log.error("Invalid alloy fluid in {} IMC", (Object)message.key);
                    return;
                }
                fluids.add(fs);
            }
            if (fluids.size() > 2) {
                final FluidStack output = fluids.get(0);
                FluidStack[] input = new FluidStack[fluids.size() - 1];
                input = fluids.subList(1, fluids.size()).toArray(input);
                TinkerRegistry.registerAlloy(output, input);
                IMCIntegration.log.debug("Added integration alloy: " + output.getLocalizedName());
            }
            else {
                IMCIntegration.log.error("Not enough alloy fluids in {} IMC, expected at least 3, got {}", (Object)message.key, (Object)fluids.size());
            }
        }
        else if (message.key.equals("alloy")) {
            IMCIntegration.log.error("Missing alloys for alloy IMC message from {}", (Object)message.getSender());
        }
    }
    
    protected static void blacklistMelting(final FMLInterModComms.IMCMessage message) {
        if (message.isStringMessage()) {
            TinkerSmeltery.meltingBlacklist.addAll((Collection<? extends ItemStack>)OreDictionary.getOres(message.getStringValue(), false));
            IMCIntegration.log.debug("Blacklisted oredictionary entry " + message.getStringValue() + " from melting");
        }
        else if (message.isItemStackMessage()) {
            TinkerSmeltery.meltingBlacklist.add(message.getItemStackValue());
            IMCIntegration.log.debug("Blacklisted " + message.getItemStackValue().func_77977_a() + " from melting");
        }
        else {
            IMCIntegration.log.error("Got invalid blacklistMelting IMC from {}, expected string or ItemStack message", (Object)message.getSender());
        }
    }
    
    protected static void addDryingRecipe(final FMLInterModComms.IMCMessage message) {
        if (!message.isNBTMessage()) {
            IMCIntegration.log.error("Got invalid addDryingRecipe IMC from {}, expected NBT message", (Object)message.getSender());
            return;
        }
        final NBTTagCompound tag = message.getNBTValue();
        final ItemStack output = new ItemStack(tag.func_74775_l("output"));
        final int time = tag.func_74762_e("time") * 20;
        if (!output.func_190926_b() && time > 0) {
            if (tag.func_150297_b("input", 10)) {
                final ItemStack input = new ItemStack(tag.func_74775_l("input"));
                if (!input.func_190926_b()) {
                    TinkerRegistry.registerDryingRecipe(input, output, time);
                    IMCIntegration.log.debug("Added drying rack recipe from " + input.func_77977_a() + " to " + output.func_77977_a());
                }
            }
            else {
                final String ore = tag.func_74779_i("input");
                if (!ore.isEmpty()) {
                    TinkerRegistry.registerDryingRecipe(ore, output, time);
                    IMCIntegration.log.debug("Added drying rack recipe from oredictionary " + ore + " to " + output.func_77977_a());
                }
                else {
                    IMCIntegration.log.error("Got invalid addDryingRecipe IMC from {}, missing input, must be a string or ItemStack", (Object)message.getSender());
                }
            }
        }
        else {
            IMCIntegration.log.error("Got invalid addDryingRecipe IMC from {},output must not be empty and time greater than 0", (Object)message.getSender());
        }
    }
    
    protected static void addHeadDrop(final FMLInterModComms.IMCMessage message) {
        if (!message.isNBTMessage()) {
            return;
        }
        final NBTTagCompound tag = message.getNBTValue();
        final Class<? extends Entity> clazz = EntityList.func_192839_a(tag.func_74779_i("entity"));
        final ItemStack head = new ItemStack(tag.func_74775_l("head"));
        if (clazz != null && EntityLivingBase.class.isAssignableFrom(clazz) && !head.func_190926_b()) {
            TinkerRegistry.registerHeadDrop((Class<? extends EntityLivingBase>)clazz, e -> head);
        }
        else {
            IMCIntegration.log.error("Got invalid addHeadDrop IMC from {}, head must not be empty and entity must be EntityLivingBase", (Object)message.getSender());
        }
    }
    
    static {
        log = Util.getLogger("IMC");
        IMCIntegration.earlyMessages = new LinkedList<FMLInterModComms.IMCMessage>();
    }
}
