// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.commands.dumpzscommand;

import stanhebben.zenscript.TypeExpansion;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.type.ZenTypeNative;
import stanhebben.zenscript.symbols.SymbolType;
import org.apache.commons.lang3.StringUtils;
import stanhebben.zenscript.symbols.SymbolPackage;
import java.util.Iterator;
import crafttweaker.mc1120.commands.SpecialMessagesChat;
import stanhebben.zenscript.symbols.IZenSymbol;
import java.util.function.BiConsumer;
import crafttweaker.zenscript.IBracketHandler;
import stanhebben.zenscript.util.Pair;
import crafttweaker.zenscript.GlobalRegistry;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;

public class TargetLog extends DumpZsTarget
{
    public TargetLog() {
        super("log");
    }
    
    @Override
    public String getDescription() {
        return "Dumps to the log";
    }
    
    @Override
    public void execute(final ICommandSender sender, final MinecraftServer Server) {
        CraftTweakerAPI.logCommand("\nBracket Handlers:");
        for (final Pair<Integer, IBracketHandler> pair : GlobalRegistry.getPrioritizedBracketHandlers()) {
            CraftTweakerAPI.logCommand(pair.getValue().getClass().getName() + ", priority: " + pair.getKey());
        }
        CraftTweakerAPI.logCommand("\nTypes:");
        GlobalRegistry.getTypes().getTypeMap().forEach((aClass, zenType) -> CraftTweakerAPI.logCommand(aClass.getName() + ": " + zenType.getName()));
        CraftTweakerAPI.logCommand("\nGlobals:");
        GlobalRegistry.getGlobals().forEach((s, iZenSymbol) -> CraftTweakerAPI.logCommand(s + ": " + iZenSymbol.toString()));
        CraftTweakerAPI.logCommand("\nExpansions:");
        GlobalRegistry.getExpansions().forEach((s, typeExpansion) -> CraftTweakerAPI.logCommand(s + ": " + typeExpansion.toString()));
        CraftTweakerAPI.logCommand("\nRoot (Symbol Package):");
        GlobalRegistry.getRoot().getPackages().forEach(this::printZenSymbol);
        sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("Dumped content of the GlobalRegistry", sender));
    }
    
    private void printZenSymbol(final String s, final IZenSymbol zenSymbol) {
        if (zenSymbol instanceof SymbolPackage) {
            this.printZenSymbolHelper(zenSymbol, 0);
        }
        else {
            CraftTweakerAPI.logCommand(s + ": " + zenSymbol.toString());
        }
    }
    
    private void printZenSymbolHelper(final IZenSymbol zenSymbol, final int depth) {
        final int finalDepth = depth + 1;
        if (zenSymbol instanceof SymbolPackage) {
            final SymbolPackage symbolPackage = (SymbolPackage)zenSymbol;
            symbolPackage.getPackages().forEach((s1, symbol) -> {
                CraftTweakerAPI.logCommand(StringUtils.repeat("\t", finalDepth) + s1 + ": " + symbol.toString());
                this.printZenSymbolHelper(symbol, finalDepth);
            });
        }
        else if (zenSymbol instanceof SymbolType || zenSymbol instanceof ZenTypeNative) {
            ZenTypeNative typeNative = null;
            if (zenSymbol instanceof SymbolType) {
                final ZenType type = ((SymbolType)zenSymbol).getType();
                if (type instanceof ZenTypeNative) {
                    typeNative = (ZenTypeNative)type;
                }
            }
            else {
                typeNative = (ZenTypeNative)zenSymbol;
            }
            if (typeNative != null) {
                for (final String s : typeNative.dumpTypeInfo()) {
                    CraftTweakerAPI.logCommand(StringUtils.repeat("\t", finalDepth) + s);
                }
            }
        }
    }
}
