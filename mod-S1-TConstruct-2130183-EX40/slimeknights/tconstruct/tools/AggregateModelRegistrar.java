// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools;

import slimeknights.tconstruct.tools.modifiers.ModExtraTraitDisplay;
import slimeknights.tconstruct.tools.modifiers.ModFortifyDisplay;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.common.ModelRegisterUtil;
import slimeknights.tconstruct.common.ClientProxy;
import slimeknights.tconstruct.library.Util;
import slimeknights.tconstruct.library.tools.Pattern;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import slimeknights.tconstruct.library.tools.ToolCore;
import slimeknights.tconstruct.library.TinkerRegistry;
import com.google.common.eventbus.Subscribe;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import slimeknights.tconstruct.library.tools.ToolPart;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.SidedProxy;
import slimeknights.tconstruct.common.CommonProxy;
import org.apache.logging.log4j.Logger;
import slimeknights.mantle.pulsar.pulse.Pulse;

@Pulse(id = "TinkerModelRegister", description = "Registers tool models and co", pulsesRequired = "TinkerTools", forced = true)
public class AggregateModelRegistrar extends AbstractToolPulse
{
    public static final String PulseId = "TinkerModelRegister";
    static final Logger log;
    @SidedProxy(clientSide = "slimeknights.tconstruct.tools.AggregateModelRegistrar$AggregateClientProxy", serverSide = "slimeknights.tconstruct.common.CommonProxy")
    public static CommonProxy proxy;
    
    @SubscribeEvent
    @Override
    public void registerItems(final RegistryEvent.Register<Item> event) {
        for (final Pair<Item, ToolPart> toolPartPattern : AggregateModelRegistrar.toolPartPatterns) {
            this.registerStencil((Item)toolPartPattern.getLeft(), (ToolPart)toolPartPattern.getRight());
        }
    }
    
    @SubscribeEvent
    public void registerModels(final ModelRegistryEvent event) {
        AggregateModelRegistrar.proxy.registerModels();
    }
    
    @Subscribe
    public void preInit(final FMLPreInitializationEvent event) {
        AggregateModelRegistrar.proxy.preInit();
    }
    
    private void registerStencil(final Item pattern, final ToolPart toolPart) {
        for (final ToolCore toolCore : TinkerRegistry.getTools()) {
            for (final PartMaterialType partMaterialType : toolCore.getRequiredComponents()) {
                if (partMaterialType.getPossibleParts().contains(toolPart)) {
                    final ItemStack stencil = new ItemStack(pattern);
                    Pattern.setTagForPart(stencil, toolPart);
                    TinkerRegistry.registerStencilTableCrafting(stencil);
                }
            }
        }
    }
    
    static {
        log = Util.getLogger("TinkerModelRegister");
    }
    
    public static class AggregateClientProxy extends ClientProxy
    {
        @Override
        public void registerModels() {
            super.registerModels();
            for (final ToolPart part : AbstractToolPulse.toolparts) {
                ModelRegisterUtil.registerPartModel(part);
            }
            for (final ToolCore tool : AbstractToolPulse.tools) {
                ModelRegisterUtil.registerToolModel(tool);
            }
            this.registerModifierModels();
        }
        
        private void registerModifierModels() {
            for (final IModifier modifier : AbstractToolPulse.modifiers) {
                if (modifier != TinkerModifiers.modCreative && modifier != TinkerModifiers.modHarvestWidth) {
                    if (modifier == TinkerModifiers.modHarvestHeight) {
                        continue;
                    }
                    ModelRegisterUtil.registerModifierModel(modifier, Util.getModifierResource(modifier.getIdentifier()));
                }
            }
            ModelRegisterUtil.registerModifierModel(new ModFortifyDisplay(), Util.getResource("models/item/modifiers/fortify"));
            new ModExtraTraitDisplay();
        }
    }
}
