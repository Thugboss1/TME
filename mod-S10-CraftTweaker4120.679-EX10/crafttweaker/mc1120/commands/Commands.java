// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.commands;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import org.lwjgl.input.Keyboard;
import crafttweaker.mc1120.commands.dumpzscommand.TargetJson;
import crafttweaker.mc1120.commands.dumpzscommand.TargetHtml;
import crafttweaker.mc1120.commands.dumpzscommand.TargetLog;
import crafttweaker.mc1120.commands.dumpzscommand.DumpZsTarget;
import crafttweaker.socket.CrTSocketHandler;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.runtime.ScriptLoader;
import java.io.File;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTBase;
import crafttweaker.api.event.PlayerInteractEvent;
import crafttweaker.util.IEventHandler;
import crafttweaker.api.enchantments.IEnchantmentDefinition;
import net.minecraft.enchantment.Enchantment;
import crafttweaker.mc1120.brackets.BracketHandlerEnchantments;
import crafttweaker.api.world.IBiomeType;
import crafttweaker.mc1120.brackets.BracketHandlerBiomeType;
import crafttweaker.api.world.IBiome;
import crafttweaker.api.item.WeightedItemStack;
import crafttweaker.api.oredict.IOreDictEntry;
import crafttweaker.api.mods.IMod;
import com.google.gson.JsonPrimitive;
import net.minecraft.block.state.IBlockState;
import crafttweaker.api.liquid.ILiquidStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraftforge.fluids.FluidUtil;
import crafttweaker.mc1120.data.NBTConverter;
import net.minecraft.entity.Entity;
import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import crafttweaker.api.recipes.IFurnaceRecipe;
import crafttweaker.api.item.IIngredient;
import crafttweaker.mc1120.player.MCPlayer;
import net.minecraft.entity.player.EntityPlayer;
import crafttweaker.mc1120.recipes.MCRecipeBase;
import crafttweaker.api.recipes.ICraftingRecipe;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.potion.Potion;
import crafttweaker.mc1120.brackets.BracketHandlerPotion;
import crafttweaker.api.potions.IPotion;
import crafttweaker.api.entity.IEntityDefinition;
import crafttweaker.api.block.IBlockDefinition;
import java.util.List;
import crafttweaker.api.liquid.ILiquidDefinition;
import crafttweaker.CrafttweakerImplementationAPI;
import net.minecraft.util.text.ITextComponent;
import java.util.Iterator;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IItemDefinition;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.item.Item;
import java.util.Comparator;

public class Commands
{
    public static final PotionComparator POTION_COMPARATOR;
    public static final Comparator<Item> ITEM_COMPARATOR;
    
    static void registerCommands() {
        CTChatCommand.registerCommand(new CraftTweakerCommand("foods") {
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                CraftTweakerAPI.logCommand("Foods:");
                for (final IItemDefinition item : CraftTweakerAPI.game.getItems()) {
                    for (final IItemStack stack : item.getSubItems()) {
                        if (stack.isFood()) {
                            CraftTweakerAPI.logCommand("- " + stack.toCommandString() + " Heal amount: " + stack.getHealAmount() + " Saturation amount: " + stack.getSaturation());
                        }
                    }
                }
                sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("List of foods generated;", sender));
            }
            
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct foods", "/ct foods", true), SpecialMessagesChat.getNormalMessage(" §3Outputs a list of all foods in the game to the crafttweaker.log"));
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("liquids") {
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                final List<ILiquidDefinition> liquids = CraftTweakerAPI.game.getLiquids();
                liquids.sort(CrafttweakerImplementationAPI.LIQUID_COMPARATOR);
                CraftTweakerAPI.logCommand("Liquids:");
                for (final ILiquidDefinition liquid : liquids) {
                    final StringBuilder builder = new StringBuilder("<liquid:" + liquid.getName() + ">").append("\n");
                    builder.append("- Name: ").append(liquid.getName()).append("\n");
                    builder.append("- Display Name: ").append(liquid.getDisplayName()).append("\n");
                    builder.append("- Luminosity:").append(liquid.getLuminosity()).append("\n");
                    builder.append("- Density: ").append(liquid.getDensity()).append("\n");
                    builder.append("- Temperature: ").append(liquid.getTemperature()).append("\n");
                    builder.append("- Viscosity: ").append(liquid.getViscosity()).append("\n");
                    builder.append("- Gaseous: ").append(liquid.isGaseous());
                    CraftTweakerAPI.logCommand(builder.toString());
                }
                sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("List of liquids generated;", sender));
            }
            
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct liquids", "/ct liquids", true), SpecialMessagesChat.getNormalMessage(" §3Outputs a list of all liquid names in the game to the crafttweaker.log"));
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("blocks") {
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                final List<IBlockDefinition> blocks = CraftTweakerAPI.game.getBlocks();
                blocks.sort(CrafttweakerImplementationAPI.BLOCK_COMPARATOR);
                CraftTweakerAPI.logCommand("Blocks:");
                for (final IBlockDefinition block : blocks) {
                    CraftTweakerAPI.logCommand("<block:" + block.getId() + ">, " + block.getDisplayName());
                }
                sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("List of blocks generated", sender));
            }
            
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct blocks", "/ct blocks", true), SpecialMessagesChat.getNormalMessage(" §3Outputs a list of all blocks in the game to the crafttweaker log"));
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("entities") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct entities", "/ct entities", true), SpecialMessagesChat.getNormalMessage(" §3Outputs a list of all entity definitions in the game to the crafttweaker log"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                final List<IEntityDefinition> entities = CraftTweakerAPI.game.getEntities();
                entities.sort(CrafttweakerImplementationAPI.ENTITY_COMPARATOR);
                CraftTweakerAPI.logCommand("Entities:");
                for (final IEntityDefinition entity : entities) {
                    CraftTweakerAPI.logCommand(entity.getId() + " -- " + entity.getName());
                }
                sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("List of Entities generated", sender));
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("potions") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct potions", "/ct potions", true), SpecialMessagesChat.getNormalMessage(" §3Outputs a list of all potions to the crafttweaker.log"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                final List<IPotion> potions = CraftTweakerAPI.game.getPotions();
                potions.sort(Commands.POTION_COMPARATOR);
                CraftTweakerAPI.logCommand("Potions:");
                BracketHandlerPotion.getPotionNames().forEach((k, v) -> {
                    final int id = Potion.field_188414_b.func_148757_b((Object)v);
                    CraftTweakerAPI.logCommand(k + " -- color: " + v.func_76401_j() + (v.func_76398_f() ? " -- is bad effect" : " -- is good effect") + " -- PotionID: " + id);
                    return;
                });
                sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("List of Potions generated", sender));
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("recipeNames") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct recipeNames", "/ct recipeNames", true), SpecialMessagesChat.getNormalMessage(" §3A modid can be provided to filter results"), SpecialMessagesChat.getNormalMessage(" §3/ct recipeNames <modid>"), SpecialMessagesChat.getNormalMessage(" §3Lists all crafting recipe names in the game"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                CraftTweakerAPI.logCommand("Recipe names:");
                final String filter = (args.length == 0) ? "" : args[0];
                for (final Map.Entry<ResourceLocation, IRecipe> entry : ForgeRegistries.RECIPES.getEntries()) {
                    if (!filter.isEmpty() && !entry.getKey().func_110624_b().equalsIgnoreCase(filter)) {
                        continue;
                    }
                    CraftTweakerAPI.logCommand(entry.getKey().toString() + " - " + entry.getValue().func_77571_b());
                }
                sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("Recipe list generated", sender));
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("reload") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct reload", "/ct reload", true), SpecialMessagesChat.getNormalMessage(" §3Gives information as to why reloading is not possible"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                sender.func_145747_a(SpecialMessagesChat.getNormalMessage("Unfortunately reloading is not possible due to a forge change."));
                sender.func_145747_a(SpecialMessagesChat.getClickableBrowserLinkText("Please read this", "https://www.reddit.com/r/feedthebeast/comments/6oxjtd/lets_talk_crafttweaker_reload/"));
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("recipes") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct recipes", "/ct recipes", true), SpecialMessagesChat.getNormalMessage(" §3Lists all crafting recipes in the game"), SpecialMessagesChat.getClickableCommandText(" §a/ct recipes hand", "/ct recipes hand", true), SpecialMessagesChat.getNormalMessage("  §bLists all crafting recipes for the item in your hand"), SpecialMessagesChat.getNormalMessage("  §bAlso copies the recipes to clipboard"), SpecialMessagesChat.getClickableCommandText(" §a/ct recipes furnace", "/ct recipes furnace", true), SpecialMessagesChat.getNormalMessage("  §blists all furnace recipes in the game"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                if (args.length == 0) {
                    sender.func_145747_a((ITextComponent)new TextComponentString("Generating recipe list, this could take a while..."));
                    CraftTweakerAPI.logCommand("Recipes:");
                    for (final ICraftingRecipe recipe : CraftTweakerAPI.recipes.getAll()) {
                        try {
                            CraftTweakerAPI.logCommand(recipe.toCommandString());
                        }
                        catch (final Exception ex) {
                            if (recipe instanceof MCRecipeBase) {
                                final MCRecipeBase recipeBase = (MCRecipeBase)recipe;
                                final IItemStack out = recipeBase.getOutput();
                                CraftTweakerAPI.logError("Could not dump recipe for " + out, ex);
                            }
                            else {
                                CraftTweakerAPI.logError("Could not dump recipe", ex);
                            }
                        }
                    }
                    sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("Recipe list generated", sender));
                }
                else if (args[0].equals("hand") && sender.func_174793_f() instanceof EntityPlayer) {
                    final MCPlayer player = new MCPlayer((EntityPlayer)sender.func_174793_f());
                    final IItemStack item = player.getCurrentItem();
                    if (item != null) {
                        final List<ICraftingRecipe> recipes = CraftTweakerAPI.recipes.getRecipesFor(item.anyAmount());
                        if (recipes.isEmpty()) {
                            player.sendChat("No crafting recipes found for that item");
                        }
                        else {
                            final StringBuilder recipesString = new StringBuilder();
                            for (final ICraftingRecipe recipe2 : recipes) {
                                CraftTweakerAPI.logCommand(recipe2.toCommandString());
                                player.sendChat(recipe2.toCommandString());
                                recipesString.append(recipe2.toCommandString()).append("\n");
                            }
                            player.copyToClipboard(recipesString.toString());
                        }
                    }
                    else {
                        player.sendChat("No item was found");
                    }
                }
                else if (args[0].equals("furnace")) {
                    sender.func_145747_a((ITextComponent)new TextComponentString("Generating furnace list, this could take a while..."));
                    CraftTweakerAPI.logCommand("Furnace Recipes:");
                    for (final IFurnaceRecipe recipe3 : CraftTweakerAPI.furnace.getAll()) {
                        try {
                            CraftTweakerAPI.logCommand(recipe3.toCommandString());
                        }
                        catch (final Exception ex) {
                            CraftTweakerAPI.logError("Could not dump furnace recipe", ex);
                        }
                    }
                    sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("Furnace Recipe list generated", sender));
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentString("Invalid arguments for recipes command"));
                }
            }
            
            @Override
            public List<String> getSubSubCommand(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
                final String[] subCommands = { "hand", "furnace" };
                final ArrayList<String> currentPossibleCommands = new ArrayList<String>();
                for (final String cmd : subCommands) {
                    if (cmd.startsWith(args[0])) {
                        currentPossibleCommands.add(cmd);
                    }
                }
                return currentPossibleCommands;
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("inventory") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct inventory", "/ct inventory", true), SpecialMessagesChat.getNormalMessage(" §3Lists all items in your inventory"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                final Entity entity = sender.func_174793_f();
                if (entity instanceof EntityPlayer) {
                    final MCPlayer player = new MCPlayer((EntityPlayer)entity);
                    for (int i = 0; i < player.getInventorySize(); ++i) {
                        final IItemStack stack = player.getInventoryStack(i);
                        if (stack != null) {
                            CraftTweakerAPI.logCommand(stack.toString());
                        }
                    }
                    sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("Recipe list generated", sender));
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentString("This command can only be used as a Player (inGame)"));
                }
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("hand") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct hand", "/ct hand", true), SpecialMessagesChat.getNormalMessage(" §3Outputs the name of the item in your hand"), SpecialMessagesChat.getNormalMessage(" §3Also copies the name to clipboard and prints"), SpecialMessagesChat.getNormalMessage(" §3OreDict entries"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                if (sender.func_174793_f() instanceof EntityPlayer) {
                    final EntityPlayer player = (EntityPlayer)sender.func_174793_f();
                    final ItemStack heldItem = player.func_184614_ca();
                    if (!heldItem.func_190926_b()) {
                        final List<String> oreDictNames = CommandUtils.getOreDictOfItem(heldItem);
                        final int meta = heldItem.func_77960_j();
                        final String itemName = "<" + heldItem.func_77973_b().getRegistryName() + ((meta == 0) ? "" : (":" + meta)) + ">";
                        String withNBT = "";
                        if (heldItem.serializeNBT().func_74764_b("tag")) {
                            final String nbt = NBTConverter.from(heldItem.serializeNBT().func_74781_a("tag"), false).toString();
                            if (nbt.length() > 0) {
                                withNBT = ".withTag(" + nbt + ")";
                            }
                        }
                        ClipboardHelper.copyStringPlayer(player, itemName + withNBT);
                        ClipboardHelper.sendMessageWithCopy(player, "Item §2" + itemName + "§a" + withNBT, itemName + withNBT);
                        final ILiquidStack liquidStack = CraftTweakerMC.getILiquidStack(FluidUtil.getFluidContained(heldItem));
                        if (liquidStack != null) {
                            final String liquidCommandString = liquidStack.toCommandString();
                            ClipboardHelper.sendMessageWithCopy(player, "Contains Liquid §2" + liquidCommandString, liquidCommandString);
                        }
                        if (!oreDictNames.isEmpty()) {
                            sender.func_145747_a((ITextComponent)new TextComponentString("§3OreDict Entries:"));
                            for (final String oreName : oreDictNames) {
                                ClipboardHelper.sendMessageWithCopy(player, "    §e- §b" + oreName, "<ore:" + oreName + ">");
                            }
                        }
                        else {
                            sender.func_145747_a((ITextComponent)new TextComponentString("§3No OreDict Entries"));
                        }
                    }
                    else {
                        final RayTraceResult rayTraceResult = CommandUtils.getPlayerLookat(player, 100.0);
                        if (rayTraceResult != null && rayTraceResult.field_72313_a == RayTraceResult.Type.BLOCK) {
                            final BlockPos blockPos = rayTraceResult.func_178782_a();
                            final IBlockState block = server.func_130014_f_().func_180495_p(blockPos);
                            final int meta2 = block.func_177230_c().func_176201_c(block);
                            final String blockName = "<" + block.func_177230_c().getRegistryName() + ((meta2 == 0) ? "" : (":" + meta2)) + ">";
                            ClipboardHelper.copyStringPlayer(player, blockName);
                            ClipboardHelper.sendMessageWithCopy(player, "Block §2" + blockName + " §rat §9[" + blockPos.func_177958_n() + ", " + blockPos.func_177956_o() + ", " + blockPos.func_177952_p() + "]§r", blockName);
                            try {
                                final List<String> oreDictNames2 = CommandUtils.getOreDictOfItem(new ItemStack(block.func_177230_c(), 1, block.func_177230_c().func_176201_c(block)));
                                if (!oreDictNames2.isEmpty()) {
                                    sender.func_145747_a((ITextComponent)new TextComponentString("§3OreDict Entries:"));
                                    for (final String oreName2 : oreDictNames2) {
                                        ClipboardHelper.sendMessageWithCopy(player, "    §e- §b" + oreName2, "<ore:" + oreName2 + ">");
                                    }
                                }
                                else {
                                    sender.func_145747_a((ITextComponent)new TextComponentString("§3No OreDict Entries"));
                                }
                            }
                            catch (final IllegalArgumentException e) {
                                sender.func_145747_a((ITextComponent)new TextComponentString("§3No OreDict Entries"));
                            }
                        }
                        else {
                            sender.func_145747_a((ITextComponent)new TextComponentString("§4Please hold an Item in your hand or look at a Block."));
                        }
                    }
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentString("This command can only be casted by a player inGame"));
                }
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("json") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct json", "/ct json", true), SpecialMessagesChat.getNormalMessage(" §3Outputs the nbt of the item in your hand"), SpecialMessagesChat.getNormalMessage(" §3This format is in json format, different from the one used in ZenScript"), SpecialMessagesChat.getClickableCommandText(" §a/ct json escaped", "/ct json escaped", true), SpecialMessagesChat.getNormalMessage("  §bAutomatically escapes the string to use in json."));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                if (sender.func_174793_f() instanceof EntityPlayer) {
                    final EntityPlayer player = (EntityPlayer)sender.func_174793_f();
                    final ItemStack heldItem = player.func_184614_ca();
                    if (!heldItem.func_190926_b()) {
                        final int meta = heldItem.func_77960_j();
                        final String itemName = "[" + heldItem.func_77973_b().getRegistryName() + ((meta == 0) ? "" : (":" + meta)) + "]";
                        String withNBT = "";
                        if (heldItem.serializeNBT().func_74764_b("tag")) {
                            String nbt = heldItem.serializeNBT().func_74781_a("tag").toString();
                            if (args.length == 1) {
                                nbt = new JsonPrimitive(nbt).toString();
                            }
                            if (nbt.length() > 0) {
                                withNBT = " NBT: [" + nbt + "]";
                            }
                        }
                        ClipboardHelper.copyStringPlayer(player, itemName + withNBT);
                        ClipboardHelper.sendMessageWithCopy(player, "Item §2" + itemName + "§a" + withNBT, itemName + withNBT);
                    }
                    else {
                        sender.func_145747_a((ITextComponent)new TextComponentString("§4Please hold an Item in your hand."));
                    }
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentString("This command can only be casted by a player inGame"));
                }
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("mods") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct mods", "/ct mods", true), SpecialMessagesChat.getNormalMessage(" §3Outputs all active mod IDs and versions in the game"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                CraftTweakerAPI.logCommand("Mods list:");
                for (final IMod mod : CraftTweakerAPI.loadedMods) {
                    final String message = "§5" + mod.getId() + "§r - §d" + mod.getName() + "§ - " + mod.getVersion();
                    final String messageWithoutColor = mod.getId() + " - " + mod.getName() + " - " + mod.getVersion();
                    sender.func_145747_a((ITextComponent)new TextComponentString(message));
                    CraftTweakerAPI.logCommand(messageWithoutColor);
                }
                sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("List of Mods generated", sender));
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("oredict") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct oredict", "/ct oredict", true), SpecialMessagesChat.getNormalMessage(" §3Outputs all ore dictionary entries in the game to the crafttweaker log"), SpecialMessagesChat.getClickableCommandText("§a/ct oredict <name>", "/ct oredict ", false), SpecialMessagesChat.getNormalMessage("  §bOutputs all items in the given ore dictionary entry to the crafttweaker log"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                if (args.length > 0) {
                    final String entryName = args[0];
                    final IOreDictEntry entry = CraftTweakerAPI.oreDict.get(entryName);
                    if (entry.isEmpty()) {
                        sender.func_145747_a((ITextComponent)new TextComponentString("Entry doesn't exist"));
                        return;
                    }
                    CraftTweakerAPI.logCommand("Ore entries for " + entryName + ":");
                    for (final IItemStack ore : entry.getItems()) {
                        CraftTweakerAPI.logCommand("-" + ore);
                    }
                }
                else {
                    for (final IOreDictEntry entry : CraftTweakerAPI.oreDict.getEntries()) {
                        if (!entry.isEmpty()) {
                            CraftTweakerAPI.logCommand("Ore entries for <ore:" + entry.getName() + "> :");
                            for (final IItemStack ore : entry.getItems()) {
                                CraftTweakerAPI.logCommand("-" + ore);
                            }
                        }
                    }
                }
                sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("OreDict list generated", sender));
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("seeds") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct seeds", "/ct seeds", true), SpecialMessagesChat.getNormalMessage(" §3Prints all seeds registered"), SpecialMessagesChat.getNormalMessage(" §3for tall grass"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                CraftTweakerAPI.logCommand("Seeds:");
                for (final WeightedItemStack seed : CraftTweakerAPI.vanilla.getSeeds().getSeeds()) {
                    final String itemname = "<" + seed.getStack().getName() + ":" + seed.getStack().getDamage() + ">";
                    final String message = "§2" + itemname + "§r - §e" + (int)seed.getChance();
                    sender.func_145747_a(SpecialMessagesChat.getCopyMessage(message, itemname));
                    CraftTweakerAPI.logCommand("Seed: " + message);
                }
                sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("Seed list generated", sender));
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("wiki") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct wiki", "/ct wiki", true), SpecialMessagesChat.getNormalMessage(" §3Opens your browser with the wiki"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                final String url = "https://docs.blamejared.com/1.12";
                if (sender.func_174793_f() instanceof EntityPlayer) {
                    final MCPlayer player = new MCPlayer((EntityPlayer)sender.func_174793_f());
                    player.openBrowser(url);
                    sender.func_145747_a(SpecialMessagesChat.getClickableBrowserLinkText(url, url));
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentString(url));
                }
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("bugs") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct bugs", "/ct bugs", true), SpecialMessagesChat.getNormalMessage(" §3Opens your browser with the GitHub bug tracker"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                if (sender.func_174793_f() instanceof EntityPlayer) {
                    final MCPlayer player = new MCPlayer((EntityPlayer)sender.func_174793_f());
                    player.openBrowser("https://github.com/CraftTweaker/CraftTweaker/issues");
                    sender.func_145747_a(SpecialMessagesChat.getClickableBrowserLinkText("https://github.com/CraftTweaker/CraftTweaker/issues", "https://github.com/CraftTweaker/CraftTweaker/issues"));
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentString("https://github.com/CraftTweaker/CraftTweaker/issues"));
                }
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("discord") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct discord", "/ct discord", true), SpecialMessagesChat.getNormalMessage(" §3Opens your browser with a link to the Discord server"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                if (sender.func_174793_f() instanceof EntityPlayer) {
                    final MCPlayer player = new MCPlayer((EntityPlayer)sender.func_174793_f());
                    player.openBrowser("https://discord.blamejared.com/");
                    sender.func_145747_a(SpecialMessagesChat.getClickableBrowserLinkText("https://discord.blamejared.com/", "https://discord.blamejared.com/"));
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentString("https://discord.blamejared.com/"));
                }
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("docs") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct docs", "/ct docs", true), SpecialMessagesChat.getNormalMessage(" §3Opens your browser with the docs"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                if (sender.func_174793_f() instanceof EntityPlayer) {
                    final MCPlayer player = new MCPlayer((EntityPlayer)sender.func_174793_f());
                    player.openBrowser("http://docs.blamejared.com/en/");
                    sender.func_145747_a(SpecialMessagesChat.getClickableBrowserLinkText("http://docs.blamejared.com/en/", "http://docs.blamejared.com/en/"));
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentString("http://docs.blamejared.com/en/"));
                }
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("biomes") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct biomes", "/ct biomes", true), SpecialMessagesChat.getNormalMessage(" §3Lists all the biomes in the game"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                CraftTweakerAPI.logCommand("Biomes:");
                for (final IBiome biome : CraftTweakerAPI.game.getBiomes()) {
                    CraftTweakerAPI.logCommand("-" + biome.getId() + "\t" + biome.getName());
                }
                sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("Biome list generated", sender));
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("biomeTypes") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct biomeTypes", "/ct biomeTypes", true), SpecialMessagesChat.getNormalMessage(" §3Lists all the biome types in the game"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                CraftTweakerAPI.logCommand("Biome Types:");
                BracketHandlerBiomeType.biomeTypes.forEach((s, iBiomeType) -> CraftTweakerAPI.logCommand("-" + s));
                sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("Biome Types list generated", sender));
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("enchants") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct enchants", "/ct enchants", true), SpecialMessagesChat.getNormalMessage(" §3Lists all the enchants in the game."));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                CraftTweakerAPI.logCommand("Enchants:");
                BracketHandlerEnchantments.enchantments.forEach((s, iEnchant) -> {
                    final String name = ((Enchantment)iEnchant.getInternal()).func_77316_c(1);
                    CraftTweakerAPI.logCommand(String.format("-<enchantment:%s> - %s (at level 1, max level %d, treasure: %s, enchant id %d)", s, name, iEnchant.getMaxLevel(), iEnchant.isTreasureEnchantment() ? "yes" : "no", iEnchant.getID()));
                    return;
                });
                sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("Enchants list generated", sender));
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("blockinfo") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct blockinfo", "/ct blockinfo", true), SpecialMessagesChat.getNormalMessage(" §3Activates or deactivates block reader. In block info mode,"), SpecialMessagesChat.getNormalMessage(" §3right-click a block to see ID, meta and tile entity data"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                if (sender.func_174793_f() instanceof EntityPlayer) {
                    final MCPlayer player = new MCPlayer((EntityPlayer)sender.func_174793_f());
                    if (CrafttweakerImplementationAPI.blockInfoPlayers.isEmpty()) {
                        CrafttweakerImplementationAPI.blockEventHandler = CrafttweakerImplementationAPI.events.onPlayerInteract(CrafttweakerImplementationAPI.LISTEN_BLOCK_INFO);
                    }
                    if (CrafttweakerImplementationAPI.blockInfoPlayers.contains(player)) {
                        CrafttweakerImplementationAPI.blockInfoPlayers.remove(player);
                        player.sendChat("Block info mode deactivated.");
                    }
                    else {
                        CrafttweakerImplementationAPI.blockInfoPlayers.add(player);
                        player.sendChat("Block info mode activated. Right-click a block to see its data.");
                    }
                    if (CrafttweakerImplementationAPI.blockInfoPlayers.isEmpty()) {
                        CrafttweakerImplementationAPI.blockEventHandler.close();
                    }
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentString("This Command can only be performed from a Player(InGame)"));
                }
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("copy") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct copy", "/ct copy", false), SpecialMessagesChat.getNormalMessage(" §3Copies the provided string behind it"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                ClipboardHelper.copyCommandRun(sender, args);
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("nbt") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct nbt", "/ct nbt", true), SpecialMessagesChat.getNormalMessage(" §3Shows the NBT of the block you are looking at"), SpecialMessagesChat.getNormalMessage(" §3or the item you are holding"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                if (sender.func_174793_f() instanceof EntityPlayer) {
                    final EntityPlayer player = (EntityPlayer)sender.func_174793_f();
                    final ItemStack heldItem = player.func_184614_ca();
                    if (heldItem != ItemStack.field_190927_a) {
                        final String itemName = "<" + heldItem.func_77973_b().getRegistryName() + ":" + heldItem.func_77960_j() + ">";
                        String nbt = "";
                        if (heldItem.serializeNBT().func_74764_b("tag")) {
                            nbt = NBTConverter.from(heldItem.serializeNBT().func_74781_a("tag"), false).toString();
                        }
                        String withNBT = "";
                        if (nbt.length() > 0) {
                            withNBT = ".withTag(" + nbt + ")";
                        }
                        ClipboardHelper.copyStringPlayer(player, itemName + withNBT);
                        ClipboardHelper.sendMessageWithCopy(player, "Item §2" + itemName, itemName + withNBT);
                        if (nbt.length() > 0) {
                            sender.func_145747_a((ITextComponent)new TextComponentString("§3NBT-Data:"));
                            ClipboardHelper.sendMessageWithCopy(player, NBTUtils.getAppealingString(nbt), nbt);
                        }
                        else {
                            sender.func_145747_a((ITextComponent)new TextComponentString("§3No NBT Data"));
                        }
                    }
                    else {
                        final RayTraceResult rayTraceResult = CommandUtils.getPlayerLookat(player, 100.0);
                        if (rayTraceResult != null && rayTraceResult.field_72313_a == RayTraceResult.Type.BLOCK) {
                            final BlockPos blockPos = rayTraceResult.func_178782_a();
                            final IBlockState block = server.func_130014_f_().func_180495_p(blockPos);
                            ClipboardHelper.sendMessageWithCopy(player, "Block §2[" + block.func_177230_c().getRegistryName() + ":" + block.func_177230_c().func_176201_c(block) + "] §rat §9[" + blockPos.func_177958_n() + ", " + blockPos.func_177956_o() + ", " + blockPos.func_177952_p() + "]§r", block.func_177230_c().getRegistryName() + ":" + block.func_177230_c().func_176201_c(block));
                            final TileEntity te = server.func_130014_f_().func_175625_s(blockPos);
                            if (te != null) {
                                sender.func_145747_a((ITextComponent)new TextComponentString("§3NBT-Data:"));
                                final String nbt2 = NBTConverter.from((NBTBase)te.serializeNBT(), false).toString();
                                ClipboardHelper.sendMessageWithCopy(player, NBTUtils.getAppealingString(nbt2), nbt2);
                            }
                            else {
                                sender.func_145747_a((ITextComponent)new TextComponentString("§3Block is no TileEntity and has no NBT"));
                            }
                        }
                        else {
                            sender.func_145747_a((ITextComponent)new TextComponentString("§4Please hold an Item in your hand or look at a Block."));
                        }
                    }
                }
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("log") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct log", "/ct log", true), SpecialMessagesChat.getNormalMessage(" §3Sends a clickable link to open the crafttweaker.log"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                if (sender.func_174793_f() instanceof EntityPlayer) {
                    sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("", sender));
                }
                else {
                    sender.func_145747_a(SpecialMessagesChat.getNormalMessage("Command must be executed as a Player (inGame)"));
                }
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("scripts") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct scripts", "/ct scripts", true), SpecialMessagesChat.getNormalMessage(" §3Sends a clickable link to open the scripts directory"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                if (sender.func_174793_f() instanceof EntityPlayer) {
                    sender.func_145747_a(SpecialMessagesChat.getFileOpenText("Click to open the §a/scripts/ §rDirectory [§6Click here to open§r]", new File("scripts/").getAbsolutePath()));
                }
                else {
                    sender.func_145747_a(SpecialMessagesChat.getNormalMessage("Path to the scripts: " + new File("scripts/").getAbsolutePath()));
                    sender.func_145747_a(SpecialMessagesChat.getNormalMessage("Command must be executed as a Player (inGame) to be clickable"));
                }
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("syntax") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct syntax", "/ct syntax", true), SpecialMessagesChat.getNormalMessage(" §3Checks the Syntax of the scripts"), SpecialMessagesChat.getNormalMessage(" §3To see the effect you have to restart the game"), SpecialMessagesChat.getNormalMessage(" §3Will print errors of the Bracket Handler"));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                if (args.length > 0 && args[0].equals("debug")) {
                    CraftTweakerAPI.tweaker.enableDebug();
                }
                sender.func_145747_a(SpecialMessagesChat.getNormalMessage("§bBeginning load of the scripts"));
                final List<ScriptLoader> erroredLoaders = new ArrayList<ScriptLoader>();
                for (final ScriptLoader loader : CraftTweakerAPI.tweaker.getLoaders()) {
                    CraftTweakerAPI.tweaker.loadScript(true, loader);
                    if (loader.getLoaderStage() == ScriptLoader.LoaderStage.ERROR) {
                        erroredLoaders.add(loader);
                    }
                }
                if (erroredLoaders.isEmpty()) {
                    sender.func_145747_a(SpecialMessagesChat.getNormalMessage("Syntax of scripts is §acorrect§r, to see the effect §erestart the game"));
                    sender.func_145747_a(SpecialMessagesChat.getNormalMessage("Please be advised that §bbrackets (<>) §rmay have §4errored, see above."));
                    sender.func_145747_a(SpecialMessagesChat.getNormalMessage("If no errors appeared above everything was fine."));
                }
                else {
                    sender.func_145747_a(SpecialMessagesChat.getNormalMessage("These loaders failed to load correctly:"));
                    sender.func_145747_a(SpecialMessagesChat.getNormalMessage(erroredLoaders.stream().map((Function<? super Object, ?>)ScriptLoader::getMainName).collect((Collector<? super Object, ?, String>)Collectors.joining(", "))));
                    sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("§4Syntax of the scripts is incorrect!", sender));
                }
            }
            
            @Override
            public List<String> getSubSubCommand(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
                final List<String> commands = new ArrayList<String>(1);
                commands.add("debug");
                return commands;
            }
        });
        CTChatCommand.registerCommand(new CraftTweakerCommand("zslint") {
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct zslint", "/ct zslint", true), SpecialMessagesChat.getNormalMessage(" §3Starts the ZsLint socket."));
            }
            
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                sender.func_145747_a(SpecialMessagesChat.getNormalMessage("§bStarting socket."));
                CrTSocketHandler.enableSocket();
            }
        });
        CTChatCommand.registerCommand(new GiveCommand());
        CTChatCommand.registerCommand(new DumpZsCommand(new DumpZsTarget[] { new TargetLog(), new TargetHtml(), new TargetJson() }));
        CTChatCommand.registerCommand(new HelpCommand());
        CTChatCommand.registerCommand(new NamesCommand());
        CTChatCommand.registerCommand(new CraftTweakerCommand("keyNames") {
            @Override
            public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                CraftTweakerAPI.logCommand("\"KeyName\" -> keyCode");
                final Field[] fields = Keyboard.class.getFields();
                try {
                    for (final Field field : fields) {
                        if (Modifier.isStatic(field.getModifiers()) && Modifier.isPublic(field.getModifiers()) && Modifier.isFinal(field.getModifiers()) && field.getType().equals(Integer.TYPE) && field.getName().startsWith("KEY_") && !field.getName().endsWith("WIN")) {
                            final int key = field.getInt(null);
                            final String name = field.getName().substring(4);
                            CraftTweakerAPI.logCommand("\"" + name + "\" -> " + key);
                        }
                    }
                }
                catch (final Exception ex) {}
                sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("List of Key names generated", sender));
            }
            
            @Override
            protected void init() {
                this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct keyNames", "/ct keyNames", true), SpecialMessagesChat.getNormalMessage(" §3Outputs a list of all LWJGL keynames to their respective KeyCodes in the game to the crafttweaker.log"));
            }
        });
    }
    
    static {
        POTION_COMPARATOR = new PotionComparator();
        ITEM_COMPARATOR = new ItemComparator();
    }
    
    private static class ItemComparator implements Comparator<Item>, Serializable
    {
        private static final long serialVersionUID = 5425653624832997108L;
        
        @Override
        public int compare(final Item o1, final Item o2) {
            return o1.getRegistryName().toString().compareTo(o2.getRegistryName().toString());
        }
    }
    
    private static class PotionComparator implements Comparator<IPotion>, Serializable
    {
        private static final long serialVersionUID = -56375350098392167L;
        
        @Override
        public int compare(final IPotion o1, final IPotion o2) {
            return o1.name().compareTo(o2.name());
        }
    }
}
