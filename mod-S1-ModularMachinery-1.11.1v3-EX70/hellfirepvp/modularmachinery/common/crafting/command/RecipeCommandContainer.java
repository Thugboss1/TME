// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.command;

import net.minecraft.command.ICommandSender;
import java.util.ArrayList;
import java.util.List;

public class RecipeCommandContainer
{
    private final List<RecipeRunnableCommand> startCommands;
    private final List<RecipeRunnableCommand> processingCommands;
    private final List<RecipeRunnableCommand> finishCommands;
    
    public RecipeCommandContainer() {
        this.startCommands = new ArrayList<RecipeRunnableCommand>();
        this.processingCommands = new ArrayList<RecipeRunnableCommand>();
        this.finishCommands = new ArrayList<RecipeRunnableCommand>();
    }
    
    public void addStartCommand(final RecipeRunnableCommand command) {
        this.startCommands.add(command);
    }
    
    public void addProcessingCommand(final RecipeRunnableCommand command) {
        this.processingCommands.add(command);
    }
    
    public void addFinishCommand(final RecipeRunnableCommand command) {
        this.finishCommands.add(command);
    }
    
    public void runStartCommands(final ICommandSender sender) {
        this.startCommands.forEach(cmd -> cmd.run(sender, 0));
    }
    
    public void runTickCommands(final ICommandSender sender, final int craftTick) {
        this.processingCommands.forEach(cmd -> cmd.run(sender, craftTick));
    }
    
    public void runFinishCommands(final ICommandSender sender) {
        this.finishCommands.forEach(cmd -> cmd.run(sender, 0));
    }
}
