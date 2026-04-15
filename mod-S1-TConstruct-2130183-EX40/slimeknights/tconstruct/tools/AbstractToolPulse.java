// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools;

import com.google.common.collect.Lists;
import slimeknights.tconstruct.library.tools.IPattern;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.item.Item;
import org.apache.commons.lang3.tuple.Pair;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.tools.ToolPart;
import slimeknights.tconstruct.library.tools.ToolCore;
import java.util.List;
import slimeknights.tconstruct.common.TinkerPulse;

public abstract class AbstractToolPulse extends TinkerPulse
{
    static List<ToolCore> tools;
    static List<ToolPart> toolparts;
    static List<IModifier> modifiers;
    static List<Pair<Item, ToolPart>> toolPartPatterns;
    
    public void registerItems(final RegistryEvent.Register<Item> event) {
        final IForgeRegistry<Item> registry = (IForgeRegistry<Item>)event.getRegistry();
        this.registerToolParts(registry);
        this.registerTools(registry);
    }
    
    protected void registerToolParts(final IForgeRegistry<Item> registry) {
    }
    
    protected void registerTools(final IForgeRegistry<Item> registry) {
    }
    
    public void init(final FMLInitializationEvent event) {
        this.registerToolBuilding();
    }
    
    protected void registerToolBuilding() {
    }
    
    public void postInit(final FMLPostInitializationEvent event) {
        this.registerEventHandlers();
    }
    
    protected void registerEventHandlers() {
    }
    
    protected static <T extends ToolCore> T registerTool(final IForgeRegistry<Item> registry, final T item, final String unlocName) {
        AbstractToolPulse.tools.add(item);
        return TinkerPulse.registerItem(registry, item, unlocName);
    }
    
    protected ToolPart registerToolPart(final IForgeRegistry<Item> registry, final ToolPart part, final String name) {
        return this.registerToolPart(registry, part, name, TinkerTools.pattern);
    }
    
    protected <T extends Item & IPattern> ToolPart registerToolPart(final IForgeRegistry<Item> registry, final ToolPart part, final String name, final T pattern) {
        final ToolPart ret = TinkerPulse.registerItem(registry, part, name);
        if (pattern != null) {
            AbstractToolPulse.toolPartPatterns.add((Pair<Item, ToolPart>)Pair.of((Object)pattern, (Object)ret));
        }
        AbstractToolPulse.toolparts.add(ret);
        return ret;
    }
    
    protected <T extends IModifier> T registerModifier(final T modifier) {
        AbstractToolPulse.modifiers.add(modifier);
        return modifier;
    }
    
    static {
        AbstractToolPulse.tools = Lists.newLinkedList();
        AbstractToolPulse.toolparts = Lists.newLinkedList();
        AbstractToolPulse.modifiers = Lists.newLinkedList();
        AbstractToolPulse.toolPartPatterns = Lists.newLinkedList();
    }
}
