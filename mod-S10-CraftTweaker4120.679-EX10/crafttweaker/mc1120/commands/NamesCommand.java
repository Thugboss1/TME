// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.commands;

import crafttweaker.mc1120.data.NBTConverter;
import net.minecraft.util.ResourceLocation;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.item.ItemFood;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import java.util.HashMap;
import crafttweaker.CraftTweakerAPI;
import java.util.Comparator;
import java.util.Collection;
import net.minecraft.item.Item;
import crafttweaker.mc1120.brackets.BracketHandlerItem;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.ITextComponent;
import java.util.ArrayList;

public class NamesCommand extends CraftTweakerCommand
{
    private ArrayList<String> subCommands;
    
    public NamesCommand() {
        super("names");
    }
    
    @Override
    protected void init() {
        this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct names", "/ct names", true), SpecialMessagesChat.getNormalMessage(" §3Outputs a list of all item names in the game to the CraftTweaker log"), SpecialMessagesChat.getClickableCommandText(" §a/ct names display unloc maxstack maxuse maxdamage rarity repaircost damageable repairable creativetabs enchantability burntime", "/ct names display unloc maxstack maxuse maxdamage rarity repaircost damageable repairable creativetabs", true), SpecialMessagesChat.getNormalMessage("  §bAdds all possible information to the output."));
        this.subCommands = new ArrayList<String>(2);
        for (final NameCommandParams para : NameCommandParams.values()) {
            if (para != NameCommandParams.REGISTRY_NAME) {
                this.subCommands.add(para.getCommandEquivalent());
            }
        }
    }
    
    @Override
    public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        final List<NameCommandParams> paramList = new ArrayList<NameCommandParams>();
        paramList.add(NameCommandParams.REGISTRY_NAME);
        for (final String arg : args) {
            for (final NameCommandParams para : NameCommandParams.values()) {
                if (para.getCommandEquivalent().equals(arg)) {
                    paramList.add(para);
                    break;
                }
            }
        }
        final List<Item> items = new ArrayList<Item>(BracketHandlerItem.getItemNames().values());
        items.sort(Commands.ITEM_COMPARATOR);
        CraftTweakerAPI.logCommand("List of all registered Items:");
        final StringBuilder syntaxStringBuilder = new StringBuilder();
        final HashMap<NameCommandParams, Integer> timesUsed = new HashMap<NameCommandParams, Integer>();
        for (final NameCommandParams param : paramList) {
            if (param == NameCommandParams.REGISTRY_NAME) {
                syntaxStringBuilder.append("\"").append(param.toString()).append("\"");
            }
            else {
                syntaxStringBuilder.append(",\"").append(param.toString());
                if (!timesUsed.containsKey(param)) {
                    timesUsed.put(param, 1);
                }
                else {
                    final int t = timesUsed.get(param) + 1;
                    timesUsed.replace(param, t);
                    syntaxStringBuilder.append(t);
                }
                syntaxStringBuilder.append("\"");
            }
        }
        CraftTweakerAPI.logCommand(syntaxStringBuilder.toString());
        int totalAmount = 0;
        for (final Item item : items) {
            if (item != null) {
                final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                item.func_150895_a(CreativeTabs.field_78027_g, (NonNullList)list);
                if (!list.isEmpty()) {
                    for (final ItemStack stack : list) {
                        CraftTweakerAPI.logCommand(this.createOutputForItem(stack, paramList));
                        ++totalAmount;
                    }
                }
                else {
                    final ItemStack stack2 = new ItemStack(item, 1, 0);
                    CraftTweakerAPI.logCommand(this.createOutputForItem(stack2, paramList));
                }
            }
        }
        CraftTweakerAPI.logCommand("A total of " + items.size() + " unique Items registered by CraftTweaker.");
        CraftTweakerAPI.logCommand("A total of " + totalAmount + " effective Items registered by CraftTweaker.");
        sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("List generated", sender));
    }
    
    @Override
    public List<String> getSubSubCommand(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        final List<String> currentPossibleCommands = new ArrayList<String>();
        if (args.length <= 0) {
            return new ArrayList<String>(this.subCommands);
        }
        for (final String cmd : this.subCommands) {
            if (cmd.startsWith(args[args.length - 1])) {
                currentPossibleCommands.add(cmd);
            }
        }
        return currentPossibleCommands;
    }
    
    public static String prepareForCSV(final String string) {
        return string.replace("\"", "\"\"");
    }
    
    protected String createOutputForItem(final ItemStack stack, final List<NameCommandParams> paramList) {
        final StringBuilder sb = new StringBuilder();
        for (final NameCommandParams type : paramList) {
            if (type == NameCommandParams.REGISTRY_NAME) {
                sb.append("\"");
            }
            else {
                sb.append(",\"");
            }
            sb.append(prepareForCSV(type.getInformation(stack)));
            sb.append("\"");
        }
        return sb.toString();
    }
    
    private enum NameCommandParams
    {
        REGISTRY_NAME("23498z9384z9283z49", stack -> {
            final StringBuilder sb = new StringBuilder();
            sb.append("<");
            String s;
            if (stack.func_77973_b().getRegistryName() != null) {
                s = stack.func_77973_b().getRegistryName().toString();
            }
            else {
                s = "[NO REGISTRY NAME] {" + stack.func_77973_b().getClass().toString() + "}";
            }
            final StringBuilder sb2;
            sb2.append(s);
            String string;
            if (stack.func_77960_j() == 0) {
                string = "";
            }
            else {
                string = ":" + stack.func_77960_j();
            }
            final StringBuilder sb3;
            sb3.append(string).append(">");
            if (stack.serializeNBT().func_74764_b("tag")) {
                final String nbt = NBTConverter.from(stack.serializeNBT().func_74781_a("tag"), false).toString();
                if (nbt.length() > 0) {
                    sb.append(".withTag(").append(nbt).append(")");
                }
            }
            return sb.toString();
        }), 
        DISPLAY_NAME("display", ItemStack::func_82833_r), 
        MOD_ID("modid", stack -> {
            final ResourceLocation resLoc = stack.func_77973_b().getRegistryName();
            String s2;
            if (resLoc != null) {
                s2 = stack.func_77973_b().getRegistryName().func_110624_b();
            }
            else {
                s2 = "[NO REGISTRY NAME] {" + stack.func_77973_b().getClass().toString() + "}";
            }
            return s2;
        }), 
        UNLOCALIZED("unloc", ItemStack::func_77977_a), 
        MAX_STACK_SIZE("maxstack", stack -> Integer.toString(stack.func_77976_d())), 
        MAX_ITEM_USE_DURATION("maxuse", stack -> Integer.toString(stack.func_77988_m())), 
        MAX_ITEM_DAMAGE("maxdamage", stack -> Integer.toString(stack.func_77958_k())), 
        RARITY("rarity", stack -> stack.func_77973_b().getForgeRarity(stack).getName()), 
        REPAIR_COST("repaircost", stack -> Integer.toString(stack.func_82838_A())), 
        DAMAGEABLE("damageable", stack -> Boolean.toString(stack.func_77973_b().func_77645_m())), 
        REPAIRABLE("repairable", stack -> Boolean.toString(stack.func_77973_b().isRepairable())), 
        CREATIVE_TABS("creativetabs", stack -> {
            final StringBuilder tabString = new StringBuilder();
            tabString.append("[");
            stack.func_77973_b().getCreativeTabs();
            final CreativeTabs[] array;
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final CreativeTabs creativeTabs = array[i];
                if (tabString.length() != 1) {
                    tabString.append(", ");
                }
                if (creativeTabs != null) {
                    tabString.append(creativeTabs.func_78013_b());
                }
            }
            tabString.append("]");
            return tabString.toString();
        }), 
        ENCHANTABILITY("enchantability", stack -> Integer.toString(stack.func_77973_b().getItemEnchantability(stack))), 
        BURN_TIME("burntime", stack -> Integer.toString(TileEntityFurnace.func_145952_a(stack))), 
        FOOD_VALUE("foodvalue", stack -> Integer.toString((stack.func_77973_b() instanceof ItemFood) ? ((ItemFood)stack.func_77973_b()).func_150905_g(stack) : -1)), 
        SATURATION_VALUE("saturationvalue", stack -> Float.toString((stack.func_77973_b() instanceof ItemFood) ? ((ItemFood)stack.func_77973_b()).func_150906_h(stack) : -1.0f));
        
        private String commandEquivalent;
        private Function<ItemStack, String> informationProducer;
        
        private NameCommandParams(final String commandEquivalent, final Function<ItemStack, String> informationProducer) {
            this.commandEquivalent = commandEquivalent;
            this.informationProducer = informationProducer;
        }
        
        public String getCommandEquivalent() {
            return this.commandEquivalent;
        }
        
        public String getInformation(final ItemStack stack) {
            return this.informationProducer.apply(stack);
        }
    }
}
