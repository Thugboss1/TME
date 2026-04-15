// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.command;

import com.google.common.collect.Multimap;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import java.util.Map;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.UUID;
import cofh.core.util.oredict.OreDictionaryArbiter;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.LinkedList;
import net.minecraft.item.EnumAction;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.event.HoverEvent;
import net.minecraft.util.text.translation.I18n;
import java.util.Collection;
import java.util.List;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.TextComponentString;
import java.util.ArrayList;
import net.minecraft.util.EnumHand;
import cofh.core.util.RegistrySocial;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandBase;
import net.minecraft.command.WrongUsageException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.item.ItemStack;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import cofh.CoFHCore;
import java.util.HashMap;

public class CommandHand implements ISubCommand
{
    public static final CommandHand INSTANCE;
    public static int permissionLevel;
    private static HashMap<String, InfoType> infoMap;
    
    public static void config() {
        final String category = "Command." + CommandHand.INSTANCE.getCommandName();
        final String comment = "Adjust this value to change the default permission level for the " + CommandHand.INSTANCE.getCommandName() + " command.";
        CommandHand.permissionLevel = CoFHCore.CONFIG_CORE.getConfiguration().getInt("PermissionLevel", category, CommandHand.permissionLevel, -1, 4, comment);
    }
    
    @Override
    public String getCommandName() {
        return "hand";
    }
    
    @Override
    public int getPermissionLevel() {
        return CommandHand.permissionLevel;
    }
    
    @Override
    public void handleCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final int l = args.length;
        int i = 0;
        EntityPlayerMP player = null;
        ItemStack itemstack = ItemStack.field_190927_a;
        switch (l) {
            case 0: {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command.syntaxError", new Object[0]));
                throw new WrongUsageException("chat.cofh.command." + this.getCommandName() + ".syntax", new Object[0]);
            }
            default: {
                try {
                    player = CommandBase.func_184888_a(server, sender, args[++i]);
                }
                catch (final CommandException t) {
                    if (!CommandHand.infoMap.containsKey(args[i])) {
                        throw t;
                    }
                    --i;
                }
                if (player != null && player != sender && !CommandHandler.canUseCommand(sender, 1, this.getCommandName()) && !RegistrySocial.playerHasAccess(sender.func_70005_c_(), player.func_146103_bH())) {
                    throw new CommandException("commands.generic.permission", new Object[0]);
                }
            }
            case 1: {
                if (player == null) {
                    player = CommandBase.func_71521_c(sender);
                }
                itemstack = player.func_184586_b(EnumHand.MAIN_HAND);
                if (itemstack.func_190926_b()) {
                    player.func_184586_b(EnumHand.OFF_HAND);
                }
                if (itemstack.func_190926_b()) {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.enchant.noItem", new Object[0]));
                    return;
                }
                final ArrayList<InfoType> list = new ArrayList<InfoType>();
                if (++i == l) {
                    list.add(InfoType.Name);
                }
                else {
                    while (i < l) {
                        final InfoType type = CommandHand.infoMap.get(args[i].toLowerCase());
                        if (type == null) {
                            sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command.syntaxError", new Object[0]));
                            throw new WrongUsageException("chat.cofh.command." + this.getCommandName() + ".syntax", new Object[0]);
                        }
                        list.add(type);
                        ++i;
                    }
                }
                for (final InfoType type2 : list) {
                    final ITextComponent[] data = type2.getData(itemstack);
                    final ITextComponent msg = (ITextComponent)new TextComponentString(type2.name() + ": ");
                    if (data.length >= 1 && data[0] != null) {
                        msg.func_150257_a(data[0]);
                    }
                    sender.func_145747_a(msg);
                    for (i = 1; i < data.length; ++i) {
                        sender.func_145747_a(data[i]);
                    }
                }
            }
        }
    }
    
    @Override
    public List<String> addTabCompletionOptions(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length == 2) {
            return CommandBase.func_71530_a(args, server.func_71213_z());
        }
        return CommandBase.func_175762_a(args, (Collection)CommandHand.infoMap.keySet());
    }
    
    static {
        INSTANCE = new CommandHand();
        CommandHand.permissionLevel = 0;
        CommandHand.infoMap = new HashMap<String, InfoType>();
        InfoType.values();
    }
    
    private enum InfoType
    {
        Name(new String[] { "generic" }) {
            @Override
            public ITextComponent processStack(final ItemStack stack) {
                final ITextComponent component = (ITextComponent)new TextComponentString("");
                component.func_150257_a(stack.func_151000_E());
                if (stack.func_82837_s()) {
                    String s = stack.func_77973_b().func_77667_c(stack);
                    if (!I18n.func_94522_b(s)) {
                        s += ".name";
                    }
                    final ITextComponent component2 = (ITextComponent)new TextComponentTranslation(s, new Object[0]);
                    component2.func_150256_b().func_150209_a(new HoverEvent(HoverEvent.Action.SHOW_TEXT, (ITextComponent)new TextComponentString(s)));
                    component.func_150258_a(" (").func_150257_a(component2).func_150258_a(")");
                }
                return component;
            }
        }, 
        Id {
            @Override
            public ITextComponent processStack(final ItemStack stack) {
                return (ITextComponent)new TextComponentString(((ResourceLocation)Item.field_150901_e.func_177774_c((Object)stack.func_77973_b())).toString());
            }
        }, 
        Size(new String[] { "amount", "count" }) {
            @Override
            public ITextComponent processStack(final ItemStack stack) {
                return (ITextComponent)new TextComponentString(String.valueOf(stack.func_190916_E()));
            }
        }, 
        Metadata(new String[] { "damage", "alt" }) {
            @Override
            public ITextComponent processStack(final ItemStack stack) {
                return (ITextComponent)new TextComponentString(String.valueOf(ItemHelper.getItemDamage(stack)));
            }
        }, 
        toString(new String[] { "string", "text" }) {
            @Override
            public ITextComponent processStack(final ItemStack stack) {
                return (ITextComponent)new TextComponentString(stack.toString());
            }
        }, 
        Action(new String[] { "use" }) {
            @Override
            public ITextComponent processStack(final ItemStack stack) {
                final EnumAction action = stack.func_77975_n();
                final ITextComponent component = (ITextComponent)new TextComponentString(action.name());
                if (action != EnumAction.NONE) {
                    component.func_150258_a(" | Duration: " + stack.func_77988_m());
                }
                return component;
            }
        }, 
        Lore(new String[] { "flavorText" }) {
            @Override
            public ITextComponent[] getData(final ItemStack stack) {
                final LinkedList<ITextComponent> ret = new LinkedList<ITextComponent>();
                ret.add(null);
                if (stack.func_77942_o() && stack.func_77978_p().func_150297_b("display", 10)) {
                    final NBTTagCompound nbttagcompound = stack.func_77978_p().func_74775_l("display");
                    if (nbttagcompound.func_150299_b("Lore") == 9) {
                        final NBTTagList nbttaglist1 = nbttagcompound.func_150295_c("Lore", 8);
                        if (nbttaglist1.func_74745_c() > 0) {
                            for (int j = 0; j < nbttaglist1.func_74745_c(); ++j) {
                                ret.add((ITextComponent)new TextComponentString("§5      §o" + nbttaglist1.func_150307_f(j)));
                            }
                        }
                    }
                }
                else {
                    ret.set(0, (ITextComponent)new TextComponentString("none"));
                }
                return ret.toArray(new ITextComponent[ret.size()]);
            }
        }, 
        Enchants(new String[] { "enchant", "ench" }) {
            @Override
            public ITextComponent[] getData(final ItemStack stack) {
                final NBTTagList nbttaglist = stack.func_77986_q();
                final LinkedList<ITextComponent> ret = new LinkedList<ITextComponent>();
                ret.add(null);
                if (nbttaglist != null && nbttaglist.func_74745_c() > 0) {
                    for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
                        final short short1 = nbttaglist.func_150305_b(i).func_74765_d("id");
                        final short short2 = nbttaglist.func_150305_b(i).func_74765_d("lvl");
                        if (Enchantment.func_185262_c((int)short1) != null) {
                            ret.add((ITextComponent)new TextComponentString("§3     " + I18n.func_74838_a(Enchantment.func_185262_c((int)short1).func_77320_a()) + " " + StringHelper.toNumerals(short2)));
                        }
                        else {
                            ret.add((ITextComponent)new TextComponentString("§4     " + String.format("Invalid{id=%s,lvl=%s}", short1, short2)));
                        }
                    }
                }
                else {
                    ret.set(0, (ITextComponent)new TextComponentString("none"));
                }
                return ret.toArray(new ITextComponent[ret.size()]);
            }
        }, 
        NBT(new String[] { "tag", "stackTag", "compoundTag" }) {
            @Override
            public ITextComponent processStack(final ItemStack stack) {
                return (ITextComponent)new TextComponentString((stack.func_77978_p() != null) ? stack.func_77978_p().toString() : null);
            }
        }, 
        OreDict(new String[] { "oreNames", "oreName", "ores", "ore" }) {
            @Override
            public ITextComponent processStack(final ItemStack stack) {
                final ArrayList<String> ores = OreDictionaryArbiter.getAllOreNames(stack);
                final int size = ores.isEmpty() ? 0 : ores.size();
                final String arr = StringHelper.toString(ores, "[null]");
                return (ITextComponent)new TextComponentString(size + "> " + arr.substring(1, arr.length() - 1));
            }
        }, 
        Modifiers {
            protected final UUID field_111210_e;
            
            {
                this.field_111210_e = UUID.fromString("CB3F55D3-645C-4F38-A497-9C13A33DB5CF");
            }
            
            @Override
            public ITextComponent[] getData(final ItemStack stack) {
                final LinkedList<ITextComponent> ret = new LinkedList<ITextComponent>();
                ret.add(null);
                final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)stack.func_111283_C(EntityEquipmentSlot.HEAD);
                if (!multimap.isEmpty()) {
                    for (final Map.Entry<String, AttributeModifier> entry : multimap.entries()) {
                        final AttributeModifier attributemodifier = entry.getValue();
                        double d0 = attributemodifier.func_111164_d();
                        if (this.field_111210_e.equals(attributemodifier.func_111167_a())) {
                            d0 += EnchantmentHelper.func_152377_a(stack, EnumCreatureAttribute.UNDEFINED);
                        }
                        double d2;
                        if (attributemodifier.func_111169_c() != 1 && attributemodifier.func_111169_c() != 2) {
                            d2 = d0;
                        }
                        else {
                            d2 = d0 * 100.0;
                        }
                        if (d0 > 0.0) {
                            ret.add((ITextComponent)new TextComponentString("     §9" + I18n.func_74837_a("attribute.modifier.plus." + attributemodifier.func_111169_c(), new Object[] { ItemStack.field_111284_a.format(d2), I18n.func_74838_a("attribute.name." + entry.getKey()) })));
                        }
                        else {
                            if (d0 >= 0.0) {
                                continue;
                            }
                            d2 = -d2;
                            ret.add((ITextComponent)new TextComponentString("     §c" + I18n.func_74837_a("attribute.modifier.take." + attributemodifier.func_111169_c(), new Object[] { ItemStack.field_111284_a.format(d2), I18n.func_74838_a("attribute.name." + entry.getKey()) })));
                        }
                    }
                }
                else {
                    ret.set(0, (ITextComponent)new TextComponentString("none"));
                }
                return ret.toArray(new ITextComponent[ret.size()]);
            }
        };
        
        private InfoType() {
            CommandHand.infoMap.put(this.name().toLowerCase(), this);
        }
        
        private InfoType(final String[] alts) {
            this();
            for (final String alt : alts) {
                CommandHand.infoMap.put(alt.toLowerCase(), this);
            }
        }
        
        public ITextComponent processStack(final ItemStack stack) {
            return null;
        }
        
        public ITextComponent[] getData(final ItemStack stack) {
            return new ITextComponent[] { this.processStack(stack) };
        }
    }
}
