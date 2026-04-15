// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.modules;

import javax.annotation.Nullable;
import net.minecraft.command.ICommand;
import java.util.Collections;
import net.minecraft.util.ResourceLocation;
import java.util.Set;

public interface IForestryModule
{
    default boolean isAvailable() {
        return true;
    }
    
    default boolean canBeDisabled() {
        return true;
    }
    
    default String getFailMessage() {
        return "";
    }
    
    default Set<ResourceLocation> getDependencyUids() {
        return Collections.emptySet();
    }
    
    default void setupAPI() {
    }
    
    default void disabledSetupAPI() {
    }
    
    default void registerItemsAndBlocks() {
    }
    
    default void preInit() {
    }
    
    default void registerTriggers() {
    }
    
    default void doInit() {
    }
    
    default void registerRecipes() {
    }
    
    default void addLootPoolNames(final Set<String> lootPoolNames) {
    }
    
    default void postInit() {
    }
    
    @Nullable
    default ICommand[] getConsoleCommands() {
        return null;
    }
}
