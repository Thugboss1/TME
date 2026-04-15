// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.command;

import java.util.Collections;
import net.minecraft.command.CommandBase;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.properties.IProperty;
import java.util.LinkedHashMap;
import net.minecraft.block.Block;
import net.minecraft.init.Items;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.potion.PotionType;
import net.minecraft.init.PotionTypes;
import net.minecraft.potion.PotionUtils;
import net.minecraft.enchantment.Enchantment;
import java.util.Map;
import net.minecraft.enchantment.EnchantmentHelper;
import java.util.ArrayList;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.command.CommandException;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import com.google.gson.Gson;
import java.util.List;
import net.minecraft.command.ICommand;

public class BNBCommand implements ICommand
{
    private static final List<String> aliases;
    Gson gson;
    
    public BNBCommand() {
        this.gson = new Gson();
    }
    
    public String func_71517_b() {
        return "bnb";
    }
    
    public List<String> func_71514_a() {
        return BNBCommand.aliases;
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "bnbgaminglib.cmd.item.usage";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (sender instanceof EntityPlayer) {
            if (args.length > 0) {
                if ("hand".equalsIgnoreCase(args[0])) {
                    final EntityPlayer player = (EntityPlayer)sender;
                    final ItemStack stack = player.func_184614_ca();
                    if (stack != null && !stack.func_190926_b()) {
                        final String syntax = getStringForStackNew(stack);
                        sender.func_145747_a(new TextComponentString(syntax).func_150255_a(new Style().func_150241_a(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/clipboard " + syntax))));
                        sender.func_145747_a(new TextComponentString("[Copied To Clipboard]").func_150255_a(new Style().func_150238_a(TextFormatting.GREEN)));
                    }
                    else {
                        sender.func_145747_a((ITextComponent)new TextComponentString("Hand must contain an item in order to print syntax."));
                    }
                }
                else if ("hotbar".equalsIgnoreCase(args[0])) {
                    final EntityPlayer player = (EntityPlayer)sender;
                    String syntax2 = "";
                    for (int i = 0; i < InventoryPlayer.func_70451_h(); ++i) {
                        final ItemStack stack2 = player.field_71071_by.func_70301_a(i);
                        if (stack2 != null && !stack2.func_190926_b()) {
                            if (!syntax2.isEmpty()) {
                                syntax2 = syntax2.concat("\n");
                            }
                            syntax2 = syntax2.concat(getStringForStackNew(stack2));
                        }
                    }
                    if (!syntax2.isEmpty()) {
                        sender.func_145747_a(new TextComponentString(syntax2).func_150255_a(new Style().func_150241_a(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/clipboard " + syntax2))));
                        sender.func_145747_a(new TextComponentString("[Copied To Clipboard]").func_150255_a(new Style().func_150238_a(TextFormatting.GREEN)));
                    }
                    else {
                        sender.func_145747_a((ITextComponent)new TextComponentString("Hotbar must contain an item in order to print syntax."));
                    }
                }
                else {
                    if (!"block".equalsIgnoreCase(args[0])) {
                        throw new WrongUsageException("bnbgaminglib.cmd.item.usage", new Object[0]);
                    }
                    final EntityPlayer player = (EntityPlayer)sender;
                    final World world = player.field_70170_p;
                    final Vec3d vec3d = player.func_174824_e(0.0f);
                    final Vec3d vec3d2 = player.func_70676_i(0.0f);
                    final Vec3d vec3d3 = vec3d.func_72441_c(vec3d2.field_72450_a * 4.0, vec3d2.field_72448_b * 4.0, vec3d2.field_72449_c * 4.0);
                    final RayTraceResult result = world.func_147447_a(vec3d, vec3d3, false, false, true);
                    if (result != null && result.field_72313_a == RayTraceResult.Type.BLOCK && result.func_178782_a() != null) {
                        final BlockPos blockpos = result.func_178782_a();
                        IBlockState state = world.func_180495_p(blockpos);
                        state = state.func_185899_b((IBlockAccess)world, blockpos);
                        final String syntax3 = this.getStringForBlock(state, world.func_175625_s(blockpos));
                        sender.func_145747_a(new TextComponentString(syntax3).func_150255_a(new Style().func_150241_a(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/clipboard " + syntax3))));
                        sender.func_145747_a(new TextComponentString("[Copied To Clipboard]").func_150255_a(new Style().func_150238_a(TextFormatting.GREEN)));
                    }
                    else {
                        sender.func_145747_a((ITextComponent)new TextComponentString("No block found at mouseover location."));
                    }
                }
            }
        }
        else {
            sender.func_145747_a((ITextComponent)new TextComponentString("Command can only be used by players!"));
        }
    }
    
    private static String getStringForStack(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        final int meta = stack.func_77960_j();
        final NBTTagCompound compound = stack.func_77978_p();
        if (compound != null && !compound.func_82582_d()) {
            return "\"" + ((ResourceLocation)Item.field_150901_e.func_177774_c((Object)item)).toString() + "\", " + meta + ", " + stack.func_190916_E() + ", " + compound.toString();
        }
        return "\"" + ((ResourceLocation)Item.field_150901_e.func_177774_c((Object)item)).toString() + "\", " + meta + ", " + stack.func_190916_E();
    }
    
    private static String getStringForStackNew(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        final int meta = stack.func_77960_j();
        final int[] oreIDs = OreDictionary.getOreIDs(stack);
        final List<String> ores = new ArrayList<String>();
        for (final int ore : oreIDs) {
            ores.add(OreDictionary.getOreName(ore));
        }
        final Map<Enchantment, Integer> enchantments = EnchantmentHelper.func_82781_a(stack);
        final NBTTagCompound compound = stack.func_77978_p();
        String string = "<";
        string = string.concat(((ResourceLocation)Item.field_150901_e.func_177774_c((Object)item)).toString());
        if (!ores.isEmpty()) {
            string = string.concat(", ore:" + ores.get(0));
        }
        string = string.concat(", meta:" + meta);
        string = string.concat(", count:" + stack.func_190916_E());
        if (item.func_77645_m()) {
            string = string.concat(", durability:" + item.getDamage(stack));
        }
        if (!enchantments.isEmpty()) {
            final boolean array = enchantments.size() > 1;
            if (array) {
                string = string.concat(", enchant:[");
            }
            else {
                string = string.concat(", enchant:");
            }
            boolean first = true;
            for (final Map.Entry<Enchantment, Integer> enchant : enchantments.entrySet()) {
                if (first) {
                    string = string.concat(Enchantment.field_185264_b.func_177774_c((Object)enchant.getKey()) + ":" + enchant.getValue());
                    first = false;
                }
                else {
                    string = string.concat(", " + Enchantment.field_185264_b.func_177774_c((Object)enchant.getKey()) + ":" + enchant.getValue());
                }
            }
            if (array) {
                string = string.concat("]");
            }
        }
        final PotionType potiontype = PotionUtils.func_185191_c(stack);
        if (potiontype != null && potiontype != PotionTypes.field_185229_a) {
            string = string.concat(", potion:" + PotionType.field_185176_a.func_177774_c((Object)potiontype));
        }
        if (compound != null && !compound.func_82582_d()) {
            string = string.concat(", nbt:" + compound.toString());
        }
        return string.concat(">");
    }
    
    private String getStringForBlock(final IBlockState state, final TileEntity tile) {
        String string = "<";
        final Block block = state.func_177230_c();
        final Item item = Item.func_150898_a(block);
        final List<String> ores = new ArrayList<String>();
        if (item != Items.field_190931_a) {
            final ItemStack stack = new ItemStack(item, 1, block.func_180651_a(state));
            final int[] oreIDs2;
            final int[] oreIDs = oreIDs2 = OreDictionary.getOreIDs(stack);
            for (final int ore : oreIDs2) {
                ores.add(OreDictionary.getOreName(ore));
            }
        }
        string = string.concat(((ResourceLocation)Block.field_149771_c.func_177774_c((Object)block)).toString());
        if (!ores.isEmpty()) {
            string = string.concat(", ore:" + ores.get(0));
        }
        string = string.concat(", meta:" + block.func_176201_c(state));
        final Map<String, String> stateMap = this.buildStateMap(state);
        if (!stateMap.isEmpty()) {
            final String stateString = this.gson.toJson((Object)stateMap);
            string = string.concat(", state:" + stateString);
        }
        if (tile != null) {
            final NBTTagCompound tileNBT = tile.serializeNBT();
            string = string.concat(", tile:" + tileNBT.toString());
        }
        return string.concat(">");
    }
    
    private <T extends Comparable<T>> Map<String, String> buildStateMap(final IBlockState state) {
        final Map<String, String> stateMap = new LinkedHashMap<String, String>();
        for (final Map.Entry<IProperty<?>, Comparable<?>> entry : state.func_177228_b().entrySet()) {
            final IProperty<T> iproperty = (IProperty<T>)entry.getKey();
            final T t = (T)entry.getValue();
            final String s = iproperty.func_177702_a((Comparable)t);
            stateMap.put(iproperty.func_177701_a(), s);
        }
        return stateMap;
    }
    
    public int compareTo(final ICommand arg0) {
        return 0;
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return true;
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos targetPos) {
        return (args.length == 1) ? CommandBase.func_71530_a(args, new String[] { "hand", "hotbar", "block" }) : Collections.emptyList();
    }
    
    public boolean func_82358_a(final String[] args, final int index) {
        return false;
    }
    
    static {
        aliases = new ArrayList<String>();
    }
}
