// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.debug;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.command.CommandException;
import net.minecraft.command.WrongUsageException;
import java.util.Iterator;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.TinkerRegistry;
import com.google.common.collect.Lists;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import javax.annotation.Nonnull;
import net.minecraft.command.CommandBase;

public class LocalizationCheckCommand extends CommandBase
{
    public int func_82362_a() {
        return 0;
    }
    
    @Nonnull
    public String func_71517_b() {
        return "checkLocalizationStrings";
    }
    
    @Nonnull
    public String func_71518_a(@Nonnull final ICommandSender sender) {
        return "/" + this.func_71517_b() + " [Material-Identifier]";
    }
    
    @Nonnull
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos pos) {
        if (args.length != 1) {
            return super.func_184883_a(server, sender, args, pos);
        }
        final List<String> completions = Lists.newLinkedList();
        final String matName = args[0].toLowerCase();
        for (final Material mat : TinkerRegistry.getAllMaterials()) {
            if (mat.identifier.toLowerCase().startsWith(matName)) {
                completions.add(mat.identifier);
            }
        }
        return completions;
    }
    
    public void func_184881_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender sender, @Nonnull final String[] args) throws CommandException {
        if (args.length > 1) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        if (args.length > 0) {
            final Material mat = TinkerRegistry.getMaterial(args[0]);
            if (mat == Material.UNKNOWN) {
                throw new CommandException("Unknown material: " + args[0], new Object[0]);
            }
            this.scanMaterial(mat, sender);
        }
        else {
            for (final Material mat2 : TinkerRegistry.getAllMaterials()) {
                this.scanMaterial(mat2, sender);
            }
        }
    }
    
    private void scanMaterial(final Material material, final ICommandSender sender) {
        this.checkStr(String.format("material.%s.name", material.identifier), sender);
    }
    
    private void checkStr(final String str, final ICommandSender sender) {
        if (!I18n.func_94522_b(str)) {
            sender.func_145747_a((ITextComponent)new TextComponentString("Missing localization for name: " + str));
        }
    }
}
