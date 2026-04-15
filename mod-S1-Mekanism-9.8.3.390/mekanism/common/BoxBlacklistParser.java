// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import mekanism.api.MekanismAPI;
import net.minecraft.block.Block;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.File;

public final class BoxBlacklistParser
{
    private static File mekanismDir;
    private static File boxBlacklistFile;
    
    private BoxBlacklistParser() {
    }
    
    public static void load() {
        try {
            generateFiles();
            readBlacklist();
        }
        catch (final Exception e) {
            Mekanism.logger.warn("Couldn't load Cardboard Box blacklist", (Throwable)e);
        }
    }
    
    private static void generateFiles() throws IOException {
        BoxBlacklistParser.mekanismDir.mkdirs();
        if (!BoxBlacklistParser.boxBlacklistFile.exists()) {
            BoxBlacklistParser.boxBlacklistFile.createNewFile();
            writeExamples();
        }
    }
    
    private static boolean isInteger(final String s) {
        try {
            Integer.parseInt(s);
            return true;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    private static void readBlacklist() throws IOException {
        try (final BufferedReader reader = new BufferedReader(new FileReader(BoxBlacklistParser.boxBlacklistFile))) {
            int entries = 0;
            int line = 0;
            String readingLine;
            while ((readingLine = reader.readLine()) != null) {
                ++line;
                if (!readingLine.startsWith("#")) {
                    if (readingLine.trim().isEmpty()) {
                        continue;
                    }
                    final String[] split = readingLine.split(" ");
                    if (split.length != 2 || !isInteger(split[split.length - 1])) {
                        Mekanism.logger.error("BoxBlacklist.txt: Couldn't parse blacklist data on line " + line);
                    }
                    else {
                        final String blockName = split[0].trim();
                        final Block block = Block.func_149684_b(blockName);
                        if (block == null) {
                            Mekanism.logger.error("BoxBlacklist.txt: Couldn't find specified block on line " + line);
                        }
                        else {
                            MekanismAPI.addBoxBlacklist(block, Integer.parseInt(split[split.length - 1]));
                            ++entries;
                        }
                    }
                }
            }
            Mekanism.logger.info("Finished loading Cardboard Box blacklist (loaded " + entries + " entries)");
        }
    }
    
    private static void writeExamples() throws IOException {
        try (final BufferedWriter writer = new BufferedWriter(new FileWriter(BoxBlacklistParser.boxBlacklistFile))) {
            writer.append((CharSequence)"# Use this file to tell Mekanism which blocks should not be picked up by a cardboard box.");
            writer.newLine();
            writer.append((CharSequence)"# Proper syntax is \"NAME META\". Example (for stone):");
            writer.newLine();
            writer.append((CharSequence)"# minecraft:stone 0");
        }
    }
    
    static {
        BoxBlacklistParser.mekanismDir = new File(Mekanism.proxy.getMinecraftDir(), "config/mekanism");
        BoxBlacklistParser.boxBlacklistFile = new File(BoxBlacklistParser.mekanismDir, "BoxBlacklist.txt");
    }
}
