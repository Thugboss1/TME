// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.util;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.ItemStack;
import cofh.core.util.oredict.OreDictionaryArbiter;
import java.util.Scanner;
import java.util.Iterator;
import java.util.Collections;
import cofh.core.inventory.ComparableItemStack;
import net.minecraftforge.oredict.OreDictionary;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;
import cofh.core.init.CoreProps;
import cofh.thermalfoundation.ThermalFoundation;
import java.io.File;
import java.util.List;
import cofh.core.util.ItemWrapper;
import java.util.HashSet;

public class LexiconManager
{
    private static HashSet<String> listNames;
    private static HashSet<ItemWrapper> blacklistStacks;
    private static List<String> sortedNames;
    private static boolean isWhitelist;
    private static boolean logEntries;
    private static boolean writeDefaultFile;
    private static boolean alwaysWriteFile;
    private static File filterList;
    private static final boolean DEBUG = false;
    
    private LexiconManager() {
    }
    
    public static void initialize() {
        config();
    }
    
    public static void config() {
        final String category = "Lexicon";
        String comment = "If TRUE, a WHITELIST is used, if FALSE, a BLACKLIST is used.";
        LexiconManager.isWhitelist = ThermalFoundation.CONFIG.getConfiguration().getBoolean("UseWhiteList", category, LexiconManager.isWhitelist, comment);
        comment = "If TRUE, a default list will be generated depending on your list setting. This will ONLY generate if no list file already exists OR the Always Generate option is enabled.";
        LexiconManager.writeDefaultFile = ThermalFoundation.CONFIG.getConfiguration().getBoolean("GenerateDefaultList", category, LexiconManager.writeDefaultFile, comment);
        comment = "If TRUE, a default list will generate EVERY time. Enable this if you are satisfied with the default filtering and are adding/removing mods.";
        LexiconManager.alwaysWriteFile = ThermalFoundation.CONFIG.getConfiguration().getBoolean("AlwaysGenerateList", category, LexiconManager.alwaysWriteFile, comment);
        comment = "If TRUE, all entries will be echoed to the system LOG.";
        LexiconManager.logEntries = ThermalFoundation.CONFIG.getConfiguration().getBoolean("LogEntries", category, LexiconManager.logEntries, comment);
    }
    
    public static void loadComplete() {
        generateList();
        addAllListedOres();
        sortOreNames();
    }
    
    private static void generateList() {
        LexiconManager.filterList = (LexiconManager.isWhitelist ? new File(CoreProps.configDir, "/cofh/thermalfoundation/lexicon-whitelist.cfg") : new File(CoreProps.configDir, "/cofh/thermalfoundation/lexicon-blacklist.cfg"));
        boolean writingDefaultFile = false;
        BufferedWriter out = null;
        final ArrayList<String> defaultList = new ArrayList<String>();
        if (LexiconManager.writeDefaultFile && LexiconManager.alwaysWriteFile && LexiconManager.filterList.exists()) {
            LexiconManager.filterList.delete();
        }
        if (LexiconManager.writeDefaultFile && !LexiconManager.filterList.exists()) {
            try {
                writingDefaultFile = true;
                LexiconManager.filterList.createNewFile();
                out = new BufferedWriter(new FileWriter(LexiconManager.filterList));
            }
            catch (final Throwable t) {
                ThermalFoundation.LOG.warn("There is an error in the " + LexiconManager.filterList.getName() + " file!");
                t.printStackTrace();
            }
        }
        if (writingDefaultFile) {
            final String[] oreNames;
            final String[] registeredOreNames = oreNames = OreDictionary.getOreNames();
            for (final String oreName : oreNames) {
                if (LexiconManager.isWhitelist && ComparableItemStack.DEFAULT_VALIDATOR.validate(oreName)) {
                    if (!oreName.contains("blockWool")) {
                        if (!oreName.contains("blockGlass")) {
                            LexiconManager.listNames.add(oreName);
                            defaultList.add(oreName);
                        }
                    }
                }
                else if ((!LexiconManager.isWhitelist && !ComparableItemStack.DEFAULT_VALIDATOR.validate(oreName)) || oreName.contains("blockWool") || oreName.contains("blockGlass")) {
                    LexiconManager.listNames.add(oreName);
                    defaultList.add(oreName);
                }
            }
            Collections.sort(defaultList);
            if (LexiconManager.isWhitelist) {
                ThermalFoundation.LOG.info("[Whitelist] Generating Default Whitelist.");
            }
            else {
                ThermalFoundation.LOG.info("[Blacklist] Generating Default Blacklist.");
            }
            try {
                for (final String listEntry : defaultList) {
                    out.write(listEntry + "\n");
                }
                out.close();
                defaultList.clear();
            }
            catch (final Throwable t2) {
                t2.printStackTrace();
            }
        }
    }
    
    private static void addAllListedOres() {
        try {
            if (!LexiconManager.filterList.exists()) {
                return;
            }
            if (LexiconManager.isWhitelist) {
                ThermalFoundation.LOG.info("[Whitelist] Reading established Whitelist from file.");
            }
            else {
                ThermalFoundation.LOG.info("[Blacklist] Reading established Blacklist from file.");
            }
            final Scanner scan = new Scanner(LexiconManager.filterList);
            while (scan.hasNext()) {
                final String[] line = scan.next().split("\\n");
                final String[] tokens = line[0].split(":");
                if (tokens.length == 1) {
                    LexiconManager.listNames.add(line[0]);
                    if (!LexiconManager.logEntries) {
                        continue;
                    }
                    if (LexiconManager.isWhitelist) {
                        ThermalFoundation.LOG.info("[Whitelist] The Forge Lexicon will allow conversions for ALL items of type '" + line[0] + "'.");
                    }
                    else {
                        ThermalFoundation.LOG.info("[Blacklist] The Forge Lexicon will disable conversions for ALL items of type '" + line[0] + "'.");
                    }
                }
            }
            scan.close();
        }
        catch (final Throwable t) {
            ThermalFoundation.LOG.warn("There is an error in the " + LexiconManager.filterList.getName() + " file!");
            t.printStackTrace();
        }
    }
    
    private static void sortOreNames() {
        final String[] oreNames;
        final String[] ores = oreNames = OreDictionary.getOreNames();
        for (final String ore : oreNames) {
            if (validType(ore) && OreDictionaryArbiter.getOres(ore) != null) {
                LexiconManager.sortedNames.add(ore);
            }
        }
        Collections.sort(LexiconManager.sortedNames);
    }
    
    public static List<String> getSortedOreNames() {
        return LexiconManager.sortedNames;
    }
    
    public static boolean validOre(final ItemStack stack) {
        return !LexiconManager.blacklistStacks.contains(new ItemWrapper(stack)) && ItemHelper.getItemDamage(stack) != 32767 && ItemHelper.hasOreName(stack) && LexiconManager.isWhitelist == LexiconManager.listNames.contains(OreDictionaryArbiter.getOreName(stack));
    }
    
    private static boolean validType(final String oreName) {
        return LexiconManager.isWhitelist == LexiconManager.listNames.contains(oreName);
    }
    
    public static ItemStack getPreferredStack(final EntityPlayer player, final ItemStack stack) {
        final NBTTagCompound tag = player.getEntityData();
        if (tag.func_74764_b("thermalfoundation.lexicon_data")) {
            final NBTTagCompound lexicon = tag.func_74775_l("thermalfoundation.lexicon_data");
            final String oreName = OreDictionaryArbiter.getOreName(stack);
            if (lexicon.func_74764_b(oreName)) {
                final ItemStack retStack = new ItemStack(lexicon.func_74775_l(oreName));
                if (ItemHelper.isOreNameEqual(retStack, oreName)) {
                    return ItemHelper.cloneStack(retStack, stack.func_190916_E());
                }
            }
        }
        final ItemStack defaultStack = OreDictionaryArbiter.getOres(stack).get(0);
        if (ItemHelper.getItemDamage(defaultStack) == 32767) {
            return stack;
        }
        return ItemHelper.cloneStack(defaultStack, stack.func_190916_E());
    }
    
    public static ItemStack getPreferredStack(final EntityPlayer player, final String oreName) {
        final NBTTagCompound tag = player.getEntityData();
        if (tag.func_74764_b("thermalfoundation.lexicon_data")) {
            final NBTTagCompound lexicon = tag.func_74775_l("thermalfoundation.lexicon_data");
            if (lexicon.func_74764_b(oreName)) {
                final ItemStack retStack = new ItemStack(lexicon.func_74775_l(oreName));
                if (ItemHelper.isOreNameEqual(retStack, oreName)) {
                    return ItemHelper.cloneStack(retStack, 1);
                }
            }
        }
        return ItemHelper.cloneStack((ItemStack)OreDictionaryArbiter.getOres(oreName).get(0), 1);
    }
    
    public static void setPreferredStack(final EntityPlayer player, final ItemStack stack) {
        final NBTTagCompound tag = player.getEntityData();
        final NBTTagCompound lexicon = tag.func_74775_l("thermalfoundation.lexicon_data");
        final String oreName = OreDictionaryArbiter.getOreName(stack);
        lexicon.func_74782_a(oreName, (NBTBase)stack.func_77955_b(new NBTTagCompound()));
        tag.func_74782_a("thermalfoundation.lexicon_data", (NBTBase)lexicon);
    }
    
    public static void clearPreferredStack(final EntityPlayer player, final ItemStack stack) {
        final NBTTagCompound tag = player.getEntityData();
        final NBTTagCompound lexicon = tag.func_74775_l("thermalfoundation.lexicon_data");
        final String oreName = OreDictionaryArbiter.getOreName(stack);
        lexicon.func_82580_o(oreName);
        tag.func_74782_a("thermalfoundation.lexicon_data", (NBTBase)lexicon);
    }
    
    public static boolean hasPreferredStack(final EntityPlayer player, final String oreName) {
        final NBTTagCompound tag = player.getEntityData();
        final NBTTagCompound lexicon = tag.func_74775_l("thermalfoundation.lexicon_data");
        return lexicon.func_74764_b(oreName);
    }
    
    public static boolean addBlacklistEntry(final ItemStack stack) {
        return !stack.func_190926_b() && LexiconManager.blacklistStacks.add(new ItemWrapper(stack));
    }
    
    public static boolean removeBlacklistEntry(final ItemStack stack) {
        return !stack.func_190926_b() && LexiconManager.blacklistStacks.remove(new ItemWrapper(stack));
    }
    
    static {
        LexiconManager.listNames = new HashSet<String>();
        LexiconManager.blacklistStacks = new HashSet<ItemWrapper>();
        LexiconManager.sortedNames = new ArrayList<String>();
        LexiconManager.isWhitelist = true;
        LexiconManager.logEntries = false;
        LexiconManager.writeDefaultFile = true;
        LexiconManager.alwaysWriteFile = false;
    }
}
